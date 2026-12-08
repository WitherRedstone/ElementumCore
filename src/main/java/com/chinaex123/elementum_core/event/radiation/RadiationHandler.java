package com.chinaex123.elementum_core.event.radiation;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECEffects;
import com.chinaex123.elementum_core.init.ECTriggers;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import com.chinaex123.elementum_core.util.ECGradientText;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class RadiationHandler {

    private static final Set<UUID> RADIATION_DEATHS = ConcurrentHashMap.newKeySet();

    private RadiationHandler() {
    }

    @SubscribeEvent
    public static void onEffectRemove(MobEffectEvent.Remove event) {
        var effect = event.getEffect();
        if (effect.value() == ECEffects.RADIATION.get()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty() || !stack.is(ECItemTags.RADIATION_ITEMS)) {
            return;
        }
        event.getToolTip().add(radioactiveLine());
    }

    private static Component radioactiveLine() {
        String text = Component.translatable("tooltip.elementum_core.radioactive").getString();
        return ECGradientText.createRedOrangeGradientText(text, true, 1.0, false, false, false, false, false);
    }

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity living) || living instanceof Player) {
            return;
        }
        if (living.level().isClientSide() || !living.isAlive() || living.isSpectator()) {
            return;
        }
        RadiationLogic.tickExposure(living);
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || !player.isAlive() || player.isSpectator()) {
            return;
        }
        if (player.isCreative()) {
            if (player.hasEffect(ECEffects.RADIATION)) {
                player.removeEffect(ECEffects.RADIATION);
            }
            return;
        }
        RadiationLogic.tickExposure(player);
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!event.getSource().getMsgId().startsWith("radiation")) {
            return;
        }
        RADIATION_DEATHS.add(player.getUUID());
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (!event.isWasDeath() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!RADIATION_DEATHS.remove(player.getUUID())) {
            return;
        }
        ECTriggers.RADIATION_DEATH.get().trigger(player);
    }
}
