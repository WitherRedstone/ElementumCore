package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ECCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElementumCore.MODID);

    // 化学元素核心：材料
    public static final Supplier<CreativeModeTab> RCE_MATERIALS_ITEM_TAB =
            CREATIVE_MODE_TAB.register("rce_materials_item_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECMaterialItems.GAS_CYLINDER.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".material_item"))
                    .displayItems((parameters, output) -> {

                        // ==================== 气瓶 ====================
                        output.accept(ECMaterialItems.GAS_CYLINDER.get());
                        output.accept(ECMaterialItems.HYDROGEN_CYLINDER.get());
                        output.accept(ECMaterialItems.HELIUM_CYLINDER.get());
                        output.accept(ECMaterialItems.NITROGEN_CYLINDER.get());
                        output.accept(ECMaterialItems.OXYGEN_CYLINDER.get());
                        output.accept(ECMaterialItems.FLUORINE_CYLINDER.get());
                        output.accept(ECMaterialItems.NEON_CYLINDER.get());
                        output.accept(ECMaterialItems.CHLORINE_CYLINDER.get());
                        output.accept(ECMaterialItems.ARGON_CYLINDER.get());
                        output.accept(ECMaterialItems.KRYPTON_CYLINDER.get());
                        output.accept(ECMaterialItems.XENON_CYLINDER.get());
                        output.accept(ECMaterialItems.RADON_CYLINDER.get());
                        output.accept(ECMaterialItems.OGANESSON_CYLINDER.get());
                        // ==================== 实验器皿 ====================
                        output.accept(ECMaterialItems.GAUGE_DROPPER_1ML.get());
                        output.accept(ECMaterialItems.GRADUATED_CYLINDER_5ML.get());
                        output.accept(ECMaterialItems.GRADUATED_CYLINDER_10ML.get());
                        output.accept(ECMaterialItems.GRADUATED_CYLINDER_25ML.get());
                        output.accept(ECMaterialItems.BEAKER_50ML.get());
                        output.accept(ECMaterialItems.BEAKER_100ML.get());
                        output.accept(ECMaterialItems.BEAKER_250ML.get());
                        output.accept(ECMaterialItems.BEAKER_500ML.get());
                        output.accept(ECMaterialItems.GLASS_BAR.get());
                        output.accept(ECMaterialItems.LARGE_GLASS_BAR.get());
                        // ==================== 核素 ====================
                        output.accept(ECMaterialItems.HELIUM_NUCLEI.get());
                        output.accept(ECMaterialItems.DEUTERON.get());
                        output.accept(ECMaterialItems.TRITON.get());
                        output.accept(ECMaterialItems.PROTON_BEAM.get());
                        output.accept(ECMaterialItems.TRITIUM_NUCLEUS.get());
                        output.accept(ECMaterialItems.HELIUM_4_NUCLEUS.get());
                        output.accept(ECMaterialItems.D_T_NEUTRON_SOURCE.get());
                        // ==================== 精矿 ====================
                        output.accept(ECMaterialItems.NICKEL_CONCENTRATE.get());
                        output.accept(ECMaterialItems.COPPER_CONCENTRATE.get());
                        output.accept(ECMaterialItems.ZINC_CONCENTRATE.get());
                        output.accept(ECMaterialItems.SILVER_CONCENTRATE.get());
                        output.accept(ECMaterialItems.ANTIMONY_CONCENTRATE.get());
                        output.accept(ECMaterialItems.PLATINUM_CONCENTRATE.get());
                        // ==================== 靶材 ====================
                        output.accept(ECMaterialItems.TARGET_MATERIAL_LITHIUM_7.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_CALCIUM_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_CHROMIUM_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_MANGANESE_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_IRON_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_STRONTIUM_88.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_MOLYBDENUM_98.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_TELLURIUM_129.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_ARSENIC_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_ZIRCONIUM_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_GOLD_197.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_MERCURY_198.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_MERCURY_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_LEAD_208.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_BISMUTH_209.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_BISMUTH_DUST.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_RADIUM_226.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_THORIUM_230.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_URANIUM_235.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_URANIUM_238.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_PLUTONIUM_239.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_PLUTONIUM_244.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_AMERICIUM_243.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_CURIUM_244.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_CURIUM_248.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_BERKELIUM_249.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_CALIFORNIUM_249.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_CALIFORNIUM_252.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_EINSTEINIUM_253.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_EINSTEINIUM_254.get());
                        output.accept(ECMaterialItems.TARGET_MATERIAL_TRITIUM_NUCLEUS.get());
                        // ==================== 材料物品 ====================
                        output.accept(ECMaterialItems.RUBBER.get());
                        output.accept(ECMaterialItems.T_BAMBP.get());
                        output.accept(ECMaterialItems.BIOMASS.get());
                        output.accept(ECMaterialItems.TREE_BARK.get());
                        output.accept(ECMaterialItems.GRIME_IMPURITIES.get());
        output.accept(ECMaterialItems.GRIME_IMPURITIES_BLOCK.get());
                        output.accept(ECMaterialItems.RARE_EARTH.get());
                        output.accept(ECMaterialItems.RARE_EARTH_CHLORIDE.get());
                        output.accept(ECMaterialItems.LANTHANUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.CERIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.PRASEODYMIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.NEODYMIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.SAMARIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.EUROPIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.GADOLINIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.TERBIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.DYSPROSIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.HOLMIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.ERBIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.THULIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.YTTERBIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.LUTETIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.THORIUM_RARE_EARTH.get());
                        output.accept(ECMaterialItems.STERILE_NEUTRINO.get());
                        // ==================== 化工材料 ====================
                        output.accept(ECMaterialItems.BIPHENYL_2_OL.get());
                        output.accept(ECMaterialItems.COMPLEXING_AGENT.get());
                        output.accept(ECMaterialItems.MONOCRYSTALLINE_SILICON_STICK_PURE.get());
                        output.accept(ECMaterialItems.CURED_RUBBER.get());
                        output.accept(ECMaterialItems.POLYVINYL_CHLORIDE.get());
                        output.accept(ECMaterialItems.NUCLEAR_FUEL_ROD.get());
                        output.accept(ECMaterialItems.NUCLEAR_FUEL_ROD_U_PU_NP.get());
                        output.accept(ECMaterialItems.TANNIC_ACID.get());
                        output.accept(ECMaterialItems.TANNIC_ACID_GERMANIUM_COMPLEX.get());
                        output.accept(ECMaterialItems.JAROSITE.get());
                        output.accept(ECMaterialItems.RARE_EARTH_EARTH_HYDROXIDE.get());
                        output.accept(ECMaterialItems.RESIN.get());
                        output.accept(ECMaterialItems.ION_EXCHANGE_RESIN.get());
                        output.accept(ECMaterialItems.DIAMMONIUM_PHOSPHATE.get());
                        output.accept(ECMaterialItems.UREA.get());
                        // ==================== 钨材料 ====================
                        output.accept(ECMaterialItems.SODIUM_TUNGSTATE.get());
                        output.accept(ECMaterialItems.CALCIUM_TUNGSTATE.get());
                        output.accept(ECMaterialItems.CRUDE_TUNGSTIC_ACID.get());
                        output.accept(ECMaterialItems.AMMONIUM_PARATUNGSTATE.get());
                        output.accept(ECMaterialItems.TUNGSTEN_OXIDE.get());
                        output.accept(ECMaterialItems.TUNGSTEN_CARBIDE.get());
                        // ==================== 材料方块 ====================
                        output.accept(ECMaterialItems.COMBUSTIBLE_ICE.get());
                        output.accept(ECMaterialItems.DRY_ICE.get());

                        output.accept(ECMaterialBlocks.HYDROGEN_ELEMENT.get());
                        output.accept(ECMaterialBlocks.HELIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LITHIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BERYLLIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BORON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CARBON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NITROGEN_ELEMENT.get());
                        output.accept(ECMaterialBlocks.OXYGEN_ELEMENT.get());
                        output.accept(ECMaterialBlocks.FLUORINE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NEON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SODIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MAGNESIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ALUMINUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SILICON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PHOSPHORUS_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SULFUR_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CHLORINE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ARGON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.POTASSIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CALCIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SCANDIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TITANIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.VANADIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CHROMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MANGANESE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.IRON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.COBALT_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NICKEL_ELEMENT.get());
                        output.accept(ECMaterialBlocks.COPPER_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ZINC_ELEMENT.get());
                        output.accept(ECMaterialBlocks.GALLIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.GERMANIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ARSENIC_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SELENIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BROMINE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.KRYPTON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RUBIDIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.STRONTIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.YTTRIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ZIRCONIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NIOBIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MOLYBDENUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TECHNETIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RUTHENIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RHODIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PALLADIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SILVER_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CADMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.INDIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TIN_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ANTIMONY_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TELLURIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.IODINE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.XENON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CESIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BARIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LANTHANUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CERIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PRASEODYMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NEODYMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PROMETHIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SAMARIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.EUROPIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.GADOLINIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TERBIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.DYSPROSIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.HOLMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ERBIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.THULIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.YTTERBIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LUTETIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.HAFNIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TANTALUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TUNGSTEN_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RHENIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.OSMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.IRIDIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PLATINUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.GOLD_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MERCURY_ELEMENT.get());
                        output.accept(ECMaterialBlocks.THALLIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LEAD_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BISMUTH_ELEMENT.get());
                        output.accept(ECMaterialBlocks.POLONIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ASTATINE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RADON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.FRANCIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RADIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ACTINIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.THORIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PROTACTINIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.URANIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NEPTUNIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.PLUTONIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.AMERICIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CURIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BERKELIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.CALIFORNIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.EINSTEINIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.FERMIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MENDELEVIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NOBELIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LAWRENCIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.RUTHERFORDIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.DUBNIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.SEABORGIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.BOHRIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.HASSIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MEITNERIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.DARMSTADTIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.ROENTGENIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.COPERNICIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.NIHONIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.FLEROVIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MOSCOVIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LIVERMORIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.TENNESSINE_ELEMENT.get());
                        output.accept(ECMaterialBlocks.OGANESSON_ELEMENT.get());
                        output.accept(ECMaterialBlocks.LONGIUM_ELEMENT.get());
                        output.accept(ECMaterialBlocks.MYSTERIUM_ELEMENT.get());

                    })
                    .build());

    // 化学元素核心：元素物品
    public static final Supplier<CreativeModeTab> RCE_ELEMENT_ITEM_TAB =
            CREATIVE_MODE_TAB.register("rce_element_item_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECElementItems.NEODYMIUM.INGOT.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".element_item"))
                    .displayItems((parameters, output) -> {

                        // ==================== 120个元素物品 ====================
                        ECElementItems.HYDROGEN.addToCreativeTab(output::accept); // 氢
                        ECElementItems.HELIUM.addToCreativeTab(output::accept); // 氦
                        ECElementItems.LITHIUM.addToCreativeTab(output::accept); // 锂
                        ECElementItems.BERYLLIUM.addToCreativeTab(output::accept); // 铍
                        ECElementItems.BORON.addToCreativeTab(output::accept); // 硼
                        ECElementItems.CARBON.addToCreativeTab(output::accept); // 碳
                        ECElementItems.NITROGEN.addToCreativeTab(output::accept); // 氮
                        ECElementItems.OXYGEN.addToCreativeTab(output::accept); // 氧
                        ECElementItems.FLUORINE.addToCreativeTab(output::accept); // 氟
                        ECElementItems.NEON.addToCreativeTab(output::accept); // 氖
                        ECElementItems.SODIUM.addToCreativeTab(output::accept); // 钠
                        ECElementItems.MAGNESIUM.addToCreativeTab(output::accept); // 镁
                        ECElementItems.ALUMINUM.addToCreativeTab(output::accept); // 铝
                        ECElementItems.SILICON.addToCreativeTab(output::accept); // 硅
                        ECElementItems.PHOSPHORUS.addToCreativeTab(output::accept); // 磷
                        ECElementItems.SULFUR.addToCreativeTab(output::accept); // 硫
                        ECElementItems.CHLORINE.addToCreativeTab(output::accept); // 氯
                        ECElementItems.ARGON.addToCreativeTab(output::accept); // 氩
                        ECElementItems.POTASSIUM.addToCreativeTab(output::accept); // 钾
                        ECElementItems.CALCIUM.addToCreativeTab(output::accept); // 钙
                        ECElementItems.SCANDIUM.addToCreativeTab(output::accept); // 钪
                        ECElementItems.TITANIUM.addToCreativeTab(output::accept); // 钛
                        ECElementItems.VANADIUM.addToCreativeTab(output::accept); // 钒
                        ECElementItems.CHROMIUM.addToCreativeTab(output::accept); // 铬
                        ECElementItems.MANGANESE.addToCreativeTab(output::accept); // 锰
                        ECElementItems.IRON.addToCreativeTab(output::accept); // 铁
                        ECElementItems.COBALT.addToCreativeTab(output::accept); // 钴
                        ECElementItems.NICKEL.addToCreativeTab(output::accept); // 镍
                        ECElementItems.COPPER.addToCreativeTab(output::accept); // 铜
                        ECElementItems.ZINC.addToCreativeTab(output::accept); // 锌
                        ECElementItems.GALLIUM.addToCreativeTab(output::accept); // 镓
                        ECElementItems.GERMANIUM.addToCreativeTab(output::accept); // 锗
                        ECElementItems.ARSENIC.addToCreativeTab(output::accept); // 砷
                        ECElementItems.SELENIUM.addToCreativeTab(output::accept); // 硒
                        ECElementItems.BROMINE.addToCreativeTab(output::accept); // 溴
                        ECElementItems.KRYPTON.addToCreativeTab(output::accept); // 氪
                        ECElementItems.RUBIDIUM.addToCreativeTab(output::accept); // 铷
                        ECElementItems.STRONTIUM.addToCreativeTab(output::accept); // 锶
                        ECElementItems.YTTRIUM.addToCreativeTab(output::accept); // 钇
                        ECElementItems.ZIRCONIUM.addToCreativeTab(output::accept); // 锆
                        ECElementItems.NIOBIUM.addToCreativeTab(output::accept); // 铌
                        ECElementItems.MOLYBDENUM.addToCreativeTab(output::accept); // 钼
                        ECElementItems.TECHNETIUM.addToCreativeTab(output::accept); // 锝
                        ECElementItems.RUTHENIUM.addToCreativeTab(output::accept); // 钌
                        ECElementItems.RHODIUM.addToCreativeTab(output::accept); // 铑
                        ECElementItems.PALLADIUM.addToCreativeTab(output::accept); // 钯
                        ECElementItems.SILVER.addToCreativeTab(output::accept); // 银
                        ECElementItems.CADMIUM.addToCreativeTab(output::accept); // 镉
                        ECElementItems.INDIUM.addToCreativeTab(output::accept); // 铟
                        ECElementItems.TIN.addToCreativeTab(output::accept); // 锡
                        ECElementItems.ANTIMONY.addToCreativeTab(output::accept); // 锑
                        ECElementItems.TELLURIUM.addToCreativeTab(output::accept); // 碲
                        ECElementItems.IODINE.addToCreativeTab(output::accept); // 碘
                        ECElementItems.XENON.addToCreativeTab(output::accept); // 氙
                        ECElementItems.CESIUM.addToCreativeTab(output::accept); // 铯
                        ECElementItems.BARIUM.addToCreativeTab(output::accept); // 钡
                        ECElementItems.LANTHANUM.addToCreativeTab(output::accept); // 镧
                        ECElementItems.CERIUM.addToCreativeTab(output::accept); // 铈
                        ECElementItems.PRASEODYMIUM.addToCreativeTab(output::accept); // 镨
                        ECElementItems.NEODYMIUM.addToCreativeTab(output::accept); // 钕
                        ECElementItems.PROMETHIUM.addToCreativeTab(output::accept); // 钷
                        ECElementItems.SAMARIUM.addToCreativeTab(output::accept); // 钐
                        ECElementItems.EUROPIUM.addToCreativeTab(output::accept); // 铕
                        ECElementItems.GADOLINIUM.addToCreativeTab(output::accept); // 钆
                        ECElementItems.TERBIUM.addToCreativeTab(output::accept); // 铽
                        ECElementItems.DYSPROSIUM.addToCreativeTab(output::accept); // 镝
                        ECElementItems.HOLMIUM.addToCreativeTab(output::accept); // 钬
                        ECElementItems.ERBIUM.addToCreativeTab(output::accept); // 铒
                        ECElementItems.THULIUM.addToCreativeTab(output::accept); // 铥
                        ECElementItems.YTTERBIUM.addToCreativeTab(output::accept); // 镱
                        ECElementItems.LUTETIUM.addToCreativeTab(output::accept); // 镥
                        ECElementItems.HAFNIUM.addToCreativeTab(output::accept); // 铪
                        ECElementItems.TANTALUM.addToCreativeTab(output::accept); // 钽
                        ECElementItems.TUNGSTEN.addToCreativeTab(output::accept); // 钨
                        ECElementItems.RHENIUM.addToCreativeTab(output::accept); // 铼
                        ECElementItems.OSMIUM.addToCreativeTab(output::accept); // 锇
                        ECElementItems.IRIDIUM.addToCreativeTab(output::accept); // 铱
                        ECElementItems.PLATINUM.addToCreativeTab(output::accept); // 铂
                        ECElementItems.GOLD.addToCreativeTab(output::accept); // 金
                        ECElementItems.MERCURY.addToCreativeTab(output::accept); // 汞
                        ECElementItems.THALLIUM.addToCreativeTab(output::accept); // 铊
                        ECElementItems.LEAD.addToCreativeTab(output::accept); // 铅
                        ECElementItems.BISMUTH.addToCreativeTab(output::accept); // 铋
                        ECElementItems.POLONIUM.addToCreativeTab(output::accept); // 钋
                        ECElementItems.ASTATINE.addToCreativeTab(output::accept); // 砹
                        ECElementItems.RADON.addToCreativeTab(output::accept); // 氡
                        ECElementItems.FRANCIUM.addToCreativeTab(output::accept); // 钫
                        ECElementItems.RADIUM.addToCreativeTab(output::accept); // 镭
                        ECElementItems.ACTINIUM.addToCreativeTab(output::accept); // 锕
                        ECElementItems.THORIUM.addToCreativeTab(output::accept); // 钍
                        ECElementItems.PROTACTINIUM.addToCreativeTab(output::accept); // 镤
                        ECElementItems.URANIUM.addToCreativeTab(output::accept); // 铀
                        ECElementItems.NEPTUNIUM.addToCreativeTab(output::accept); // 镎
                        ECElementItems.PLUTONIUM.addToCreativeTab(output::accept); // 钚
                        ECElementItems.AMERICIUM.addToCreativeTab(output::accept); // 镅
                        ECElementItems.CURIUM.addToCreativeTab(output::accept); // 锔
                        ECElementItems.BERKELIUM.addToCreativeTab(output::accept); // 锫
                        ECElementItems.CALIFORNIUM.addToCreativeTab(output::accept); // 锎
                        ECElementItems.EINSTEINIUM.addToCreativeTab(output::accept); // 锿
                        ECElementItems.FERMIUM.addToCreativeTab(output::accept); // 镄
                        ECElementItems.MENDELEVIUM.addToCreativeTab(output::accept); // 钔
                        ECElementItems.NOBELIUM.addToCreativeTab(output::accept); // 锘
                        ECElementItems.LAWRENCIUM.addToCreativeTab(output::accept); // 铹
                        ECElementItems.RUTHERFORDIUM.addToCreativeTab(output::accept); // 𬬻
                        ECElementItems.DUBNIUM.addToCreativeTab(output::accept); // 𬭊
                        ECElementItems.SEABORGIUM.addToCreativeTab(output::accept); // 𬭳
                        ECElementItems.BOHRIUM.addToCreativeTab(output::accept); // 𬭛
                        ECElementItems.HASSIUM.addToCreativeTab(output::accept); // 𬭶
                        ECElementItems.MEITNERIUM.addToCreativeTab(output::accept); // 鿏
                        ECElementItems.DARMSTADTIUM.addToCreativeTab(output::accept); // 𫟼
                        ECElementItems.ROENTGENIUM.addToCreativeTab(output::accept); // 𬬭
                        ECElementItems.COPERNICIUM.addToCreativeTab(output::accept); // 鿔
                        ECElementItems.NIHONIUM.addToCreativeTab(output::accept); // 鿭
                        ECElementItems.FLEROVIUM.addToCreativeTab(output::accept); // 𫓧
                        ECElementItems.MOSCOVIUM.addToCreativeTab(output::accept); // 镆
                        ECElementItems.LIVERMORIUM.addToCreativeTab(output::accept); // 𫟷
                        ECElementItems.TENNESSINE.addToCreativeTab(output::accept); // 鿬
                        ECElementItems.OGANESSON.addToCreativeTab(output::accept); // 鿫
                        ECElementItems.LONGIUM.addToCreativeTab(output::accept); // 鑨
                        ECElementItems.MYSTERIUM.addToCreativeTab(output::accept); // 镾

                    })
                    .build());

    // 化学元素核心：元素方块
    public static final Supplier<CreativeModeTab> RCE_ELEMENT_BLOCK_TAB =
            CREATIVE_MODE_TAB.register("rce_element_block_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECElementBlocks.NEODYMIUM.BLOCK.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".element_block"))
                    .displayItems((parameters, output) -> {

                        // ==================== 120个元素方块 ====================
                        ECElementBlocks.HYDROGEN.addToCreativeTab(output::accept); // 氢
                        ECElementBlocks.HELIUM.addToCreativeTab(output::accept); // 氦
                        ECElementBlocks.LITHIUM.addToCreativeTab(output::accept); // 锂
                        ECElementBlocks.BERYLLIUM.addToCreativeTab(output::accept); // 铍
                        ECElementBlocks.BORON.addToCreativeTab(output::accept); // 硼
                        ECElementBlocks.CARBON.addToCreativeTab(output::accept); // 碳
                        ECElementBlocks.NITROGEN.addToCreativeTab(output::accept); // 氮
                        ECElementBlocks.OXYGEN.addToCreativeTab(output::accept); // 氧
                        ECElementBlocks.FLUORINE.addToCreativeTab(output::accept); // 氟
                        ECElementBlocks.NEON.addToCreativeTab(output::accept); // 氖
                        ECElementBlocks.SODIUM.addToCreativeTab(output::accept); // 钠
                        ECElementBlocks.MAGNESIUM.addToCreativeTab(output::accept); // 镁
                        ECElementBlocks.ALUMINUM.addToCreativeTab(output::accept); // 铝
                        ECElementBlocks.SILICON.addToCreativeTab(output::accept); // 硅
                        ECElementBlocks.PHOSPHORUS.addToCreativeTab(output::accept); // 磷
                        ECElementBlocks.SULFUR.addToCreativeTab(output::accept); // 硫
                        ECElementBlocks.CHLORINE.addToCreativeTab(output::accept); // 氯
                        ECElementBlocks.ARGON.addToCreativeTab(output::accept); // 氩
                        ECElementBlocks.POTASSIUM.addToCreativeTab(output::accept); // 钾
                        ECElementBlocks.CALCIUM.addToCreativeTab(output::accept); // 钙
                        ECElementBlocks.SCANDIUM.addToCreativeTab(output::accept); // 钪
                        ECElementBlocks.TITANIUM.addToCreativeTab(output::accept); // 钛
                        ECElementBlocks.VANADIUM.addToCreativeTab(output::accept); // 钒
                        ECElementBlocks.CHROMIUM.addToCreativeTab(output::accept); // 铬
                        ECElementBlocks.MANGANESE.addToCreativeTab(output::accept); // 锰
                        ECElementBlocks.IRON.addToCreativeTab(output::accept); // 铁
                        ECElementBlocks.COBALT.addToCreativeTab(output::accept); // 钴
                        ECElementBlocks.NICKEL.addToCreativeTab(output::accept); // 镍
                        ECElementBlocks.COPPER.addToCreativeTab(output::accept); // 铜
                        ECElementBlocks.ZINC.addToCreativeTab(output::accept); // 锌
                        ECElementBlocks.GALLIUM.addToCreativeTab(output::accept); // 镓
                        ECElementBlocks.GERMANIUM.addToCreativeTab(output::accept); // 锗
                        ECElementBlocks.ARSENIC.addToCreativeTab(output::accept); // 砷
                        ECElementBlocks.SELENIUM.addToCreativeTab(output::accept); // 硒
                        ECElementBlocks.BROMINE.addToCreativeTab(output::accept); // 溴
                        ECElementBlocks.KRYPTON.addToCreativeTab(output::accept); // 氪
                        ECElementBlocks.RUBIDIUM.addToCreativeTab(output::accept); // 铷
                        ECElementBlocks.STRONTIUM.addToCreativeTab(output::accept); // 锶
                        ECElementBlocks.YTTRIUM.addToCreativeTab(output::accept); // 钇
                        ECElementBlocks.ZIRCONIUM.addToCreativeTab(output::accept); // 锆
                        ECElementBlocks.NIOBIUM.addToCreativeTab(output::accept); // 铌
                        ECElementBlocks.MOLYBDENUM.addToCreativeTab(output::accept); // 钼
                        ECElementBlocks.TECHNETIUM.addToCreativeTab(output::accept); // 锝
                        ECElementBlocks.RUTHENIUM.addToCreativeTab(output::accept); // 钌
                        ECElementBlocks.RHODIUM.addToCreativeTab(output::accept); // 铑
                        ECElementBlocks.PALLADIUM.addToCreativeTab(output::accept); // 钯
                        ECElementBlocks.SILVER.addToCreativeTab(output::accept); // 银
                        ECElementBlocks.CADMIUM.addToCreativeTab(output::accept); // 镉
                        ECElementBlocks.INDIUM.addToCreativeTab(output::accept); // 铟
                        ECElementBlocks.TIN.addToCreativeTab(output::accept); // 锡
                        ECElementBlocks.ANTIMONY.addToCreativeTab(output::accept); // 锑
                        ECElementBlocks.TELLURIUM.addToCreativeTab(output::accept); // 碲
                        ECElementBlocks.IODINE.addToCreativeTab(output::accept); // 碘
                        ECElementBlocks.XENON.addToCreativeTab(output::accept); // 氙
                        ECElementBlocks.CESIUM.addToCreativeTab(output::accept); // 铯
                        ECElementBlocks.BARIUM.addToCreativeTab(output::accept); // 钡
                        ECElementBlocks.LANTHANUM.addToCreativeTab(output::accept); // 镧
                        ECElementBlocks.CERIUM.addToCreativeTab(output::accept); // 铈
                        ECElementBlocks.PRASEODYMIUM.addToCreativeTab(output::accept); // 镨
                        ECElementBlocks.NEODYMIUM.addToCreativeTab(output::accept); // 钕
                        ECElementBlocks.PROMETHIUM.addToCreativeTab(output::accept); // 钷
                        ECElementBlocks.SAMARIUM.addToCreativeTab(output::accept); // 钐
                        ECElementBlocks.EUROPIUM.addToCreativeTab(output::accept); // 铕
                        ECElementBlocks.GADOLINIUM.addToCreativeTab(output::accept); // 钆
                        ECElementBlocks.TERBIUM.addToCreativeTab(output::accept); // 铽
                        ECElementBlocks.DYSPROSIUM.addToCreativeTab(output::accept); // 镝
                        ECElementBlocks.HOLMIUM.addToCreativeTab(output::accept); // 钬
                        ECElementBlocks.ERBIUM.addToCreativeTab(output::accept); // 铒
                        ECElementBlocks.THULIUM.addToCreativeTab(output::accept); // 铥
                        ECElementBlocks.YTTERBIUM.addToCreativeTab(output::accept); // 镱
                        ECElementBlocks.LUTETIUM.addToCreativeTab(output::accept); // 镥
                        ECElementBlocks.HAFNIUM.addToCreativeTab(output::accept); // 铪
                        ECElementBlocks.TANTALUM.addToCreativeTab(output::accept); // 钽
                        ECElementBlocks.TUNGSTEN.addToCreativeTab(output::accept); // 钨
                        ECElementBlocks.RHENIUM.addToCreativeTab(output::accept); // 铼
                        ECElementBlocks.OSMIUM.addToCreativeTab(output::accept); // 锇
                        ECElementBlocks.IRIDIUM.addToCreativeTab(output::accept); // 铱
                        ECElementBlocks.PLATINUM.addToCreativeTab(output::accept); // 铂
                        ECElementBlocks.GOLD.addToCreativeTab(output::accept); // 金
                        ECElementBlocks.MERCURY.addToCreativeTab(output::accept); // 汞
                        ECElementBlocks.THALLIUM.addToCreativeTab(output::accept); // 铊
                        ECElementBlocks.LEAD.addToCreativeTab(output::accept); // 铅
                        ECElementBlocks.BISMUTH.addToCreativeTab(output::accept); // 铋
                        ECElementBlocks.POLONIUM.addToCreativeTab(output::accept); // 钋
                        ECElementBlocks.ASTATINE.addToCreativeTab(output::accept); // 砹
                        ECElementBlocks.RADON.addToCreativeTab(output::accept); // 氡
                        ECElementBlocks.FRANCIUM.addToCreativeTab(output::accept); // 钫
                        ECElementBlocks.RADIUM.addToCreativeTab(output::accept); // 镭
                        ECElementBlocks.ACTINIUM.addToCreativeTab(output::accept); // 锕
                        ECElementBlocks.THORIUM.addToCreativeTab(output::accept); // 钍
                        ECElementBlocks.PROTACTINIUM.addToCreativeTab(output::accept); // 镤
                        ECElementBlocks.URANIUM.addToCreativeTab(output::accept); // 铀
                        ECElementBlocks.NEPTUNIUM.addToCreativeTab(output::accept); // 镎
                        ECElementBlocks.PLUTONIUM.addToCreativeTab(output::accept); // 钚
                        ECElementBlocks.AMERICIUM.addToCreativeTab(output::accept); // 镅
                        ECElementBlocks.CURIUM.addToCreativeTab(output::accept); // 锔
                        ECElementBlocks.BERKELIUM.addToCreativeTab(output::accept); // 锫
                        ECElementBlocks.CALIFORNIUM.addToCreativeTab(output::accept); // 锎
                        ECElementBlocks.EINSTEINIUM.addToCreativeTab(output::accept); // 锿
                        ECElementBlocks.FERMIUM.addToCreativeTab(output::accept); // 镄
                        ECElementBlocks.MENDELEVIUM.addToCreativeTab(output::accept); // 钔
                        ECElementBlocks.NOBELIUM.addToCreativeTab(output::accept); // 锘
                        ECElementBlocks.LAWRENCIUM.addToCreativeTab(output::accept); // 铹
                        ECElementBlocks.RUTHERFORDIUM.addToCreativeTab(output::accept); // 𬬻
                        ECElementBlocks.DUBNIUM.addToCreativeTab(output::accept); // 𬭊
                        ECElementBlocks.SEABORGIUM.addToCreativeTab(output::accept); // 𬭳
                        ECElementBlocks.BOHRIUM.addToCreativeTab(output::accept); // 𬭛
                        ECElementBlocks.HASSIUM.addToCreativeTab(output::accept); // 𬭶
                        ECElementBlocks.MEITNERIUM.addToCreativeTab(output::accept); // 鿏
                        ECElementBlocks.DARMSTADTIUM.addToCreativeTab(output::accept); // 𬭊
                        ECElementBlocks.ROENTGENIUM.addToCreativeTab(output::accept); // 𬬭
                        ECElementBlocks.COPERNICIUM.addToCreativeTab(output::accept); // 鿔
                        ECElementBlocks.NIHONIUM.addToCreativeTab(output::accept); // 鿭
                        ECElementBlocks.FLEROVIUM.addToCreativeTab(output::accept); // 𫓧
                        ECElementBlocks.MOSCOVIUM.addToCreativeTab(output::accept); // 镆
                        ECElementBlocks.LIVERMORIUM.addToCreativeTab(output::accept); // 𫟷
                        ECElementBlocks.TENNESSINE.addToCreativeTab(output::accept); // 鿬
                        ECElementBlocks.OGANESSON.addToCreativeTab(output::accept); // 鿫
                        ECElementBlocks.LONGIUM.addToCreativeTab(output::accept); // 鑨
                        ECElementBlocks.MYSTERIUM.addToCreativeTab(output::accept); // 镾

                        // ==================== 矿石 ====================
                        ECMaterialBlocks.LEPIDOLITE.addToCreativeTab(output::accept); // 锂云母
                        ECMaterialBlocks.BERYL.addToCreativeTab(output::accept); // 绿柱石
                        ECMaterialBlocks.BORAX.addToCreativeTab(output::accept); // 硼砂
                        ECMaterialBlocks.MAGNESITE.addToCreativeTab(output::accept); // 菱镁矿
                        ECMaterialBlocks.NITRE.addToCreativeTab(output::accept); // 硝石
                        ECMaterialBlocks.APATITE.addToCreativeTab(output::accept); // 磷灰石
                        ECMaterialBlocks.MONAZITE.addToCreativeTab(output::accept); // 独居石
                        ECMaterialBlocks.CINNABAR.addToCreativeTab(output::accept); // 朱砂
                        ECMaterialBlocks.SYLVITE.addToCreativeTab(output::accept); // 钾石盐
                        ECMaterialBlocks.THORTVEITITE.addToCreativeTab(output::accept); // 钪钇石
                        ECMaterialBlocks.ILMENITE.addToCreativeTab(output::accept); // 钛铁矿
                        ECMaterialBlocks.PATRONITE.addToCreativeTab(output::accept); // 绿硫钒矿
                        ECMaterialBlocks.CHROMITE.addToCreativeTab(output::accept); // 铬铁矿
                        ECMaterialBlocks.PYROLUSITE.addToCreativeTab(output::accept); // 软锰矿
                        ECMaterialBlocks.ARGYRODITE.addToCreativeTab(output::accept); // 硫锗矿
                        ECMaterialBlocks.ARSENOPYRITE.addToCreativeTab(output::accept); // 毒砂
                        ECMaterialBlocks.BISMUTHINITE.addToCreativeTab(output::accept); // 辉铋矿
                        ECMaterialBlocks.SCHEELITE.addToCreativeTab(output::accept); // 白钨矿
                        ECMaterialBlocks.CLAUSTHALITE.addToCreativeTab(output::accept); // 硒铅矿
                        ECMaterialBlocks.CELESTINE.addToCreativeTab(output::accept); // 天青石
                        ECMaterialBlocks.COBALTITE.addToCreativeTab(output::accept); // 辉钴矿
                        ECMaterialBlocks.ZIRCON.addToCreativeTab(output::accept); // 锆英砂
                        ECMaterialBlocks.NIOBITE.addToCreativeTab(output::accept); // 铌铁矿
                        ECMaterialBlocks.MOLYBDENITE.addToCreativeTab(output::accept); // 辉钼矿
                        ECMaterialBlocks.STIBNITE.addToCreativeTab(output::accept); // 辉锑矿
                        ECMaterialBlocks.POLLUCITE.addToCreativeTab(output::accept); // 铯沸石
                        ECMaterialBlocks.BARITE.addToCreativeTab(output::accept); // 重晶石
                        ECMaterialBlocks.PYRITE.addToCreativeTab(output::accept); // 黄铁矿

                    })
                    .build());

    // 化学元素核心：元素流体
    public static final Supplier<CreativeModeTab> RCE_ELEMENT_FLUID_TAB =
            CREATIVE_MODE_TAB.register("rce_element_fluid_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECElementItems.LIQUID_NEODYMIUM_BUCKET.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".element_fluid"))
                    .displayItems((parameters, output) -> {

                        // ==================== 120个元素流体 ====================
                        output.accept(ECElementItems.LIQUID_HYDROGEN_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_HELIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LITHIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_BERYLLIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_BORON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CARBON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NITROGEN_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_OXYGEN_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_FLUORINE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NEON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SODIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MAGNESIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ALUMINUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SILICON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PHOSPHORUS_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SULFUR_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CHLORINE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ARGON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_POTASSIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CALCIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SCANDIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TITANIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_VANADIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CHROMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MANGANESE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_IRON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_COBALT_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NICKEL_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_COPPER_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ZINC_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_GALLIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_GERMANIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ARSENIC_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SELENIUM_BUCKET.get());
                        output.accept(ECElementItems.BROMINE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_KRYPTON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RUBIDIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_STRONTIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_YTTRIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ZIRCONIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NIOBIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MOLYBDENUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TECHNETIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RUTHENIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RHODIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PALLADIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SILVER_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CADMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_INDIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TIN_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ANTIMONY_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TELLURIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_IODINE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_XENON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CESIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_BARIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LANTHANUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CERIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PRASEODYMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NEODYMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PROMETHIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SAMARIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_EUROPIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_GADOLINIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TERBIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_DYSPROSIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_HOLMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ERBIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_THULIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_YTTERBIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LUTETIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_HAFNIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TANTALUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TUNGSTEN_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RHENIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_OSMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_IRIDIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PLATINUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_GOLD_BUCKET.get());
                        output.accept(ECElementItems.MERCURY_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_THALLIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LEAD_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_BISMUTH_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_POLONIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ASTATINE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RADON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_FRANCIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RADIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ACTINIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_THORIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PROTACTINIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_URANIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NEPTUNIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_PLUTONIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_AMERICIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CURIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_BERKELIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_CALIFORNIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_EINSTEINIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_FERMIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MENDELEVIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NOBELIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LAWRENCIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_RUTHERFORDIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_DUBNIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_SEABORGIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_BOHRIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_HASSIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MEITNERIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_DARMSTADTIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_ROENTGENIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_COPERNICIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_NIHONIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_FLEROVIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MOSCOVIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LIVERMORIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_TENNESSINE_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_OGANESSON_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_LONGIUM_BUCKET.get());
                        output.accept(ECElementItems.LIQUID_MYSTERIUM_BUCKET.get());

                        // ==================== 材料液体 ====================
                        output.accept(ECMaterialItems.HEAVY_OXYGEN_WATER_BUCKET.get());
                        output.accept(ECMaterialItems.SEAWATER_BUCKET.get());
                        output.accept(ECMaterialItems.BRINE_BUCKET.get());
                        output.accept(ECMaterialItems.LIQUID_AIR_BUCKET.get());
                        output.accept(ECMaterialItems.NUCLEAR_WASTE_BUCKET.get());
                        output.accept(ECMaterialItems.PETROLEUM_BUCKET.get());
                        output.accept(ECMaterialItems.LIQUEFIED_PETROLEUM_GAS_BUCKET.get());
                        output.accept(ECMaterialItems.ASPHALT_BUCKET.get());
                        output.accept(ECMaterialItems.LIQUID_ETHYLENE_BUCKET.get());
                        output.accept(ECMaterialItems.DICHLOROETHANE_BUCKET.get());
                        output.accept(ECMaterialItems.LIQUEFIED_AMMONIA_BUCKET.get());
                        output.accept(ECMaterialItems.NITRIC_ACID_BUCKET.get());
                        output.accept(ECMaterialItems.DILUTE_NITRIC_ACID_BUCKET.get());
                        output.accept(ECMaterialItems.CONCENTRATED_NITRIC_ACID_BUCKET.get());
                        output.accept(ECMaterialItems.AQUA_REGIA_BUCKET.get());
                        output.accept(ECMaterialItems.AMMONIUM_TUNGSTATE_SOLUTION_BUCKET.get());
        output.accept(ECMaterialItems.LIQUID_GRIME_IMPURITIES_BUCKET.get());


                    })
                    .build());

    // 化学元素核心：元素气体
    public static final Supplier<CreativeModeTab> RCE_ELEMENT_GAS_TAB =
            CREATIVE_MODE_TAB.register("rce_element_gas_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECElementItems.HYDROGEN_GAS_BUCKET.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".element_gas"))
                    .displayItems((parameters, output) -> {

                        // ==================== 120个元素气体 ====================
                        output.accept(ECElementItems.HYDROGEN_GAS_BUCKET.get());
                        output.accept(ECElementItems.HELIUM_GAS_BUCKET.get());
                        output.accept(ECElementItems.LITHIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BERYLLIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BORON_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CARBON_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NITROGEN_GAS_BUCKET.get());
                        output.accept(ECElementItems.OXYGEN_GAS_BUCKET.get());
                        output.accept(ECElementItems.FLUORINE_GAS_BUCKET.get());
                        output.accept(ECElementItems.NEON_GAS_BUCKET.get());
                        output.accept(ECElementItems.SODIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MAGNESIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ALUMINUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SILICON_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PHOSPHORUS_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SULFUR_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CHLORINE_GAS_BUCKET.get());
                        output.accept(ECElementItems.ARGON_GAS_BUCKET.get());
                        output.accept(ECElementItems.POTASSIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CALCIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SCANDIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TITANIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.VANADIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CHROMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MANGANESE_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.IRON_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.COBALT_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NICKEL_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.COPPER_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ZINC_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.GALLIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.GERMANIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ARSENIC_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SELENIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BROMINE_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.KRYPTON_GAS_BUCKET.get());
                        output.accept(ECElementItems.RUBIDIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.STRONTIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.YTTRIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ZIRCONIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NIOBIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MOLYBDENUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TECHNETIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.RUTHENIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.RHODIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PALLADIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SILVER_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CADMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.INDIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TIN_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ANTIMONY_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TELLURIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.IODINE_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.XENON_GAS_BUCKET.get());
                        output.accept(ECElementItems.CESIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BARIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.LANTHANUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CERIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PRASEODYMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NEODYMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PROMETHIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SAMARIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.EUROPIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.GADOLINIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TERBIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.DYSPROSIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.HOLMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ERBIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.THULIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.YTTERBIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.LUTETIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.HAFNIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TANTALUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TUNGSTEN_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.RHENIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.OSMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.IRIDIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PLATINUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.GOLD_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MERCURY_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.THALLIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.LEAD_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BISMUTH_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.POLONIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ASTATINE_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.RADON_GAS_BUCKET.get());
                        output.accept(ECElementItems.FRANCIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.RADIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ACTINIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.THORIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PROTACTINIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.URANIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NEPTUNIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.PLUTONIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.AMERICIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CURIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BERKELIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.CALIFORNIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.EINSTEINIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.FERMIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MENDELEVIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NOBELIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.LAWRENCIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.RUTHERFORDIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.DUBNIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.SEABORGIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.BOHRIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.HASSIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MEITNERIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.DARMSTADTIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.ROENTGENIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.COPERNICIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.NIHONIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.FLEROVIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MOSCOVIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.LIVERMORIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.TENNESSINE_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.OGANESSON_GAS_BUCKET.get());
                        output.accept(ECElementItems.LONGIUM_VAPOR_BUCKET.get());
                        output.accept(ECElementItems.MYSTERIUM_VAPOR_BUCKET.get());

                        // ==================== 材料气体 ====================
                        output.accept(ECMaterialItems.STEAM_GAS_BUCKET.get());
                        output.accept(ECMaterialItems.ETHANOL_GAS_BUCKET.get());
                        output.accept(ECMaterialItems.AMMONIA_GAS_BUCKET.get());
        output.accept(ECMaterialItems.GRIME_IMPURITIES_GAS_BUCKET.get());



                    })
                    .build());

    // 化学元素核心：同位素
    public static final Supplier<CreativeModeTab> RCE_ISOTOPES_TAB =
            CREATIVE_MODE_TAB.register("rce_isotope_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECIsotopeItems.LITHIUM_6.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".isotope"))
                    .displayItems((parameters, output) -> {

                        output.accept(ECIsotopeItems.LITHIUM_6.get());
                        output.accept(ECIsotopeItems.LITHIUM_7.get());
                        output.accept(ECIsotopeItems.BERYLLIUM_9.get());
                        output.accept(ECIsotopeItems.BORON_11.get());
                        output.accept(ECIsotopeItems.CARBON_12.get());
                        output.accept(ECIsotopeItems.CARBON_13.get());
                        output.accept(ECIsotopeItems.CARBON_14.get());
                        output.accept(ECIsotopeItems.POTASSIUM_39.get());
                        output.accept(ECIsotopeItems.POTASSIUM_40.get());
                        output.accept(ECIsotopeItems.CALCIUM_40.get());
                        output.accept(ECIsotopeItems.CALCIUM_48.get());
                        output.accept(ECIsotopeItems.TITANIUM_48.get());
                        output.accept(ECIsotopeItems.TITANIUM_50.get());
                        output.accept(ECIsotopeItems.VANADIUM_51.get());
                        output.accept(ECIsotopeItems.CHROMIUM_54.get());
                        output.accept(ECIsotopeItems.MANGANESE_55.get());
                        output.accept(ECIsotopeItems.IRON_58.get());
                        output.accept(ECIsotopeItems.COBALT_59.get());
                        output.accept(ECIsotopeItems.COBALT_60.get());
                        output.accept(ECIsotopeItems.NICKEL_64.get());
                        output.accept(ECIsotopeItems.ZINC_64.get());
                        output.accept(ECIsotopeItems.ZINC_70.get());
                        output.accept(ECIsotopeItems.GALLIUM_69.get());
                        output.accept(ECIsotopeItems.GERMANIUM_74.get());
                        output.accept(ECIsotopeItems.ARSENIC_75.get());
                        output.accept(ECIsotopeItems.SELENIUM_80.get());
                        output.accept(ECIsotopeItems.RUBIDIUM_85.get());
                        output.accept(ECIsotopeItems.STRONTIUM_88.get());
                        output.accept(ECIsotopeItems.YTTRIUM_88.get());
                        output.accept(ECIsotopeItems.YTTRIUM_89.get());
                        output.accept(ECIsotopeItems.ZIRCONIUM_90.get());
                        output.accept(ECIsotopeItems.NIOBIUM_93.get());
                        output.accept(ECIsotopeItems.MOLYBDENUM_98.get());
                        output.accept(ECIsotopeItems.MOLYBDENUM_99.get());
                        output.accept(ECIsotopeItems.TECHNETIUM_98.get());
                        output.accept(ECIsotopeItems.TECHNETIUM_99.get());
                        output.accept(ECIsotopeItems.RUTHENIUM_102.get());
                        output.accept(ECIsotopeItems.RHODIUM_103.get());
                        output.accept(ECIsotopeItems.PALLADIUM_106.get());
                        output.accept(ECIsotopeItems.SILVER_107.get());
                        output.accept(ECIsotopeItems.CADMIUM_114.get());
                        output.accept(ECIsotopeItems.INDIUM_113.get());
                        output.accept(ECIsotopeItems.TIN_120.get());
                        output.accept(ECIsotopeItems.ANTIMONY_121.get());
                        output.accept(ECIsotopeItems.TELLURIUM_129.get());
                        output.accept(ECIsotopeItems.TELLURIUM_130.get());
                        output.accept(ECIsotopeItems.IODINE_127.get());
                        output.accept(ECIsotopeItems.CESIUM_133.get());
                        output.accept(ECIsotopeItems.CESIUM_137.get());
                        output.accept(ECIsotopeItems.BARIUM_133.get());
                        output.accept(ECIsotopeItems.LANTHANUM_138.get());
                        output.accept(ECIsotopeItems.LANTHANUM_139.get());
                        output.accept(ECIsotopeItems.CERIUM_140.get());
                        output.accept(ECIsotopeItems.PRASEODYMIUM_141.get());
                        output.accept(ECIsotopeItems.NEODYMIUM_145.get());
                        output.accept(ECIsotopeItems.PROMETHIUM_145.get());
                        output.accept(ECIsotopeItems.PROMETHIUM_147.get());
                        output.accept(ECIsotopeItems.SAMARIUM_145.get());
                        output.accept(ECIsotopeItems.SAMARIUM_152.get());
                        output.accept(ECIsotopeItems.EUROPIUM_153.get());
                        output.accept(ECIsotopeItems.GADOLINIUM_158.get());
                        output.accept(ECIsotopeItems.TERBIUM_159.get());
                        output.accept(ECIsotopeItems.DYSPROSIUM_164.get());
                        output.accept(ECIsotopeItems.HOLMIUM_165.get());
                        output.accept(ECIsotopeItems.ERBIUM_166.get());
                        output.accept(ECIsotopeItems.THULIUM_169.get());
                        output.accept(ECIsotopeItems.YTTERBIUM_174.get());
                        output.accept(ECIsotopeItems.LUTETIUM_175.get());
                        output.accept(ECIsotopeItems.HAFNIUM_180.get());
                        output.accept(ECIsotopeItems.TANTALUM_181.get());
                        output.accept(ECIsotopeItems.TUNGSTEN_184.get());
                        output.accept(ECIsotopeItems.RHENIUM_185.get());
                        output.accept(ECIsotopeItems.OSMIUM_192.get());
                        output.accept(ECIsotopeItems.IRIDIUM_192.get());
                        output.accept(ECIsotopeItems.IRIDIUM_193.get());
                        output.accept(ECIsotopeItems.PLATINUM_195.get());
                        output.accept(ECIsotopeItems.GOLD_197.get());
                        output.accept(ECIsotopeItems.THALLIUM_205.get());
                        output.accept(ECIsotopeItems.LEAD_208.get());
                        output.accept(ECIsotopeItems.BISMUTH_209.get());
                        output.accept(ECIsotopeItems.POLONIUM_209.get());
                        output.accept(ECIsotopeItems.ASTATINE_210.get());
                        output.accept(ECIsotopeItems.FRANCIUM_223.get());
                        output.accept(ECIsotopeItems.RADIUM_226.get());
                        output.accept(ECIsotopeItems.ACTINIUM_227.get());
                        output.accept(ECIsotopeItems.THORIUM_229.get());
                        output.accept(ECIsotopeItems.THORIUM_230.get());
                        output.accept(ECIsotopeItems.THORIUM_232.get());
                        output.accept(ECIsotopeItems.THORIUM_233.get());
                        output.accept(ECIsotopeItems.PROTACTINIUM_231.get());
                        output.accept(ECIsotopeItems.PROTACTINIUM_233.get());
                        output.accept(ECIsotopeItems.URANIUM_233.get());
                        output.accept(ECIsotopeItems.URANIUM_234.get());
                        output.accept(ECIsotopeItems.URANIUM_235.get());
                        output.accept(ECIsotopeItems.URANIUM_237.get());
                        output.accept(ECIsotopeItems.URANIUM_238.get());
                        output.accept(ECIsotopeItems.URANIUM_239.get());
                        output.accept(ECIsotopeItems.NEPTUNIUM_237.get());
                        output.accept(ECIsotopeItems.NEPTUNIUM_239.get());
                        output.accept(ECIsotopeItems.PLUTONIUM_239.get());
                        output.accept(ECIsotopeItems.PLUTONIUM_242.get());
                        output.accept(ECIsotopeItems.PLUTONIUM_244.get());
                        output.accept(ECIsotopeItems.AMERICIUM_243.get());
                        output.accept(ECIsotopeItems.CURIUM_244.get());
                        output.accept(ECIsotopeItems.CURIUM_247.get());
                        output.accept(ECIsotopeItems.CURIUM_248.get());
                        output.accept(ECIsotopeItems.BERKELIUM_247.get());
                        output.accept(ECIsotopeItems.BERKELIUM_249.get());
                        output.accept(ECIsotopeItems.CALIFORNIUM_249.get());
                        output.accept(ECIsotopeItems.CALIFORNIUM_251.get());
                        output.accept(ECIsotopeItems.CALIFORNIUM_252.get());
                        output.accept(ECIsotopeItems.EINSTEINIUM_252.get());
                        output.accept(ECIsotopeItems.EINSTEINIUM_253.get());
                        output.accept(ECIsotopeItems.EINSTEINIUM_254.get());
                        output.accept(ECIsotopeItems.FERMIUM_257.get());
                        output.accept(ECIsotopeItems.MENDELEVIUM_258.get());
                        output.accept(ECIsotopeItems.NOBELIUM_259.get());
                        output.accept(ECIsotopeItems.LAWRENCIUM_266.get());
                        output.accept(ECIsotopeItems.RUTHERFORDIUM_267.get());
                        output.accept(ECIsotopeItems.DUBNIUM_268.get());
                        output.accept(ECIsotopeItems.SEABORGIUM_268.get());
                        output.accept(ECIsotopeItems.BOHRIUM_270.get());
                        output.accept(ECIsotopeItems.HASSIUM_270.get());
                        output.accept(ECIsotopeItems.MEITNERIUM_276.get());
                        output.accept(ECIsotopeItems.DARMSTADTIUM_281.get());
                        output.accept(ECIsotopeItems.ROENTGENIUM_282.get());
                        output.accept(ECIsotopeItems.NIHONIUM_286.get());
                        output.accept(ECIsotopeItems.FLEROVIUM_289.get());
                        output.accept(ECIsotopeItems.MOSCOVIUM_290.get());
                        output.accept(ECIsotopeItems.LIVERMORIUM_293.get());
                        output.accept(ECIsotopeItems.TENNESSINE_294.get());
                        output.accept(ECIsotopeItems.LONGIUM_299.get());
                        output.accept(ECIsotopeItems.LONGIUM_302.get());
                        output.accept(ECIsotopeItems.MYSTERIUM_299.get());

                        // ==================== 同位素气体桶 ====================
                        output.accept(ECIsotopeItems.HYDROGEN_2_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.HYDROGEN_3_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.HELIUM_4_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.NITROGEN_14_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.NITROGEN_15_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.OXYGEN_18_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.NEON_20_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.ARGON_40_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.TITANIUM_48_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.TITANIUM_50_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.KRYPTON_84_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.XENON_132_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.RADON_222_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.COPERNICIUM_285_GAS_BUCKET.get());
                        output.accept(ECIsotopeItems.OGANESSON_294_BUCKET.get());

                        // ==================== 同位素液体桶 ====================
                        output.accept(ECIsotopeItems.LIQUID_LITHIUM_7_BUCKET.get());
                        output.accept(ECIsotopeItems.BROMINE_79_BUCKET.get());
                        output.accept(ECIsotopeItems.STRONTIUM_88_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_MOLYBDENUM_98_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_MOLYBDENUM_99_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_TELLURIUM_129_BUCKET.get());
                        output.accept(ECIsotopeItems.CESIUM_137_SOLUTION_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_GOLD_197_BUCKET.get());
                        output.accept(ECIsotopeItems.HYDRARGYRUM_196_BUCKET.get());
                        output.accept(ECIsotopeItems.HYDRARGYRUM_197_BUCKET.get());
                        output.accept(ECIsotopeItems.HYDRARGYRUM_198_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_LEAD_208_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_BISMUTH_209_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_RADIUM_226_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_THORIUM_230_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_URANIUM_235_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_URANIUM_238_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_PLUTONIUM_239_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_PLUTONIUM_244_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_AMERICIUM_243_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_CURIUM_244_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_CURIUM_248_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_BERKELIUM_249_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_CALIFORNIUM_249_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_CALIFORNIUM_252_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_EINSTEINIUM_253_BUCKET.get());
                        output.accept(ECIsotopeItems.LIQUID_EINSTEINIUM_254_BUCKET.get());

                    })
                    .build());


    // 化学元素核心：化合物
    public static final Supplier<CreativeModeTab> RCE_COMPOUND_TAB =
            CREATIVE_MODE_TAB.register("rce_compound_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECIsotopeItems.LITHIUM_6.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".compound"))
                    .displayItems((parameters, output) -> {

                        // ==================== 化合物 ====================
                        output.accept(ECCompoundItems.AMMONIUM_HYDRIDE.get());
                        output.accept(ECCompoundItems.LITHIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.LITHIUM_SULFATE.get());
                        output.accept(ECCompoundItems.LITHIUM_CARBONATE.get());
                        output.accept(ECCompoundItems.LITHIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.LITHIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.BERYLLIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.BORIC_ACID.get());
                        output.accept(ECCompoundItems.SODIUM_CARBONATE.get());
                        output.accept(ECCompoundItems.SODIUM_SULFATE.get());
                        output.accept(ECCompoundItems.SODIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.SODIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.SODIUM_SILICATE.get());
                        output.accept(ECCompoundItems.SODIUM_SULFIDE.get());
                        output.accept(ECCompoundItems.DISODIUM_HYDROGEN_PHOSPHATE.get());
                        output.accept(ECCompoundItems.TRISODIUM_PHOSPHATE.get());
                        output.accept(ECCompoundItems.SODIUM_PEROXIDE.get());
                        output.accept(ECCompoundItems.MAGNESIUM_CARBONATE.get());
                        output.accept(ECCompoundItems.MAGNESIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.MAGNESIUM_OXIDE.get());
                        output.accept(ECCompoundItems.MAGNESIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.ALUMINUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.SODIUM_ALUMINATE.get());
                        output.accept(ECCompoundItems.ALUMINUM_OXIDE.get());
                        output.accept(ECCompoundItems.ALUMINUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.TRICHLOROSILANE.get());
                        output.accept(ECCompoundItems.WHITE_PHOSPHORUS.get());
                        output.accept(ECCompoundItems.PHOSPHORUS_PENTOXIDE.get());
                        output.accept(ECCompoundItems.PHOSPHORIC_ACID.get());
                        output.accept(ECCompoundItems.AMMONIUM_SULFATE.get());
                        output.accept(ECCompoundItems.AMMONIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.POTASSIUM_CARBONATE.get());
                        output.accept(ECCompoundItems.POTASSIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.POTASSIUM_SULFATE.get());
                        output.accept(ECCompoundItems.POTASSIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.CALCIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.CALCIUM_CARBONATE_LIMESTONE.get());
                        output.accept(ECCompoundItems.CALCIUM_SILICATE.get());
                        output.accept(ECCompoundItems.CALCIUM_SULFATE_DIHYDRATE.get());
                        output.accept(ECCompoundItems.CALCIUM_OXIDE_LIME.get());
                        output.accept(ECCompoundItems.CALCIUM_HYDROXIDE_SLAKED_LIME.get());
                        output.accept(ECCompoundItems.CALCIUM_PURE.get());
                        output.accept(ECCompoundItems.CALCIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.SCANDIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.SCANDIUM_OXIDE.get());
                        output.accept(ECCompoundItems.SCANDIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.TITANIUM_TETRAFLUORIDE.get());
                        output.accept(ECCompoundItems.SODIUM_METAVANADATE.get());
                        output.accept(ECCompoundItems.AMMONIUM_POLYVANADATE.get());
                        output.accept(ECCompoundItems.VANADIUM_PENTOXIDE.get());
                        output.accept(ECCompoundItems.SODIUM_CHROMATE.get());
                        output.accept(ECCompoundItems.SODIUM_DICHROMATE.get());
                        output.accept(ECCompoundItems.CHROMIC_OXIDE.get());
                        output.accept(ECCompoundItems.MANGANESE_DIOXIDE.get());
                        output.accept(ECCompoundItems.MANGANOUS_OXIDE.get());
                        output.accept(ECCompoundItems.MANGANESE_SULFIDE.get());
                        output.accept(ECCompoundItems.MANGANESE_SULFATE.get());
                        output.accept(ECCompoundItems.FERRIC_OXIDE.get());
                        output.accept(ECCompoundItems.FERROUS_SULFIDE.get());
                        output.accept(ECCompoundItems.COBALTIC_OXIDE.get());
                        output.accept(ECCompoundItems.COBALTOUS_SULFIDE.get());
                        output.accept(ECCompoundItems.COBALTOUS_SULFATE.get());
                        output.accept(ECCompoundItems.COPPER_NITRATE.get());
                        output.accept(ECCompoundItems.ZINC_CALCINE.get());
                        output.accept(ECCompoundItems.ZINC_SULFIDE.get());
                        output.accept(ECCompoundItems.ZINC_SULFATE.get());
                        output.accept(ECCompoundItems.GALLIUM_NITRIDE.get());
                        output.accept(ECCompoundItems.SODIUM_GALLATE.get());
                        output.accept(ECCompoundItems.GALLIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.GERMANIUM_MONOXIDE.get());
                        output.accept(ECCompoundItems.GERMANIUM_DIOXIDE.get());
                        output.accept(ECCompoundItems.ARSENIC_TRIOXIDE.get());
                        output.accept(ECCompoundItems.CRUDE_ARSENIC_TRIOXIDE.get());
                        output.accept(ECCompoundItems.SELENIUM_DIOXIDE.get());
                        output.accept(ECCompoundItems.SELENIOUS_ACID.get());
                        output.accept(ECCompoundItems.RUBIDIUM_SULFATE.get());
                        output.accept(ECCompoundItems.STRONTIUM_CARBONATE.get());
                        output.accept(ECCompoundItems.STRONTIUM_OXIDE.get());
                        output.accept(ECCompoundItems.YTTRIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.YTTRIUM_OXIDE.get());
                        output.accept(ECCompoundItems.YTTRIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.SODIUM_ZIRCONATE.get());
                        output.accept(ECCompoundItems.ZIRCONYL_CHLORIDE.get());
                        output.accept(ECCompoundItems.NIOBIUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.NIOBIUM_PENTOXIDE.get());
                        output.accept(ECCompoundItems.MOLYBDENUM_TRIOXIDE.get());
                        output.accept(ECCompoundItems.AMMONIUM_MOLYBDATE.get());
                        output.accept(ECCompoundItems.AMMONIUM_HEPTAMOLYBDATE.get());
                        output.accept(ECCompoundItems.MOLYBDENUM_DIOXIDE.get());
                        output.accept(ECCompoundItems.AMMONIUM_PHOSPHOMOLYBDATE.get());
                        output.accept(ECCompoundItems.AMMONIUM_PERTECHNETATE.get());
                        output.accept(ECCompoundItems.AMMONIUM_CHLORORUTHENATE.get());
                        output.accept(ECCompoundItems.AMMONIUM_CHLORORHODATE.get());
                        output.accept(ECCompoundItems.TETRAMMINEPALLADIUM_DICHLORIDE.get());
                        output.accept(ECCompoundItems.DIAMMINEPALLADIUM_DICHLORIDE.get());
                        output.accept(ECCompoundItems.SILVER_NITRATE.get());
                        output.accept(ECCompoundItems.CADMIUM_SULFATE.get());
                        output.accept(ECCompoundItems.INDIUM_RICH_RESIDUE.get());
                        output.accept(ECCompoundItems.INDIUM_RICH_RESIDUE_PURE.get());
                        output.accept(ECCompoundItems.TELLURIUM_DIOXIDE.get());
                        output.accept(ECCompoundItems.POTASSIUM_IODIDE.get());
                        output.accept(ECCompoundItems.CESIUM_SULFATE.get());
                        output.accept(ECCompoundItems.CESIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.BARIUM_SULFIDE.get());
                        output.accept(ECCompoundItems.BARIUM_CARBONATE.get());
                        output.accept(ECCompoundItems.BARIUM_OXIDE.get());
                        output.accept(ECCompoundItems.BARIUM_SULFATE.get());
                        output.accept(ECCompoundItems.LANTHANUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.LANTHANUM_OXALATE.get());
                        output.accept(ECCompoundItems.LANTHANUM_OXIDE.get());
                        output.accept(ECCompoundItems.CERIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.CERIUM_OXALATE.get());
                        output.accept(ECCompoundItems.CERIUM_OXIDE.get());
                        output.accept(ECCompoundItems.PRASEODYMIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.PRASEODYMIUM_OXALATE.get());
                        output.accept(ECCompoundItems.PRASEODYMIUM_OXIDE.get());
                        output.accept(ECCompoundItems.NEODYMIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.NEODYMIUM_OXALATE.get());
                        output.accept(ECCompoundItems.NEODYMIUM_OXIDE.get());
                        output.accept(ECCompoundItems.SAMARIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.SAMARIUM_OXALATE.get());
                        output.accept(ECCompoundItems.SAMARIUM_OXIDE.get());
                        output.accept(ECCompoundItems.EUROPIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.EUROPIUM_OXALATE.get());
                        output.accept(ECCompoundItems.EUROPIUM_OXIDE.get());
                        output.accept(ECCompoundItems.GADOLINIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.GADOLINIUM_OXALATE.get());
                        output.accept(ECCompoundItems.GADOLINIUM_OXIDE.get());
                        output.accept(ECCompoundItems.TERBIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.TERBIUM_OXALATE.get());
                        output.accept(ECCompoundItems.TERBIUM_OXIDE.get());
                        output.accept(ECCompoundItems.DYSPROSIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.DYSPROSIUM_OXALATE.get());
                        output.accept(ECCompoundItems.DYSPROSIUM_OXIDE.get());
                        output.accept(ECCompoundItems.HOLMIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.HOLMIUM_OXALATE.get());
                        output.accept(ECCompoundItems.HOLMIUM_OXIDE.get());
                        output.accept(ECCompoundItems.ERBIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.ERBIUM_OXALATE.get());
                        output.accept(ECCompoundItems.ERBIUM_OXIDE.get());
                        output.accept(ECCompoundItems.THULIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.THULIUM_OXALATE.get());
                        output.accept(ECCompoundItems.THULIUM_OXIDE.get());
                        output.accept(ECCompoundItems.YTTERBIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.YTTERBIUM_OXALATE.get());
                        output.accept(ECCompoundItems.YTTERBIUM_OXIDE.get());
                        output.accept(ECCompoundItems.LUTETIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.LUTETIUM_OXALATE.get());
                        output.accept(ECCompoundItems.LUTETIUM_OXIDE.get());
                        output.accept(ECCompoundItems.HAFNIUM_OXYCHLORIDE.get());
                        output.accept(ECCompoundItems.TANTALUM_HYDROXIDE.get());
                        output.accept(ECCompoundItems.TANTALUM_PENTOXIDE.get());
                        output.accept(ECCompoundItems.RHENIUM_HEPTOXIDE.get());
                        output.accept(ECCompoundItems.RHENIUM_DIOXIDE.get());
                        output.accept(ECCompoundItems.THALLIUM_RICH_FUME.get());
                        output.accept(ECCompoundItems.THALLIC_OXIDE.get());
                        output.accept(ECCompoundItems.THALLIUM_SULFATE.get());
                        output.accept(ECCompoundItems.LEAD_OXIDE.get());
                        output.accept(ECCompoundItems.SODIUM_PLUMBATE.get());
                        output.accept(ECCompoundItems.SILVER_ASTATIDE.get());
                        output.accept(ECCompoundItems.RADIUM_BROMIDE.get());
                        output.accept(ECCompoundItems.RADIUM_SULFATE.get());
                        output.accept(ECCompoundItems.RADIUM_ENRICHED_CRYSTAL.get());
                        output.accept(ECCompoundItems.ACTINIUM_LOADED_RESIN.get());
                        output.accept(ECCompoundItems.ACTINIUM_OXALATE.get());
                        output.accept(ECCompoundItems.ACTINIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.THORIUM_NITRATE.get());
                        output.accept(ECCompoundItems.THORIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.THORIUM_OXALATE.get());
                        output.accept(ECCompoundItems.THORIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.THORIUM_FLUORIDE.get());
                        output.accept(ECCompoundItems.PROTACTINIUM_PRECIPITATE.get());
                        output.accept(ECCompoundItems.PROTACTINIUM_TETRAFLUORIDE.get());
                        output.accept(ECCompoundItems.URANIUM_HEXAFLUORIDE.get());
                        output.accept(ECCompoundItems.NEPTUNIUM_NITRATE.get());
                        output.accept(ECCompoundItems.NEPTUNIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.NEPTUNIUM_OXALATE.get());
                        output.accept(ECCompoundItems.NEPTUNIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.AMERICIUM_OXALATE.get());
                        output.accept(ECCompoundItems.AMERICIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.CURIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.CURIUM_OXALATE.get());
                        output.accept(ECCompoundItems.CURIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.BERKELIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.BERKELIUM_OXALATE.get());
                        output.accept(ECCompoundItems.BERKELIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.CALIFORNIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.CALIFORNIUM_OXALATE.get());
                        output.accept(ECCompoundItems.CALIFORNIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.EINSTEINIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.EINSTEINIUM_OXALATE.get());
                        output.accept(ECCompoundItems.EINSTEINIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.FERMIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.FERMIUM_OXALATE.get());
                        output.accept(ECCompoundItems.FERMIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.MENDELEVIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.MENDELEVIUM_OXALATE.get());
                        output.accept(ECCompoundItems.MENDELEVIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.NOBELIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.NOBELIUM_OXALATE.get());
                        output.accept(ECCompoundItems.NOBELIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.LAWRENCIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.LAWRENCIUM_OXALATE.get());
                        output.accept(ECCompoundItems.LAWRENCIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.RUTHERFORDIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.RUTHERFORDIUM_OXALATE.get());
                        output.accept(ECCompoundItems.RUTHERFORDIUM_TETRAFLUORIDE.get());
                        output.accept(ECCompoundItems.DUBNIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.DUBNIUM_OXALATE.get());
                        output.accept(ECCompoundItems.DUBNIUM_PENTACHLORIDE.get());
                        output.accept(ECCompoundItems.SEABORGIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.SEABORGIUM_OXALATE.get());
                        output.accept(ECCompoundItems.SEABORGIUM_HEXAFLUORIDE.get());
                        output.accept(ECCompoundItems.BOHRIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.BOHRIUM_OXALATE.get());
                        output.accept(ECCompoundItems.BOHRIUM_OXYCHLORIDE.get());
                        output.accept(ECCompoundItems.HASSIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.HASSIUM_OXALATE.get());
                        output.accept(ECCompoundItems.HASSIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.MEITNERIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.MEITNERIUM_OXALATE.get());
                        output.accept(ECCompoundItems.MEITNERIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.DARMSTADTIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.DARMSTADTIUM_OXALATE.get());
                        output.accept(ECCompoundItems.DARMSTADTIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.ROENTGENIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.ROENTGENIUM_OXALATE.get());
                        output.accept(ECCompoundItems.ROENTGENIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.COPERNICIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.COPERNICIUM_OXALATE.get());
                        output.accept(ECCompoundItems.COPERNICIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.NIHONIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.NIHONIUM_OXALATE.get());
                        output.accept(ECCompoundItems.NIHONIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.FLEROVIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.FLEROVIUM_OXALATE.get());
                        output.accept(ECCompoundItems.FLEROVIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.MOSCOVIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.MOSCOVIUM_OXALATE.get());
                        output.accept(ECCompoundItems.MOSCOVIUM_DIFLUORIDE.get());
                        output.accept(ECCompoundItems.LIVERMORIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.LIVERMORIUM_OXALATE.get());
                        output.accept(ECCompoundItems.LIVERMORIUM_TRIFLUORIDE.get());
                        output.accept(ECCompoundItems.TENNESSINE_CHLORIDE.get());
                        output.accept(ECCompoundItems.TENNESSINE_OXALATE.get());
                        output.accept(ECCompoundItems.TENNESSINE_DIFLUORIDE.get());
                        output.accept(ECCompoundItems.OGANESSON_CHLORIDE.get());
                        output.accept(ECCompoundItems.OGANESSON_OXALATE.get());
                        output.accept(ECCompoundItems.OGANESSON_DIFLUORIDE.get());
                        output.accept(ECCompoundItems.LONGIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.LONGIUM_OXALATE.get());
                        output.accept(ECCompoundItems.LONGIUM_DIFLUORIDE.get());
                        output.accept(ECCompoundItems.MYSTERIUM_CHLORIDE.get());
                        output.accept(ECCompoundItems.MYSTERIUM_OXALATE.get());
                        output.accept(ECCompoundItems.MYSTERIUM_DIFLUORIDE.get());
                        output.accept(ECCompoundItems.OXALIC_ACID.get());
                        output.accept(ECCompoundItems.INSOLUBLE_RESIDUE_IR_RH_RU_OS.get());

                        // ==================== 化合物气体桶 ====================
                        output.accept(ECCompoundItems.HYDROGEN_CHLORIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.METHANE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.ETHANE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.ETHYLENE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.ETHYLENE_OXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.PROPANE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.N_BUTANE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.CARBON_MONOXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.CARBON_DIOXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.NITROGEN_MONOXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.NITROGEN_DIOXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.HYDROGEN_FLUORIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.ARSENIC_TRIOXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.SELENIUM_DIOXIDE_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.RUBIDIUM_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.CESIUM_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.EUROPIUM_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.MERCURY_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.PETROLEUM_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.NATURAL_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.D_T_FUEL_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.NEUTRON_FLUX_GAS_BUCKET.get());


                        // ==================== 化合物液体桶 ====================
                        output.accept(ECCompoundItems.HYDROCHLORIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.DILUTE_HYDROCHLORIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.CONCENTRATED_HYDROCHLORIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.HYDROGEN_PEROXIDE_BUCKET.get());
                        output.accept(ECCompoundItems.LITHIUM_SULFATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.LITHIUM_CARBONATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.LITHIUM_CHLORIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.BORIC_ACID_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.HYDROFLUORIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.SODIUM_CARBONATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.SODIUM_HYDROXIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.SATURATED_SODIUM_CHLORIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.MAGNESIUM_CHLORIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.LIQUID_WHITE_PHOSPHORUS_BUCKET.get());
                        output.accept(ECCompoundItems.SULFURIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.DILUTE_SULFURIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.CONCENTRATED_SULFURIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.SULFUR_DIOXIDE_BUCKET.get());
                        output.accept(ECCompoundItems.SULFUR_TRIOXIDE_BUCKET.get());
                        output.accept(ECCompoundItems.POTASSIUM_CHLORIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.TITANIUM_TETRACHLORIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.SODIUM_CHROMATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.MANGANESE_SULFATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.COBALTOUS_SULFATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.GALLIUM_HYDROXIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.GERMANIUM_TETRACHLORIDE_BUCKET.get());
                        output.accept(ECCompoundItems.SELENIOUS_ACID_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.HYDROBROMIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.BROMOBENZENE_BUCKET.get());
                        output.accept(ECCompoundItems.ZIRCONIUM_TETRACHLORIDE_BUCKET.get());
                        output.accept(ECCompoundItems.FLUORONIOBIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.NIOBIUM_CONTAINING_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.CHLOROPALLADIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.LANTHANUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.CERIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.PRASEODYMIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.NEODYMIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.SAMARIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.EUROPIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.GADOLINIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.TERBIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.DYSPROSIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.HOLMIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.ERBIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.THULIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.YTTERBIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.LUTETIUM_RICH_ORGANIC_PHASE_BUCKET.get());
                        output.accept(ECCompoundItems.HAFNIUM_TETRACHLORIDE_BUCKET.get());
                        output.accept(ECCompoundItems.FLUOROTANTALIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.TANTALUM_CONTAINING_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.CHLOROPLATINIC_ACID_BUCKET.get());
                        output.accept(ECCompoundItems.LIQUID_MERCURY_BUCKET.get());
                        output.accept(ECCompoundItems.THALLIUM_SULFATE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.SILVER_ASTATIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.RADIUM_BROMIDE_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.URANIUM_FILTRATE_BUCKET.get());
                        output.accept(ECCompoundItems.URANIUM_238_SOLUTION_BUCKET.get());
                        output.accept(ECCompoundItems.CURIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.BERKELIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.CALIFORNIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.EINSTEINIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.FERMIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.MENDELEVIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.NOBELIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.LAWRENCIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.RUTHERFORDIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.DUBNIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.SEABORGIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.BOHRIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.HASSIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.MEITNERIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.DARMSTADTIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.ROENTGENIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.COPERNICIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.NIHONIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.FLEROVIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.MOSCOVIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.LIVERMORIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.TENNESSINE_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.OGANESSON_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.LONGIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.MYSTERIUM_NITRATE_BUCKET.get());
                        output.accept(ECCompoundItems.ETHYLENE_GLYCOL_BUCKET.get());
                        output.accept(ECCompoundItems.ALCOHOL_BUCKET.get());
                        output.accept(ECCompoundItems.ALCOHOL_95_BUCKET.get());
                        output.accept(ECCompoundItems.ALCOHOL_75_BUCKET.get());
                        output.accept(ECCompoundItems.METHYLBENZENE_BUCKET.get());
                        output.accept(ECCompoundItems.XYLENES_BUCKET.get());
                        output.accept(ECCompoundItems.BENZENE_BUCKET.get());
                        output.accept(ECCompoundItems.STYRENE_BUCKET.get());
                        output.accept(ECCompoundItems.GASOLINE_BUCKET.get());
                        output.accept(ECCompoundItems.NAPHTHA_BUCKET.get());
                        output.accept(ECCompoundItems.KEROSENE_BUCKET.get());
                        output.accept(ECCompoundItems.DIESEL_OIL_BUCKET.get());
                        output.accept(ECCompoundItems.HEAVY_FUEL_OIL_BUCKET.get());
                        output.accept(ECCompoundItems.LUBRICATING_OIL_BUCKET.get());
                        output.accept(ECCompoundItems.LIQUEFIED_NATURAL_GAS_BUCKET.get());
                        output.accept(ECCompoundItems.T_BAMBP_BUCKET.get());
                        output.accept(ECCompoundItems.DISTILLED_WATER_BUCKET.get());
                        output.accept(ECCompoundItems.LIQUID_CHELATING_AGENT_BUCKET.get());
                        output.accept(ECCompoundItems.COOLANT_BUCKET.get());
                        output.accept(ECCompoundItems.ANISOLE_BUCKET.get());
                        output.accept(ECCompoundItems.DEIONIZED_WATER_BUCKET.get());
                        output.accept(ECCompoundItems.METHYL_ISOBUTYL_KETONE_BUCKET.get());
                        output.accept(ECCompoundItems.ACETONE_BUCKET.get());
                        output.accept(ECCompoundItems.TRIBUTYL_PHOSPHATE_BUCKET.get());
                        output.accept(ECCompoundItems.P507_BUCKET.get());
                        output.accept(ECCompoundItems.HIGH_LEVEL_LIQUID_WASTE_BUCKET.get());

                    })
                    .build());


    // 化学元素核心：合金
    public static final Supplier<CreativeModeTab> RCE_ALLOY_TAB =
            CREATIVE_MODE_TAB.register("rce_alloy_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ECAlloys.TITANIUM_GRADE_5.INGOT.get()))
                    .title(Component.translatable("itemGroup." + ElementumCore.MODID + ".alloy"))
                    .displayItems((parameters, output) -> {
                        for (ECAlloys.Alloy alloy : ECAlloys.ALL) {
                            alloy.addToCreativeTab(output::accept);
                        }
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}