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
                new Entry("itemGroup.elementum_core.elements", "Elementum Core: Elements", "化学元素核心：元素"),
                new Entry("itemGroup.elementum_core.isotopes", "Elementum Core: Isotopes", "化学元素核心：同位素"),
                new Entry("itemGroup.elementum_core.compounds", "Elementum Core: Compounds", "化学元素核心：化合物"),
                new Entry("itemGroup.elementum_core.materials", "Elementum Core: Materials", "化学元素核心：材料"),
                new Entry("creative_tab.elementum_core.elements_items", "Element Items", "元素物品"),
                new Entry("creative_tab.elementum_core.elements_blocks", "Element Blocks", "元素方块"),
                new Entry("creative_tab.elementum_core.elements_fluids", "Element Fluids", "元素流体"),
                new Entry("creative_tab.elementum_core.elements_gases", "Element Gases", "元素气体"),
                new Entry("creative_tab.elementum_core.isotopes_items", "Isotope Items", "同位素物品"),
                new Entry("creative_tab.elementum_core.isotopes_blocks", "Isotope Blocks", "同位素方块"),
                new Entry("creative_tab.elementum_core.isotopes_fluids", "Isotope Fluids", "同位素流体"),
                new Entry("creative_tab.elementum_core.isotopes_gases", "Isotope Gases", "同位素气体"),
                new Entry("creative_tab.elementum_core.compounds_items", "Compound Items", "化合物物品"),
                new Entry("creative_tab.elementum_core.compounds_fluids", "Compound Fluids", "化合物流体"),
                new Entry("creative_tab.elementum_core.compounds_gases", "Compound Gases", "化合物气体"),
                new Entry("creative_tab.elementum_core.materials_items", "Material Items", "材料物品"),
                new Entry("creative_tab.elementum_core.materials_blocks", "Material Blocks", "材料方块"),
                new Entry("creative_tab.elementum_core.materials_fluids", "Material Fluids", "材料流体"),
                new Entry("creative_tab.elementum_core.materials_gases", "Material Gases", "材料气体"),
                new Entry("creative_tab.elementum_core.shift_hint", "Hold Shift to select multiple sections", "按住 Shift 可选择多个分类"),
                new Entry("jei.elementum_core.gas", "Gases", "气体列表"),
                new Entry("tooltip.elementum_core.gas.burn_time", "Burn time: ", "燃烧时间："),
                new Entry("tooltip.elementum_core.gas.burn_time.unit", " t", " t"),
                new Entry("tooltip.elementum_core.gas.energy", "Energy: ", "能量："),
                new Entry("tooltip.elementum_core.gas.energy.unit", " FE/mB", " FE/mB"),
                new Entry("tooltip.elementum_core.gas.radioactivity", "Radioactivity: %s mSv/h", "放射性：%s mSv/h"),
                new Entry("message.elementum_core.radiation", "You are being irradiated!", "你正在受到辐射！")
        );
    }

    /** 稀有度 */
    private static List<Entry> rarity() {
        return List.of(
                new Entry("rarity.trash", "Trash", "垃圾"),
                new Entry("rarity.legendary", "Legendary", "传奇"),
                new Entry("rarity.ancient", "Ancient", "远古"),
                new Entry("rarity.mythic", "Mythic", "神话"),
                new Entry("ali.enum.rarity.elementum_core_trash", "Trash", "垃圾"),
                new Entry("ali.enum.rarity.elementum_core_legendary", "Legendary", "传奇"),
                new Entry("ali.enum.rarity.elementum_core_ancient", "Ancient", "远古"),
                new Entry("ali.enum.rarity.elementum_core_mythic", "Mythic", "神话")
        );
    }

    /** 全部翻译条目 */
    public static final List<Entry> ALL = Stream.of(
            tabs(),
            rarity(),
            ECElementLangEntries.ALL,
            ECIsotopeLangEntries.ALL,
            ECCompoundLangEntries.ALL,
            ECMaterialLangEntries.ALL,
            ECFluidBlockLangEntries.ALL,
            ECRadiationLangEntries.effects(),
            ECGasLangEntries.ALL,
            ECAdvancementLangEntries.advancements()
    ).flatMap(List::stream).toList();
}
