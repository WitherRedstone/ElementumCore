package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.*;
import com.chinaex123.elementum_core.item.FluidContainerItem;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.model.DynamicFluidContainerModel;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = ElementumCore.MODID, dist = Dist.CLIENT)
public class ECClient {

    public ECClient(IEventBus modEventBus) {
        modEventBus.addListener(RegisterClientExtensionsEvent.class, ECElementFluids::onRegisterFluidType);
        modEventBus.addListener(RegisterClientExtensionsEvent.class, ECElementGases::onRegisterGasType);

        modEventBus.addListener(RegisterColorHandlersEvent.Item.class, ECClient::registerItemColors);

        modEventBus.addListener(FMLClientSetupEvent.class, ECClient::onClientSetup);

        modEventBus.addListener(EntityRenderersEvent.RegisterRenderers.class,
                event -> event.registerBlockEntityRenderer(ECLabwareBlocks.GLASS_BAR_ENTITY.get(), GlassBarRenderer::new));
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(ECLabwareBlocks.GLASS_BAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ECLabwareBlocks.LARGE_GLASS_BAR.get(), RenderType.cutout());
        event.enqueueWork(ECClient::registerLabwareFillProperty);
    }

    private static void registerLabwareFillProperty() {
        for (var entry : ECMaterialItems.ITEMS.getEntries()) {
            Item item = entry.get();
            if (!(item instanceof FluidContainerItem)) {
                continue;
            }
            ItemProperties.register(item, ElementumCore.id("fill"), (stack, level, entity, seed) -> {
                int capacity = FluidContainerItem.capacityOf(stack);
                if (capacity <= 0) {
                    return 0.0F;
                }
                return (float) FluidContainerItem.getFluid(stack).getAmount() / (float) capacity;
            });
        }
    }

    private static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        ItemColor fluidColor = new DynamicFluidContainerModel.Colors();

        registerContainerColors(event, fluidColor, ECElementItems.ITEMS.getEntries());
        registerContainerColors(event, fluidColor, ECMaterialItems.ITEMS.getEntries());
        registerContainerColors(event, fluidColor, ECIsotopeItems.ITEMS.getEntries());
        registerContainerColors(event, fluidColor, ECCompoundItems.ITEMS.getEntries());
        registerContainerColors(event, fluidColor, ECAlloys.ITEMS.getEntries());
    }

    private static void registerContainerColors(RegisterColorHandlersEvent.Item event,
                                                ItemColor fluidColor,
                                                Iterable<DeferredHolder<Item, ? extends Item>> entries) {
        for (DeferredHolder<Item, ? extends Item> entry : entries) {
            Item item = entry.get();
            if (item instanceof FluidContainerItem) {
                event.register(ECClient::labwareColor, item);
            } else if (item instanceof BucketItem) {
                event.register(fluidColor, item);
            }
        }
    }

    private static int labwareColor(ItemStack stack, int tintIndex) {
        if (tintIndex != 0) {
            return 0xFFFFFFFF;
        }
        FluidStack fluid = FluidContainerItem.getFluid(stack);
        if (fluid.isEmpty()) {
            return 0xFFFFFFFF;
        }
        int color = IClientFluidTypeExtensions.of(fluid.getFluid()).getTintColor(fluid);
        return (color >>> 24) == 0 ? 0xFF000000 | color : color;
    }
}