package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.IGasHandler;
import com.chinaex123.elementum_core.item.FluidContainerItem;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.ItemCapability;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.transfer.access.ItemAccess;

@EventBusSubscriber(modid = ElementumCore.MODID)
public class ECCapabilities {
    public static final BlockCapability<IGasHandler, Direction> GAS = BlockCapability.createSided(ElementumCore.id("gas"), IGasHandler.class);
    public static final ItemCapability<IGasHandler, ItemAccess> GAS_ITEM = ItemCapability.create(ElementumCore.id("gas"), IGasHandler.class, ItemAccess.class);

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        registerItemCapabilities(event, ECElementItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECMaterialItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECIsotopeItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECCompoundItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECAlloys.ITEMS.getEntries());

        event.registerBlockEntity(
                Capabilities.Fluid.BLOCK,
                ECLabwareBlocks.GLASS_BAR_ENTITY.get(),
                (blockEntity, side) -> blockEntity.getTank()
        );
    }

    private static void registerItemCapabilities(RegisterCapabilitiesEvent event,
                                                 Iterable<DeferredHolder<Item, ? extends Item>> entries) {
        for (DeferredHolder<Item, ? extends Item> entry : entries) {
            Item item = entry.get();
            if (item instanceof FluidContainerItem) {
                event.registerItem(
                        Capabilities.Fluid.ITEM,
                        (stack, access) -> new FluidContainerItem.Handler(access),
                        item
                );
            }
        }
    }
}
