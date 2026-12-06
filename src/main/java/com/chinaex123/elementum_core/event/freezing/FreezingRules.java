package com.chinaex123.elementum_core.event.freezing;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECDataComponents;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;

public final class FreezingRules {

    public static final int CONTACT_TICKS = 20;
    public static final int SLOWNESS_TICKS = 60;
    public static final float FREEZE_DAMAGE = 4.0F;

    private static final ResourceLocation SPEED_PENALTY_ID = ElementumCore.id("frozen_equipment");
    private static final AttributeModifier SPEED_PENALTY = new AttributeModifier(
            SPEED_PENALTY_ID, -0.15D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);

    private static final List<EquipmentSlot> EQUIPMENT_SLOTS = List.of(
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET,
            EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND);

    private FreezingRules() {
    }

    public static boolean isFreezable(ItemStack stack) {
        return !stack.isEmpty() && stack.is(ECItemTags.FROZEN);
    }

    public static int freezeEquipment(LivingEntity entity) {
        int frozen = 0;
        for (EquipmentSlot slot : EQUIPMENT_SLOTS) {
            ItemStack stack = entity.getItemBySlot(slot);
            if (isFreezable(stack) && ECDataComponents.freeze(stack)) {
                frozen++;
            }
        }
        if (frozen > 0) {
            refreshSpeed(entity);
        }
        return frozen;
    }

    public static int thawEquipment(LivingEntity entity) {
        int thawed = 0;
        for (EquipmentSlot slot : EQUIPMENT_SLOTS) {
            ItemStack stack = entity.getItemBySlot(slot);
            if (ECDataComponents.thaw(stack)) {
                thawed++;
            }
        }
        if (thawed > 0) {
            refreshSpeed(entity);
        }
        return thawed;
    }

    public static boolean hasFrozenEquipment(LivingEntity entity) {
        for (EquipmentSlot slot : EQUIPMENT_SLOTS) {
            if (ECDataComponents.isFrozen(entity.getItemBySlot(slot))) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasFrozenWeapon(LivingEntity entity) {
        ItemStack mainHand = entity.getMainHandItem();
        return isFreezable(mainHand) && ECDataComponents.isFrozen(mainHand);
    }

    public static boolean shouldThaw(LivingEntity entity) {
        Level level = entity.level();
        if (level.dimension() == Level.NETHER) {
            return true;
        }
        if (entity.isOnFire() || entity.isInLava()) {
            return true;
        }
        Holder<net.minecraft.world.level.biome.Biome> biome = level.getBiome(entity.blockPosition());
        return biome.is(Biomes.DESERT);
    }

    public static void applyFrozenHit(LivingEntity target) {
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, SLOWNESS_TICKS, 1), null);
    }

    public static boolean consumeFrozenWeapon(LivingEntity attacker) {
        ItemStack mainHand = attacker.getMainHandItem();
        if (!ECDataComponents.isFrozen(mainHand)) {
            return false;
        }
        ECDataComponents.thaw(mainHand);
        refreshSpeed(attacker);

        Level level = attacker.level();
        level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(),
                SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 0.8F, 1.2F);
        if (level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SNOWFLAKE,
                    attacker.getX(), attacker.getY() + 1.0D, attacker.getZ(), 12, 0.3D, 0.3D, 0.3D, 0.02D);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.PACKED_ICE.defaultBlockState()),
                    attacker.getX(), attacker.getY() + 1.0D, attacker.getZ(), 8, 0.25D, 0.25D, 0.25D, 0.05D);
        }
        return true;
    }

    public static void refreshSpeed(LivingEntity entity) {
        AttributeInstance speed = entity.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null) {
            return;
        }
        speed.removeModifier(SPEED_PENALTY_ID);
        int frozen = 0;
        for (EquipmentSlot slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
            if (ECDataComponents.isFrozen(entity.getItemBySlot(slot))) {
                frozen++;
            }
        }
        if (frozen > 0) {
            speed.addTransientModifier(new AttributeModifier(SPEED_PENALTY_ID,
                    SPEED_PENALTY.amount() * frozen, SPEED_PENALTY.operation()));
        }
    }

    public static List<ItemStack> frozenStacks(LivingEntity entity) {
        List<ItemStack> list = new ArrayList<>();
        for (EquipmentSlot slot : EQUIPMENT_SLOTS) {
            ItemStack stack = entity.getItemBySlot(slot);
            if (ECDataComponents.isFrozen(stack)) {
                list.add(stack);
            }
        }
        return list;
    }
}
