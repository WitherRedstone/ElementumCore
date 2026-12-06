package com.chinaex123.elementum_core.event;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import com.chinaex123.elementum_core.util.ECGradientText;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class WaterReactionHandler {

    private static final String TIMER_KEY = "elementum_core.water_reaction";
    private static final String LIMIT_KEY = "elementum_core.water_reaction_limit";
    /** 溶解所需时间的下限（tick） */
    private static final int DISSOLVE_MIN_TICKS = 100;
    /** 溶解所需时间的上限（tick） */
    private static final int DISSOLVE_MAX_TICKS = 400;
    /** 爆炸前的延迟 */
    private static final int EXPLODE_TICKS = 40;
    /** 爆炸半径 */
    private static final float EXPLOSION_RADIUS = 2.5F;
    private static final int FEEDBACK_INTERVAL = 5;

    private WaterReactionHandler() {
    }

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof ItemEntity item)) {
            return;
        }
        if (!(item.level() instanceof ServerLevel level) || !item.isAlive()) {
            return;
        }
        ItemStack stack = item.getItem();
        boolean dissolves = stack.is(ECItemTags.WATER_DISSOLVES);
        boolean explodes = stack.is(ECItemTags.WATER_EXPLODES);
        if (!dissolves && !explodes) {
            return;
        }
        if (!item.isInWater()) {
            item.getPersistentData().remove(TIMER_KEY);
            item.getPersistentData().remove(LIMIT_KEY);
            return;
        }

        CompoundTag data = item.getPersistentData();
        int ticks = data.getInt(TIMER_KEY) + 1;
        data.putInt(TIMER_KEY, ticks);
        if (ticks == 1) {
            data.putInt(LIMIT_KEY, item.getRandom().nextInt(DISSOLVE_MAX_TICKS - DISSOLVE_MIN_TICKS + 1)
                    + DISSOLVE_MIN_TICKS);
        }

        if (ticks % FEEDBACK_INTERVAL == 0) {
            steam(level, item.position(), explodes);
        }

        if (dissolves && ticks >= data.getInt(LIMIT_KEY)) {
            steam(level, item.position(), false);
            item.discard();
        } else if (explodes && ticks >= EXPLODE_TICKS) {
            // BLOCK 模式：破坏方块并伤害范围内生物；用物品自身作为来源，伤害有归属
            level.explode(item, item.getX(), item.getY() + 0.2D, item.getZ(),
                    EXPLOSION_RADIUS, Level.ExplosionInteraction.BLOCK);
            item.discard();
        }
    }

    private static void steam(ServerLevel level, Vec3 center, boolean violent) {
        double radius = 0.35D;
        int count = violent ? 14 : 8;
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2.0D * i / count;
            double x = center.x + Math.cos(angle) * radius;
            double z = center.z + Math.sin(angle) * radius;
            level.sendParticles(ParticleTypes.CLOUD, x, center.y + 0.15D, z, 1, 0.0D, 0.06D, 0.0D, 0.01D);
        }
        if (violent) {
            for (int i = 0; i < 6; i++) {
                double angle = Math.PI * 2.0D * i / 6;
                level.sendParticles(ParticleTypes.LARGE_SMOKE,
                        center.x + Math.cos(angle) * radius, center.y + 0.25D,
                        center.z + Math.sin(angle) * radius, 1, 0.0D, 0.08D, 0.0D, 0.01D);
            }
        }
        if (level.getGameTime() % 20L == 0L) {
            level.playSound(null, center.x, center.y, center.z,
                    SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, violent ? 0.9F : 0.6F,
                    violent ? 1.2F : 1.6F);
        }
    }

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.is(ECItemTags.WATER_DISSOLVES)) {
            event.getToolTip().add(ECGradientText.createBlueWhiteGradientText(
                    Component.translatable("tooltip.elementum_core.water_dissolves").getString(),
                    true, 1.0, false, false, false, false, false));
        } else if (stack.is(ECItemTags.WATER_EXPLODES)) {
            event.getToolTip().add(ECGradientText.createRedOrangeGradientText(
                    Component.translatable("tooltip.elementum_core.water_explodes").getString(),
                    true, 1.0, false, false, false, false, false));
        }
    }
}
