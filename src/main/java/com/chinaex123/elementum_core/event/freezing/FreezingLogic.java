package com.chinaex123.elementum_core.event.freezing;

import com.chinaex123.elementum_core.config.ECServerConfig;
import com.chinaex123.elementum_core.entity.IceStatueEntity;
import com.chinaex123.elementum_core.init.ECDataComponents;
import com.chinaex123.elementum_core.init.ECEntities;
import com.chinaex123.elementum_core.init.ECMaterialBlocks;
import com.chinaex123.elementum_core.init.ECMaterialItems;
import com.chinaex123.elementum_core.init.tags.ECFluidTags;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import com.chinaex123.elementum_core.network.entityfreezing.IceCapturePayload;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.UUID;


public final class FreezingLogic {

    private static final String CONTACT_KEY = "elementum_core.liquid_nitrogen_contact";
    private static final String ITEM_CONTACT_KEY = "elementum_core.liquid_nitrogen_item_contact";

    private FreezingLogic() {
    }

    public static boolean isInFreezingFluid(Entity entity) {
        Level level = entity.level();
        AABB box = entity.getBoundingBox();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int minX = Mth.floor(box.minX);
        int maxX = Mth.floor(box.maxX);
        int minY = Mth.floor(box.minY);
        int maxY = Mth.floor(box.maxY);
        int minZ = Mth.floor(box.minZ);
        int maxZ = Mth.floor(box.maxZ);
        for (int y = minY; y <= maxY; y++) {
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    cursor.set(x, y, z);
                    FluidState fluid = level.getFluidState(cursor);
                    if (fluid.isEmpty() || !fluid.is(ECFluidTags.FROZEN_ICE_STATUE_FLUIDS)) {
                        continue;
                    }
                    double surface = y + fluid.getHeight(level, cursor);
                    if (box.minY < surface && box.maxY > y) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void tickLiquidNitrogenContact(LivingEntity entity) {
        CompoundTag data = entity.getPersistentData();
        if (!isInFreezingFluid(entity)) {
            if (data.contains(CONTACT_KEY)) {
                data.remove(CONTACT_KEY);
            }
            return;
        }
        int ticks = data.getIntOr(CONTACT_KEY, 0) + 1;
        data.putInt(CONTACT_KEY, ticks);

        if (ticks % 5 == 0 && entity.level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SNOWFLAKE,
                    entity.getX(), entity.getY() + entity.getBbHeight() * 0.6D, entity.getZ(),
                    3, entity.getBbWidth() * 0.4D, 0.1D, entity.getBbWidth() * 0.4D, 0.01D);
            server.playSound(null, entity.blockPosition(), SoundEvents.POWDER_SNOW_STEP,
                    SoundSource.BLOCKS, 0.35F, 1.4F);
        }

        if (ticks == FreezingRules.CONTACT_TICKS / 2) {
            FreezingRules.freezeEquipment(entity);
        }
        if (ticks >= FreezingRules.CONTACT_TICKS) {
            data.remove(CONTACT_KEY);
            freezeIntoStatue(entity);
        }
    }

    public static void freezeIntoStatue(LivingEntity target) {
        if (!(target.level() instanceof ServerLevel level)) {
            return;
        }
        if (!ECServerConfig.canFreeze(target.getType())) {
            return;
        }
        IceStatueEntity statue = ECEntities.ICE_STATUE.get().create(level, net.minecraft.world.entity.EntitySpawnReason.TRIGGERED);
        if (statue == null) {
            return;
        }
        statue.capture(target);
        if (!level.addFreshEntity(statue)) {
            return;
        }

        if (target instanceof Player player) {
            player.hurtServer(level, level.damageSources().freeze(), FreezingRules.FREEZE_DAMAGE);
            if (player.isAlive()) {
                statue.discard();
                return;
            }
        } else {
            target.setInvisible(true);
            target.setDeltaMovement(Vec3.ZERO);
            target.setNoGravity(true);
            IceCapturePayload request = new IceCapturePayload(target.getId(), target.getUUID(),
                    statue.getId(), statue.getUUID(), UUID.randomUUID(), level.dimension().identifier(),
                    statue.getBbWidth(), statue.getBbHeight(), false);
            PacketDistributor.sendToPlayersTrackingEntity(target, request);
        }

        level.playSound(null, statue.blockPosition(), SoundEvents.POWDER_SNOW_PLACE,
                SoundSource.BLOCKS, 1.0F, 0.6F);
        level.sendParticles(ParticleTypes.SNOWFLAKE,
                statue.getX(), statue.getY() + statue.getBbHeight() * 0.5D, statue.getZ(),
                30, statue.getBbWidth() * 0.5D, statue.getBbHeight() * 0.5D, statue.getBbWidth() * 0.5D, 0.03D);
    }

    public static void tickDryIceContact(LivingEntity entity) {
        if (!touchingFrozenSource(entity)) {
            return;
        }
        Level level = entity.level();
        entity.setTicksFrozen(Math.min(entity.getTicksRequiredToFreeze() + 1, entity.getTicksFrozen() + 3));
        if (entity.tickCount % 4 == 0 && level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SNOWFLAKE,
                    entity.getX(), entity.getY() + 0.05D, entity.getZ(),
                    2, 0.3D, 0.02D, 0.3D, 0.01D);
            if (entity.tickCount % 20 == 0) {
                server.sendParticles(ParticleTypes.CLOUD,
                        entity.getX(), entity.getY() + 0.1D, entity.getZ(),
                        4, 0.35D, 0.05D, 0.35D, 0.02D);
            }
        }
        if (entity.tickCount % 20 == 0) {
            entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 0, false, false, true));
        }
        if (level instanceof ServerLevel server && entity.tickCount % 40 == 0 && !entity.fireImmune()) {
            entity.hurtServer(server, server.damageSources().freeze(), 1.0F);
        }
    }

    public static boolean touchingFrozenSource(LivingEntity entity) {
        if (entity.getMainHandItem().is(ECItemTags.FROZEN_INJURED_ITEMS)
                || entity.getOffhandItem().is(ECItemTags.FROZEN_INJURED_ITEMS)) {
            return true;
        }
        AABB box = entity.getBoundingBox();
        Level level = entity.level();
        int y = Mth.floor(box.minY - 1.0E-5D);
        if (Math.abs(box.minY - (y + 1.0D)) > 1.0E-5D) {
            return false;
        }
        for (int x = Mth.floor(box.minX + 1.0E-5D); x <= Mth.floor(box.maxX - 1.0E-5D); x++) {
            for (int z = Mth.floor(box.minZ + 1.0E-5D); z <= Mth.floor(box.maxZ - 1.0E-5D); z++) {
                BlockPos pos = new BlockPos(x, y, z);
                if (level.isLoaded(pos) && level.getBlockState(pos).is(ECMaterialBlocks.DRY_ICE.get())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void releaseSublimation(ServerLevel level, Vec3 center) {
        level.playSound(null, center.x, center.y, center.z, SoundEvents.FIRE_EXTINGUISH,
                SoundSource.BLOCKS, 0.5F, 2.6F + (level.getRandom().nextFloat() - level.getRandom().nextFloat()) * 0.8F);
        for (int i = 0; i < 12; i++) {
            double angle = Math.PI * 2.0D * i / 12.0D;
            double dx = Math.cos(angle);
            double dz = Math.sin(angle);
            level.sendParticles(ParticleTypes.CLOUD,
                    center.x + dx * 0.3D, center.y, center.z + dz * 0.3D,
                    0, dx * 0.045D, 0.008D, dz * 0.045D, 1.0D);
        }
        for (LivingEntity living : level.getEntitiesOfClass(LivingEntity.class,
                new AABB(center, center).inflate(4.0D), e -> e.isAlive() && !e.isSpectator())) {
            Vec3 offset = living.position().subtract(center);
            double distance = offset.length();
            if (distance >= 4.0D) {
                continue;
            }
            double falloff = 1.0D - distance / 4.0D;
            double horizontal = Math.sqrt(offset.x * offset.x + offset.z * offset.z);
            double scale = horizontal > 1.0E-5D ? 1.2D * falloff / horizontal : 0.0D;
            living.setDeltaMovement(living.getDeltaMovement().add(offset.x * scale, 0.6D * falloff, offset.z * scale));
            }
    }

    public static void tickDryIceItem(ItemEntity item) {
        if (!item.isInWater() || !item.getItem().is(ECMaterialItems.DRY_ICE.get())) {
            return;
        }
        Level level = item.level();
        if (level.isClientSide()) {
            return;
        }
        level.playSound(null, item.blockPosition(), SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1.0F, 0.6F);
        if (level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.CLOUD,
                    item.getX(), item.getY() + 0.2D, item.getZ(), 30, 0.6D, 0.3D, 0.6D, 0.08D);
            AABB area = item.getBoundingBox().inflate(4.0D);
            for (LivingEntity living : server.getEntitiesOfClass(LivingEntity.class, area)) {
                living.hurtServer(server, server.damageSources().freeze(), 2.0F);
                var dir = living.position().subtract(item.position()).normalize();
                living.setDeltaMovement(dir.x * 0.6D, 0.35D, dir.z * 0.6D);
                    }
        }
        item.discard();
    }

    public static void tickLiquidNitrogenItem(ItemEntity item) {
        Level level = item.level();
        if (!(level instanceof ServerLevel server)) {
            return;
        }
        CompoundTag data = item.getPersistentData();
        if (!isInFreezingFluid(item)) {
            data.remove(ITEM_CONTACT_KEY);
            return;
        }
        int ticks = data.getIntOr(ITEM_CONTACT_KEY, 0) + 1;
        data.putInt(ITEM_CONTACT_KEY, ticks);

        if (ticks % 5 == 0) {
            server.sendParticles(ParticleTypes.SNOWFLAKE,
                    item.getX(), item.getY() + 0.15D, item.getZ(), 4, 0.18D, 0.18D, 0.18D, 0.01D);
        }
        if (ticks < FreezingRules.CONTACT_TICKS) {
            return;
        }
        ItemStack stack = item.getItem();
        if (!FreezingRules.isFreezable(stack) || !ECDataComponents.freeze(stack)) {
            return;
        }
        item.setItem(stack);
        server.playSound(null, item.blockPosition(), SoundEvents.POWDER_SNOW_PLACE, SoundSource.BLOCKS, 0.8F, 1.1F);
        server.sendParticles(ParticleTypes.SNOWFLAKE,
                item.getX(), item.getY() + 0.2D, item.getZ(), 14, 0.25D, 0.25D, 0.25D, 0.02D);
    }

    public static void tickFrozenAura(LivingEntity entity) {
        if (!FreezingRules.hasFrozenEquipment(entity)) {
            return;
        }
        if (entity.tickCount % 8 != 0 || !(entity.level() instanceof ServerLevel server)) {
            return;
        }
        server.sendParticles(ParticleTypes.SNOWFLAKE,
                entity.getX(), entity.getY() + entity.getEyeHeight() * 0.75D, entity.getZ(),
                2, 0.28D, 0.22D, 0.28D, 0.01D);
    }

    public static void onWakeUp(Player player) {
        BlockPos bed = player.blockPosition();
        for (int dy = 0; dy >= -2; dy--) {
            if (player.level().getBlockState(bed.offset(0, dy, 0)).is(ECMaterialBlocks.DRY_ICE.get())) {
                FreezingRules.freezeEquipment(player);
                return;
            }
        }
        if (player.level().getBlockState(bed.below()).is(Blocks.ICE)) {
            FreezingRules.freezeEquipment(player);
        }
    }
}
