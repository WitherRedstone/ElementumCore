package com.chinaex123.elementum_core.event;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECElementBlocks;
import com.chinaex123.elementum_core.init.ECElementItems;
import com.chinaex123.elementum_core.init.ECPlayerData;
import com.chinaex123.elementum_core.init.ECTriggers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class ElementCollectionHandler {

    private static final int SCAN_INTERVAL = 10;

    private static Set<Item> ingotCache;
    private static Set<Item> blockCache;

    private static Set<Item> ingots() {
        if (ingotCache == null) {
            Set<Item> set = new HashSet<>();
            for (ECElementItems.OreItems ore : ECElementItems.OreItems.ALL_ORE_ITEMS) {
                set.add(ore.INGOT.get());
            }
            ingotCache = set;
        }
        return ingotCache;
    }

    private static Set<Item> blocks() {
        if (blockCache == null) {
            Set<Item> set = new HashSet<>();
            for (var holder : ECElementBlocks.BLOCKS.getEntries()) {
                if (holder.getId().getPath().endsWith("_element_block") && holder.get() instanceof Block block) {
                    set.add(block.asItem());
                }
            }
            blockCache = set;
        }
        return blockCache;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % SCAN_INTERVAL != 0) {
            return;
        }
        Set<String> collected = player.getData(ECPlayerData.COLLECTED_ELEMENTS.get());
        boolean changed = false;
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            Item item = stack.getItem();
            String kind;
            if (ingots().contains(item)) {
                kind = "ingot";
            } else if (blocks().contains(item)) {
                kind = "block";
            } else {
                continue;
            }
            changed |= collected.add(kind + ":" + BuiltInRegistries.ITEM.getKey(item));
        }
        if (!changed) {
            return;
        }
        award(player, collected, "ingot");
        award(player, collected, "block");
    }

    private static void award(ServerPlayer player, Set<String> collected, String kind) {
        int count = 0;
        String prefix = kind + ":";
        for (String key : collected) {
            if (key.startsWith(prefix)) {
                count++;
            }
        }
        if (count > 0) {
            ECTriggers.ELEMENT_COLLECTED.get().award(player, kind, count);
        }
    }
}
