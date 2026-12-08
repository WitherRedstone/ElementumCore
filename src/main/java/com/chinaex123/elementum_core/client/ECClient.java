package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.*;
import com.chinaex123.elementum_core.util.ECColors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSources;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = ElementumCore.MODID, dist = Dist.CLIENT)
public class ECClient {

    public ECClient(IEventBus modEventBus) {
        modEventBus.addListener(RegisterClientExtensionsEvent.class, ECElementFluids::onRegisterFluidType);
        modEventBus.addListener(RegisterClientExtensionsEvent.class, ECElementGases::onRegisterGasType);
        modEventBus.addListener(FMLClientSetupEvent.class, ECClient::onClientSetup);
        modEventBus.addListener(ModelEvent.ModifyBakingResult.class, FrozenItemModels::onModifyBakingResult);
        modEventBus.addListener(RegisterFluidModelsEvent.class, ECClient::onRegisterFluidModels);
        modEventBus.addListener(RegisterItemDecorationsEvent.class, ECClient::onRegisterItemDecorations);
        modEventBus.addListener(EntityRenderersEvent.RegisterRenderers.class, ECClient::onRegisterRenderers);

        modEventBus.addListener(RegisterGuiLayersEvent.class,
                event -> event.registerAbove(VanillaGuiLayers.CAMERA_OVERLAYS, ElementumCore.id("radiation_overlay"), RadiationOverlay.INSTANCE));

        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> IceStatueClientHandler.tick());
    }

    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ECEntities.ICE_STATUE.get(), IceStatueRenderer::new);
        event.registerBlockEntityRenderer(ECLabwareBlocks.GLASS_BAR_ENTITY.get(), GlassBarRenderer::new);
    }

    private static void onRegisterFluidModels(RegisterFluidModelsEvent event) {
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECElementFluids.FLUIDS.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECElementGases.GASID.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECCompoundFluids.FLUIDS.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECCompoundGases.GASID.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECIsotopeFluids.FLUIDS.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECIsotopeGases.GASID.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECMaterialFluids.FLUIDS.getEntries()) {
            registerFluidModel(event, holder);
        }
        for (DeferredHolder<Fluid, ? extends Fluid> holder : ECMaterialGases.GASID.getEntries()) {
            registerFluidModel(event, holder);
        }
    }

    private static void registerFluidModel(RegisterFluidModelsEvent event,
                                           DeferredHolder<Fluid, ? extends Fluid> holder) {
        String path = holder.getId().getPath();
        if (path.startsWith("flowing_")) {
            path = path.substring("flowing_".length());
        }
        ECColors.Fog fog = ECColors.FOGS.get(path);
        boolean translucent = fog != null && fog.translucent();
        int color = fog != null ? 0xFF000000 | (fog.color() & 0xFFFFFF) : 0xFFFFFFFF;
        Material still = new Material(Identifier.withDefaultNamespace("block/water_still"), translucent);
        Material flowing = new Material(Identifier.withDefaultNamespace("block/water_flow"), translucent);
        Material overlay = new Material(Identifier.withDefaultNamespace("block/water_overlay"), translucent);
        FluidModel.Unbaked model = new FluidModel.Unbaked(still, flowing, overlay,
                FluidTintSources.constant(color));
        event.register(model, holder);
    }

    private static void onRegisterItemDecorations(RegisterItemDecorationsEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            event.register(item, FrozenItemDecorator.INSTANCE);
            event.register(item, FrostOverlayDecorator.INSTANCE);
        }
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        Minecraft.getInstance();
    }
}