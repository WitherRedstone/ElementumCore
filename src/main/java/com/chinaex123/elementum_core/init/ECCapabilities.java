package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.FluidContainerItem;
import com.chinaex123.elementum_core.item.GasBucketItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * 模组能力注册类。
 * <p>
 * 遍历本模组注册的全部物品，按类型为其注册物品流体能力：
 * 气体桶使用原版桶包装器，流体容器使用其自定义处理器，
 * 使这些物品可参与流体传输与交互。
 */
@EventBusSubscriber(modid = ElementumCore.MODID)
public class ECCapabilities {

    /**
     * 注册物品能力。
     * <p>
     * 对每个已注册物品，若为气体桶则注册桶包装器流体能力，
     * 若为流体容器则注册其自定义处理器流体能力。
     *
     * @param event 能力注册事件
     */
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        registerItemCapabilities(event, ECElementItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECMaterialItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECIsotopeItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECCompoundItems.ITEMS.getEntries());
        registerItemCapabilities(event, ECAlloys.ITEMS.getEntries());

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ECLabwareBlocks.GLASS_BAR_ENTITY.get(),
                (blockEntity, side) -> blockEntity.getTank()
        );
    }

    /**
     * 为一批已注册物品按类型注册流体能力。
     *
     * @param event   能力注册事件
     * @param entries 物品注册项集合
     */
    private static void registerItemCapabilities(RegisterCapabilitiesEvent event,
                                                 Iterable<DeferredHolder<Item, ? extends Item>> entries) {
        for (DeferredHolder<Item, ? extends Item> entry : entries) {
            Item item = entry.get();
            if (item instanceof GasBucketItem) {
                event.registerItem(
                        Capabilities.FluidHandler.ITEM,
                        (stack, ctx) -> new FluidBucketWrapper(stack),
                        item
                );
            } else if (item instanceof FluidContainerItem) {
                event.registerItem(
                        Capabilities.FluidHandler.ITEM,
                        (stack, ctx) -> new FluidContainerItem.Handler(stack),
                        item
                );
            }
        }
    }
}
