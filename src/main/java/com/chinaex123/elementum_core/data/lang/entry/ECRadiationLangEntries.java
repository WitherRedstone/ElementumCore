package com.chinaex123.elementum_core.data.lang.entry;

import java.util.List;

/** 辐射相关的本地化 */
public final class ECRadiationLangEntries {

    private ECRadiationLangEntries() {
    }

    public static List<ECLangEntries.Entry> effects() {
        return List.of(
                new ECLangEntries.Entry("effect.elementum_core.radiation", "Radiation", "辐射"),
                new ECLangEntries.Entry("effect.elementum_core.radiation.description", "Deals damage over time and drains hunger faster.", "持续受到伤害并加快饱食度消耗"),
                new ECLangEntries.Entry("death.attack.radiation", "%1$s was irradiated to death", "%1$s 被辐射致死"),
                new ECLangEntries.Entry("death.attack.radiation_1", "%1$s died of acute radiation sickness", "%1$s 死于急性辐射病"),
                new ECLangEntries.Entry("death.attack.radiation_2", "%1$s's cells stopped dividing", "%1$s 的细胞停止了分裂"),
                new ECLangEntries.Entry("death.attack.radiation_3", "%1$s became a glowing puddle", "%1$s 化作了发光的一滩"),
                new ECLangEntries.Entry("death.attack.radiation_4", "%1$s dissolved in radiation", "%1$s 消融于辐射中"),
                new ECLangEntries.Entry("tooltip.elementum_core.radioactive", "Contains radiation, handle with care", "内含辐射，小心使用"));
    }
}
