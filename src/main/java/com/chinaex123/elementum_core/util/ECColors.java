package com.chinaex123.elementum_core.util;

import java.util.HashMap;
import java.util.Map;

public class ECColors {

    /**
     * 雾色 + 雾距离。
     *
     * @param color    雾色
     * @param distance 雾完全遮住的距离
     */
    public record Fog(int color, float distance) {
    }

    // ==================== 120个元素 ====================
    /** 氢 */
    public static final Fog HYDROGEN_FOG = new Fog(0xE98BB4, 2.0f);
    /** 氦 */
    public static final Fog HELIUM_FOG = new Fog(0xF5B08F, 2.0f);
    /** 锂 */
    public static final Fog LITHIUM_FOG = new Fog(0xC9CBD0, 2.0f);
    /** 铍 */
    public static final Fog BERYLLIUM_FOG = new Fog(0xBDC1C6, 2.0f);
    /** 硼 */
    public static final Fog BORON_FOG = new Fog(0x35302B, 2.0f);
    /** 碳 */
    public static final Fog CARBON_FOG = new Fog(0x2A2C30, 2.0f);
    /** 氮 */
    public static final Fog NITROGEN_FOG = new Fog(0xE39A96, 2.0f);
    /** 氧 */
    public static final Fog OXYGEN_FOG = new Fog(0xCFE0F5, 2.0f);
    /** 氟 */
    public static final Fog FLUORINE_FOG = new Fog(0xE9E48F, 2.0f);
    /** 氖 */
    public static final Fog NEON_FOG = new Fog(0xE8452B, 2.0f);
    /** 钠 */
    public static final Fog SODIUM_FOG = new Fog(0xC8C8CD, 2.0f);
    /** 镁 */
    public static final Fog MAGNESIUM_FOG = new Fog(0xC4C6C9, 2.0f);
    /** 铝 */
    public static final Fog ALUMINUM_FOG = new Fog(0xC9CFD8, 2.0f);
    /** 硅 */
    public static final Fog SILICON_FOG = new Fog(0x74787E, 2.0f);
    /** 磷 */
    public static final Fog PHOSPHORUS_FOG = new Fog(0xDDD3A0, 2.0f);
    /** 硫 */
    public static final Fog SULFUR_FOG = new Fog(0xF2DA4C, 2.0f);
    /** 氯 */
    public static final Fog CHLORINE_FOG = new Fog(0xCFDD6E, 2.0f);
    /** 氩 */
    public static final Fog ARGON_FOG = new Fog(0x9C7BE6, 2.0f);
    /** 钾 */
    public static final Fog POTASSIUM_FOG = new Fog(0xC3C5CA, 2.0f);
    /** 钙 */
    public static final Fog CALCIUM_FOG = new Fog(0xC0C3C7, 2.0f);
    /** 钪 */
    public static final Fog SCANDIUM_FOG = new Fog(0xC6C8CB, 2.0f);
    /** 钛 */
    public static final Fog TITANIUM_FOG = new Fog(0xBABDC3, 2.0f);
    /** 钒 */
    public static final Fog VANADIUM_FOG = new Fog(0xABB0BA, 2.0f);
    /** 铬 */
    public static final Fog CHROMIUM_FOG = new Fog(0xC6CCD6, 2.0f);
    /** 锰 */
    public static final Fog MANGANESE_FOG = new Fog(0xB8B3B1, 2.0f);
    /** 铁 */
    public static final Fog IRON_FOG = new Fog(0x9C9EA4, 2.0f);
    /** 钴 */
    public static final Fog COBALT_FOG = new Fog(0xA9AEB9, 2.0f);
    /** 镍 */
    public static final Fog NICKEL_FOG = new Fog(0xB8B9B3, 2.0f);
    /** 铜 */
    public static final Fog COPPER_FOG = new Fog(0xC06F4B, 2.0f);
    /** 锌 */
    public static final Fog ZINC_FOG = new Fog(0xB5B9BF, 2.0f);
    /** 镓 */
    public static final Fog GALLIUM_FOG = new Fog(0xB5BCC7, 2.0f);
    /** 锗 */
    public static final Fog GERMANIUM_FOG = new Fog(0xA7ABB1, 2.0f);
    /** 砷 */
    public static final Fog ARSENIC_FOG = new Fog(0x777C7A, 2.0f);
    /** 硒 */
    public static final Fog SELENIUM_FOG = new Fog(0x82837E, 2.0f);
    /** 溴 */
    public static final Fog BROMINE_FOG = new Fog(0x8C2E1F, 2.0f);
    /** 氪 */
    public static final Fog KRYPTON_FOG = new Fog(0xC6C2E6, 2.0f);
    /** 铷 */
    public static final Fog RUBIDIUM_FOG = new Fog(0xC5C3C7, 2.0f);
    /** 锶 */
    public static final Fog STRONTIUM_FOG = new Fog(0xC7C4BD, 2.0f);
    /** 钇 */
    public static final Fog YTTRIUM_FOG = new Fog(0xC5C6C9, 2.0f);
    /** 锆 */
    public static final Fog ZIRCONIUM_FOG = new Fog(0xBABCBA, 2.0f);
    /** 铌 */
    public static final Fog NIOBIUM_FOG = new Fog(0xA1A6B0, 2.0f);
    /** 钼 */
    public static final Fog MOLYBDENUM_FOG = new Fog(0xA0A3A8, 2.0f);
    /** 锝 */
    public static final Fog TECHNETIUM_FOG = new Fog(0xA9ACB0, 2.0f);
    /** 钌 */
    public static final Fog RUTHENIUM_FOG = new Fog(0xB8B5AD, 2.0f);
    /** 铑 */
    public static final Fog RHODIUM_FOG = new Fog(0xC9C7C1, 2.0f);
    /** 钯 */
    public static final Fog PALLADIUM_FOG = new Fog(0xC5C4BF, 2.0f);
    /** 银 */
    public static final Fog SILVER_FOG = new Fog(0xD4D7DB, 2.0f);
    /** 镉 */
    public static final Fog CADMIUM_FOG = new Fog(0xB0B5BA, 2.0f);
    /** 铟 */
    public static final Fog INDIUM_FOG = new Fog(0xBFC2C7, 2.0f);
    /** 锡 */
    public static final Fog TIN_FOG = new Fog(0xC4C6C5, 2.0f);
    /** 锑 */
    public static final Fog ANTIMONY_FOG = new Fog(0xB3B6BB, 2.0f);
    /** 碲 */
    public static final Fog TELLURIUM_FOG = new Fog(0xAEB0B2, 2.0f);
    /** 碘 */
    public static final Fog IODINE_FOG = new Fog(0x542F66, 2.0f);
    /** 氙 */
    public static final Fog XENON_FOG = new Fog(0x7488F0, 2.0f);
    /** 铯 */
    public static final Fog CESIUM_FOG = new Fog(0xCEBC90, 2.0f);
    /** 钡 */
    public static final Fog BARIUM_FOG = new Fog(0xC4C2B9, 2.0f);
    /** 镧 */
    public static final Fog LANTHANUM_FOG = new Fog(0xC1C2BF, 2.0f);
    /** 铈 */
    public static final Fog CERIUM_FOG = new Fog(0xBFBEB9, 2.0f);
    /** 镨 */
    public static final Fog PRASEODYMIUM_FOG = new Fog(0xC1BEB3, 2.0f);
    /** 钕 */
    public static final Fog NEODYMIUM_FOG = new Fog(0xBFBCB5, 2.0f);
    /** 钷 */
    public static final Fog PROMETHIUM_FOG = new Fog(0xB9BBBD, 2.0f);
    /** 钐 */
    public static final Fog SAMARIUM_FOG = new Fog(0xBEBFBD, 2.0f);
    /** 铕 */
    public static final Fog EUROPIUM_FOG = new Fog(0xBCBDC1, 2.0f);
    /** 钆 */
    public static final Fog GADOLINIUM_FOG = new Fog(0xBDBEBC, 2.0f);
    /** 铽 */
    public static final Fog TERBIUM_FOG = new Fog(0xBABBB9, 2.0f);
    /** 镝 */
    public static final Fog DYSPROSIUM_FOG = new Fog(0xBDBDB7, 2.0f);
    /** 钬 */
    public static final Fog HOLMIUM_FOG = new Fog(0xBDBBB3, 2.0f);
    /** 铒 */
    public static final Fog ERBIUM_FOG = new Fog(0xBDB9B9, 2.0f);
    /** 铥 */
    public static final Fog THULIUM_FOG = new Fog(0xB9BAB8, 2.0f);
    /** 镱 */
    public static final Fog YTTERBIUM_FOG = new Fog(0xBEBFB9, 2.0f);
    /** 镥 */
    public static final Fog LUTETIUM_FOG = new Fog(0xC1C2BE, 2.0f);
    /** 铪 */
    public static final Fog HAFNIUM_FOG = new Fog(0xB5B7BA, 2.0f);
    /** 钽 */
    public static final Fog TANTALUM_FOG = new Fog(0x9DA4AF, 2.0f);
    /** 钨 */
    public static final Fog TUNGSTEN_FOG = new Fog(0x90939B, 2.0f);
    /** 铼 */
    public static final Fog RHENIUM_FOG = new Fog(0xA7A8AA, 2.0f);
    /** 锇 */
    public static final Fog OSMIUM_FOG = new Fog(0x8C96A4, 2.0f);
    /** 铱 */
    public static final Fog IRIDIUM_FOG = new Fog(0xBFBAAD, 2.0f);
    /** 铂 */
    public static final Fog PLATINUM_FOG = new Fog(0xC1BFB9, 2.0f);
    /** 金 */
    public static final Fog GOLD_FOG = new Fog(0xD2AC33, 2.0f);
    /** 汞 */
    public static final Fog MERCURY_FOG = new Fog(0xBAC0C8, 2.0f);
    /** 铊 */
    public static final Fog THALLIUM_FOG = new Fog(0xB4B8BE, 2.0f);
    /** 铅 */
    public static final Fog LEAD_FOG = new Fog(0x717988, 2.0f);
    /** 铋 */
    public static final Fog BISMUTH_FOG = new Fog(0xC6B4B9, 2.0f);
    /** 钋 */
    public static final Fog POLONIUM_FOG = new Fog(0xB0B1B3, 2.0f);
    /** 砹 */
    public static final Fog ASTATINE_FOG = new Fog(0x4B3B47, 2.0f);
    /** 氡 */
    public static final Fog RADON_FOG = new Fog(0xD14B3C, 2.0f);
    /** 钫 */
    public static final Fog FRANCIUM_FOG = new Fog(0xB0B2B6, 2.0f);
    /** 镭 */
    public static final Fog RADIUM_FOG = new Fog(0xC0BEB6, 2.0f);
    /** 锕 */
    public static final Fog ACTINIUM_FOG = new Fog(0xB8BCC2, 2.0f);
    /** 钍 */
    public static final Fog THORIUM_FOG = new Fog(0xB6B8B8, 2.0f);
    /** 镤 */
    public static final Fog PROTACTINIUM_FOG = new Fog(0xB0B2B4, 2.0f);
    /** 铀 */
    public static final Fog URANIUM_FOG = new Fog(0xA8A79E, 2.0f);
    /** 镎 */
    public static final Fog NEPTUNIUM_FOG = new Fog(0xA9ABAE, 2.0f);
    /** 钚 */
    public static final Fog PLUTONIUM_FOG = new Fog(0xA6A8AB, 2.0f);
    /** 镅 */
    public static final Fog AMERICIUM_FOG = new Fog(0xAFB1B5, 2.0f);
    /** 锔 */
    public static final Fog CURIUM_FOG = new Fog(0xB2B4B8, 2.0f);
    /** 锫 */
    public static final Fog BERKELIUM_FOG = new Fog(0xB4B6BA, 2.0f);
    /** 锎 */
    public static final Fog CALIFORNIUM_FOG = new Fog(0xB6B8BC, 2.0f);
    /** 锿 */
    public static final Fog EINSTEINIUM_FOG = new Fog(0xBEBFC8, 2.0f);
    /** 镄 */
    public static final Fog FERMIUM_FOG = new Fog(0xB2B4B6, 2.0f);
    /** 钔 */
    public static final Fog MENDELEVIUM_FOG = new Fog(0xB2B2B4, 2.0f);
    /** 锘 */
    public static final Fog NOBELIUM_FOG = new Fog(0xB4B4B6, 2.0f);
    /** 铹 */
    public static final Fog LAWRENCIUM_FOG = new Fog(0xB6B6B8, 2.0f);
    /** 𬬻 */
    public static final Fog RUTHERFORDIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 𬭊 */
    public static final Fog DUBNIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 𬭳 */
    public static final Fog SEABORGIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 𬭛 */
    public static final Fog BOHRIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 𬭶 */
    public static final Fog HASSIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 鿏 */
    public static final Fog MEITNERIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 𫟼 */
    public static final Fog DARMSTADTIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 𬬭 */
    public static final Fog ROENTGENIUM_FOG = new Fog(0xB9BABC, 2.0f);
    /** 鿔 */
    public static final Fog COPERNICIUM_FOG = new Fog(0xC0C4CC, 2.0f);
    /** 鿭 */
    public static final Fog NIHONIUM_FOG = new Fog(0xB8BABC, 2.0f);
    /** 𫓧 */
    public static final Fog FLEROVIUM_FOG = new Fog(0xB8BABC, 2.0f);
    /** 镆 */
    public static final Fog MOSCOVIUM_FOG = new Fog(0xB8BABC, 2.0f);
    /** 𫟷 */
    public static final Fog LIVERMORIUM_FOG = new Fog(0xB8BABC, 2.0f);
    /** 鿬 */
    public static final Fog TENNESSINE_FOG = new Fog(0x9FA0A6, 2.0f);
    /** 鿫 */
    public static final Fog OGANESSON_FOG = new Fog(0x8E8F96, 2.0f);
    /** 鑨 */
    public static final Fog LONGIUM_FOG = new Fog(0xCE3939, 2.0f);
    /** 镾 */
    public static final Fog MYSTERIUM_FOG = new Fog(0xDC7A2A, 2.0f);


    // ==================== 同位素气体 ====================
    /** 氘（氢-2） */
    public static final Fog HYDROGEN_2_FOG = new Fog(0xE98BB4, 2.0f);
    /** 氚（氢-3）*/
    public static final Fog HYDROGEN_3_FOG = new Fog(0xE98BB4, 2.0f);
    /** 氦-4 */
    public static final Fog HELIUM_4_FOG = new Fog(0xF5B08F, 2.0f);
    /** 氮-14 */
    public static final Fog NITROGEN_14_FOG = new Fog(0xC77FB8, 2.0f);
    /** 氮-15 */
    public static final Fog NITROGEN_15_FOG = new Fog(0xC77FB8, 2.0f);
    /** 氧-18（重氧） */
    public static final Fog OXYGEN_18_FOG = new Fog(0xA0BCDC, 2.0f);
    /** 氖-20 */
    public static final Fog NEON_20_FOG = new Fog(0xE8452B, 2.0f);
    /** 氩-40 */
    public static final Fog ARGON_40_FOG = new Fog(0x9C7BE6, 2.0f);
    /** 气态钛-48（四氟化钛） */
    public static final Fog TITANIUM_48_GAS_FOG = new Fog(0xE8E8EA, 2.0f);
    /** 气态钛-50（四氟化钛） */
    public static final Fog TITANIUM_50_GAS_FOG = new Fog(0xE8E8EA, 2.0f);
    /** 氪-84 */
    public static final Fog KRYPTON_84_FOG = new Fog(0xC6C2E6, 2.0f);
    /** 氙-132 */
    public static final Fog XENON_132_FOG = new Fog(0x7488F0, 2.0f);
    /** 氡-222 */
    public static final Fog RADON_222_FOG = new Fog(0xD14B3C, 2.0f);
    /** 鿔-285 */
    public static final Fog COPERNICIUM_285_GAS_FOG = new Fog(0xB8BCC4, 2.0f);
    /** 鿫-294 */
    public static final Fog OGANESSON_294_FOG = new Fog(0xE2E2E8, 2.0f);


    // ==================== 同位素流体 ====================
    /** 液态锂-7 */
    public static final Fog LIQUID_LITHIUM_7_FOG = new Fog(0xCACCC8, 2.0f);
    /** 溴-79 */
    public static final Fog BROMINE_79_FOG = new Fog(0xA62929, 2.0f);
    /** 液态锶-88 */
    public static final Fog LIQUID_STRONTIUM_88_FOG = new Fog(0xC6C8C4, 2.0f);
    /** 液态钼-98 */
    public static final Fog LIQUID_MOLYBDENUM_98_FOG = new Fog(0xB6BAC0, 2.0f);
    /** 液态钼-99 */
    public static final Fog LIQUID_MOLYBDENUM_99_FOG = new Fog(0xB6BAC0, 2.0f);
    /** 液态碲-129 */
    public static final Fog LIQUID_TELLURIUM_129_FOG = new Fog(0x3A332C, 2.0f);
    /** 铯-137 溶液 */
    public static final Fog CESIUM_137_SOLUTION_FOG = new Fog(0x7FBEE0, 2.0f);
    /** 液态金-197 */
    public static final Fog LIQUID_GOLD_197_FOG = new Fog(0xE0A82E, 2.0f);
    /** 汞-196 */
    public static final Fog HYDRARGYRUM_196_FOG = new Fog(0xC9CBD1, 2.0f);
    /** 汞-197 */
    public static final Fog HYDRARGYRUM_197_FOG = new Fog(0xC9CBD1, 2.0f);
    /** 汞-198 */
    public static final Fog HYDRARGYRUM_198_FOG = new Fog(0xC9CBD1, 2.0f);
    /** 液态铅-208 */
    public static final Fog LIQUID_LEAD_208_FOG = new Fog(0x9AA0A8, 2.0f);
    /** 液态铋-209 */
    public static final Fog LIQUID_BISMUTH_209_FOG = new Fog(0xC3BCC6, 2.0f);
    /** 液态镭-226 */
    public static final Fog LIQUID_RADIUM_226_FOG = new Fog(0x8FD4D8, 2.0f);
    /** 液态钍-230 */
    public static final Fog LIQUID_THORIUM_230_FOG = new Fog(0xC4C4C0, 2.0f);
    /** 液态铀-235 */
    public static final Fog LIQUID_URANIUM_235_FOG = new Fog(0xBFBCB0, 2.0f);
    /** 液态铀-238 */
    public static final Fog LIQUID_URANIUM_238_FOG = new Fog(0xBFBCB0, 2.0f);
    /** 液态钚-239 */
    public static final Fog LIQUID_PLUTONIUM_239_FOG = new Fog(0xBDB8AC, 2.0f);
    /** 液态钚-244 */
    public static final Fog LIQUID_PLUTONIUM_244_FOG = new Fog(0xBDB8AC, 2.0f);
    /** 液态镅-243 */
    public static final Fog LIQUID_AMERICIUM_243_FOG = new Fog(0xC2BCCC, 2.0f);
    /** 液态锔-244 */
    public static final Fog LIQUID_CURIUM_244_FOG = new Fog(0xC4B8D4, 2.0f);
    /** 液态锔-248 */
    public static final Fog LIQUID_CURIUM_248_FOG = new Fog(0xC4B8D4, 2.0f);
    /** 液态锫-249 */
    public static final Fog LIQUID_BERKELIUM_249_FOG = new Fog(0xC4B6D8, 2.0f);
    /** 液态锎-249 */
    public static final Fog LIQUID_CALIFORNIUM_249_FOG = new Fog(0xC2B4DA, 2.0f);
    /** 液态锎-252 */
    public static final Fog LIQUID_CALIFORNIUM_252_FOG = new Fog(0xBEB0E0, 2.0f);
    /** 液态锿-253 */
    public static final Fog LIQUID_EINSTEINIUM_253_FOG = new Fog(0xC0AEDE, 2.0f);
    /** 液态锿-254 */
    public static final Fog LIQUID_EINSTEINIUM_254_FOG = new Fog(0xC0AEDE, 2.0f);


    // ==================== 化合物流体 ====================
    /** 盐酸 */
    public static final Fog HYDROCHLORIC_ACID_FOG = new Fog(0xE6EDEA, 2.0f);
    /** 稀盐酸 */
    public static final Fog DILUTE_HYDROCHLORIC_ACID_FOG = new Fog(0xEDF2EE, 2.0f);
    /** 浓盐酸 */
    public static final Fog CONCENTRATED_HYDROCHLORIC_ACID_FOG = new Fog(0xE2EAE4, 2.0f);
    /** 过氧化氢 */
    public static final Fog HYDROGEN_PEROXIDE_FOG = new Fog(0xE8F0F2, 2.0f);
    /** 硫酸锂溶液 */
    public static final Fog LITHIUM_SULFATE_SOLUTION_FOG = new Fog(0xE4E8EC, 2.0f);
    /** 碳酸锂溶液 */
    public static final Fog LITHIUM_CARBONATE_SOLUTION_FOG = new Fog(0xE6EAEE, 2.0f);
    /** 氯化锂溶液 */
    public static final Fog LITHIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xE4E9EC, 2.0f);
    /** 硼酸溶液 */
    public static final Fog BORIC_ACID_SOLUTION_FOG = new Fog(0xEBF0F2, 2.0f);
    /** 氢氟酸 */
    public static final Fog HYDROFLUORIC_ACID_FOG = new Fog(0xE9EEEC, 2.0f);
    /** 碳酸钠溶液 */
    public static final Fog SODIUM_CARBONATE_SOLUTION_FOG = new Fog(0xE2E8E8, 2.0f);
    /** 氢氧化钠溶液 */
    public static final Fog SODIUM_HYDROXIDE_SOLUTION_FOG = new Fog(0xE0E6E4, 2.0f);
    /** 饱和氯化钠溶液 */
    public static final Fog SATURATED_SODIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xDFE6E8, 2.0f);
    /** 过氧化钠-氢氧化钠混合液 */
    public static final Fog SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_FOG = new Fog(0xDCE4E6, 2.0f);
    /** 氯化镁溶液 */
    public static final Fog MAGNESIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xE0E8EA, 2.0f);
    /** 液态白磷 */
    public static final Fog LIQUID_WHITE_PHOSPHORUS_FOG = new Fog(0xE8E0A0, 2.0f);
    /** 硫酸 */
    public static final Fog SULFURIC_ACID_FOG = new Fog(0xE8E6D8, 2.0f);
    /** 稀硫酸 */
    public static final Fog DILUTE_SULFURIC_ACID_FOG = new Fog(0xE9ECE6, 2.0f);
    /** 浓硫酸 */
    public static final Fog CONCENTRATED_SULFURIC_ACID_FOG = new Fog(0xE2DCC4, 2.0f);
    /** 液态二氧化硫 */
    public static final Fog SULFUR_DIOXIDE_FOG = new Fog(0xD8DCE0, 2.0f);
    /** 液态三氧化硫 */
    public static final Fog SULFUR_TRIOXIDE_FOG = new Fog(0xE4E6EA, 2.0f);
    /** 氯化钾溶液 */
    public static final Fog POTASSIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xE2E9EB, 2.0f);
    /** 四氯化钛溶液 */
    public static final Fog TITANIUM_TETRACHLORIDE_SOLUTION_FOG = new Fog(0xE8E6D6, 2.0f);
    /** 铬酸钠溶液 */
    public static final Fog SODIUM_CHROMATE_SOLUTION_FOG = new Fog(0xE8C43A, 2.0f);
    /** 硫酸锰溶液 */
    public static final Fog MANGANESE_SULFATE_SOLUTION_FOG = new Fog(0xD8A0A8, 2.0f);
    /** 硫酸钴溶液 */
    public static final Fog COBALTOUS_SULFATE_SOLUTION_FOG = new Fog(0xC0506E, 2.0f);
    /** 氢氧化镓溶液 */
    public static final Fog GALLIUM_HYDROXIDE_SOLUTION_FOG = new Fog(0xE4EAEC, 2.0f);
    /** 四氯化锗 */
    public static final Fog GERMANIUM_TETRACHLORIDE_FOG = new Fog(0xE6E8EA, 2.0f);
    /** 亚硒酸溶液 */
    public static final Fog SELENIOUS_ACID_SOLUTION_FOG = new Fog(0xE8EEDC, 2.0f);
    /** 氢溴酸 */
    public static final Fog HYDROBROMIC_ACID_FOG = new Fog(0xE0DCC8, 2.0f);
    /** 溴苯 */
    public static final Fog BROMOBENZENE_FOG = new Fog(0xD8D0B0, 2.0f);
    /** 四氯化锆 */
    public static final Fog ZIRCONIUM_TETRACHLORIDE_FOG = new Fog(0xEAEAEA, 2.0f);
    /** 氟氧铌酸 */
    public static final Fog FLUORONIOBIC_ACID_FOG = new Fog(0xE6E8EC, 2.0f);
    /** 含铌溶液 */
    public static final Fog NIOBIUM_CONTAINING_SOLUTION_FOG = new Fog(0xE2E6EA, 2.0f);
    /** 氯钯酸 */
    public static final Fog CHLOROPALLADIC_ACID_FOG = new Fog(0x8A4A2A, 2.0f);
    /** 富镧有机相 */
    public static final Fog LANTHANUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE8E2C0, 2.0f);
    /** 富铈有机相 */
    public static final Fog CERIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xEADCA8, 2.0f);
    /** 富镨有机相 */
    public static final Fog PRASEODYMIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE6DCA0, 2.0f);
    /** 富钕有机相 */
    public static final Fog NEODYMIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE2D898, 2.0f);
    /** 富钐有机相 */
    public static final Fog SAMARIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE0D490, 2.0f);
    /** 富铕有机相 */
    public static final Fog EUROPIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE8D4A0, 2.0f);
    /** 富钆有机相 */
    public static final Fog GADOLINIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE4D0A8, 2.0f);
    /** 富铽有机相 */
    public static final Fog TERBIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE0CCA8, 2.0f);
    /** 富镝有机相 */
    public static final Fog DYSPROSIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xDECAA0, 2.0f);
    /** 富钬有机相 */
    public static final Fog HOLMIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xDCC898, 2.0f);
    /** 富铒有机相 */
    public static final Fog ERBIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xDAC49A, 2.0f);
    /** 富铥有机相 */
    public static final Fog THULIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xD8C098, 2.0f);
    /** 富镱有机相 */
    public static final Fog YTTERBIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xD6BC96, 2.0f);
    /** 富镥有机相 */
    public static final Fog LUTETIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xD4B894, 2.0f);
    /** 四氯化铪 */
    public static final Fog HAFNIUM_TETRACHLORIDE_FOG = new Fog(0xEAEAEC, 2.0f);
    /** 氟氧钽酸 */
    public static final Fog FLUOROTANTALIC_ACID_FOG = new Fog(0xE6EAEC, 2.0f);
    /** 含钽溶液 */
    public static final Fog TANTALUM_CONTAINING_SOLUTION_FOG = new Fog(0xE2E8EC, 2.0f);
    /** 钨酸铵溶液 */
    public static final Fog AMMONIUM_TUNGSTATE_SOLUTION_FOG = new Fog(0xEAE8E0, 2.0f);
    /** 氯铂酸 */
    public static final Fog CHLOROPLATINIC_ACID_FOG = new Fog(0xD88A2A, 2.0f);
    /** 液态汞 */
    public static final Fog LIQUID_MERCURY_FOG = new Fog(0xC8CCD0, 2.0f);
    /** 硫酸铊溶液 */
    public static final Fog THALLIUM_SULFATE_SOLUTION_FOG = new Fog(0xE4E8E6, 2.0f);
    /** 砹化银溶液 */
    public static final Fog SILVER_ASTATIDE_SOLUTION_FOG = new Fog(0xDCDCE0, 2.0f);
    /** 溴化镭溶液 */
    public static final Fog RADIUM_BROMIDE_SOLUTION_FOG = new Fog(0xE4E2D8, 2.0f);
    /** 铀滤液 */
    public static final Fog URANIUM_FILTRATE_FOG = new Fog(0xD8DC9A, 2.0f);
    /** 铀-238溶液 */
    public static final Fog URANIUM_238_SOLUTION_FOG = new Fog(0xD4DC8E, 2.0f);
    /** 硝酸锔 */
    public static final Fog CURIUM_NITRATE_FOG = new Fog(0xE6DCC0, 2.0f);
    /** 硝酸锫 */
    public static final Fog BERKELIUM_NITRATE_FOG = new Fog(0xE4D8BA, 2.0f);
    /** 硝酸锎 */
    public static final Fog CALIFORNIUM_NITRATE_FOG = new Fog(0xE2D4B4, 2.0f);
    /** 硝酸锿 */
    public static final Fog EINSTEINIUM_NITRATE_FOG = new Fog(0xE0D0AE, 2.0f);
    /** 硝酸镄 */
    public static final Fog FERMIUM_NITRATE_FOG = new Fog(0xDECCA8, 2.0f);
    /** 硝酸钔 */
    public static final Fog MENDELEVIUM_NITRATE_FOG = new Fog(0xDCC8A2, 2.0f);
    /** 硝酸锘 */
    public static final Fog NOBELIUM_NITRATE_FOG = new Fog(0xDAC49C, 2.0f);
    /** 硝酸铹 */
    public static final Fog LAWRENCIUM_NITRATE_FOG = new Fog(0xD8C096, 2.0f);
    /** 硝酸𬬻 */
    public static final Fog RUTHERFORDIUM_NITRATE_FOG = new Fog(0xD6BC90, 2.0f);
    /** 硝酸𬭊 */
    public static final Fog DUBNIUM_NITRATE_FOG = new Fog(0xD4B88A, 2.0f);
    /** 硝酸𬭳 */
    public static final Fog SEABORGIUM_NITRATE_FOG = new Fog(0xD2B484, 2.0f);
    /** 硝酸𬭛 */
    public static final Fog BOHRIUM_NITRATE_FOG = new Fog(0xD0B07E, 2.0f);
    /** 硝酸𬭶 */
    public static final Fog HASSIUM_NITRATE_FOG = new Fog(0xCEAC78, 2.0f);
    /** 硝酸鿏 */
    public static final Fog MEITNERIUM_NITRATE_FOG = new Fog(0xCCA872, 2.0f);
    /** 硝酸𫟼 */
    public static final Fog DARMSTADTIUM_NITRATE_FOG = new Fog(0xCAA46C, 2.0f);
    /** 硝酸𬬭 */
    public static final Fog ROENTGENIUM_NITRATE_FOG = new Fog(0xC8A066, 2.0f);
    /** 硝酸鿔 */
    public static final Fog COPERNICIUM_NITRATE_FOG = new Fog(0xC69C60, 2.0f);
    /** 硝酸鿭 */
    public static final Fog NIHONIUM_NITRATE_FOG = new Fog(0xC4985A, 2.0f);
    /** 硝酸𫓧 */
    public static final Fog FLEROVIUM_NITRATE_FOG = new Fog(0xC29454, 2.0f);
    /** 硝酸镆 */
    public static final Fog MOSCOVIUM_NITRATE_FOG = new Fog(0xC0904E, 2.0f);
    /** 硝酸𫟷 */
    public static final Fog LIVERMORIUM_NITRATE_FOG = new Fog(0xBE8C48, 2.0f);
    /** 硝酸鿬 */
    public static final Fog TENNESSINE_NITRATE_FOG = new Fog(0xBC8842, 2.0f);
    /** 硝酸鿫 */
    public static final Fog OGANESSON_NITRATE_FOG = new Fog(0xBA843C, 2.0f);
    /** 硝酸鑨 */
    public static final Fog LONGIUM_NITRATE_FOG = new Fog(0xB88036, 2.0f);
    /** 硝酸镾 */
    public static final Fog MYSTERIUM_NITRATE_FOG = new Fog(0xB67C30, 2.0f);
    /** 液氨 */
    public static final Fog LIQUEFIED_AMMONIA_FOG = new Fog(0xC8E0E8, 2.0f);
    /** 硝酸 */
    public static final Fog NITRIC_ACID_FOG = new Fog(0xE8EAB8, 2.0f);
    /** 稀硝酸 */
    public static final Fog DILUTE_NITRIC_ACID_FOG = new Fog(0xEDEFD8, 2.0f);
    /** 浓硝酸 */
    public static final Fog CONCENTRATED_NITRIC_ACID_FOG = new Fog(0xE4E2A0, 2.0f);
    /** 王水 */
    public static final Fog AQUA_REGIA_FOG = new Fog(0xD8A22A, 2.0f);
    /** 环氧乙烷 */
    public static final Fog ETHYLENE_OXIDE_FOG = new Fog(0xDCE4E8, 2.0f);
    /** 乙二醇 */
    public static final Fog ETHYLENE_GLYCOL_FOG = new Fog(0xE6EAEC, 2.0f);
    /** 酒精(100%) */
    public static final Fog ALCOHOL_FOG = new Fog(0xEDF1F3, 2.0f);
    /** 酒精(95%) */
    public static final Fog ALCOHOL_95_FOG = new Fog(0xEFF2F4, 2.0f);
    /** 酒精(75%) */
    public static final Fog ALCOHOL_75_FOG = new Fog(0xF2F4F6, 2.0f);
    /** 甲苯 */
    public static final Fog METHYLBENZENE_FOG = new Fog(0xDCE4E8, 2.0f);
    /** 二甲苯 */
    public static final Fog XYLENES_FOG = new Fog(0xDCE4EA, 2.0f);
    /** 苯 */
    public static final Fog BENZENE_FOG = new Fog(0xDEE6EA, 2.0f);
    /** 苯乙烯 */
    public static final Fog STYRENE_FOG = new Fog(0xE0E6E8, 2.0f);
    /** 汽油 */
    public static final Fog GASOLINE_FOG = new Fog(0xE8E2C0, 2.0f);
    /** 石脑油 */
    public static final Fog NAPHTHA_FOG = new Fog(0xEAE4C8, 2.0f);
    /** 煤油 */
    public static final Fog KEROSENE_FOG = new Fog(0xE4D89A, 2.0f);
    /** 柴油 */
    public static final Fog DIESEL_OIL_FOG = new Fog(0xD8B44A, 2.0f);
    /** 重油 */
    public static final Fog HEAVY_FUEL_OIL_FOG = new Fog(0x4A3A28, 2.0f);
    /** 润滑油 */
    public static final Fog LUBRICATING_OIL_FOG = new Fog(0xC8A24A, 2.0f);
    /** 液化天然气 */
    public static final Fog LIQUEFIED_NATURAL_GAS_FOG = new Fog(0xC0DCE8, 2.0f);
    /** 萃取剂(t-BAMBP) */
    public static final Fog T_BAMBP_FOG = new Fog(0xE2DCB8, 2.0f);
    /** 蒸馏水 */
    public static final Fog DISTILLED_WATER_FOG = new Fog(0xDCE8F0, 2.0f);
    /** 液态络合剂 */
    public static final Fog LIQUID_CHELATING_AGENT_FOG = new Fog(0xE4E8E4, 2.0f);
    /** 冷却液 */
    public static final Fog COOLANT_FOG = new Fog(0x9AD0C0, 2.0f);
    /** 苯甲醚 */
    public static final Fog ANISOLE_FOG = new Fog(0xE6E8DC, 2.0f);
    /** 去离子水 */
    public static final Fog DEIONIZED_WATER_FOG = new Fog(0xD8E6F0, 2.0f);
    /** 甲基异丁基酮 */
    public static final Fog METHYL_ISOBUTYL_KETONE_FOG = new Fog(0xE0E8EA, 2.0f);
    /** 丙酮 */
    public static final Fog ACETONE_FOG = new Fog(0xE2EAEC, 2.0f);
    /** 磷酸三丁酯 */
    public static final Fog TRIBUTYL_PHOSPHATE_FOG = new Fog(0xE8E6D0, 2.0f);
    /** 氯化稀土 */
    /** 乙基己基磷酸单-2-乙基己酯 */
    public static final Fog P507_FOG = new Fog(0xE6E0BC, 2.0f);
    /** 高放废液 */
    public static final Fog HIGH_LEVEL_LIQUID_WASTE_FOG = new Fog(0xC8C43A, 2.0f);


    // ==================== 化合物气体 ====================
    /** 氯化氢 */
    public static final Fog HYDROGEN_CHLORIDE_GAS_FOG = new Fog(0xEDEDF0, 2.0f);
    /** 甲烷 */
    public static final Fog METHANE_GAS_FOG = new Fog(0xBFD4E8, 2.0f);
    /** 乙烷 */
    public static final Fog ETHANE_GAS_FOG = new Fog(0xC2D6E8, 2.0f);
    /** 乙烯 */
    public static final Fog ETHYLENE_GAS_FOG = new Fog(0xBFD8E0, 2.0f);
    /** 丙烷 */
    public static final Fog PROPANE_GAS_FOG = new Fog(0xB8CCE0, 2.0f);
    /** 正丁烷 */
    public static final Fog N_BUTANE_GAS_FOG = new Fog(0xB4C8DC, 2.0f);
    /** 一氧化碳 */
    public static final Fog CARBON_MONOXIDE_GAS_FOG = new Fog(0xA8C4E0, 2.0f);
    /** 二氧化碳 */
    public static final Fog CARBON_DIOXIDE_GAS_FOG = new Fog(0xD8DEE4, 2.0f);
    /** 一氧化氮 */
    public static final Fog NITROGEN_MONOXIDE_GAS_FOG = new Fog(0xB8C8D8, 2.0f);
    /** 二氧化氮 */
    public static final Fog NITROGEN_DIOXIDE_GAS_FOG = new Fog(0xB04A24, 2.0f);
    /** 氟化氢 */
    public static final Fog HYDROGEN_FLUORIDE_GAS_FOG = new Fog(0xE6E8E6, 2.0f);
    /** 三氧化二砷 */
    public static final Fog ARSENIC_TRIOXIDE_GAS_FOG = new Fog(0xE4E4E0, 2.0f);
    /** 二氧化硒 */
    public static final Fog SELENIUM_DIOXIDE_GAS_FOG = new Fog(0xE8E4D2, 2.0f);
    /** 铷 */
    public static final Fog RUBIDIUM_GAS_FOG = new Fog(0x9A3E6E, 2.0f);
    /** 铯 */
    public static final Fog CESIUM_GAS_FOG = new Fog(0x7A94C8, 2.0f);
    /** 铕 */
    public static final Fog EUROPIUM_GAS_FOG = new Fog(0xC24A38, 2.0f);
    /** 汞 */
    public static final Fog MERCURY_GAS_FOG = new Fog(0x9EC8C4, 2.0f);
    /** 氨 */
    public static final Fog AMMONIA_GAS_FOG = new Fog(0xDCE4E8, 2.0f);
    /** 石油气 */
    public static final Fog PETROLEUM_GAS_FOG = new Fog(0xC0CCD4, 2.0f);
    /** 天然气 */
    public static final Fog NATURAL_GAS_FOG = new Fog(0xB8C8D6, 2.0f);
    /** D-T燃料 */
    public static final Fog D_T_FUEL_GAS_FOG = new Fog(0xC88ABE, 2.0f);
    /** 中子流 */
    public static final Fog NEUTRON_FLUX_GAS_FOG = new Fog(0x8FE0C8, 2.0f);

    // ==================== 流体客户端扩展配色表 ====================
    /** 未登记的流体使用的兜底雾（同时作为桶内流体的 tint 色） */

    // ==================== 材料液体/气体 ====================
    public static final Fog HEAVY_OXYGEN_WATER_FOG = new Fog(0xDCE8F0, 2.0f);
    public static final Fog SEAWATER_FOG = new Fog(0x2F5F7A, 2.0f);
    public static final Fog BRINE_FOG = new Fog(0xC9D6DC, 2.0f);
    public static final Fog LIQUID_AIR_FOG = new Fog(0xC8DDF0, 2.0f);
    public static final Fog NUCLEAR_WASTE_FOG = new Fog(0x7FCB6A, 2.0f);
    public static final Fog PETROLEUM_FOG = new Fog(0x2E2A22, 2.0f);
    public static final Fog LIQUEFIED_PETROLEUM_GAS_FOG = new Fog(0xE0D2A8, 2.0f);
    /** 尘垢杂质（液态与气态同色） */
    public static final Fog GRIME_IMPURITIES_FOG = new Fog(0x474747, 2.0f);
    public static final Fog ASPHALT_FOG = new Fog(0x1E1A17, 2.0f);
    public static final Fog LIQUID_ETHYLENE_FOG = new Fog(0xD8E4F2, 2.0f);
    public static final Fog DICHLOROETHANE_FOG = new Fog(0xDCE6EC, 2.0f);
    public static final Fog STEAM_GAS_FOG = new Fog(0xF0F4F6, 2.0f);
    public static final Fog ETHANOL_GAS_FOG = new Fog(0xE6EEF2, 2.0f);

    public static final Fog DEFAULT_FOG = new Fog(0xFFFFFF, 2.0f);

    /** 流体类型注册名 → 雾色/雾距。新增流体时在此登记一行即可，颜色可自由修改。 */
    public static final Map<String, Fog> FOGS = buildFogs();

    private static Map<String, Fog> buildFogs() {
        Map<String, Fog> m = new HashMap<>(512);
        m.put("liquid_hydrogen", HYDROGEN_FOG);
        m.put("liquid_helium", HELIUM_FOG);
        m.put("liquid_lithium", LITHIUM_FOG);
        m.put("liquid_beryllium", BERYLLIUM_FOG);
        m.put("liquid_boron", BORON_FOG);
        m.put("liquid_carbon", CARBON_FOG);
        m.put("liquid_nitrogen", NITROGEN_FOG);
        m.put("liquid_oxygen", OXYGEN_FOG);
        m.put("liquid_fluorine", FLUORINE_FOG);
        m.put("liquid_neon", NEON_FOG);
        m.put("liquid_sodium", SODIUM_FOG);
        m.put("liquid_magnesium", MAGNESIUM_FOG);
        m.put("liquid_aluminum", ALUMINUM_FOG);
        m.put("liquid_silicon", SILICON_FOG);
        m.put("liquid_phosphorus", PHOSPHORUS_FOG);
        m.put("liquid_sulfur", SULFUR_FOG);
        m.put("liquid_chlorine", CHLORINE_FOG);
        m.put("liquid_argon", ARGON_FOG);
        m.put("liquid_potassium", POTASSIUM_FOG);
        m.put("liquid_calcium", CALCIUM_FOG);
        m.put("liquid_scandium", SCANDIUM_FOG);
        m.put("liquid_titanium", TITANIUM_FOG);
        m.put("liquid_vanadium", VANADIUM_FOG);
        m.put("liquid_chromium", CHROMIUM_FOG);
        m.put("liquid_manganese", MANGANESE_FOG);
        m.put("liquid_iron", IRON_FOG);
        m.put("liquid_cobalt", COBALT_FOG);
        m.put("liquid_nickel", NICKEL_FOG);
        m.put("liquid_copper", COPPER_FOG);
        m.put("liquid_zinc", ZINC_FOG);
        m.put("liquid_gallium", GALLIUM_FOG);
        m.put("liquid_germanium", GERMANIUM_FOG);
        m.put("liquid_arsenic", ARSENIC_FOG);
        m.put("liquid_selenium", SELENIUM_FOG);
        m.put("bromine", BROMINE_FOG);
        m.put("liquid_krypton", KRYPTON_FOG);
        m.put("liquid_rubidium", RUBIDIUM_FOG);
        m.put("liquid_strontium", STRONTIUM_FOG);
        m.put("liquid_yttrium", YTTRIUM_FOG);
        m.put("liquid_zirconium", ZIRCONIUM_FOG);
        m.put("liquid_niobium", NIOBIUM_FOG);
        m.put("liquid_molybdenum", MOLYBDENUM_FOG);
        m.put("liquid_technetium", TECHNETIUM_FOG);
        m.put("liquid_ruthenium", RUTHENIUM_FOG);
        m.put("liquid_rhodium", RHODIUM_FOG);
        m.put("liquid_palladium", PALLADIUM_FOG);
        m.put("liquid_silver", SILVER_FOG);
        m.put("liquid_cadmium", CADMIUM_FOG);
        m.put("liquid_indium", INDIUM_FOG);
        m.put("liquid_tin", TIN_FOG);
        m.put("liquid_antimony", ANTIMONY_FOG);
        m.put("liquid_tellurium", TELLURIUM_FOG);
        m.put("liquid_iodine", IODINE_FOG);
        m.put("liquid_xenon", XENON_FOG);
        m.put("liquid_cesium", CESIUM_FOG);
        m.put("liquid_barium", BARIUM_FOG);
        m.put("liquid_lanthanum", LANTHANUM_FOG);
        m.put("liquid_cerium", CERIUM_FOG);
        m.put("liquid_praseodymium", PRASEODYMIUM_FOG);
        m.put("liquid_neodymium", NEODYMIUM_FOG);
        m.put("liquid_promethium", PROMETHIUM_FOG);
        m.put("liquid_samarium", SAMARIUM_FOG);
        m.put("liquid_europium", EUROPIUM_FOG);
        m.put("liquid_gadolinium", GADOLINIUM_FOG);
        m.put("liquid_terbium", TERBIUM_FOG);
        m.put("liquid_dysprosium", DYSPROSIUM_FOG);
        m.put("liquid_holmium", HOLMIUM_FOG);
        m.put("liquid_erbium", ERBIUM_FOG);
        m.put("liquid_thulium", THULIUM_FOG);
        m.put("liquid_ytterbium", YTTERBIUM_FOG);
        m.put("liquid_lutetium", LUTETIUM_FOG);
        m.put("liquid_hafnium", HAFNIUM_FOG);
        m.put("liquid_tantalum", TANTALUM_FOG);
        m.put("liquid_tungsten", TUNGSTEN_FOG);
        m.put("liquid_rhenium", RHENIUM_FOG);
        m.put("liquid_osmium", OSMIUM_FOG);
        m.put("liquid_iridium", IRIDIUM_FOG);
        m.put("liquid_platinum", PLATINUM_FOG);
        m.put("liquid_gold", GOLD_FOG);
        m.put("mercury", MERCURY_FOG);
        m.put("liquid_thallium", THALLIUM_FOG);
        m.put("liquid_lead", LEAD_FOG);
        m.put("liquid_bismuth", BISMUTH_FOG);
        m.put("liquid_polonium", POLONIUM_FOG);
        m.put("liquid_astatine", ASTATINE_FOG);
        m.put("liquid_radon", RADON_FOG);
        m.put("liquid_francium", FRANCIUM_FOG);
        m.put("liquid_radium", RADIUM_FOG);
        m.put("liquid_actinium", ACTINIUM_FOG);
        m.put("liquid_thorium", THORIUM_FOG);
        m.put("liquid_protactinium", PROTACTINIUM_FOG);
        m.put("liquid_uranium", URANIUM_FOG);
        m.put("liquid_neptunium", NEPTUNIUM_FOG);
        m.put("liquid_plutonium", PLUTONIUM_FOG);
        m.put("liquid_americium", AMERICIUM_FOG);
        m.put("liquid_curium", CURIUM_FOG);
        m.put("liquid_berkelium", BERKELIUM_FOG);
        m.put("liquid_californium", CALIFORNIUM_FOG);
        m.put("liquid_einsteinium", EINSTEINIUM_FOG);
        m.put("liquid_fermium", FERMIUM_FOG);
        m.put("liquid_mendelevium", MENDELEVIUM_FOG);
        m.put("liquid_nobelium", NOBELIUM_FOG);
        m.put("liquid_lawrencium", LAWRENCIUM_FOG);
        m.put("liquid_rutherfordium", RUTHERFORDIUM_FOG);
        m.put("liquid_dubnium", DUBNIUM_FOG);
        m.put("liquid_seaborgium", SEABORGIUM_FOG);
        m.put("liquid_bohrium", BOHRIUM_FOG);
        m.put("liquid_hassium", HASSIUM_FOG);
        m.put("liquid_meitnerium", MEITNERIUM_FOG);
        m.put("liquid_darmstadtium", DARMSTADTIUM_FOG);
        m.put("liquid_roentgenium", ROENTGENIUM_FOG);
        m.put("liquid_copernicium", COPERNICIUM_FOG);
        m.put("liquid_nihonium", NIHONIUM_FOG);
        m.put("liquid_flerovium", FLEROVIUM_FOG);
        m.put("liquid_moscovium", MOSCOVIUM_FOG);
        m.put("liquid_livermorium", LIVERMORIUM_FOG);
        m.put("liquid_tennessine", TENNESSINE_FOG);
        m.put("liquid_oganesson", OGANESSON_FOG);
        m.put("liquid_longium", LONGIUM_FOG);
        m.put("liquid_mysterium", MYSTERIUM_FOG);
        m.put("liquid_lithium-7", LIQUID_LITHIUM_7_FOG);
        m.put("bromine-79", BROMINE_79_FOG);
        m.put("liquid_strontium-88", LIQUID_STRONTIUM_88_FOG);
        m.put("liquid_molybdenum-98", LIQUID_MOLYBDENUM_98_FOG);
        m.put("liquid_molybdenum-99", LIQUID_MOLYBDENUM_99_FOG);
        m.put("liquid_tellurium-129", LIQUID_TELLURIUM_129_FOG);
        m.put("cesium-137_solution", CESIUM_137_SOLUTION_FOG);
        m.put("liquid_gold-197", LIQUID_GOLD_197_FOG);
        m.put("hydrargyrum-196", HYDRARGYRUM_196_FOG);
        m.put("hydrargyrum-197", HYDRARGYRUM_197_FOG);
        m.put("hydrargyrum-198", HYDRARGYRUM_198_FOG);
        m.put("liquid_lead-208", LIQUID_LEAD_208_FOG);
        m.put("liquid_bismuth-209", LIQUID_BISMUTH_209_FOG);
        m.put("liquid_radium-226", LIQUID_RADIUM_226_FOG);
        m.put("liquid_thorium-230", LIQUID_THORIUM_230_FOG);
        m.put("liquid_uranium-235", LIQUID_URANIUM_235_FOG);
        m.put("liquid_uranium-238", LIQUID_URANIUM_238_FOG);
        m.put("liquid_plutonium-239", LIQUID_PLUTONIUM_239_FOG);
        m.put("liquid_plutonium-244", LIQUID_PLUTONIUM_244_FOG);
        m.put("liquid_americium-243", LIQUID_AMERICIUM_243_FOG);
        m.put("liquid_curium-244", LIQUID_CURIUM_244_FOG);
        m.put("liquid_curium-248", LIQUID_CURIUM_248_FOG);
        m.put("liquid_berkelium-249", LIQUID_BERKELIUM_249_FOG);
        m.put("liquid_californium-249", LIQUID_CALIFORNIUM_249_FOG);
        m.put("liquid_californium-252", LIQUID_CALIFORNIUM_252_FOG);
        m.put("liquid_einsteinium-253", LIQUID_EINSTEINIUM_253_FOG);
        m.put("liquid_einsteinium-254", LIQUID_EINSTEINIUM_254_FOG);
        m.put("hydrochloric_acid", HYDROCHLORIC_ACID_FOG);
        m.put("dilute_hydrochloric_acid", DILUTE_HYDROCHLORIC_ACID_FOG);
        m.put("concentrated_hydrochloric_acid", CONCENTRATED_HYDROCHLORIC_ACID_FOG);
        m.put("hydrogen_peroxide", HYDROGEN_PEROXIDE_FOG);
        m.put("lithium_sulfate_solution", LITHIUM_SULFATE_SOLUTION_FOG);
        m.put("lithium_carbonate_solution", LITHIUM_CARBONATE_SOLUTION_FOG);
        m.put("lithium_chloride_solution", LITHIUM_CHLORIDE_SOLUTION_FOG);
        m.put("boric_acid_solution", BORIC_ACID_SOLUTION_FOG);
        m.put("hydrofluoric_acid", HYDROFLUORIC_ACID_FOG);
        m.put("sodium_carbonate_solution", SODIUM_CARBONATE_SOLUTION_FOG);
        m.put("sodium_hydroxide_solution", SODIUM_HYDROXIDE_SOLUTION_FOG);
        m.put("saturated_sodium_chloride_solution", SATURATED_SODIUM_CHLORIDE_SOLUTION_FOG);
        m.put("sodium_peroxide_sodium_hydroxide_mixed_solution", SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_FOG);
        m.put("magnesium_chloride_solution", MAGNESIUM_CHLORIDE_SOLUTION_FOG);
        m.put("liquid_white_phosphorus", LIQUID_WHITE_PHOSPHORUS_FOG);
        m.put("sulfuric_acid", SULFURIC_ACID_FOG);
        m.put("dilute_sulfuric_acid", DILUTE_SULFURIC_ACID_FOG);
        m.put("concentrated_sulfuric_acid", CONCENTRATED_SULFURIC_ACID_FOG);
        m.put("sulfur_dioxide", SULFUR_DIOXIDE_FOG);
        m.put("sulfur_trioxide", SULFUR_TRIOXIDE_FOG);
        m.put("potassium_chloride_solution", POTASSIUM_CHLORIDE_SOLUTION_FOG);
        m.put("titanium_tetrachloride_solution", TITANIUM_TETRACHLORIDE_SOLUTION_FOG);
        m.put("sodium_chromate_solution", SODIUM_CHROMATE_SOLUTION_FOG);
        m.put("manganese_sulfate_solution", MANGANESE_SULFATE_SOLUTION_FOG);
        m.put("cobaltous_sulfate_solution", COBALTOUS_SULFATE_SOLUTION_FOG);
        m.put("gallium_hydroxide_solution", GALLIUM_HYDROXIDE_SOLUTION_FOG);
        m.put("germanium_tetrachloride", GERMANIUM_TETRACHLORIDE_FOG);
        m.put("selenious_acid_solution", SELENIOUS_ACID_SOLUTION_FOG);
        m.put("hydrobromic_acid", HYDROBROMIC_ACID_FOG);
        m.put("bromobenzene", BROMOBENZENE_FOG);
        m.put("zirconium_tetrachloride", ZIRCONIUM_TETRACHLORIDE_FOG);
        m.put("fluoroniobic_acid", FLUORONIOBIC_ACID_FOG);
        m.put("niobium_containing_solution", NIOBIUM_CONTAINING_SOLUTION_FOG);
        m.put("chloropalladic_acid", CHLOROPALLADIC_ACID_FOG);
        m.put("lanthanum_rich_organic_phase", LANTHANUM_RICH_ORGANIC_PHASE_FOG);
        m.put("cerium_rich_organic_phase", CERIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("praseodymium_rich_organic_phase", PRASEODYMIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("neodymium_rich_organic_phase", NEODYMIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("samarium_rich_organic_phase", SAMARIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("europium_rich_organic_phase", EUROPIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("gadolinium_rich_organic_phase", GADOLINIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("terbium_rich_organic_phase", TERBIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("dysprosium_rich_organic_phase", DYSPROSIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("holmium_rich_organic_phase", HOLMIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("erbium_rich_organic_phase", ERBIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("thulium_rich_organic_phase", THULIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("ytterbium_rich_organic_phase", YTTERBIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("lutetium_rich_organic_phase", LUTETIUM_RICH_ORGANIC_PHASE_FOG);
        m.put("hafnium_tetrachloride", HAFNIUM_TETRACHLORIDE_FOG);
        m.put("fluorotantalic_acid", FLUOROTANTALIC_ACID_FOG);
        m.put("tantalum_containing_solution", TANTALUM_CONTAINING_SOLUTION_FOG);
        m.put("ammonium_tungstate_solution", AMMONIUM_TUNGSTATE_SOLUTION_FOG);
        m.put("chloroplatinic_acid", CHLOROPLATINIC_ACID_FOG);
        m.put("liquid_mercury", LIQUID_MERCURY_FOG);
        m.put("thallium_sulfate_solution", THALLIUM_SULFATE_SOLUTION_FOG);
        m.put("silver_astatide_solution", SILVER_ASTATIDE_SOLUTION_FOG);
        m.put("radium_bromide_solution", RADIUM_BROMIDE_SOLUTION_FOG);
        m.put("uranium_filtrate", URANIUM_FILTRATE_FOG);
        m.put("uranium_238_solution", URANIUM_238_SOLUTION_FOG);
        m.put("curium_nitrate", CURIUM_NITRATE_FOG);
        m.put("berkelium_nitrate", BERKELIUM_NITRATE_FOG);
        m.put("californium_nitrate", CALIFORNIUM_NITRATE_FOG);
        m.put("einsteinium_nitrate", EINSTEINIUM_NITRATE_FOG);
        m.put("fermium_nitrate", FERMIUM_NITRATE_FOG);
        m.put("mendelevium_nitrate", MENDELEVIUM_NITRATE_FOG);
        m.put("nobelium_nitrate", NOBELIUM_NITRATE_FOG);
        m.put("lawrencium_nitrate", LAWRENCIUM_NITRATE_FOG);
        m.put("rutherfordium_nitrate", RUTHERFORDIUM_NITRATE_FOG);
        m.put("dubnium_nitrate", DUBNIUM_NITRATE_FOG);
        m.put("seaborgium_nitrate", SEABORGIUM_NITRATE_FOG);
        m.put("bohrium_nitrate", BOHRIUM_NITRATE_FOG);
        m.put("hassium_nitrate", HASSIUM_NITRATE_FOG);
        m.put("meitnerium_nitrate", MEITNERIUM_NITRATE_FOG);
        m.put("darmstadtium_nitrate", DARMSTADTIUM_NITRATE_FOG);
        m.put("roentgenium_nitrate", ROENTGENIUM_NITRATE_FOG);
        m.put("copernicium_nitrate", COPERNICIUM_NITRATE_FOG);
        m.put("nihonium_nitrate", NIHONIUM_NITRATE_FOG);
        m.put("flerovium_nitrate", FLEROVIUM_NITRATE_FOG);
        m.put("moscovium_nitrate", MOSCOVIUM_NITRATE_FOG);
        m.put("livermorium_nitrate", LIVERMORIUM_NITRATE_FOG);
        m.put("tennessine_nitrate", TENNESSINE_NITRATE_FOG);
        m.put("oganesson_nitrate", OGANESSON_NITRATE_FOG);
        m.put("longium_nitrate", LONGIUM_NITRATE_FOG);
        m.put("mysterium_nitrate", MYSTERIUM_NITRATE_FOG);
        m.put("liquefied_ammonia", LIQUEFIED_AMMONIA_FOG);
        m.put("nitric_acid", NITRIC_ACID_FOG);
        m.put("dilute_nitric_acid", DILUTE_NITRIC_ACID_FOG);
        m.put("concentrated_nitric_acid", CONCENTRATED_NITRIC_ACID_FOG);
        m.put("aqua_regia", AQUA_REGIA_FOG);
        m.put("ethylene_oxide_gas", ETHYLENE_OXIDE_FOG);
        m.put("ethylene_glycol", ETHYLENE_GLYCOL_FOG);
        m.put("alcohol", ALCOHOL_FOG);
        m.put("alcohol_95", ALCOHOL_95_FOG);
        m.put("alcohol_75", ALCOHOL_75_FOG);
        m.put("methylbenzene", METHYLBENZENE_FOG);
        m.put("xylenes", XYLENES_FOG);
        m.put("benzene", BENZENE_FOG);
        m.put("styrene", STYRENE_FOG);
        m.put("gasoline", GASOLINE_FOG);
        m.put("naphtha", NAPHTHA_FOG);
        m.put("kerosene", KEROSENE_FOG);
        m.put("diesel_oil", DIESEL_OIL_FOG);
        m.put("heavy_fuel_oil", HEAVY_FUEL_OIL_FOG);
        m.put("lubricating_oil", LUBRICATING_OIL_FOG);
        m.put("liquefied_natural_gas", LIQUEFIED_NATURAL_GAS_FOG);
        m.put("t_bambp", T_BAMBP_FOG);
        m.put("distilled_water", DISTILLED_WATER_FOG);
        m.put("liquid_chelating_agent", LIQUID_CHELATING_AGENT_FOG);
        m.put("coolant", COOLANT_FOG);
        m.put("anisole", ANISOLE_FOG);
        m.put("deionized_water", DEIONIZED_WATER_FOG);
        m.put("methyl_isobutyl_ketone", METHYL_ISOBUTYL_KETONE_FOG);
        m.put("acetone", ACETONE_FOG);
        m.put("tributyl_phosphate", TRIBUTYL_PHOSPHATE_FOG);
        m.put("p507", P507_FOG);
        m.put("high_level_liquid_waste", HIGH_LEVEL_LIQUID_WASTE_FOG);
        m.put("hydrogen_gas", HYDROGEN_FOG);
        m.put("helium_gas", HELIUM_FOG);
        m.put("lithium_vapor", LITHIUM_FOG);
        m.put("beryllium_vapor", BERYLLIUM_FOG);
        m.put("boron_vapor", BORON_FOG);
        m.put("carbon_vapor", CARBON_FOG);
        m.put("nitrogen_gas", NITROGEN_FOG);
        m.put("oxygen_gas", OXYGEN_FOG);
        m.put("fluorine_gas", FLUORINE_FOG);
        m.put("neon_gas", NEON_FOG);
        m.put("sodium_vapor", SODIUM_FOG);
        m.put("magnesium_vapor", MAGNESIUM_FOG);
        m.put("aluminum_vapor", ALUMINUM_FOG);
        m.put("silicon_vapor", SILICON_FOG);
        m.put("phosphorus_vapor", PHOSPHORUS_FOG);
        m.put("sulfur_vapor", SULFUR_FOG);
        m.put("chlorine_gas", CHLORINE_FOG);
        m.put("argon_gas", ARGON_FOG);
        m.put("potassium_vapor", POTASSIUM_FOG);
        m.put("calcium_vapor", CALCIUM_FOG);
        m.put("scandium_vapor", SCANDIUM_FOG);
        m.put("titanium_vapor", TITANIUM_FOG);
        m.put("vanadium_vapor", VANADIUM_FOG);
        m.put("chromium_vapor", CHROMIUM_FOG);
        m.put("manganese_vapor", MANGANESE_FOG);
        m.put("iron_vapor", IRON_FOG);
        m.put("cobalt_vapor", COBALT_FOG);
        m.put("nickel_vapor", NICKEL_FOG);
        m.put("copper_vapor", COPPER_FOG);
        m.put("zinc_vapor", ZINC_FOG);
        m.put("gallium_vapor", GALLIUM_FOG);
        m.put("germanium_vapor", GERMANIUM_FOG);
        m.put("arsenic_vapor", ARSENIC_FOG);
        m.put("selenium_vapor", SELENIUM_FOG);
        m.put("bromine_vapor", BROMINE_FOG);
        m.put("krypton_gas", KRYPTON_FOG);
        m.put("rubidium_vapor", RUBIDIUM_FOG);
        m.put("strontium_vapor", STRONTIUM_FOG);
        m.put("yttrium_vapor", YTTRIUM_FOG);
        m.put("zirconium_vapor", ZIRCONIUM_FOG);
        m.put("niobium_vapor", NIOBIUM_FOG);
        m.put("molybdenum_vapor", MOLYBDENUM_FOG);
        m.put("technetium_vapor", TECHNETIUM_FOG);
        m.put("ruthenium_vapor", RUTHENIUM_FOG);
        m.put("rhodium_vapor", RHODIUM_FOG);
        m.put("palladium_vapor", PALLADIUM_FOG);
        m.put("silver_vapor", SILVER_FOG);
        m.put("cadmium_vapor", CADMIUM_FOG);
        m.put("indium_vapor", INDIUM_FOG);
        m.put("tin_vapor", TIN_FOG);
        m.put("antimony_vapor", ANTIMONY_FOG);
        m.put("tellurium_vapor", TELLURIUM_FOG);
        m.put("iodine_vapor", IODINE_FOG);
        m.put("xenon_gas", XENON_FOG);
        m.put("cesium_vapor", CESIUM_FOG);
        m.put("barium_vapor", BARIUM_FOG);
        m.put("lanthanum_vapor", LANTHANUM_FOG);
        m.put("cerium_vapor", CERIUM_FOG);
        m.put("praseodymium_vapor", PRASEODYMIUM_FOG);
        m.put("neodymium_vapor", NEODYMIUM_FOG);
        m.put("promethium_vapor", PROMETHIUM_FOG);
        m.put("samarium_vapor", SAMARIUM_FOG);
        m.put("europium_vapor", EUROPIUM_FOG);
        m.put("gadolinium_vapor", GADOLINIUM_FOG);
        m.put("terbium_vapor", TERBIUM_FOG);
        m.put("dysprosium_vapor", DYSPROSIUM_FOG);
        m.put("holmium_vapor", HOLMIUM_FOG);
        m.put("erbium_vapor", ERBIUM_FOG);
        m.put("thulium_vapor", THULIUM_FOG);
        m.put("ytterbium_vapor", YTTERBIUM_FOG);
        m.put("lutetium_vapor", LUTETIUM_FOG);
        m.put("hafnium_vapor", HAFNIUM_FOG);
        m.put("tantalum_vapor", TANTALUM_FOG);
        m.put("tungsten_vapor", TUNGSTEN_FOG);
        m.put("rhenium_vapor", RHENIUM_FOG);
        m.put("osmium_vapor", OSMIUM_FOG);
        m.put("iridium_vapor", IRIDIUM_FOG);
        m.put("platinum_vapor", PLATINUM_FOG);
        m.put("gold_vapor", GOLD_FOG);
        m.put("mercury_vapor", MERCURY_FOG);
        m.put("thallium_vapor", THALLIUM_FOG);
        m.put("lead_vapor", LEAD_FOG);
        m.put("bismuth_vapor", BISMUTH_FOG);
        m.put("polonium_vapor", POLONIUM_FOG);
        m.put("astatine_vapor", ASTATINE_FOG);
        m.put("radon_gas", RADON_FOG);
        m.put("francium_vapor", FRANCIUM_FOG);
        m.put("radium_vapor", RADIUM_FOG);
        m.put("actinium_vapor", ACTINIUM_FOG);
        m.put("thorium_vapor", THORIUM_FOG);
        m.put("protactinium_vapor", PROTACTINIUM_FOG);
        m.put("uranium_vapor", URANIUM_FOG);
        m.put("neptunium_vapor", NEPTUNIUM_FOG);
        m.put("plutonium_vapor", PLUTONIUM_FOG);
        m.put("americium_vapor", AMERICIUM_FOG);
        m.put("curium_vapor", CURIUM_FOG);
        m.put("berkelium_vapor", BERKELIUM_FOG);
        m.put("californium_vapor", CALIFORNIUM_FOG);
        m.put("einsteinium_vapor", EINSTEINIUM_FOG);
        m.put("fermium_vapor", FERMIUM_FOG);
        m.put("mendelevium_vapor", MENDELEVIUM_FOG);
        m.put("nobelium_vapor", NOBELIUM_FOG);
        m.put("lawrencium_vapor", LAWRENCIUM_FOG);
        m.put("rutherfordium_vapor", RUTHERFORDIUM_FOG);
        m.put("dubnium_vapor", DUBNIUM_FOG);
        m.put("seaborgium_vapor", SEABORGIUM_FOG);
        m.put("bohrium_vapor", BOHRIUM_FOG);
        m.put("hassium_vapor", HASSIUM_FOG);
        m.put("meitnerium_vapor", MEITNERIUM_FOG);
        m.put("darmstadtium_vapor", DARMSTADTIUM_FOG);
        m.put("roentgenium_vapor", ROENTGENIUM_FOG);
        m.put("copernicium_vapor", COPERNICIUM_FOG);
        m.put("nihonium_vapor", NIHONIUM_FOG);
        m.put("flerovium_vapor", FLEROVIUM_FOG);
        m.put("moscovium_vapor", MOSCOVIUM_FOG);
        m.put("livermorium_vapor", LIVERMORIUM_FOG);
        m.put("tennessine_vapor", TENNESSINE_FOG);
        m.put("oganesson_gas", OGANESSON_FOG);
        m.put("longium_vapor", LONGIUM_FOG);
        m.put("mysterium_vapor", MYSTERIUM_FOG);
        m.put("hydrogen-2_gas", HYDROGEN_2_FOG);
        m.put("hydrogen-3_gas", HYDROGEN_3_FOG);
        m.put("helium-4_gas", HELIUM_4_FOG);
        m.put("nitrogen-14_gas", NITROGEN_14_FOG);
        m.put("nitrogen-15_gas", NITROGEN_15_FOG);
        m.put("oxygen-18_gas", OXYGEN_18_FOG);
        m.put("neon-20_gas", NEON_20_FOG);
        m.put("argon-40_gas", ARGON_40_FOG);
        m.put("titanium-48_gas", TITANIUM_48_GAS_FOG);
        m.put("titanium-50_gas", TITANIUM_50_GAS_FOG);
        m.put("krypton-84_gas", KRYPTON_84_FOG);
        m.put("xenon-132_gas", XENON_132_FOG);
        m.put("radon-222_gas", RADON_222_FOG);
        m.put("copernicium-285_gas", COPERNICIUM_285_GAS_FOG);
        m.put("oganesson-294_gas", OGANESSON_294_FOG);
        m.put("hydrogen_chloride_gas", HYDROGEN_CHLORIDE_GAS_FOG);
        m.put("methane_gas", METHANE_GAS_FOG);
        m.put("ethane_gas", ETHANE_GAS_FOG);
        m.put("ethylene_gas", ETHYLENE_GAS_FOG);
        m.put("propane_gas", PROPANE_GAS_FOG);
        m.put("n_butane_gas", N_BUTANE_GAS_FOG);
        m.put("carbon_monoxide_gas", CARBON_MONOXIDE_GAS_FOG);
        m.put("carbon_dioxide_gas", CARBON_DIOXIDE_GAS_FOG);
        m.put("nitrogen_monoxide_gas", NITROGEN_MONOXIDE_GAS_FOG);
        m.put("nitrogen_dioxide_gas", NITROGEN_DIOXIDE_GAS_FOG);
        m.put("hydrogen_fluoride_gas", HYDROGEN_FLUORIDE_GAS_FOG);
        m.put("arsenic_trioxide_gas", ARSENIC_TRIOXIDE_GAS_FOG);
        m.put("selenium_dioxide_gas", SELENIUM_DIOXIDE_GAS_FOG);
        m.put("rubidium_gas", RUBIDIUM_GAS_FOG);
        m.put("cesium_gas", CESIUM_GAS_FOG);
        m.put("europium_gas", EUROPIUM_GAS_FOG);
        m.put("mercury_gas", MERCURY_GAS_FOG);
        m.put("ammonia_gas", AMMONIA_GAS_FOG);
        m.put("petroleum_gas", PETROLEUM_GAS_FOG);
        m.put("natural_gas", NATURAL_GAS_FOG);
        m.put("d_t_fuel_gas", D_T_FUEL_GAS_FOG);
        m.put("neutron_flux_gas", NEUTRON_FLUX_GAS_FOG);

        // 材料液体/气体
        m.put("heavy_oxygen_water", HEAVY_OXYGEN_WATER_FOG);
        m.put("seawater", SEAWATER_FOG);
        m.put("brine", BRINE_FOG);
        m.put("liquid_air", LIQUID_AIR_FOG);
        m.put("nuclear_waste", NUCLEAR_WASTE_FOG);
        m.put("petroleum", PETROLEUM_FOG);
        m.put("liquefied_petroleum_gas", LIQUEFIED_PETROLEUM_GAS_FOG);
        m.put("asphalt", ASPHALT_FOG);
        m.put("liquid_ethylene", LIQUID_ETHYLENE_FOG);
        m.put("dichloroethane", DICHLOROETHANE_FOG);
        m.put("steam_gas", STEAM_GAS_FOG);
        m.put("ethanol_gas", ETHANOL_GAS_FOG);
        m.put("liquid_grime_impurities", GRIME_IMPURITIES_FOG);
        m.put("grime_impurities_gas", GRIME_IMPURITIES_FOG);
        return Map.copyOf(m);
    }

}
