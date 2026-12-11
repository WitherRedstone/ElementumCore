package com.chinaex123.elementum_core;

import com.chinaex123.elementum_core.config.ECServerConfig;
import com.chinaex123.elementum_core.init.*;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(ElementumCore.MODID)
public class ElementumCore {
    public static final String MODID = "elementum_core";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ElementumCore(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SYNCED, ECServerConfig.SPEC);
        modEventBus.addListener(ECGas::registerRegistry);
        modEventBus.addListener(ECGasDataMaps::register);
        ECElementBlocks.register(modEventBus);
        ECLabwareBlocks.register(modEventBus);
        ECElementItems.register(modEventBus);
        ECContainers.register(modEventBus);
        ECElementFluids.register(modEventBus);
        ECGas.register(modEventBus);
        ECAlloys.register(modEventBus);
        ECDataComponents.register(modEventBus);
        ECEntities.register(modEventBus);
        ECEffects.register(modEventBus);
        ECParticles.register(modEventBus);
        ECTriggers.register(modEventBus);
        ECPlayerData.register(modEventBus);
        ECCreativeTabs.register(modEventBus);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
