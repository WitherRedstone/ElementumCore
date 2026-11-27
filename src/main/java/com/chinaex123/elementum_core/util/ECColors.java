package com.chinaex123.elementum_core.util;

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



}