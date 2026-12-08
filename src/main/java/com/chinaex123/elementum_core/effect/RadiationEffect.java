package com.chinaex123.elementum_core.effect;

import com.chinaex123.elementum_core.init.ECDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class RadiationEffect extends MobEffect {

    /** 扣血间隔（tick）。 */
    public static final int DAMAGE_INTERVAL = 200;
    /** 扣饱食度间隔（tick）。 */
    public static final int HUNGER_INTERVAL = 50;

    public RadiationEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity entity, int amplifier) {
        int level = amplifier + 1;
        if (entity.tickCount % DAMAGE_INTERVAL == 0) {
            entity.hurtServer(serverLevel, ECDamageTypes.radiation(serverLevel, entity.getRandom()), level * 2.0F);
        }
        if (entity.tickCount % HUNGER_INTERVAL == 0 && entity instanceof Player player) {
            player.getFoodData().setFoodLevel(Math.max(0, player.getFoodData().getFoodLevel() - level));
        }
        return true;
    }
}
