package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class ECCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElementumCore.MODID);

    /** 元素 */
    public static final Supplier<CreativeModeTab> ELEMENTS_TAB = tab("rce_elements_tab");
    /** 同位素 */
    public static final Supplier<CreativeModeTab> ISOTOPES_TAB = tab("rce_isotopes_tab");
    /** 化合物 */
    public static final Supplier<CreativeModeTab> COMPOUNDS_TAB = tab("rce_compounds_tab");
    /** 材料 */
    public static final Supplier<CreativeModeTab> MATERIALS_TAB = tab("rce_materials_tab");

    private static final List<Supplier<CreativeModeTab>> TABS = List.of(ELEMENTS_TAB, ISOTOPES_TAB, COMPOUNDS_TAB, MATERIALS_TAB);

    private static final List<String> TAB_IDS = List.of("rce_elements_tab", "rce_isotopes_tab", "rce_compounds_tab", "rce_materials_tab");

    private static Supplier<CreativeModeTab> tab(String id) {
        return CREATIVE_MODE_TAB.register(id, () -> {
            ECCreativeSections.Tab definition = ECCreativeSections.byId(id);
            return CreativeModeTab.builder()
                    .title(definition.title())
                    .icon(definition.icon())
                    .displayItems((parameters, output) -> ECCreativeSections.addItems(id, output))
                    .build();
        });
    }

    public static List<Supplier<CreativeModeTab>> tabs() {
        return TABS;
    }

    public static String tabIdOf(CreativeModeTab tab) {
        for (int i = 0; i < TABS.size(); i++) {
            if (TABS.get(i).get() == tab) {
                return TAB_IDS.get(i);
            }
        }
        return null;
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
