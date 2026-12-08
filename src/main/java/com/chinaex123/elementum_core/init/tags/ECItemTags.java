package com.chinaex123.elementum_core.init.tags;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public interface ECItemTags {

    // ==================== 模组本体 ====================
    /** 可以被液氮/干冰冻住的物品。 */
    TagKey<Item> FROZEN = modTag("frozen");
    /** 手持会冰冻且有缓慢的物品 */
    TagKey<Item> FROZEN_INJURED_ITEMS = modTag("frozen_injured_items");
    /** 手持会持续受到辐射的物品。 */
    TagKey<Item> RADIATION_ITEMS = modTag("radiation_items");
    /** 掉进水里会溶解消失的物品。 */
    TagKey<Item> WATER_DISSOLVES = modTag("water_dissolves");
    /** 掉进水里会剧烈反应、随后爆炸的物品。 */
    TagKey<Item> WATER_EXPLODES = modTag("water_explodes");
    /** 核燃料物品。 */
    TagKey<Item> NUCLEAR_FUEL = modTag("nuclear_fuel");
    /** 放射性物品。 */
    TagKey<Item> RADIOACTIVE = modTag("radioactive");

    // ==================== neoforge ====================
    /** 所有锭 */
    TagKey<Item> INGOTS = neoforgeItemTag("ingots");
    /** 所有粒 */
    TagKey<Item> NUGGETS = neoforgeItemTag("nuggets");
    /** 所有齿轮 */
    TagKey<Item> GEARS = neoforgeItemTag("gears");
    /** 所有粉 */
    TagKey<Item> DUSTS = neoforgeItemTag("dusts");
    /** 所有板 */
    TagKey<Item> PLATES = neoforgeItemTag("plates");
    /** 所有棍 */
    TagKey<Item> RODS = neoforgeItemTag("rods");
    /** 所有线 */
    TagKey<Item> WIRES = neoforgeItemTag("wires");
    /** 所有粗材料 */
    TagKey<Item> RAW_MATERIALS = neoforgeItemTag("raw_materials");
    /** 所有粉碎粗矿 */
    TagKey<Item> CRUSHED_RAW = neoforgeItemTag("crushed_raw");
    /** 核燃料物品。 */
    TagKey<Item> C_NUCLEAR_FUEL = neoforgeItemTag("nuclear_fuel");
    /** 放射性物品。 */
    TagKey<Item> C_RADIOACTIVE = neoforgeItemTag("radioactive");

    static TagKey<Item> modTag(String name) {
        return TagKey.create(Registries.ITEM, ElementumCore.id(name));
    }

    static TagKey<Item> neoforgeItemTag(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", name));
    }

    static TagKey<Item> ingotTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ingots/" + elementName));
    }

    static TagKey<Item> nuggetTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "nuggets/" + elementName));
    }

    static TagKey<Item> gearTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "gears/" + elementName));
    }

    static TagKey<Item> dustTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "dusts/" + elementName));
    }

    static TagKey<Item> plateTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "plates/" + elementName));
    }

    static TagKey<Item> rodTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "rods/" + elementName));
    }

    static TagKey<Item> wireTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "wires/" + elementName));
    }

    static TagKey<Item> rawTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "raw_materials/" + elementName));
    }

    static TagKey<Item> crushedRawTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "crushed_raw/" + elementName));
    }

    static TagKey<Item> oreTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ores/" + elementName));
    }

    static TagKey<Item> stoneOreTag() {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ores_in_ground/stone"));
    }

    static TagKey<Item> deepslateOreTag() {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ores_in_ground/deepslate"));
    }

    static TagKey<Item> netherOreTag() {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ores_in_ground/netherrack"));
    }

    static TagKey<Item> endOreTag() {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ores_in_ground/end_stone"));
    }

    static TagKey<Item> storageBlockTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "storage_blocks/" + elementName));
    }

    static TagKey<Item> rawStorageBlockTag(String elementName) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "storage_blocks/raw_" + elementName));
    }
}
