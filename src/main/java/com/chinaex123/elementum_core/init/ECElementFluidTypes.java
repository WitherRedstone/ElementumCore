package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import static com.chinaex123.elementum_core.util.FluidTypesUtil.registerFluid;

/** 120个元素流体类型 */
public interface ECElementFluidTypes {
    DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, ElementumCore.MODID);

    // ==================== 120个元素 ====================
    /** 氢气 */
    DeferredHolder<FluidType, FluidType> LIQUID_HYDROGEN_TYPE = registerFluid("liquid_hydrogen", 0, 0, 71, 14, 13, 0.05, false, false, false, false, true, false, false);
    /** 氦气 */
    DeferredHolder<FluidType, FluidType> LIQUID_HELIUM_TYPE = registerFluid("liquid_helium", 0, 0, 125, 1, 3, 0.05, false, false, false, false, true, false, false);
    /** 锂 */
    DeferredHolder<FluidType, FluidType> LIQUID_LITHIUM_TYPE = registerFluid("liquid_lithium", 0, 0, 512, 454, 600, 0.014, false, false, false, false, true, false, false);
    /** 铍 */
    DeferredHolder<FluidType, FluidType> LIQUID_BERYLLIUM_TYPE = registerFluid("liquid_beryllium", 0, 0, 1690, 1560, 1500, 0.014, false, false, false, false, true, false, false);
    /** 硼 */
    DeferredHolder<FluidType, FluidType> LIQUID_BORON_TYPE = registerFluid("liquid_boron", 0, 0, 2080, 2349, 2000, 0.014, false, false, false, false, true, false, false);
    /** 碳 */
    DeferredHolder<FluidType, FluidType> LIQUID_CARBON_TYPE = registerFluid("liquid_carbon", 0, 0, 2000, 3823, 5000, 0.014, false, false, false, false, true, false, false);
    /** 氮气 */
    DeferredHolder<FluidType, FluidType> LIQUID_NITROGEN_TYPE = registerFluid("liquid_nitrogen", 0, 0, 808, 63, 160, 0.05, false, false, false, false, true, false, false);
    /** 氧气 */
    DeferredHolder<FluidType, FluidType> LIQUID_OXYGEN_TYPE = registerFluid("liquid_oxygen", 0, 0, 1141, 54, 190, 0.05, false, false, false, false, true, false, false);
    /** 氟气 */
    DeferredHolder<FluidType, FluidType> LIQUID_FLUORINE_TYPE = registerFluid("liquid_fluorine", 0, 0, 1500, 53, 200, 0.05, false, false, false, true, true, false, false);
    /** 氖气 */
    DeferredHolder<FluidType, FluidType> LIQUID_NEON_TYPE = registerFluid("liquid_neon", 0, 0, 1207, 25, 250, 0.05, false, false, false, false, true, false, false);
    /** 钠 */
    DeferredHolder<FluidType, FluidType> LIQUID_SODIUM_TYPE = registerFluid("liquid_sodium", 0, 0, 927, 371, 700, 0.014, false, false, false, false, true, false, false);
    /** 镁 */
    DeferredHolder<FluidType, FluidType> LIQUID_MAGNESIUM_TYPE = registerFluid("liquid_magnesium", 0, 0, 1584, 923, 1300, 0.014, false, false, false, false, true, false, false);
    /** 铝 */
    DeferredHolder<FluidType, FluidType> LIQUID_ALUMINUM_TYPE = registerFluid("liquid_aluminum", 0, 0, 2375, 933, 1300, 0.014, false, false, false, false, true, false, false);
    /** 硅 */
    DeferredHolder<FluidType, FluidType> LIQUID_SILICON_TYPE = registerFluid("liquid_silicon", 0, 0, 2570, 1687, 700, 0.014, false, false, false, false, true, false, false);
    /** 磷 */
    DeferredHolder<FluidType, FluidType> LIQUID_PHOSPHORUS_TYPE = registerFluid("liquid_phosphorus", 0, 0, 1750, 317, 600, 0.014, false, false, false, false, true, false, false);
    /** 硫 */
    DeferredHolder<FluidType, FluidType> LIQUID_SULFUR_TYPE = registerFluid("liquid_sulfur", 0, 0, 1819, 388, 7500, 0.014, false, false, false, false, true, false, false);
    /** 氯气 */
    DeferredHolder<FluidType, FluidType> LIQUID_CHLORINE_TYPE = registerFluid("liquid_chlorine", 0, 0, 1564, 172, 400, 0.05, false, false, false, true, true, true, false);
    /** 氩气 */
    DeferredHolder<FluidType, FluidType> LIQUID_ARGON_TYPE = registerFluid("liquid_argon", 0, 0, 1396, 84, 250, 0.05, false, false, false, false, true, false, false);
    /** 钾 */
    DeferredHolder<FluidType, FluidType> LIQUID_POTASSIUM_TYPE = registerFluid("liquid_potassium", 0, 0, 828, 337, 500, 0.014, false, false, false, false, true, false, false);
    /** 钙 */
    DeferredHolder<FluidType, FluidType> LIQUID_CALCIUM_TYPE = registerFluid("liquid_calcium", 0, 0, 1378, 1115, 1300, 0.014, false, false, false, false, true, false, false);
    /** 钪 */
    DeferredHolder<FluidType, FluidType> LIQUID_SCANDIUM_TYPE = registerFluid("liquid_scandium", 0, 0, 2800, 1814, 2500, 0.014, false, false, false, false, true, false, false);
    /** 钛 */
    DeferredHolder<FluidType, FluidType> LIQUID_TITANIUM_TYPE = registerFluid("liquid_titanium", 0, 0, 4110, 1941, 2600, 0.014, false, false, false, false, true, false, false);
    /** 钒 */
    DeferredHolder<FluidType, FluidType> LIQUID_VANADIUM_TYPE = registerFluid("liquid_vanadium", 0, 0, 5500, 2183, 3000, 0.014, false, false, false, false, true, false, false);
    /** 铬 */
    DeferredHolder<FluidType, FluidType> LIQUID_CHROMIUM_TYPE = registerFluid("liquid_chromium", 0, 0, 6300, 2180, 3500, 0.014, false, false, false, false, true, false, false);
    /** 锰 */
    DeferredHolder<FluidType, FluidType> LIQUID_MANGANESE_TYPE = registerFluid("liquid_manganese", 0, 0, 5950, 1519, 3000, 0.014, false, false, false, false, true, false, false);
    /** 铁 */
    DeferredHolder<FluidType, FluidType> LIQUID_IRON_TYPE = registerFluid("liquid_iron", 0, 0, 6980, 1811, 5700, 0.014, false, false, false, false, true, false, false);
    /** 钴 */
    DeferredHolder<FluidType, FluidType> LIQUID_COBALT_TYPE = registerFluid("liquid_cobalt", 0, 0, 7750, 1768, 4500, 0.014, false, false, false, false, true, false, false);
    /** 镍 */
    DeferredHolder<FluidType, FluidType> LIQUID_NICKEL_TYPE = registerFluid("liquid_nickel", 0, 0, 7810, 1728, 4500, 0.014, false, false, false, false, true, false, false);
    /** 铜 */
    DeferredHolder<FluidType, FluidType> LIQUID_COPPER_TYPE = registerFluid("liquid_copper", 0, 0, 8020, 1358, 4200, 0.014, false, false, false, false, true, false, false);
    /** 锌 */
    DeferredHolder<FluidType, FluidType> LIQUID_ZINC_TYPE = registerFluid("liquid_zinc", 0, 0, 6570, 693, 3500, 0.014, false, false, false, false, true, false, false);
    /** 镓 */
    DeferredHolder<FluidType, FluidType> LIQUID_GALLIUM_TYPE = registerFluid("liquid_gallium", 0, 0, 6095, 303, 1800, 0.014, false, false, false, false, true, false, false);
    /** 锗 */
    DeferredHolder<FluidType, FluidType> LIQUID_GERMANIUM_TYPE = registerFluid("liquid_germanium", 0, 0, 5600, 1211, 1000, 0.014, false, false, false, false, true, false, false);
    /** 砷 */
    DeferredHolder<FluidType, FluidType> LIQUID_ARSENIC_TYPE = registerFluid("liquid_arsenic", 0, 0, 5200, 1090, 2500, 0.014, false, false, false, false, true, false, false);
    /** 硒 */
    DeferredHolder<FluidType, FluidType> LIQUID_SELENIUM_TYPE = registerFluid("liquid_selenium", 0, 0, 3990, 494, 2000, 0.014, false, false, false, false, true, false, false);
    /** 溴 */
    DeferredHolder<FluidType, FluidType> BROMINE_TYPE = registerFluid("bromine", 0, 0, 3102, 266, 950, 0.01, false, false, false, true, true, true, true);
    /** 氪气 */
    DeferredHolder<FluidType, FluidType> LIQUID_KRYPTON_TYPE = registerFluid("liquid_krypton", 0, 0, 2410, 116, 400, 0.05, false, false, false, false, true, false, false);
    /** 铷 */
    DeferredHolder<FluidType, FluidType> LIQUID_RUBIDIUM_TYPE = registerFluid("liquid_rubidium", 0, 0, 1460, 312, 600, 0.014, false, false, false, false, true, false, false);
    /** 锶 */
    DeferredHolder<FluidType, FluidType> LIQUID_STRONTIUM_TYPE = registerFluid("liquid_strontium", 0, 0, 2370, 1050, 1500, 0.014, false, false, false, false, true, false, false);
    /** 钇 */
    DeferredHolder<FluidType, FluidType> LIQUID_YTTRIUM_TYPE = registerFluid("liquid_yttrium", 0, 0, 4240, 1799, 2500, 0.014, false, false, false, false, true, false, false);
    /** 锆 */
    DeferredHolder<FluidType, FluidType> LIQUID_ZIRCONIUM_TYPE = registerFluid("liquid_zirconium", 0, 0, 5800, 2128, 3000, 0.014, false, false, false, false, true, false, false);
    /** 铌 */
    DeferredHolder<FluidType, FluidType> LIQUID_NIOBIUM_TYPE = registerFluid("liquid_niobium", 0, 0, 8000, 2750, 3500, 0.014, false, false, false, false, true, false, false);
    /** 钼 */
    DeferredHolder<FluidType, FluidType> LIQUID_MOLYBDENUM_TYPE = registerFluid("liquid_molybdenum", 0, 0, 9600, 2896, 4000, 0.014, false, false, false, false, true, false, false);
    /** 锝 */
    DeferredHolder<FluidType, FluidType> LIQUID_TECHNETIUM_TYPE = registerFluid("liquid_technetium", 0, 0, 10900, 2430, 4000, 0.014, false, false, false, false, true, false, false);
    /** 钌 */
    DeferredHolder<FluidType, FluidType> LIQUID_RUTHENIUM_TYPE = registerFluid("liquid_ruthenium", 0, 0, 11900, 2607, 4500, 0.014, false, false, false, false, true, false, false);
    /** 铑 */
    DeferredHolder<FluidType, FluidType> LIQUID_RHODIUM_TYPE = registerFluid("liquid_rhodium", 0, 0, 11900, 2237, 4500, 0.014, false, false, false, false, true, false, false);
    /** 钯 */
    DeferredHolder<FluidType, FluidType> LIQUID_PALLADIUM_TYPE = registerFluid("liquid_palladium", 0, 0, 11300, 1828, 4500, 0.014, false, false, false, false, true, false, false);
    /** 银 */
    DeferredHolder<FluidType, FluidType> LIQUID_SILVER_TYPE = registerFluid("liquid_silver", 0, 0, 9320, 1235, 3800, 0.014, false, false, false, false, true, false, false);
    /** 镉 */
    DeferredHolder<FluidType, FluidType> LIQUID_CADMIUM_TYPE = registerFluid("liquid_cadmium", 0, 0, 7996, 594, 2300, 0.014, false, false, false, false, true, false, false);
    /** 铟 */
    DeferredHolder<FluidType, FluidType> LIQUID_INDIUM_TYPE = registerFluid("liquid_indium", 0, 0, 7030, 430, 1800, 0.014, false, false, false, false, true, false, false);
    /** 锡 */
    DeferredHolder<FluidType, FluidType> LIQUID_TIN_TYPE = registerFluid("liquid_tin", 0, 0, 6990, 505, 1800, 0.014, false, false, false, false, true, false, false);
    /** 锑 */
    DeferredHolder<FluidType, FluidType> LIQUID_ANTIMONY_TYPE = registerFluid("liquid_antimony", 0, 0, 6530, 904, 2500, 0.014, false, false, false, false, true, false, false);
    /** 碲 */
    DeferredHolder<FluidType, FluidType> LIQUID_TELLURIUM_TYPE = registerFluid("liquid_tellurium", 0, 0, 6240, 723, 2000, 0.014, false, false, false, false, true, false, false);
    /** 碘 */
    DeferredHolder<FluidType, FluidType> LIQUID_IODINE_TYPE = registerFluid("liquid_iodine", 0, 0, 4000, 387, 1200, 0.014, false, false, false, false, true, false, false);
    /** 氙气 */
    DeferredHolder<FluidType, FluidType> LIQUID_XENON_TYPE = registerFluid("liquid_xenon", 0, 0, 3100, 161, 500, 0.05, false, false, false, false, true, false, false);
    /** 铯 */
    DeferredHolder<FluidType, FluidType> LIQUID_CESIUM_TYPE = registerFluid("liquid_cesium", 0, 0, 1843, 302, 700, 0.014, false, false, false, false, true, false, false);
    /** 钡 */
    DeferredHolder<FluidType, FluidType> LIQUID_BARIUM_TYPE = registerFluid("liquid_barium", 0, 0, 3340, 1000, 1500, 0.014, false, false, false, false, true, false, false);
    /** 镧 */
    DeferredHolder<FluidType, FluidType> LIQUID_LANTHANUM_TYPE = registerFluid("liquid_lanthanum", 0, 0, 5940, 1193, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铈 */
    DeferredHolder<FluidType, FluidType> LIQUID_CERIUM_TYPE = registerFluid("liquid_cerium", 0, 0, 6550, 1068, 2500, 0.014, false, false, false, false, true, false, false);
    /** 镨 */
    DeferredHolder<FluidType, FluidType> LIQUID_PRASEODYMIUM_TYPE = registerFluid("liquid_praseodymium", 0, 0, 6500, 1208, 2500, 0.014, false, false, false, false, true, false, false);
    /** 钕 */
    DeferredHolder<FluidType, FluidType> LIQUID_NEODYMIUM_TYPE = registerFluid("liquid_neodymium", 0, 0, 6900, 1297, 2500, 0.014, false, false, false, false, true, false, false);
    /** 钷 */
    DeferredHolder<FluidType, FluidType> LIQUID_PROMETHIUM_TYPE = registerFluid("liquid_promethium", 0, 0, 7260, 1315, 2500, 0.014, false, false, false, false, true, false, false);
    /** 钐 */
    DeferredHolder<FluidType, FluidType> LIQUID_SAMARIUM_TYPE = registerFluid("liquid_samarium", 0, 0, 7370, 1345, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铕 */
    DeferredHolder<FluidType, FluidType> LIQUID_EUROPIUM_TYPE = registerFluid("liquid_europium", 0, 0, 5130, 1099, 2000, 0.014, false, false, false, false, true, false, false);
    /** 钆 */
    DeferredHolder<FluidType, FluidType> LIQUID_GADOLINIUM_TYPE = registerFluid("liquid_gadolinium", 0, 0, 7400, 1585, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铽 */
    DeferredHolder<FluidType, FluidType> LIQUID_TERBIUM_TYPE = registerFluid("liquid_terbium", 0, 0, 7650, 1629, 2500, 0.014, false, false, false, false, true, false, false);
    /** 镝 */
    DeferredHolder<FluidType, FluidType> LIQUID_DYSPROSIUM_TYPE = registerFluid("liquid_dysprosium", 0, 0, 8370, 1680, 2500, 0.014, false, false, false, false, true, false, false);
    /** 钬 */
    DeferredHolder<FluidType, FluidType> LIQUID_HOLMIUM_TYPE = registerFluid("liquid_holmium", 0, 0, 8200, 1734, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铒 */
    DeferredHolder<FluidType, FluidType> LIQUID_ERBIUM_TYPE = registerFluid("liquid_erbium", 0, 0, 8860, 1802, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铥 */
    DeferredHolder<FluidType, FluidType> LIQUID_THULIUM_TYPE = registerFluid("liquid_thulium", 0, 0, 9320, 1818, 2500, 0.014, false, false, false, false, true, false, false);
    /** 镱 */
    DeferredHolder<FluidType, FluidType> LIQUID_YTTERBIUM_TYPE = registerFluid("liquid_ytterbium", 0, 0, 6900, 1097, 2000, 0.014, false, false, false, false, true, false, false);
    /** 镥 */
    DeferredHolder<FluidType, FluidType> LIQUID_LUTETIUM_TYPE = registerFluid("liquid_lutetium", 0, 0, 9840, 1925, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铪 */
    DeferredHolder<FluidType, FluidType> LIQUID_HAFNIUM_TYPE = registerFluid("liquid_hafnium", 0, 0, 12000, 2506, 3500, 0.014, false, false, false, false, true, false, false);
    /** 钽 */
    DeferredHolder<FluidType, FluidType> LIQUID_TANTALUM_TYPE = registerFluid("liquid_tantalum", 0, 0, 15000, 3290, 4000, 0.014, false, false, false, false, true, false, false);
    /** 钨 */
    DeferredHolder<FluidType, FluidType> LIQUID_TUNGSTEN_TYPE = registerFluid("liquid_tungsten", 0, 0, 17600, 3695, 4500, 0.014, false, false, false, false, true, false, false);
    /** 铼 */
    DeferredHolder<FluidType, FluidType> LIQUID_RHENIUM_TYPE = registerFluid("liquid_rhenium", 0, 0, 18900, 3459, 4500, 0.014, false, false, false, false, true, false, false);
    /** 锇 */
    DeferredHolder<FluidType, FluidType> LIQUID_OSMIUM_TYPE = registerFluid("liquid_osmium", 0, 0, 20000, 3306, 5000, 0.014, false, false, false, false, true, false, false);
    /** 铱 */
    DeferredHolder<FluidType, FluidType> LIQUID_IRIDIUM_TYPE = registerFluid("liquid_iridium", 0, 0, 20000, 2719, 5000, 0.014, false, false, false, false, true, false, false);
    /** 铂 */
    DeferredHolder<FluidType, FluidType> LIQUID_PLATINUM_TYPE = registerFluid("liquid_platinum", 0, 0, 19200, 2041, 5700, 0.014, false, false, false, false, true, false, false);
    /** 金 */
    DeferredHolder<FluidType, FluidType> LIQUID_GOLD_TYPE = registerFluid("liquid_gold", 0, 0, 17300, 1337, 5400, 0.014, false, false, false, false, true, false, false);
    /** 汞（水银） */
    DeferredHolder<FluidType, FluidType> MERCURY_TYPE = registerFluid("mercury", 0, 0, 13534, 234, 1530, 0.01, false, false, true, true, true, true, true);
    /** 铊 */
    DeferredHolder<FluidType, FluidType> LIQUID_THALLIUM_TYPE = registerFluid("liquid_thallium", 0, 0, 11220, 577, 2500, 0.014, false, false, false, false, true, false, false);
    /** 铅 */
    DeferredHolder<FluidType, FluidType> LIQUID_LEAD_TYPE = registerFluid("liquid_lead", 0, 0, 10660, 601, 2600, 0.014, false, false, false, false, true, false, false);
    /** 铋 */
    DeferredHolder<FluidType, FluidType> LIQUID_BISMUTH_TYPE = registerFluid("liquid_bismuth", 0, 0, 10050, 545, 1700, 0.014, false, false, false, false, true, false, false);
    /** 钋 */
    DeferredHolder<FluidType, FluidType> LIQUID_POLONIUM_TYPE = registerFluid("liquid_polonium", 0, 0, 8800, 527, 2000, 0.014, false, false, false, false, true, false, false);
    /** 砹 */
    DeferredHolder<FluidType, FluidType> LIQUID_ASTATINE_TYPE = registerFluid("liquid_astatine", 0, 0, 6400, 575, 1500, 0.014, false, false, false, false, true, false, false);
    /** 氡气 */
    DeferredHolder<FluidType, FluidType> LIQUID_RADON_TYPE = registerFluid("liquid_radon", 0, 0, 4400, 202, 600, 0.05, false, false, false, false, true, false, false);
    /** 钫 */
    DeferredHolder<FluidType, FluidType> LIQUID_FRANCIUM_TYPE = registerFluid("liquid_francium", 0, 0, 1870, 300, 800, 0.014, false, false, false, false, true, false, false);
    /** 镭 */
    DeferredHolder<FluidType, FluidType> LIQUID_RADIUM_TYPE = registerFluid("liquid_radium", 0, 0, 5500, 973, 2000, 0.014, false, false, false, false, true, false, false);
    /** 锕 */
    DeferredHolder<FluidType, FluidType> LIQUID_ACTINIUM_TYPE = registerFluid("liquid_actinium", 0, 0, 10070, 1323, 3000, 0.014, false, false, false, false, true, false, false);
    /** 钍 */
    DeferredHolder<FluidType, FluidType> LIQUID_THORIUM_TYPE = registerFluid("liquid_thorium", 0, 0, 11720, 2023, 3500, 0.014, false, false, false, false, true, false, false);
    /** 镤 */
    DeferredHolder<FluidType, FluidType> LIQUID_PROTACTINIUM_TYPE = registerFluid("liquid_protactinium", 0, 0, 15370, 1841, 3500, 0.014, false, false, false, false, true, false, false);
    /** 铀 */
    DeferredHolder<FluidType, FluidType> LIQUID_URANIUM_TYPE = registerFluid("liquid_uranium", 0, 0, 17300, 1405, 6000, 0.014, false, false, false, false, true, false, false);
    /** 镎 */
    DeferredHolder<FluidType, FluidType> LIQUID_NEPTUNIUM_TYPE = registerFluid("liquid_neptunium", 0, 0, 18000, 917, 4000, 0.014, false, false, false, false, true, false, false);
    /** 钚 */
    DeferredHolder<FluidType, FluidType> LIQUID_PLUTONIUM_TYPE = registerFluid("liquid_plutonium", 0, 0, 16600, 913, 4000, 0.014, false, false, false, false, true, false, false);
    /** 镅 */
    DeferredHolder<FluidType, FluidType> LIQUID_AMERICIUM_TYPE = registerFluid("liquid_americium", 0, 0, 12000, 1449, 3500, 0.014, false, false, false, false, true, false, false);
    /** 锔 */
    DeferredHolder<FluidType, FluidType> LIQUID_CURIUM_TYPE = registerFluid("liquid_curium", 0, 0, 13000, 1613, 3500, 0.014, false, false, false, false, true, false, false);
    /** 锫 */
    DeferredHolder<FluidType, FluidType> LIQUID_BERKELIUM_TYPE = registerFluid("liquid_berkelium", 0, 0, 14000, 1259, 3500, 0.014, false, false, false, false, true, false, false);
    /** 锎 */
    DeferredHolder<FluidType, FluidType> LIQUID_CALIFORNIUM_TYPE = registerFluid("liquid_californium", 0, 0, 15000, 1173, 3500, 0.014, false, false, false, false, true, false, false);
    /** 锿 */
    DeferredHolder<FluidType, FluidType> LIQUID_EINSTEINIUM_TYPE = registerFluid("liquid_einsteinium", 0, 0, 8840, 1133, 3000, 0.014, false, false, false, false, true, false, false);
    /** 镄 */
    DeferredHolder<FluidType, FluidType> LIQUID_FERMIUM_TYPE = registerFluid("liquid_fermium", 0, 0, 9700, 1800, 3000, 0.014, false, false, false, false, true, false, false);
    /** 钔 */
    DeferredHolder<FluidType, FluidType> LIQUID_MENDELEVIUM_TYPE = registerFluid("liquid_mendelevium", 0, 0, 10300, 1100, 3000, 0.014, false, false, false, false, true, false, false);
    /** 锘 */
    DeferredHolder<FluidType, FluidType> LIQUID_NOBELIUM_TYPE = registerFluid("liquid_nobelium", 0, 0, 9900, 1100, 3000, 0.014, false, false, false, false, true, false, false);
    /** 铹 */
    DeferredHolder<FluidType, FluidType> LIQUID_LAWRENCIUM_TYPE = registerFluid("liquid_lawrencium", 0, 0, 15600, 1900, 4000, 0.014, false, false, false, false, true, false, false);
    /** 𬬻 */
    DeferredHolder<FluidType, FluidType> LIQUID_RUTHERFORDIUM_TYPE = registerFluid("liquid_rutherfordium", 0, 0, 17000, 2400, 4000, 0.014, false, false, false, false, true, false, false);
    /** 𬭊 */
    DeferredHolder<FluidType, FluidType> LIQUID_DUBNIUM_TYPE = registerFluid("liquid_dubnium", 0, 0, 21600, 2900, 4500, 0.014, false, false, false, false, true, false, false);
    /** 𬭳 */
    DeferredHolder<FluidType, FluidType> LIQUID_SEABORGIUM_TYPE = registerFluid("liquid_seaborgium", 0, 0, 23000, 3250, 5000, 0.014, false, false, false, false, true, false, false);
    /** 𬭛 */
    DeferredHolder<FluidType, FluidType> LIQUID_BOHRIUM_TYPE = registerFluid("liquid_bohrium", 0, 0, 26000, 3000, 5000, 0.014, false, false, false, false, true, false, false);
    /** 𬭶 */
    DeferredHolder<FluidType, FluidType> LIQUID_HASSIUM_TYPE = registerFluid("liquid_hassium", 0, 0, 27000, 2900, 5000, 0.014, false, false, false, false, true, false, false);
    /** 鿏 */
    DeferredHolder<FluidType, FluidType> LIQUID_MEITNERIUM_TYPE = registerFluid("liquid_meitnerium", 0, 0, 27000, 2500, 5000, 0.014, false, false, false, false, true, false, false);
    /** 𫟼 */
    DeferredHolder<FluidType, FluidType> LIQUID_DARMSTADTIUM_TYPE = registerFluid("liquid_darmstadtium", 0, 0, 26000, 2500, 5000, 0.014, false, false, false, false, true, false, false);
    /** 𬬭 */
    DeferredHolder<FluidType, FluidType> LIQUID_ROENTGENIUM_TYPE = registerFluid("liquid_roentgenium", 0, 0, 26000, 2200, 5000, 0.014, false, false, false, false, true, false, false);
    /** 鿔 */
    DeferredHolder<FluidType, FluidType> LIQUID_COPERNICIUM_TYPE = registerFluid("liquid_copernicium", 0, 0, 14000, 300, 2000, 0.01, false, false, true, false, true, true, true);
    /** 鿭 */
    DeferredHolder<FluidType, FluidType> LIQUID_NIHONIUM_TYPE = registerFluid("liquid_nihonium", 0, 0, 16000, 700, 2500, 0.014, false, false, false, false, true, false, false);
    /** 𫓧 */
    DeferredHolder<FluidType, FluidType> LIQUID_FLEROVIUM_TYPE = registerFluid("liquid_flerovium", 0, 0, 14000, 200, 2000, 0.014, false, false, false, false, true, false, false);
    /** 镆 */
    DeferredHolder<FluidType, FluidType> LIQUID_MOSCOVIUM_TYPE = registerFluid("liquid_moscovium", 0, 0, 13000, 700, 2500, 0.014, false, false, false, false, true, false, false);
    /** 𫟷 */
    DeferredHolder<FluidType, FluidType> LIQUID_LIVERMORIUM_TYPE = registerFluid("liquid_livermorium", 0, 0, 12000, 700, 2500, 0.014, false, false, false, false, true, false, false);
    /** 鿬 */
    DeferredHolder<FluidType, FluidType> LIQUID_TENNESSINE_TYPE = registerFluid("liquid_tennessine", 0, 0, 7000, 700, 1500, 0.014, false, false, false, false, true, false, false);
    /** 鿫 */
    DeferredHolder<FluidType, FluidType> LIQUID_OGANESSON_TYPE = registerFluid("liquid_oganesson", 0, 0, 5000, 325, 1000, 0.05, false, false, false, false, true, false, false);
    /** 鑨 */
    DeferredHolder<FluidType, FluidType> LIQUID_LONGIUM_TYPE = registerFluid("liquid_longium", 0, 0, 11000, 1200, 3000, 0.014, false, false, false, false, true, false, false);
    /** 镾 */
    DeferredHolder<FluidType, FluidType> LIQUID_MYSTERIUM_TYPE = registerFluid("liquid_mysterium", 0, 0, 12500, 1500, 3500, 0.014, false, false, false, false, true, false, false);


    // ==================== 同位素 ====================
    /** 液态锂-7 */
    DeferredHolder<FluidType, FluidType> LIQUID_LITHIUM_7_TYPE = registerFluid("liquid_lithium-7", 0, 0, 534, 454, 600, 0.014, false, false, false, false, true, false, false);
    /** 溴-79 */
    DeferredHolder<FluidType, FluidType> BROMINE_79_TYPE = registerFluid("bromine-79", 0, 0, 3103, 293, 944, 0.014, false, false, false, false, true, false, false);
    /** 液态锶-88 */
    DeferredHolder<FluidType, FluidType> LIQUID_STRONTIUM_88_TYPE = registerFluid("liquid_strontium-88", 0, 0, 2640, 1050, 1100, 0.014, false, false, false, false, true, false, false);
    /** 液态钼-98 */
    DeferredHolder<FluidType, FluidType> LIQUID_MOLYBDENUM_98_TYPE = registerFluid("liquid_molybdenum-98", 0, 0, 10280, 2896, 3500, 0.014, false, false, false, false, true, false, false);
    /** 液态钼-99 */
    DeferredHolder<FluidType, FluidType> LIQUID_MOLYBDENUM_99_TYPE = registerFluid("liquid_molybdenum-99", 0, 0, 10280, 2896, 3500, 0.014, false, false, false, false, true, false, false);
    /** 液态碲-129 */
    DeferredHolder<FluidType, FluidType> LIQUID_TELLURIUM_129_TYPE = registerFluid("liquid_tellurium-129", 0, 0, 6240, 723, 1900, 0.014, false, false, false, false, true, false, false);
    /** 铯-137 溶液 */
    DeferredHolder<FluidType, FluidType> CESIUM_137_SOLUTION_TYPE = registerFluid("cesium-137_solution", 0, 0, 1200, 293, 1000, 0.014, false, false, false, false, true, false, false);
    /** 液态金-197 */
    DeferredHolder<FluidType, FluidType> LIQUID_GOLD_197_TYPE = registerFluid("liquid_gold-197", 0, 0, 19320, 1337, 5200, 0.014, false, false, false, false, true, false, false);
    /** 汞-196 */
    DeferredHolder<FluidType, FluidType> HYDRARGYRUM_196_TYPE = registerFluid("hydrargyrum-196", 0, 0, 13534, 293, 1526, 0.014, false, false, false, false, true, false, false);
    /** 汞-197 */
    DeferredHolder<FluidType, FluidType> HYDRARGYRUM_197_TYPE = registerFluid("hydrargyrum-197", 0, 0, 13534, 293, 1526, 0.014, false, false, false, false, true, false, false);
    /** 汞-198 */
    DeferredHolder<FluidType, FluidType> HYDRARGYRUM_198_TYPE = registerFluid("hydrargyrum-198", 0, 0, 13534, 293, 1526, 0.014, false, false, false, false, true, false, false);
    /** 液态铅-208 */
    DeferredHolder<FluidType, FluidType> LIQUID_LEAD_208_TYPE = registerFluid("liquid_lead-208", 0, 0, 11340, 601, 2600, 0.014, false, false, false, false, true, false, false);
    /** 液态铋-209 */
    DeferredHolder<FluidType, FluidType> LIQUID_BISMUTH_209_TYPE = registerFluid("liquid_bismuth-209", 0, 0, 9780, 545, 1600, 0.014, false, false, false, false, true, false, false);
    /** 液态镭-226 */
    DeferredHolder<FluidType, FluidType> LIQUID_RADIUM_226_TYPE = registerFluid("liquid_radium-226", 0, 0, 5500, 973, 1500, 0.014, false, false, false, false, true, false, false);
    /** 液态钍-230 */
    DeferredHolder<FluidType, FluidType> LIQUID_THORIUM_230_TYPE = registerFluid("liquid_thorium-230", 0, 0, 11720, 2023, 6000, 0.014, false, false, false, false, true, false, false);
    /** 液态铀-235 */
    DeferredHolder<FluidType, FluidType> LIQUID_URANIUM_235_TYPE = registerFluid("liquid_uranium-235", 0, 0, 19100, 1405, 6500, 0.014, false, false, false, false, true, false, false);
    /** 液态铀-238 */
    DeferredHolder<FluidType, FluidType> LIQUID_URANIUM_238_TYPE = registerFluid("liquid_uranium-238", 0, 0, 19100, 1405, 6500, 0.014, false, false, false, false, true, false, false);
    /** 液态钚-239 */
    DeferredHolder<FluidType, FluidType> LIQUID_PLUTONIUM_239_TYPE = registerFluid("liquid_plutonium-239", 0, 0, 19840, 913, 5500, 0.014, false, false, false, false, true, false, false);
    /** 液态钚-244 */
    DeferredHolder<FluidType, FluidType> LIQUID_PLUTONIUM_244_TYPE = registerFluid("liquid_plutonium-244", 0, 0, 19840, 913, 5500, 0.014, false, false, false, false, true, false, false);
    /** 液态镅-243 */
    DeferredHolder<FluidType, FluidType> LIQUID_AMERICIUM_243_TYPE = registerFluid("liquid_americium-243", 0, 0, 13670, 1449, 4500, 0.014, false, false, false, false, true, false, false);
    /** 液态锔-244 */
    DeferredHolder<FluidType, FluidType> LIQUID_CURIUM_244_TYPE = registerFluid("liquid_curium-244", 0, 0, 13510, 1618, 5000, 0.014, false, false, false, false, true, false, false);
    /** 液态锔-248 */
    DeferredHolder<FluidType, FluidType> LIQUID_CURIUM_248_TYPE = registerFluid("liquid_curium-248", 0, 0, 13510, 1618, 5000, 0.014, false, false, false, false, true, false, false);
    /** 液态锫-249 */
    DeferredHolder<FluidType, FluidType> LIQUID_BERKELIUM_249_TYPE = registerFluid("liquid_berkelium-249", 0, 0, 14780, 1259, 4000, 0.014, false, false, false, false, true, false, false);
    /** 液态锎-249 */
    DeferredHolder<FluidType, FluidType> LIQUID_CALIFORNIUM_249_TYPE = registerFluid("liquid_californium-249", 0, 0, 15100, 1173, 4000, 0.014, false, false, false, false, true, false, false);
    /** 液态锎-252 */
    DeferredHolder<FluidType, FluidType> LIQUID_CALIFORNIUM_252_TYPE = registerFluid("liquid_californium-252", 0, 0, 15100, 1173, 4000, 0.014, false, false, false, false, true, false, false);
    /** 液态锿-253 */
    DeferredHolder<FluidType, FluidType> LIQUID_EINSTEINIUM_253_TYPE = registerFluid("liquid_einsteinium-253", 0, 0, 8840, 1133, 3500, 0.014, false, false, false, false, true, false, false);
    /** 液态锿-254 */
    DeferredHolder<FluidType, FluidType> LIQUID_EINSTEINIUM_254_TYPE = registerFluid("liquid_einsteinium-254", 0, 0, 8840, 1133, 3500, 0.014, false, false, false, false, true, false, false);


    // ==================== 化合物 ====================
    /** 盐酸 */
    DeferredHolder<FluidType, FluidType> HYDROCHLORIC_ACID_TYPE = registerFluid("hydrochloric_acid", 0, 0, 1160, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 稀盐酸 */
    DeferredHolder<FluidType, FluidType> DILUTE_HYDROCHLORIC_ACID_TYPE = registerFluid("dilute_hydrochloric_acid", 0, 0, 1050, 293, 1200, 0.014, false, false, false, false, true, false, false);
    /** 浓盐酸 */
    DeferredHolder<FluidType, FluidType> CONCENTRATED_HYDROCHLORIC_ACID_TYPE = registerFluid("concentrated_hydrochloric_acid", 0, 0, 1190, 293, 2300, 0.014, false, false, false, false, true, false, false);
    /** 过氧化氢 */
    DeferredHolder<FluidType, FluidType> HYDROGEN_PEROXIDE_TYPE = registerFluid("hydrogen_peroxide", 0, 0, 1110, 293, 1200, 0.014, false, false, false, false, true, false, false);
    /** 氰化氢 */
    DeferredHolder<FluidType, FluidType> HYDROGEN_CYANIDE_TYPE = registerFluid("hydrogen_cyanide", 0, 0, 688, 293, 350, 0.014, false, false, false, false, true, false, false);
    /** 硫酸锂溶液 */
    DeferredHolder<FluidType, FluidType> LITHIUM_SULFATE_SOLUTION_TYPE = registerFluid("lithium_sulfate_solution", 0, 0, 1100, 293, 1500, 0.014, false, false, false, false, true, false, false);
    /** 碳酸锂溶液 */
    DeferredHolder<FluidType, FluidType> LITHIUM_CARBONATE_SOLUTION_TYPE = registerFluid("lithium_carbonate_solution", 0, 0, 1090, 293, 1500, 0.014, false, false, false, false, true, false, false);
    /** 氯化锂溶液 */
    DeferredHolder<FluidType, FluidType> LITHIUM_CHLORIDE_SOLUTION_TYPE = registerFluid("lithium_chloride_solution", 0, 0, 1110, 293, 1600, 0.014, false, false, false, false, true, false, false);
    /** 硼酸溶液 */
    DeferredHolder<FluidType, FluidType> BORIC_ACID_SOLUTION_TYPE = registerFluid("boric_acid_solution", 0, 0, 1020, 293, 1000, 0.014, false, false, false, false, true, false, false);
    /** 氢氟酸 */
    DeferredHolder<FluidType, FluidType> HYDROFLUORIC_ACID_TYPE = registerFluid("hydrofluoric_acid", 0, 0, 1130, 293, 1300, 0.014, false, false, false, false, true, false, false);
    /** 碳酸钠溶液 */
    DeferredHolder<FluidType, FluidType> SODIUM_CARBONATE_SOLUTION_TYPE = registerFluid("sodium_carbonate_solution", 0, 0, 1150, 293, 1800, 0.014, false, false, false, false, true, false, false);
    /** 氢氧化钠溶液 */
    DeferredHolder<FluidType, FluidType> SODIUM_HYDROXIDE_SOLUTION_TYPE = registerFluid("sodium_hydroxide_solution", 0, 0, 1350, 293, 5000, 0.014, false, false, false, false, true, false, false);
    /** 饱和氯化钠溶液 */
    DeferredHolder<FluidType, FluidType> SATURATED_SODIUM_CHLORIDE_SOLUTION_TYPE = registerFluid("saturated_sodium_chloride_solution", 0, 0, 1200, 293, 1900, 0.014, false, false, false, false, true, false, false);
    /** 过氧化钠-氢氧化钠混合液 */
    DeferredHolder<FluidType, FluidType> SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_TYPE = registerFluid("sodium_peroxide_sodium_hydroxide_mixed_solution", 0, 0, 1400, 293, 8000, 0.014, false, false, false, false, true, false, false);
    /** 氯化镁溶液 */
    DeferredHolder<FluidType, FluidType> MAGNESIUM_CHLORIDE_SOLUTION_TYPE = registerFluid("magnesium_chloride_solution", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 液态白磷 */
    DeferredHolder<FluidType, FluidType> LIQUID_WHITE_PHOSPHORUS_TYPE = registerFluid("liquid_white_phosphorus", 0, 0, 1820, 317, 600, 0.014, false, false, false, false, true, false, false);
    /** 硫酸 */
    DeferredHolder<FluidType, FluidType> SULFURIC_ACID_TYPE = registerFluid("sulfuric_acid", 0, 0, 1840, 293, 25000, 0.014, false, false, false, false, true, false, false);
    /** 稀硫酸 */
    DeferredHolder<FluidType, FluidType> DILUTE_SULFURIC_ACID_TYPE = registerFluid("dilute_sulfuric_acid", 0, 0, 1060, 293, 1300, 0.014, false, false, false, false, true, false, false);
    /** 浓硫酸 */
    DeferredHolder<FluidType, FluidType> CONCENTRATED_SULFURIC_ACID_TYPE = registerFluid("concentrated_sulfuric_acid", 0, 0, 1840, 293, 25000, 0.014, false, false, false, false, true, false, false);
    /** 三氯氢硅 */
    DeferredHolder<FluidType, FluidType> TRICHLOROSILANE_TYPE = registerFluid("trichlorosilane", 0, 0, 1342, 293, 350, 0.014, false, false, false, false, true, false, false);
    /** 磷酸 */
    DeferredHolder<FluidType, FluidType> PHOSPHORIC_ACID_TYPE = registerFluid("phosphoric_acid", 0, 0, 1685, 293, 22000, 0.014, false, false, false, false, true, false, false);
    /** 液态二氧化硫 */
    DeferredHolder<FluidType, FluidType> SULFUR_DIOXIDE_TYPE = registerFluid("sulfur_dioxide", 0, 0, 1460, 263, 430, 0.014, false, false, false, false, true, false, false);
    /** 液态三氧化硫 */
    DeferredHolder<FluidType, FluidType> SULFUR_TRIOXIDE_TYPE = registerFluid("sulfur_trioxide", 0, 0, 1920, 318, 1400, 0.014, false, false, false, false, true, false, false);
    /** 氯化钾溶液 */
    DeferredHolder<FluidType, FluidType> POTASSIUM_CHLORIDE_SOLUTION_TYPE = registerFluid("potassium_chloride_solution", 0, 0, 1150, 293, 1600, 0.014, false, false, false, false, true, false, false);
    /** 四氯化钛溶液 */
    DeferredHolder<FluidType, FluidType> TITANIUM_TETRACHLORIDE_SOLUTION_TYPE = registerFluid("titanium_tetrachloride_solution", 0, 0, 1400, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 铬酸钠溶液 */
    DeferredHolder<FluidType, FluidType> SODIUM_CHROMATE_SOLUTION_TYPE = registerFluid("sodium_chromate_solution", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 硫酸锰溶液 */
    DeferredHolder<FluidType, FluidType> MANGANESE_SULFATE_SOLUTION_TYPE = registerFluid("manganese_sulfate_solution", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 硫酸钴溶液 */
    DeferredHolder<FluidType, FluidType> COBALTOUS_SULFATE_SOLUTION_TYPE = registerFluid("cobaltous_sulfate_solution", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 氢氧化镓溶液 */
    DeferredHolder<FluidType, FluidType> GALLIUM_HYDROXIDE_SOLUTION_TYPE = registerFluid("gallium_hydroxide_solution", 0, 0, 1100, 293, 1500, 0.014, false, false, false, false, true, false, false);
    /** 四氯化锗 */
    DeferredHolder<FluidType, FluidType> GERMANIUM_TETRACHLORIDE_TYPE = registerFluid("germanium_tetrachloride", 0, 0, 1880, 293, 1000, 0.014, false, false, false, false, true, false, false);
    /** 亚硒酸溶液 */
    DeferredHolder<FluidType, FluidType> SELENIOUS_ACID_SOLUTION_TYPE = registerFluid("selenious_acid_solution", 0, 0, 1100, 293, 1500, 0.014, false, false, false, false, true, false, false);
    /** 氢溴酸 */
    DeferredHolder<FluidType, FluidType> HYDROBROMIC_ACID_TYPE = registerFluid("hydrobromic_acid", 0, 0, 1490, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 溴苯 */
    DeferredHolder<FluidType, FluidType> BROMOBENZENE_TYPE = registerFluid("bromobenzene", 0, 0, 1495, 293, 1200, 0.014, false, false, false, false, true, false, false);
    /** 四氯化锆 */
    DeferredHolder<FluidType, FluidType> ZIRCONIUM_TETRACHLORIDE_TYPE = registerFluid("zirconium_tetrachloride", 0, 0, 2800, 293, 1500, 0.014, false, false, false, false, true, false, false);
    /** 氟氧铌酸 */
    DeferredHolder<FluidType, FluidType> FLUORONIOBIC_ACID_TYPE = registerFluid("fluoroniobic_acid", 0, 0, 1300, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 含铌溶液 */
    DeferredHolder<FluidType, FluidType> NIOBIUM_CONTAINING_SOLUTION_TYPE = registerFluid("niobium_containing_solution", 0, 0, 1300, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 氯钯酸 */
    DeferredHolder<FluidType, FluidType> CHLOROPALLADIC_ACID_TYPE = registerFluid("chloropalladic_acid", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 富镧有机相 */
    DeferredHolder<FluidType, FluidType> LANTHANUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("lanthanum_rich_organic_phase", 0, 0, 840, 293, 2800, 0.014, false, false, false, false, true, false, false);
    /** 富铈有机相 */
    DeferredHolder<FluidType, FluidType> CERIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("cerium_rich_organic_phase", 0, 0, 850, 293, 2900, 0.014, false, false, false, false, true, false, false);
    /** 富镨有机相 */
    DeferredHolder<FluidType, FluidType> PRASEODYMIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("praseodymium_rich_organic_phase", 0, 0, 860, 293, 3000, 0.014, false, false, false, false, true, false, false);
    /** 富钕有机相 */
    DeferredHolder<FluidType, FluidType> NEODYMIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("neodymium_rich_organic_phase", 0, 0, 870, 293, 3100, 0.014, false, false, false, false, true, false, false);
    /** 富钐有机相 */
    DeferredHolder<FluidType, FluidType> SAMARIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("samarium_rich_organic_phase", 0, 0, 875, 293, 3200, 0.014, false, false, false, false, true, false, false);
    /** 富铕有机相 */
    DeferredHolder<FluidType, FluidType> EUROPIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("europium_rich_organic_phase", 0, 0, 880, 293, 3300, 0.014, false, false, false, false, true, false, false);
    /** 富钆有机相 */
    DeferredHolder<FluidType, FluidType> GADOLINIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("gadolinium_rich_organic_phase", 0, 0, 885, 293, 3400, 0.014, false, false, false, false, true, false, false);
    /** 富铽有机相 */
    DeferredHolder<FluidType, FluidType> TERBIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("terbium_rich_organic_phase", 0, 0, 890, 293, 3500, 0.014, false, false, false, false, true, false, false);
    /** 富镝有机相 */
    DeferredHolder<FluidType, FluidType> DYSPROSIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("dysprosium_rich_organic_phase", 0, 0, 895, 293, 3600, 0.014, false, false, false, false, true, false, false);
    /** 富钬有机相 */
    DeferredHolder<FluidType, FluidType> HOLMIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("holmium_rich_organic_phase", 0, 0, 900, 293, 3700, 0.014, false, false, false, false, true, false, false);
    /** 富铒有机相 */
    DeferredHolder<FluidType, FluidType> ERBIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("erbium_rich_organic_phase", 0, 0, 905, 293, 3800, 0.014, false, false, false, false, true, false, false);
    /** 富铥有机相 */
    DeferredHolder<FluidType, FluidType> THULIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("thulium_rich_organic_phase", 0, 0, 910, 293, 3900, 0.014, false, false, false, false, true, false, false);
    /** 富镱有机相 */
    DeferredHolder<FluidType, FluidType> YTTERBIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("ytterbium_rich_organic_phase", 0, 0, 915, 293, 4000, 0.014, false, false, false, false, true, false, false);
    /** 富镥有机相 */
    DeferredHolder<FluidType, FluidType> LUTETIUM_RICH_ORGANIC_PHASE_TYPE = registerFluid("lutetium_rich_organic_phase", 0, 0, 920, 293, 4200, 0.014, false, false, false, false, true, false, false);
    /** 四氯化铪 */
    DeferredHolder<FluidType, FluidType> HAFNIUM_TETRACHLORIDE_TYPE = registerFluid("hafnium_tetrachloride", 0, 0, 2800, 293, 1500, 0.014, false, false, false, false, true, false, false);
    /** 氟氧钽酸 */
    DeferredHolder<FluidType, FluidType> FLUOROTANTALIC_ACID_TYPE = registerFluid("fluorotantalic_acid", 0, 0, 1300, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 含钽溶液 */
    DeferredHolder<FluidType, FluidType> TANTALUM_CONTAINING_SOLUTION_TYPE = registerFluid("tantalum_containing_solution", 0, 0, 1300, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 钨酸铵溶液 */
    DeferredHolder<FluidType, FluidType> AMMONIUM_TUNGSTATE_SOLUTION_TYPE = registerFluid("ammonium_tungstate_solution", 0, 0, 1300, 293, 2500, 0.014, false, false, false, false, true, false, false);
    /** 氯铂酸 */
    DeferredHolder<FluidType, FluidType> CHLOROPLATINIC_ACID_TYPE = registerFluid("chloroplatinic_acid", 0, 0, 1300, 293, 2500, 0.014, false, false, false, false, true, false, false);
    /** 液态汞 */
    DeferredHolder<FluidType, FluidType> LIQUID_MERCURY_TYPE = registerFluid("liquid_mercury", 0, 0, 13530, 234, 1500, 0.014, false, false, false, false, true, false, false);
    /** 硫酸铊溶液 */
    DeferredHolder<FluidType, FluidType> THALLIUM_SULFATE_SOLUTION_TYPE = registerFluid("thallium_sulfate_solution", 0, 0, 1300, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 砹化银溶液 */
    DeferredHolder<FluidType, FluidType> SILVER_ASTATIDE_SOLUTION_TYPE = registerFluid("silver_astatide_solution", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 溴化镭溶液 */
    DeferredHolder<FluidType, FluidType> RADIUM_BROMIDE_SOLUTION_TYPE = registerFluid("radium_bromide_solution", 0, 0, 1300, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 铀滤液 */
    DeferredHolder<FluidType, FluidType> URANIUM_FILTRATE_TYPE = registerFluid("uranium_filtrate", 0, 0, 1200, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 铀-238溶液 */
    DeferredHolder<FluidType, FluidType> URANIUM_238_SOLUTION_TYPE = registerFluid("uranium_238_solution", 0, 0, 1300, 293, 2500, 0.014, false, false, false, false, true, false, false);
    /** 硝酸锔 */
    DeferredHolder<FluidType, FluidType> CURIUM_NITRATE_TYPE = registerFluid("curium_nitrate", 0, 0, 1450, 293, 3500, 0.014, false, false, false, false, true, false, false);
    /** 硝酸锫 */
    DeferredHolder<FluidType, FluidType> BERKELIUM_NITRATE_TYPE = registerFluid("berkelium_nitrate", 0, 0, 1460, 293, 3600, 0.014, false, false, false, false, true, false, false);
    /** 硝酸锎 */
    DeferredHolder<FluidType, FluidType> CALIFORNIUM_NITRATE_TYPE = registerFluid("californium_nitrate", 0, 0, 1470, 293, 3700, 0.014, false, false, false, false, true, false, false);
    /** 硝酸锿 */
    DeferredHolder<FluidType, FluidType> EINSTEINIUM_NITRATE_TYPE = registerFluid("einsteinium_nitrate", 0, 0, 1480, 293, 3800, 0.014, false, false, false, false, true, false, false);
    /** 硝酸镄 */
    DeferredHolder<FluidType, FluidType> FERMIUM_NITRATE_TYPE = registerFluid("fermium_nitrate", 0, 0, 1490, 293, 3900, 0.014, false, false, false, false, true, false, false);
    /** 硝酸钔 */
    DeferredHolder<FluidType, FluidType> MENDELEVIUM_NITRATE_TYPE = registerFluid("mendelevium_nitrate", 0, 0, 1500, 293, 4000, 0.014, false, false, false, false, true, false, false);
    /** 硝酸锘 */
    DeferredHolder<FluidType, FluidType> NOBELIUM_NITRATE_TYPE = registerFluid("nobelium_nitrate", 0, 0, 1510, 293, 4100, 0.014, false, false, false, false, true, false, false);
    /** 硝酸铹 */
    DeferredHolder<FluidType, FluidType> LAWRENCIUM_NITRATE_TYPE = registerFluid("lawrencium_nitrate", 0, 0, 1520, 293, 4200, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𬬻 */
    DeferredHolder<FluidType, FluidType> RUTHERFORDIUM_NITRATE_TYPE = registerFluid("rutherfordium_nitrate", 0, 0, 1530, 293, 4300, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𬭊 */
    DeferredHolder<FluidType, FluidType> DUBNIUM_NITRATE_TYPE = registerFluid("dubnium_nitrate", 0, 0, 1540, 293, 4400, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𬭳 */
    DeferredHolder<FluidType, FluidType> SEABORGIUM_NITRATE_TYPE = registerFluid("seaborgium_nitrate", 0, 0, 1550, 293, 4500, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𬭛 */
    DeferredHolder<FluidType, FluidType> BOHRIUM_NITRATE_TYPE = registerFluid("bohrium_nitrate", 0, 0, 1560, 293, 4600, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𬭶 */
    DeferredHolder<FluidType, FluidType> HASSIUM_NITRATE_TYPE = registerFluid("hassium_nitrate", 0, 0, 1570, 293, 4700, 0.014, false, false, false, false, true, false, false);
    /** 硝酸鿏 */
    DeferredHolder<FluidType, FluidType> MEITNERIUM_NITRATE_TYPE = registerFluid("meitnerium_nitrate", 0, 0, 1580, 293, 4800, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𫟼 */
    DeferredHolder<FluidType, FluidType> DARMSTADTIUM_NITRATE_TYPE = registerFluid("darmstadtium_nitrate", 0, 0, 1590, 293, 4900, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𬬭 */
    DeferredHolder<FluidType, FluidType> ROENTGENIUM_NITRATE_TYPE = registerFluid("roentgenium_nitrate", 0, 0, 1600, 293, 5000, 0.014, false, false, false, false, true, false, false);
    /** 硝酸鿔 */
    DeferredHolder<FluidType, FluidType> COPERNICIUM_NITRATE_TYPE = registerFluid("copernicium_nitrate", 0, 0, 1610, 293, 5100, 0.014, false, false, false, false, true, false, false);
    /** 硝酸鿭 */
    DeferredHolder<FluidType, FluidType> NIHONIUM_NITRATE_TYPE = registerFluid("nihonium_nitrate", 0, 0, 1620, 293, 5200, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𫓧 */
    DeferredHolder<FluidType, FluidType> FLEROVIUM_NITRATE_TYPE = registerFluid("flerovium_nitrate", 0, 0, 1630, 293, 5300, 0.014, false, false, false, false, true, false, false);
    /** 硝酸镆 */
    DeferredHolder<FluidType, FluidType> MOSCOVIUM_NITRATE_TYPE = registerFluid("moscovium_nitrate", 0, 0, 1640, 293, 5400, 0.014, false, false, false, false, true, false, false);
    /** 硝酸𫟷 */
    DeferredHolder<FluidType, FluidType> LIVERMORIUM_NITRATE_TYPE = registerFluid("livermorium_nitrate", 0, 0, 1650, 293, 5500, 0.014, false, false, false, false, true, false, false);
    /** 硝酸鿬 */
    DeferredHolder<FluidType, FluidType> TENNESSINE_NITRATE_TYPE = registerFluid("tennessine_nitrate", 0, 0, 1660, 293, 5600, 0.014, false, false, false, false, true, false, false);
    /** 硝酸鿫 */
    DeferredHolder<FluidType, FluidType> OGANESSON_NITRATE_TYPE = registerFluid("oganesson_nitrate", 0, 0, 1670, 293, 5700, 0.014, false, false, false, false, true, false, false);
    /** 硝酸鑨 */
    DeferredHolder<FluidType, FluidType> LONGIUM_NITRATE_TYPE = registerFluid("longium_nitrate", 0, 0, 1680, 293, 5800, 0.014, false, false, false, false, true, false, false);
    /** 硝酸镾 */
    DeferredHolder<FluidType, FluidType> MYSTERIUM_NITRATE_TYPE = registerFluid("mysterium_nitrate", 0, 0, 1690, 293, 5900, 0.014, false, false, false, false, true, false, false);
    /** 液氨 */
    DeferredHolder<FluidType, FluidType> LIQUEFIED_AMMONIA_TYPE = registerFluid("liquefied_ammonia", 0, 0, 682, 240, 250, 0.014, false, false, false, false, true, false, false);
    /** 氨水 */
    DeferredHolder<FluidType, FluidType> AMMONIA_WATER_TYPE = registerFluid("ammonia_water", 0, 0, 910, 293, 1200, 0.014, false, false, false, false, false, false, false);
    /** 硝酸 */
    DeferredHolder<FluidType, FluidType> NITRIC_ACID_TYPE = registerFluid("nitric_acid", 0, 0, 1410, 293, 1600, 0.014, false, false, false, false, true, false, false);
    /** 稀硝酸 */
    DeferredHolder<FluidType, FluidType> DILUTE_NITRIC_ACID_TYPE = registerFluid("dilute_nitric_acid", 0, 0, 1050, 293, 1200, 0.014, false, false, false, false, true, false, false);
    /** 浓硝酸 */
    DeferredHolder<FluidType, FluidType> CONCENTRATED_NITRIC_ACID_TYPE = registerFluid("concentrated_nitric_acid", 0, 0, 1510, 293, 2000, 0.014, false, false, false, false, true, false, false);
    /** 王水 */
    DeferredHolder<FluidType, FluidType> AQUA_REGIA_TYPE = registerFluid("aqua_regia", 0, 0, 1200, 293, 1800, 0.014, false, false, false, false, true, false, false);
    /** 乙二醇 */
    DeferredHolder<FluidType, FluidType> ETHYLENE_GLYCOL_TYPE = registerFluid("ethylene_glycol", 0, 0, 1113, 293, 16000, 0.014, false, false, false, false, true, false, false);
    /** 酒精(100%) */
    DeferredHolder<FluidType, FluidType> ALCOHOL_TYPE = registerFluid("alcohol", 0, 0, 789, 293, 1200, 0.014, false, false, false, false, true, false, false);
    /** 酒精(95%) */
    DeferredHolder<FluidType, FluidType> ALCOHOL_95_TYPE = registerFluid("alcohol_95", 0, 0, 806, 293, 1400, 0.014, false, false, false, false, true, false, false);
    /** 酒精(75%) */
    DeferredHolder<FluidType, FluidType> ALCOHOL_75_TYPE = registerFluid("alcohol_75", 0, 0, 866, 293, 2200, 0.014, false, false, false, false, true, false, false);
    /** 甲苯 */
    DeferredHolder<FluidType, FluidType> METHYLBENZENE_TYPE = registerFluid("methylbenzene", 0, 0, 867, 293, 590, 0.014, false, false, false, false, true, false, false);
    /** 二甲苯 */
    DeferredHolder<FluidType, FluidType> XYLENES_TYPE = registerFluid("xylenes", 0, 0, 864, 293, 800, 0.014, false, false, false, false, true, false, false);
    /** 苯 */
    DeferredHolder<FluidType, FluidType> BENZENE_TYPE = registerFluid("benzene", 0, 0, 876, 293, 650, 0.014, false, false, false, false, true, false, false);
    /** 苯乙烯 */
    DeferredHolder<FluidType, FluidType> STYRENE_TYPE = registerFluid("styrene", 0, 0, 909, 293, 750, 0.014, false, false, false, false, true, false, false);
    /** 汽油 */
    DeferredHolder<FluidType, FluidType> GASOLINE_TYPE = registerFluid("gasoline", 0, 0, 740, 293, 600, 0.014, false, false, false, false, true, false, false);
    /** 石脑油 */
    DeferredHolder<FluidType, FluidType> NAPHTHA_TYPE = registerFluid("naphtha", 0, 0, 700, 293, 500, 0.014, false, false, false, false, true, false, false);
    /** 煤油 */
    DeferredHolder<FluidType, FluidType> KEROSENE_TYPE = registerFluid("kerosene", 0, 0, 800, 293, 1600, 0.014, false, false, false, false, true, false, false);
    /** 柴油 */
    DeferredHolder<FluidType, FluidType> DIESEL_OIL_TYPE = registerFluid("diesel_oil", 0, 0, 850, 293, 3000, 0.014, false, false, false, false, true, false, false);
    /** 重油 */
    DeferredHolder<FluidType, FluidType> HEAVY_FUEL_OIL_TYPE = registerFluid("heavy_fuel_oil", 0, 0, 950, 293, 300000, 0.014, false, false, false, false, true, false, false);
    /** 润滑油 */
    DeferredHolder<FluidType, FluidType> LUBRICATING_OIL_TYPE = registerFluid("lubricating_oil", 0, 0, 870, 293, 150000, 0.014, false, false, false, false, true, false, false);
    /** 液化天然气 */
    DeferredHolder<FluidType, FluidType> LIQUEFIED_NATURAL_GAS_TYPE = registerFluid("liquefied_natural_gas", 0, 0, 450, 111, 150, 0.014, false, false, false, false, true, false, false);
    /** 萃取剂(t-BAMBP) */
    DeferredHolder<FluidType, FluidType> T_BAMBP_TYPE = registerFluid("t_bambp", 0, 0, 930, 293, 4000, 0.014, false, false, false, false, true, false, false);
    /** 蒸馏水 */
    DeferredHolder<FluidType, FluidType> DISTILLED_WATER_TYPE = registerFluid("distilled_water", 0, 0, 1000, 293, 1000, 0.014, false, false, false, false, true, false, false);
    /** 液态络合剂 */
    DeferredHolder<FluidType, FluidType> LIQUID_CHELATING_AGENT_TYPE = registerFluid("liquid_chelating_agent", 0, 0, 1050, 293, 5000, 0.014, false, false, false, false, true, false, false);
    /** 冷却液 */
    DeferredHolder<FluidType, FluidType> COOLANT_TYPE = registerFluid("coolant", 0, 0, 1070, 293, 3000, 0.014, false, false, false, false, true, false, false);
    /** 苯甲醚 */
    DeferredHolder<FluidType, FluidType> ANISOLE_TYPE = registerFluid("anisole", 0, 0, 995, 293, 1100, 0.014, false, false, false, false, true, false, false);
    /** 去离子水 */
    DeferredHolder<FluidType, FluidType> DEIONIZED_WATER_TYPE = registerFluid("deionized_water", 0, 0, 1000, 293, 1000, 0.014, false, false, false, false, true, false, false);
    /** 甲基异丁基酮 */
    DeferredHolder<FluidType, FluidType> METHYL_ISOBUTYL_KETONE_TYPE = registerFluid("methyl_isobutyl_ketone", 0, 0, 800, 293, 580, 0.014, false, false, false, false, true, false, false);
    /** 丙酮 */
    DeferredHolder<FluidType, FluidType> ACETONE_TYPE = registerFluid("acetone", 0, 0, 784, 293, 320, 0.014, false, false, false, false, true, false, false);
    /** 磷酸三丁酯 */
    DeferredHolder<FluidType, FluidType> TRIBUTYL_PHOSPHATE_TYPE = registerFluid("tributyl_phosphate", 0, 0, 973, 293, 3400, 0.014, false, false, false, false, true, false, false);
    /** 乙基己基磷酸单-2-乙基己酯 */
    DeferredHolder<FluidType, FluidType> P507_TYPE = registerFluid("p507", 0, 0, 950, 293, 5000, 0.014, false, false, false, false, true, false, false);
    /** 高放废液 */
    DeferredHolder<FluidType, FluidType> HIGH_LEVEL_LIQUID_WASTE_TYPE = registerFluid("high_level_liquid_waste", 0, 0, 1300, 353, 10000, 0.014, false, false, false, false, true, false, false);

    // ==================== 材料液体 ====================
    /** 重氧水 */
    DeferredHolder<FluidType, FluidType> HEAVY_OXYGEN_WATER_TYPE = registerFluid("heavy_oxygen_water", 0, 0, 1110, 293, 1300, 0.014, false, false, false, false, false, false, false);
    /** 海水 */
    DeferredHolder<FluidType, FluidType> SEAWATER_TYPE = registerFluid("seawater", 0, 0, 1025, 293, 1100, 0.014, false, false, false, false, false, false, false);
    /** 盐水 */
    DeferredHolder<FluidType, FluidType> BRINE_TYPE = registerFluid("brine", 0, 0, 1200, 293, 1600, 0.014, false, false, false, false, false, false, false);
    /** 液化空气 */
    DeferredHolder<FluidType, FluidType> LIQUID_AIR_TYPE = registerFluid("liquid_air", 0, 0, 870, 80, 200, 0.014, false, false, false, false, false, false, false);
    /** 核废料 */
    DeferredHolder<FluidType, FluidType> NUCLEAR_WASTE_TYPE = registerFluid("nuclear_waste", 0, 0, 1300, 353, 6000, 0.014, false, false, false, false, false, false, false);
    /** 石油 */
    DeferredHolder<FluidType, FluidType> PETROLEUM_TYPE = registerFluid("petroleum", 0, 0, 850, 293, 3000, 0.014, false, false, false, false, false, false, false);
    /** 液化石油气 */
    DeferredHolder<FluidType, FluidType> LIQUEFIED_PETROLEUM_GAS_TYPE = registerFluid("liquefied_petroleum_gas", 0, 0, 500, 231, 200, 0.014, false, false, false, false, false, false, false);
    /** 沥青 */
    DeferredHolder<FluidType, FluidType> ASPHALT_TYPE = registerFluid("asphalt", 0, 0, 1100, 373, 100000, 0.014, false, false, false, false, false, false, false);
    /** 液态乙烯 */
    DeferredHolder<FluidType, FluidType> LIQUID_ETHYLENE_TYPE = registerFluid("liquid_ethylene", 0, 0, 568, 169, 120, 0.014, false, false, false, false, false, false, false);
    /** 二氯乙烷 */
    DeferredHolder<FluidType, FluidType> DICHLOROETHANE_TYPE = registerFluid("dichloroethane", 0, 0, 1253, 293, 840, 0.014, false, false, false, false, false, false, false);
    /** 液态尘垢杂质 */
    DeferredHolder<FluidType, FluidType> LIQUID_GRIME_IMPURITIES_TYPE = registerFluid("liquid_grime_impurities", 0, 0, 1500, 293, 8000, 0.014, false, false, false, false, true, false, false);
}
