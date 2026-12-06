package com.chinaex123.elementum_core.event.freezing;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECEffects;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import com.chinaex123.elementum_core.util.ECGradientText;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class FreezingHandler {

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        if (event.getEntity() instanceof ItemEntity item) {
            FreezingLogic.tickDryIceItem(item);
            FreezingLogic.tickLiquidNitrogenItem(item);
            return;
        }
        if (!(event.getEntity() instanceof LivingEntity living)) {
            return;
        }
        if (living instanceof Player) {
            return;
        }
        if (!living.isAlive()) {
            return;
        }
        if (living instanceof Player player) {
            player.isSpectator();
        }

        if (FreezingRules.hasFrozenEquipment(living) && FreezingRules.shouldThaw(living)) {
            FreezingRules.thawEquipment(living);
        }

        FreezingLogic.tickLiquidNitrogenContact(living);
        FreezingLogic.tickDryIceContact(living);
        FreezingLogic.tickFrozenAura(living);
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || !player.isAlive() || player.isSpectator()) {
            return;
        }
        if (player.isCreative()) {
            if (FreezingRules.hasFrozenEquipment(player)) {
                FreezingRules.thawEquipment(player);
            }
            if (player.hasEffect(ECEffects.RADIATION)) {
                player.removeEffect(ECEffects.RADIATION);
            }
            return;
        }
        if (FreezingRules.hasFrozenEquipment(player) && FreezingRules.shouldThaw(player)) {
            FreezingRules.thawEquipment(player);
        }
        FreezingLogic.tickLiquidNitrogenContact(player);
        FreezingLogic.tickDryIceContact(player);
        FreezingLogic.tickFrozenAura(player);
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Post event) {
        LivingEntity target = event.getEntity();
        var source = event.getSource();

        if (source.is(net.minecraft.tags.DamageTypeTags.IS_FIRE) && FreezingRules.hasFrozenEquipment(target)) {
            FreezingRules.thawEquipment(target);
        }

        if (source.getEntity() instanceof LivingEntity attacker && FreezingRules.hasFrozenWeapon(attacker)) {
            FreezingRules.applyFrozenHit(target);
            FreezingRules.consumeFrozenWeapon(attacker);
        }
    }

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        if (com.chinaex123.elementum_core.init.ECDataComponents.isFrozen(event.getItemStack())) {
            event.getToolTip().add(net.minecraft.network.chat.Component
                    .translatable("item.elementum_core.frozen_tooltip")
                    .withStyle(ChatFormatting.AQUA));
        }

        if (event.getItemStack().is(ECItemTags.FROZEN_INJURED_ITEMS)) {
            String text = net.minecraft.network.chat.Component
                    .translatable("tooltip.elementum_core.frozen_injured")
                    .getString();
            event.getToolTip().add(ECGradientText.createBlueWhiteGradientText(text, true, 1.0, false, false, false, false, false));
        }
    }

    @SubscribeEvent
    public static void onPlayerWakeUp(PlayerWakeUpEvent event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide()) {
            FreezingLogic.onWakeUp(player);
        }
    }
}
