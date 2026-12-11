package com.chinaex123.elementum_core.event;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.radiation.ECRadiationManager;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class RadiationEvents {

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel level) {
            ECRadiationManager.tick(level);
        }
    }
}
