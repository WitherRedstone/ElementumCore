package com.chinaex123.elementum_core.data.lang.entry;

import java.util.List;

public final class ECAdvancementLangEntries {

    public static List<ECLangEntries.Entry> advancements() {
        return List.of(
                new ECLangEntries.Entry("advancement.elementum_core.root.title", "Elementum Core", "元素核心"),
                new ECLangEntries.Entry("advancement.elementum_core.root.desc",
                        "Begin the journey through the elements", "开启元素之旅"),
                new ECLangEntries.Entry("advancement.elementum_core.element_family.title", "Element Family", "元素家族"),
                new ECLangEntries.Entry("advancement.elementum_core.element_family.desc",
                        "Collect all 120 elemental ingots", "收集全部 120 种元素锭"),
                new ECLangEntries.Entry("advancement.elementum_core.element_master.title", "Element Master", "元素大师"),
                new ECLangEntries.Entry("advancement.elementum_core.element_master.desc",
                        "Collect every elemental material block", "收集全部元素材料块"),
                new ECLangEntries.Entry("advancement.elementum_core.lethal_dose.title", "Lethal Dose", "致死量"),
                new ECLangEntries.Entry("advancement.elementum_core.lethal_dose.desc",
                        "Die of radiation, then come back", "死于辐射，却又活了下来"));
    }
}
