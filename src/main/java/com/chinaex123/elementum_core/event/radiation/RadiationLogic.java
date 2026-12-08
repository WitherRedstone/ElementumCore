package com.chinaex123.elementum_core.event.radiation;

import com.chinaex123.elementum_core.init.ECEffects;
import com.chinaex123.elementum_core.init.tags.ECFluidTags;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;

public final class RadiationLogic {

    /** 接触辐射源后每次给的持续时间（tick）。 */
    public static final int EXPOSURE_DURATION = 100;
    /** 给效果的间隔（tick）。 */
    public static final int EXPOSURE_INTERVAL = 20;
    /** 每多少 tick 扣一次血（I 级）。 */
    public static final int DAMAGE_INTERVAL = 200;
    /** 每多少 tick 扣一次饥饿（I 级）。 */
    public static final int HUNGER_INTERVAL = 50;

    public static boolean isExposed(LivingEntity entity) {
        boolean holdingRadiation = entity.getMainHandItem().is(ECItemTags.RADIATION_ITEMS)
                || entity.getOffhandItem().is(ECItemTags.RADIATION_ITEMS);
        if (holdingRadiation) {
            return !(entity instanceof Player player) || !player.isCreative();
        }
        return isInRadiationFluid(entity);
    }

    private static boolean isInRadiationFluid(Entity entity) {
        Level level = entity.level();
        AABB box = entity.getBoundingBox();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int y = Mth.floor(box.minY); y <= Mth.floor(box.maxY); y++) {
            for (int x = Mth.floor(box.minX); x <= Mth.floor(box.maxX); x++) {
                for (int z = Mth.floor(box.minZ); z <= Mth.floor(box.maxZ); z++) {
                    cursor.set(x, y, z);
                    FluidState fluid = level.getFluidState(cursor);
                    if (fluid.isEmpty() || !fluid.is(ECFluidTags.RADIATION_FLUIDS)) {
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

    public static void tickExposure(LivingEntity entity) {
        if (entity.tickCount % EXPOSURE_INTERVAL != 0) {
            return;
        }
        if (!isExposed(entity)) {
            return;
        }
        entity.addEffect(new MobEffectInstance(ECEffects.RADIATION, EXPOSURE_DURATION, 0, false, true, true));
    }
}
