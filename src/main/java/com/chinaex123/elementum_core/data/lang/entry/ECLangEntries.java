package com.chinaex123.elementum_core.data.lang.entry;

import java.util.List;
import java.util.stream.Stream;

/** 全部翻译键的入口。 */
public final class ECLangEntries {

    /** 一条翻译：翻译键 + 英文名 + 中文名 */
    public record Entry(String key, String en, String zh) {
    }

    /** 创造模式物品栏 */
    private static List<Entry> tabs() {
        return List.of(
                new Entry("itemGroup.elementum_core.element_block", "Elementum Core: Element Blocks", "化学元素核心：元素方块"),
                new Entry("itemGroup.elementum_core.element_fluid", "Elementum Core: Element Fluids", "化学元素核心：元素流体"),
                new Entry("itemGroup.elementum_core.element_gas", "Elementum Core: Element Gases", "化学元素核心：元素气体"),
                new Entry("itemGroup.elementum_core.element_item", "Elementum Core: Element Items", "化学元素核心：元素物品"),
                new Entry("itemGroup.elementum_core.isotope", "Elementum Core: Isotopes", "化学元素核心：同位素"),
                new Entry("itemGroup.elementum_core.material_item", "Elementum Core: Element", "化学元素核心：材料"),
                new Entry("itemGroup.elementum_core.compound", "Elementum Core: Compounds", "化学元素核心：化合物"),
                new Entry("itemGroup.elementum_core.alloy", "Elementum Core: Alloys", "化学元素核心：合金")
        );
    }

    /** 稀有度 */
    private static List<Entry> rarity() {
        return List.of(
                new Entry("rarity.trash", "Trash", "垃圾"),
                new Entry("rarity.legendary", "Legendary", "传奇"),
                new Entry("rarity.ancient", "Ancient", "远古"),
                new Entry("rarity.mythic", "Mythic", "神话")
        );
    }

    /** 全部翻译条目 */
    public static final List<Entry> ALL = Stream.of(
            tabs(),
            rarity(),
            ECElementLangEntries.ALL,
            ECIsotopeLangEntries.ALL,
            ECCompoundLangEntries.ALL,
            ECMaterialLangEntries.ALL
    ).flatMap(List::stream).toList();
}
