package com.chinaex123.elementum_core.util;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;

public interface ECColors {

    /** 气体渲染色调使用的自定义白色纹理。 */
    Identifier GAS_TEXTURE = ElementumCore.id("textures/gui/gas_texture.png");

    record Fog(int color, float distance, boolean translucent) {
        public Fog asTranslucent() {
            return new Fog(this.color, this.distance, true);
        }
    }

    // ==================== 120个元素 ====================
    /** 氢 */
    Fog HYDROGEN_FOG = new Fog(0xD6DBDF, 2.0f, false);
    /** 氦 */
    Fog HELIUM_FOG = new Fog(0xCEC0CF, 2.0f, false);
    /** 锂 */
    Fog LITHIUM_FOG = new Fog(0xB2A49F, 2.0f, false);
    /** 铍 */
    Fog BERYLLIUM_FOG = new Fog(0xD1BF74, 2.0f, false);
    /** 硼 */
    Fog BORON_FOG = new Fog(0x547991, 2.0f, false);
    /** 碳 */
    Fog CARBON_FOG = new Fog(0x3C3C3C, 2.0f, false);
    /** 氮 */
    Fog NITROGEN_FOG = new Fog(0xB8E4F5, 2.0f, false);
    /** 液氮（半透明渲染） */
    Fog LIQUID_NITROGEN_FOG = new Fog(0xB8E4F5, 2.0f, true);
    /** 氧 */
    Fog OXYGEN_FOG = new Fog(0xD6DDFA, 2.0f, false);
    /** 氟 */
    Fog FLUORINE_FOG = new Fog(0xEDEAC9, 2.0f, false);
    /** 氖 */
    Fog NEON_FOG = new Fog(0xDDF5F6, 2.0f, false);
    /** 钠 */
    Fog SODIUM_FOG = new Fog(0xD4FFFD, 2.0f, false);
    /** 镁 */
    Fog MAGNESIUM_FOG = new Fog(0xAC9A9A, 2.0f, false);
    /** 铝 */
    Fog ALUMINUM_FOG = new Fog(0xD2E2F0, 2.0f, false);
    /** 硅 */
    Fog SILICON_FOG = new Fog(0x99A3AB, 2.0f, false);
    /** 磷 */
    Fog PHOSPHORUS_FOG = new Fog(0xB5B075, 2.0f, false);
    /** 硫 */
    Fog SULFUR_FOG = new Fog(0xFFEB7A, 2.0f, false);
    /** 氯 */
    Fog CHLORINE_FOG = new Fog(0xBCCABB, 2.0f, false);
    /** 氩 */
    Fog ARGON_FOG = new Fog(0xB6A89B, 2.0f, false);
    /** 钾 */
    Fog POTASSIUM_FOG = new Fog(0xD5C3C0, 2.0f, false);
    /** 钙 */
    Fog CALCIUM_FOG = new Fog(0xEFEBE7, 2.0f, false);
    /** 钪 */
    Fog SCANDIUM_FOG = new Fog(0xDBD5B1, 2.0f, false);
    /** 钛 */
    Fog TITANIUM_FOG = new Fog(0xE9A192, 2.0f, false);
    /** 钒 */
    Fog VANADIUM_FOG = new Fog(0x978EA9, 2.0f, false);
    /** 铬 */
    Fog CHROMIUM_FOG = new Fog(0xCAB86F, 2.0f, false);
    /** 锰 */
    Fog MANGANESE_FOG = new Fog(0xD7D8D9, 2.0f, false);
    /** 铁 */
    Fog IRON_FOG = new Fog(0xC9C9C9, 2.0f, false);
    /** 钴 */
    Fog COBALT_FOG = new Fog(0x7CCCEB, 2.0f, false);
    /** 镍 */
    Fog NICKEL_FOG = new Fog(0xA0A883, 2.0f, false);
    /** 铜 */
    Fog COPPER_FOG = new Fog(0xD78767, 2.0f, false);
    /** 锌 */
    Fog ZINC_FOG = new Fog(0xD1D1A5, 2.0f, false);
    /** 镓 */
    Fog GALLIUM_FOG = new Fog(0x7787A1, 2.0f, false);
    /** 锗 */
    Fog GERMANIUM_FOG = new Fog(0xA6B3CF, 2.0f, false);
    /** 砷 */
    Fog ARSENIC_FOG = new Fog(0x900000, 2.0f, false);
    /** 硒 */
    Fog SELENIUM_FOG = new Fog(0x958383, 2.0f, false);
    /** 溴 */
    Fog BROMINE_FOG = new Fog(0xC5723C, 2.0f, false);
    /** 氪 */
    Fog KRYPTON_FOG = new Fog(0xE9E6E1, 2.0f, false);
    /** 铷 */
    Fog RUBIDIUM_FOG = new Fog(0xA46B8E, 2.0f, false);
    /** 锶 */
    Fog STRONTIUM_FOG = new Fog(0x884640, 2.0f, false);
    /** 钇 */
    Fog YTTRIUM_FOG = new Fog(0xFFECB7, 2.0f, false);
    /** 锆 */
    Fog ZIRCONIUM_FOG = new Fog(0x69736E, 2.0f, false);
    /** 铌 */
    Fog NIOBIUM_FOG = new Fog(0x50697F, 2.0f, false);
    /** 钼 */
    Fog MOLYBDENUM_FOG = new Fog(0x99B4C9, 2.0f, false);
    /** 锝 */
    Fog TECHNETIUM_FOG = new Fog(0xB8D1D1, 2.0f, false);
    /** 钌 */
    Fog RUTHENIUM_FOG = new Fog(0xEDCC29, 2.0f, false);
    /** 铑 */
    Fog RHODIUM_FOG = new Fog(0xD6C7AD, 2.0f, false);
    /** 钯 */
    Fog PALLADIUM_FOG = new Fog(0xF0A795, 2.0f, false);
    /** 银 */
    Fog SILVER_FOG = new Fog(0xB7DDFF, 2.0f, false);
    /** 镉 */
    Fog CADMIUM_FOG = new Fog(0x9966B3, 2.0f, false);
    /** 铟 */
    Fog INDIUM_FOG = new Fog(0x677389, 2.0f, false);
    /** 锡 */
    Fog TIN_FOG = new Fog(0xD8ECFF, 2.0f, false);
    /** 锑 */
    Fog ANTIMONY_FOG = new Fog(0xE2F4F4, 2.0f, false);
    /** 碲 */
    Fog TELLURIUM_FOG = new Fog(0xA6E0C1, 2.0f, false);
    /** 碘 */
    Fog IODINE_FOG = new Fog(0x7131AD, 2.0f, false);
    /** 氙 */
    Fog XENON_FOG = new Fog(0xF8FAF6, 2.0f, false);
    /** 铯 */
    Fog CESIUM_FOG = new Fog(0xF5F5E1, 2.0f, false);
    /** 钡 */
    Fog BARIUM_FOG = new Fog(0xCCB1F4, 2.0f, false);
    /** 镧 */
    Fog LANTHANUM_FOG = new Fog(0x63B137, 2.0f, false);
    /** 铈 */
    Fog CERIUM_FOG = new Fog(0xC78E4E, 2.0f, false);
    /** 镨 */
    Fog PRASEODYMIUM_FOG = new Fog(0xAE87F7, 2.0f, false);
    /** 钕 */
    Fog NEODYMIUM_FOG = new Fog(0xAB5CC9, 2.0f, false);
    /** 钷 */
    Fog PROMETHIUM_FOG = new Fog(0xBDCBD7, 2.0f, false);
    /** 钐 */
    Fog SAMARIUM_FOG = new Fog(0x00CCD2, 2.0f, false);
    /** 铕 */
    Fog EUROPIUM_FOG = new Fog(0x3E5691, 2.0f, false);
    /** 钆 */
    Fog GADOLINIUM_FOG = new Fog(0x4A217B, 2.0f, false);
    /** 铽 */
    Fog TERBIUM_FOG = new Fog(0x4191E3, 2.0f, false);
    /** 镝 */
    Fog DYSPROSIUM_FOG = new Fog(0x009D91, 2.0f, false);
    /** 钬 */
    Fog HOLMIUM_FOG = new Fog(0xD2BD85, 2.0f, false);
    /** 铒 */
    Fog ERBIUM_FOG = new Fog(0xC3336E, 2.0f, false);
    /** 铥 */
    Fog THULIUM_FOG = new Fog(0x63393F, 2.0f, false);
    /** 镱 */
    Fog YTTERBIUM_FOG = new Fog(0xFF8BC3, 2.0f, false);
    /** 镥 */
    Fog LUTETIUM_FOG = new Fog(0x84D0CC, 2.0f, false);
    /** 铪 */
    Fog HAFNIUM_FOG = new Fog(0xA5A9AC, 2.0f, false);
    /** 钽 */
    Fog TANTALUM_FOG = new Fog(0xD7D5E2, 2.0f, false);
    /** 钨 */
    Fog TUNGSTEN_FOG = new Fog(0x7A95A9, 2.0f, false);
    /** 铼 */
    Fog RHENIUM_FOG = new Fog(0x767571, 2.0f, false);
    /** 锇 */
    Fog OSMIUM_FOG = new Fog(0x95C9C9, 2.0f, false);
    /** 铱 */
    Fog IRIDIUM_FOG = new Fog(0xFFA3D5, 2.0f, false);
    /** 铂 */
    Fog PLATINUM_FOG = new Fog(0xB0E2FA, 2.0f, false);
    /** 金 */
    Fog GOLD_FOG = new Fog(0xFDF55F, 2.0f, false);
    /** 汞 */
    Fog MERCURY_FOG = new Fog(0x9CA1C2, 2.0f, false);
    /** 铊 */
    Fog THALLIUM_FOG = new Fog(0x8D9EAE, 2.0f, false);
    /** 铅 */
    Fog LEAD_FOG = new Fog(0x5C6A7D, 2.0f, false);
    /** 铋 */
    Fog BISMUTH_FOG = new Fog(0xF5DD6D, 2.0f, false);
    /** 钋 */
    Fog POLONIUM_FOG = new Fog(0x3DE3B9, 2.0f, false);
    /** 砹 */
    Fog ASTATINE_FOG = new Fog(0x730BA3, 2.0f, false);
    /** 氡 */
    Fog RADON_FOG = new Fog(0xB2B2B2, 2.0f, false);
    /** 钫 */
    Fog FRANCIUM_FOG = new Fog(0x656B9D, 2.0f, false);
    /** 镭 */
    Fog RADIUM_FOG = new Fog(0xEBBFAE, 2.0f, false);
    /** 锕 */
    Fog ACTINIUM_FOG = new Fog(0xC34053, 2.0f, false);
    /** 钍 */
    Fog THORIUM_FOG = new Fog(0xC989D3, 2.0f, false);
    /** 镤 */
    Fog PROTACTINIUM_FOG = new Fog(0x4C55CF, 2.0f, false);
    /** 铀 */
    Fog URANIUM_FOG = new Fog(0x799C46, 2.0f, false);
    /** 镎 */
    Fog NEPTUNIUM_FOG = new Fog(0x57958A, 2.0f, false);
    /** 钚 */
    Fog PLUTONIUM_FOG = new Fog(0x46909D, 2.0f, false);
    /** 镅 */
    Fog AMERICIUM_FOG = new Fog(0x0D3A38, 2.0f, false);
    /** 锔 */
    Fog CURIUM_FOG = new Fog(0x8B84A3, 2.0f, false);
    /** 锫 */
    Fog BERKELIUM_FOG = new Fog(0xC41319, 2.0f, false);
    /** 锎 */
    Fog CALIFORNIUM_FOG = new Fog(0x75FFDF, 2.0f, false);
    /** 锿 */
    Fog EINSTEINIUM_FOG = new Fog(0x856173, 2.0f, false);
    /** 镄 */
    Fog FERMIUM_FOG = new Fog(0x71A6C8, 2.0f, false);
    /** 钔 */
    Fog MENDELEVIUM_FOG = new Fog(0x7400B3, 2.0f, false);
    /** 锘 */
    Fog NOBELIUM_FOG = new Fog(0x6ABB8C, 2.0f, false);
    /** 铹 */
    Fog LAWRENCIUM_FOG = new Fog(0x8F85B6, 2.0f, false);
    /** 𬬻 */
    Fog RUTHERFORDIUM_FOG = new Fog(0x214D51, 2.0f, false);
    /** 𬭊 */
    Fog DUBNIUM_FOG = new Fog(0x073938, 2.0f, false);
    /** 𬭳 */
    Fog SEABORGIUM_FOG = new Fog(0x862A3F, 2.0f, false);
    /** 𬭛 */
    Fog BOHRIUM_FOG = new Fog(0x649720, 2.0f, false);
    /** 𬭶 */
    Fog HASSIUM_FOG = new Fog(0x42042B, 2.0f, false);
    /** 鿏 */
    Fog MEITNERIUM_FOG = new Fog(0x6E5C14, 2.0f, false);
    /** 𫟼 */
    Fog DARMSTADTIUM_FOG = new Fog(0x075674, 2.0f, false);
    /** 𬬭 */
    Fog ROENTGENIUM_FOG = new Fog(0x5A3636, 2.0f, false);
    /** 鿔 */
    Fog COPERNICIUM_FOG = new Fog(0x6A1A9F, 2.0f, false);
    /** 鿭 */
    Fog NIHONIUM_FOG = new Fog(0x92A577, 2.0f, false);
    /** 𫓧 */
    Fog FLEROVIUM_FOG = new Fog(0x8477A5, 2.0f, false);
    /** 镆 */
    Fog MOSCOVIUM_FOG = new Fog(0xA57784, 2.0f, false);
    /** 𫟷 */
    Fog LIVERMORIUM_FOG = new Fog(0xA4A585, 2.0f, false);
    /** 鿬 */
    Fog TENNESSINE_FOG = new Fog(0x5A9694, 2.0f, false);
    /** 鿫 */
    Fog OGANESSON_FOG = new Fog(0xA562A5, 2.0f, false);
    /** 鑨 */
    Fog LONGIUM_FOG = new Fog(0xCE3939, 2.0f, false);
    /** 镾 */
    Fog MYSTERIUM_FOG = new Fog(0xDC7A2A, 2.0f, false);


    // ==================== 同位素气体 ====================
    /** 氘（氢-2） */
    Fog HYDROGEN_2_FOG = new Fog(0xD6DBDF, 2.0f, false);
    /** 氚（氢-3） */
    Fog HYDROGEN_3_FOG = new Fog(0xD6DBDF, 2.0f, false);
    /** 氦-4 */
    Fog HELIUM_4_FOG = new Fog(0xCEC0CF, 2.0f, false);
    /** 氮-14 */
    Fog NITROGEN_14_FOG = new Fog(0xCECBD6, 2.0f, false);
    /** 氮-15 */
    Fog NITROGEN_15_FOG = new Fog(0xCECBD6, 2.0f, false);
    /** 氧-18（重氧） */
    Fog OXYGEN_18_FOG = new Fog(0xD6DDFA, 2.0f, false);
    /** 氖-20 */
    Fog NEON_20_FOG = new Fog(0xDDF5F6, 2.0f, false);
    /** 氩-40 */
    Fog ARGON_40_FOG = new Fog(0xB6A89B, 2.0f, false);
    /** 气态钛-48（四氟化钛） */
    Fog TITANIUM_48_GAS_FOG = new Fog(0xE9A192, 2.0f, false);
    /** 气态钛-50（四氟化钛） */
    Fog TITANIUM_50_GAS_FOG = new Fog(0xE9A192, 2.0f, false);
    /** 氪-84 */
    Fog KRYPTON_84_FOG = new Fog(0xE9E6E1, 2.0f, false);
    /** 氙-132 */
    Fog XENON_132_FOG = new Fog(0xF8FAF6, 2.0f, false);
    /** 氡-222 */
    Fog RADON_222_FOG = new Fog(0xB2B2B2, 2.0f, false);
    /** 鿔-285 */
    Fog COPERNICIUM_285_GAS_FOG = new Fog(0x6A1A9F, 2.0f, false);
    /** 鿫-294 */
    Fog OGANESSON_294_FOG = new Fog(0xA562A5, 2.0f, false);


    // ==================== 同位素流体 ====================
    /** 液态锂-7 */
    Fog LIQUID_LITHIUM_7_FOG = new Fog(0xB2A49F, 2.0f, false);
    /** 溴-79 */
    Fog BROMINE_79_FOG = new Fog(0xC5723C, 2.0f, false);
    /** 液态锶-88 */
    Fog LIQUID_STRONTIUM_88_FOG = new Fog(0x884640, 2.0f, false);
    /** 液态钼-98 */
    Fog LIQUID_MOLYBDENUM_98_FOG = new Fog(0x99B4C9, 2.0f, false);
    /** 液态钼-99 */
    Fog LIQUID_MOLYBDENUM_99_FOG = new Fog(0x99B4C9, 2.0f, false);
    /** 液态碲-129 */
    Fog LIQUID_TELLURIUM_129_FOG = new Fog(0xA6E0C1, 2.0f, false);
    /** 铯-137 溶液 */
    Fog CESIUM_137_SOLUTION_FOG = new Fog(0xF5F5E1, 2.0f, false);
    /** 液态金-197 */
    Fog LIQUID_GOLD_197_FOG = new Fog(0xFDF55F, 2.0f, false);
    /** 汞-196 */
    Fog HYDRARGYRUM_196_FOG = new Fog(0x9CA1C2, 2.0f, false);
    /** 汞-197 */
    Fog HYDRARGYRUM_197_FOG = new Fog(0x9CA1C2, 2.0f, false);
    /** 汞-198 */
    Fog HYDRARGYRUM_198_FOG = new Fog(0x9CA1C2, 2.0f, false);
    /** 液态铅-208 */
    Fog LIQUID_LEAD_208_FOG = new Fog(0x5C6A7D, 2.0f, false);
    /** 液态铋-209 */
    Fog LIQUID_BISMUTH_209_FOG = new Fog(0xF5DD6D, 2.0f, false);
    /** 液态镭-226 */
    Fog LIQUID_RADIUM_226_FOG = new Fog(0xEBBFAE, 2.0f, false);
    /** 液态钍-230 */
    Fog LIQUID_THORIUM_230_FOG = new Fog(0xC989D3, 2.0f, false);
    /** 液态铀-235 */
    Fog LIQUID_URANIUM_235_FOG = new Fog(0x799C46, 2.0f, false);
    /** 液态铀-238 */
    Fog LIQUID_URANIUM_238_FOG = new Fog(0x799C46, 2.0f, false);
    /** 液态钚-239 */
    Fog LIQUID_PLUTONIUM_239_FOG = new Fog(0x46909D, 2.0f, false);
    /** 液态钚-244 */
    Fog LIQUID_PLUTONIUM_244_FOG = new Fog(0x46909D, 2.0f, false);
    /** 液态镅-243 */
    Fog LIQUID_AMERICIUM_243_FOG = new Fog(0x0D3A38, 2.0f, false);
    /** 液态锔-244 */
    Fog LIQUID_CURIUM_244_FOG = new Fog(0x8B84A3, 2.0f, false);
    /** 液态锔-248 */
    Fog LIQUID_CURIUM_248_FOG = new Fog(0x8B84A3, 2.0f, false);
    /** 液态锫-249 */
    Fog LIQUID_BERKELIUM_249_FOG = new Fog(0xC41319, 2.0f, false);
    /** 液态锎-249 */
    Fog LIQUID_CALIFORNIUM_249_FOG = new Fog(0x75FFDF, 2.0f, false);
    /** 液态锎-252 */
    Fog LIQUID_CALIFORNIUM_252_FOG = new Fog(0x75FFDF, 2.0f, false);
    /** 液态锿-253 */
    Fog LIQUID_EINSTEINIUM_253_FOG = new Fog(0x856173, 2.0f, false);
    /** 液态锿-254 */
    Fog LIQUID_EINSTEINIUM_254_FOG = new Fog(0x856173, 2.0f, false);


    // ==================== 化合物流体 ====================
    /** 盐酸 */
    Fog HYDROCHLORIC_ACID_FOG = new Fog(0xE6EDEA, 2.0f, false);
    /** 稀盐酸 */
    Fog DILUTE_HYDROCHLORIC_ACID_FOG = new Fog(0xEDF2EE, 2.0f, false);
    /** 浓盐酸 */
    Fog CONCENTRATED_HYDROCHLORIC_ACID_FOG = new Fog(0xE2EAE4, 2.0f, false);
    /** 过氧化氢 */
    Fog HYDROGEN_PEROXIDE_FOG = new Fog(0xE8F0F2, 2.0f, false);
    /** 氰化氢 */
    Fog HYDROGEN_CYANIDE_FOG = new Fog(0xE8F0F2, 2.0f, false);
    /** 硫酸锂溶液 */
    Fog LITHIUM_SULFATE_SOLUTION_FOG = new Fog(0xE4E8EC, 2.0f, false);
    /** 碳酸锂溶液 */
    Fog LITHIUM_CARBONATE_SOLUTION_FOG = new Fog(0xE6EAEE, 2.0f, false);
    /** 氯化锂溶液 */
    Fog LITHIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xE4E9EC, 2.0f, false);
    /** 硼酸溶液 */
    Fog BORIC_ACID_SOLUTION_FOG = new Fog(0xEBF0F2, 2.0f, false);
    /** 氢氟酸 */
    Fog HYDROFLUORIC_ACID_FOG = new Fog(0xE9EEEC, 2.0f, false);
    /** 碳酸钠溶液 */
    Fog SODIUM_CARBONATE_SOLUTION_FOG = new Fog(0xE2E8E8, 2.0f, false);
    /** 氢氧化钠溶液 */
    Fog SODIUM_HYDROXIDE_SOLUTION_FOG = new Fog(0xE0E6E4, 2.0f, false);
    /** 饱和氯化钠溶液 */
    Fog SATURATED_SODIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xDFE6E8, 2.0f, false);
    /** 过氧化钠-氢氧化钠混合液 */
    Fog SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_FOG = new Fog(0xDCE4E6, 2.0f, false);
    /** 氯化镁溶液 */
    Fog MAGNESIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xE0E8EA, 2.0f, false);
    /** 液态白磷 */
    Fog LIQUID_WHITE_PHOSPHORUS_FOG = new Fog(0xE8E0A0, 2.0f, false);
    /** 硫酸 */
    Fog SULFURIC_ACID_FOG = new Fog(0xE8E6D8, 2.0f, false);
    /** 稀硫酸 */
    Fog DILUTE_SULFURIC_ACID_FOG = new Fog(0xE9ECE6, 2.0f, false);
    /** 浓硫酸 */
    Fog CONCENTRATED_SULFURIC_ACID_FOG = new Fog(0xE2DCC4, 2.0f, false);
    /** 三氯氢硅 */
    Fog TRICHLOROSILANE_FOG = new Fog(0xE6EAEC, 2.0f, false);
    /** 磷酸酸 */
    Fog PHOSPHORIC_ACID_FOG = new Fog(0xF0EEE2, 2.0f, false);
    /** 液态二氧化硫 */
    Fog SULFUR_DIOXIDE_FOG = new Fog(0xD8DCE0, 2.0f, false);
    /** 液态三氧化硫 */
    Fog SULFUR_TRIOXIDE_FOG = new Fog(0xE4E6EA, 2.0f, false);
    /** 氯化钾溶液 */
    Fog POTASSIUM_CHLORIDE_SOLUTION_FOG = new Fog(0xE2E9EB, 2.0f, false);
    /** 四氯化钛溶液 */
    Fog TITANIUM_TETRACHLORIDE_SOLUTION_FOG = new Fog(0xE8E6D6, 2.0f, false);
    /** 铬酸钠溶液 */
    Fog SODIUM_CHROMATE_SOLUTION_FOG = new Fog(0xE8C43A, 2.0f, false);
    /** 硫酸锰溶液 */
    Fog MANGANESE_SULFATE_SOLUTION_FOG = new Fog(0xD8A0A8, 2.0f, false);
    /** 硫酸钴溶液 */
    Fog COBALTOUS_SULFATE_SOLUTION_FOG = new Fog(0xC0506E, 2.0f, false);
    /** 氢氧化镓溶液 */
    Fog GALLIUM_HYDROXIDE_SOLUTION_FOG = new Fog(0xE4EAEC, 2.0f, false);
    /** 四氯化锗 */
    Fog GERMANIUM_TETRACHLORIDE_FOG = new Fog(0xE6E8EA, 2.0f, false);
    /** 亚硒酸溶液 */
    Fog SELENIOUS_ACID_SOLUTION_FOG = new Fog(0xE8EEDC, 2.0f, false);
    /** 氢溴酸 */
    Fog HYDROBROMIC_ACID_FOG = new Fog(0xE0DCC8, 2.0f, false);
    /** 溴苯 */
    Fog BROMOBENZENE_FOG = new Fog(0xD8D0B0, 2.0f, false);
    /** 四氯化锆 */
    Fog ZIRCONIUM_TETRACHLORIDE_FOG = new Fog(0xEAEAEA, 2.0f, false);
    /** 氟氧铌酸 */
    Fog FLUORONIOBIC_ACID_FOG = new Fog(0xE6E8EC, 2.0f, false);
    /** 含铌溶液 */
    Fog NIOBIUM_CONTAINING_SOLUTION_FOG = new Fog(0xE2E6EA, 2.0f, false);
    /** 氯钯酸 */
    Fog CHLOROPALLADIC_ACID_FOG = new Fog(0x8A4A2A, 2.0f, false);
    /** 富镧有机相 */
    Fog LANTHANUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE8E2C0, 2.0f, false);
    /** 富铈有机相 */
    Fog CERIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xEADCA8, 2.0f, false);
    /** 富镨有机相 */
    Fog PRASEODYMIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE6DCA0, 2.0f, false);
    /** 富钕有机相 */
    Fog NEODYMIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE2D898, 2.0f, false);
    /** 富钐有机相 */
    Fog SAMARIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE0D490, 2.0f, false);
    /** 富铕有机相 */
    Fog EUROPIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE8D4A0, 2.0f, false);
    /** 富钆有机相 */
    Fog GADOLINIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE4D0A8, 2.0f, false);
    /** 富铽有机相 */
    Fog TERBIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xE0CCA8, 2.0f, false);
    /** 富镝有机相 */
    Fog DYSPROSIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xDECAA0, 2.0f, false);
    /** 富钬有机相 */
    Fog HOLMIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xDCC898, 2.0f, false);
    /** 富铒有机相 */
    Fog ERBIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xDAC49A, 2.0f, false);
    /** 富铥有机相 */
    Fog THULIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xD8C098, 2.0f, false);
    /** 富镱有机相 */
    Fog YTTERBIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xD6BC96, 2.0f, false);
    /** 富镥有机相 */
    Fog LUTETIUM_RICH_ORGANIC_PHASE_FOG = new Fog(0xD4B894, 2.0f, false);
    /** 四氯化铪 */
    Fog HAFNIUM_TETRACHLORIDE_FOG = new Fog(0xEAEAEC, 2.0f, false);
    /** 氟氧钽酸 */
    Fog FLUOROTANTALIC_ACID_FOG = new Fog(0xE6EAEC, 2.0f, false);
    /** 含钽溶液 */
    Fog TANTALUM_CONTAINING_SOLUTION_FOG = new Fog(0xE2E8EC, 2.0f, false);
    /** 钨酸铵溶液 */
    Fog AMMONIUM_TUNGSTATE_SOLUTION_FOG = new Fog(0xEAE8E0, 2.0f, false);
    /** 氯铂酸 */
    Fog CHLOROPLATINIC_ACID_FOG = new Fog(0xD88A2A, 2.0f, false);
    /** 液态汞 */
    Fog LIQUID_MERCURY_FOG = new Fog(0x9CA1C2, 2.0f, false);
    /** 硫酸铊溶液 */
    Fog THALLIUM_SULFATE_SOLUTION_FOG = new Fog(0xE4E8E6, 2.0f, false);
    /** 砹化银溶液 */
    Fog SILVER_ASTATIDE_SOLUTION_FOG = new Fog(0xDCDCE0, 2.0f, false);
    /** 溴化镭溶液 */
    Fog RADIUM_BROMIDE_SOLUTION_FOG = new Fog(0xE4E2D8, 2.0f, false);
    /** 铀滤液 */
    Fog URANIUM_FILTRATE_FOG = new Fog(0xD8DC9A, 2.0f, false);
    /** 铀-238溶液 */
    Fog URANIUM_238_SOLUTION_FOG = new Fog(0xD4DC8E, 2.0f, false);
    /** 硝酸锔 */
    Fog CURIUM_NITRATE_FOG = new Fog(0xE6DCC0, 2.0f, false);
    /** 硝酸锫 */
    Fog BERKELIUM_NITRATE_FOG = new Fog(0xE4D8BA, 2.0f, false);
    /** 硝酸锎 */
    Fog CALIFORNIUM_NITRATE_FOG = new Fog(0xE2D4B4, 2.0f, false);
    /** 硝酸锿 */
    Fog EINSTEINIUM_NITRATE_FOG = new Fog(0xE0D0AE, 2.0f, false);
    /** 硝酸镄 */
    Fog FERMIUM_NITRATE_FOG = new Fog(0xDECCA8, 2.0f, false);
    /** 硝酸钔 */
    Fog MENDELEVIUM_NITRATE_FOG = new Fog(0xDCC8A2, 2.0f, false);
    /** 硝酸锘 */
    Fog NOBELIUM_NITRATE_FOG = new Fog(0xDAC49C, 2.0f, false);
    /** 硝酸铹 */
    Fog LAWRENCIUM_NITRATE_FOG = new Fog(0xD8C096, 2.0f, false);
    /** 硝酸𬬻 */
    Fog RUTHERFORDIUM_NITRATE_FOG = new Fog(0xD6BC90, 2.0f, false);
    /** 硝酸𬭊 */
    Fog DUBNIUM_NITRATE_FOG = new Fog(0xD4B88A, 2.0f, false);
    /** 硝酸𬭳 */
    Fog SEABORGIUM_NITRATE_FOG = new Fog(0xD2B484, 2.0f, false);
    /** 硝酸𬭛 */
    Fog BOHRIUM_NITRATE_FOG = new Fog(0xD0B07E, 2.0f, false);
    /** 硝酸𬭶 */
    Fog HASSIUM_NITRATE_FOG = new Fog(0xCEAC78, 2.0f, false);
    /** 硝酸鿏 */
    Fog MEITNERIUM_NITRATE_FOG = new Fog(0xCCA872, 2.0f, false);
    /** 硝酸𫟼 */
    Fog DARMSTADTIUM_NITRATE_FOG = new Fog(0xCAA46C, 2.0f, false);
    /** 硝酸𬬭 */
    Fog ROENTGENIUM_NITRATE_FOG = new Fog(0xC8A066, 2.0f, false);
    /** 硝酸鿔 */
    Fog COPERNICIUM_NITRATE_FOG = new Fog(0xC69C60, 2.0f, false);
    /** 硝酸鿭 */
    Fog NIHONIUM_NITRATE_FOG = new Fog(0xC4985A, 2.0f, false);
    /** 硝酸𫓧 */
    Fog FLEROVIUM_NITRATE_FOG = new Fog(0xC29454, 2.0f, false);
    /** 硝酸镆 */
    Fog MOSCOVIUM_NITRATE_FOG = new Fog(0xC0904E, 2.0f, false);
    /** 硝酸𫟷 */
    Fog LIVERMORIUM_NITRATE_FOG = new Fog(0xBE8C48, 2.0f, false);
    /** 硝酸鿬 */
    Fog TENNESSINE_NITRATE_FOG = new Fog(0xBC8842, 2.0f, false);
    /** 硝酸鿫 */
    Fog OGANESSON_NITRATE_FOG = new Fog(0xBA843C, 2.0f, false);
    /** 硝酸鑨 */
    Fog LONGIUM_NITRATE_FOG = new Fog(0xB88036, 2.0f, false);
    /** 硝酸镾 */
    Fog MYSTERIUM_NITRATE_FOG = new Fog(0xB67C30, 2.0f, false);
    /** 液氨 */
    Fog LIQUEFIED_AMMONIA_FOG = new Fog(0xC8E0E8, 2.0f, false);
    /** 氨水 */
    Fog AMMONIA_WATER_FOG = new Fog(0xD8E8EC, 2.0f, false);
    /** 硝酸 */
    Fog NITRIC_ACID_FOG = new Fog(0xE8EAB8, 2.0f, false);
    /** 稀硝酸 */
    Fog DILUTE_NITRIC_ACID_FOG = new Fog(0xEDEFD8, 2.0f, false);
    /** 浓硝酸 */
    Fog CONCENTRATED_NITRIC_ACID_FOG = new Fog(0xE4E2A0, 2.0f, false);
    /** 王水 */
    Fog AQUA_REGIA_FOG = new Fog(0xD8A22A, 2.0f, false);
    /** 环氧乙烷 */
    Fog ETHYLENE_OXIDE_FOG = new Fog(0xDCE4E8, 2.0f, false);
    /** 乙二醇 */
    Fog ETHYLENE_GLYCOL_FOG = new Fog(0xE6EAEC, 2.0f, false);
    /** 酒精(100%) */
    Fog ALCOHOL_FOG = new Fog(0xEDF1F3, 2.0f, false);
    /** 酒精(95%) */
    Fog ALCOHOL_95_FOG = new Fog(0xEFF2F4, 2.0f, false);
    /** 酒精(75%) */
    Fog ALCOHOL_75_FOG = new Fog(0xF2F4F6, 2.0f, false);
    /** 甲苯 */
    Fog METHYLBENZENE_FOG = new Fog(0xDCE4E8, 2.0f, false);
    /** 二甲苯 */
    Fog XYLENES_FOG = new Fog(0xDCE4EA, 2.0f, false);
    /** 苯 */
    Fog BENZENE_FOG = new Fog(0xDEE6EA, 2.0f, false);
    /** 苯乙烯 */
    Fog STYRENE_FOG = new Fog(0xE0E6E8, 2.0f, false);
    /** 汽油 */
    Fog GASOLINE_FOG = new Fog(0xE8E2C0, 2.0f, false);
    /** 石脑油 */
    Fog NAPHTHA_FOG = new Fog(0xEAE4C8, 2.0f, false);
    /** 煤油 */
    Fog KEROSENE_FOG = new Fog(0xE4D89A, 2.0f, false);
    /** 柴油 */
    Fog DIESEL_OIL_FOG = new Fog(0xD8B44A, 2.0f, false);
    /** 重油 */
    Fog HEAVY_FUEL_OIL_FOG = new Fog(0x4A3A28, 2.0f, false);
    /** 润滑油 */
    Fog LUBRICATING_OIL_FOG = new Fog(0xC8A24A, 2.0f, false);
    /** 液化天然气 */
    Fog LIQUEFIED_NATURAL_GAS_FOG = new Fog(0xC0DCE8, 2.0f, false);
    /** 萃取剂(t-BAMBP) */
    Fog T_BAMBP_FOG = new Fog(0xE2DCB8, 2.0f, false);
    /** 蒸馏水 */
    Fog DISTILLED_WATER_FOG = new Fog(0xDCE8F0, 2.0f, false);
    /** 液态络合剂 */
    Fog LIQUID_CHELATING_AGENT_FOG = new Fog(0xE4E8E4, 2.0f, false);
    /** 冷却液 */
    Fog COOLANT_FOG = new Fog(0x9AD0C0, 2.0f, false);
    /** 苯甲醚 */
    Fog ANISOLE_FOG = new Fog(0xE6E8DC, 2.0f, false);
    /** 去离子水 */
    Fog DEIONIZED_WATER_FOG = new Fog(0xD8E6F0, 2.0f, false);
    /** 甲基异丁基酮 */
    Fog METHYL_ISOBUTYL_KETONE_FOG = new Fog(0xE0E8EA, 2.0f, false);
    /** 丙酮 */
    Fog ACETONE_FOG = new Fog(0xE2EAEC, 2.0f, false);
    /** 磷酸三丁酯 */
    Fog TRIBUTYL_PHOSPHATE_FOG = new Fog(0xE8E6D0, 2.0f, false);
    /** 乙基己基磷酸单-2-乙基己酯 */
    Fog P507_FOG = new Fog(0xE6E0BC, 2.0f, false);
    /** 高放废液 */
    Fog HIGH_LEVEL_LIQUID_WASTE_FOG = new Fog(0xC8C43A, 2.0f, false);


    // ==================== 化合物气体 ====================
    /** 氯化氢 */
    Fog HYDROGEN_CHLORIDE_GAS_FOG = new Fog(0xEDEDF0, 2.0f, false);
    /** 甲烷 */
    Fog METHANE_GAS_FOG = new Fog(0xC4E2E8, 2.0f, false);
    /** 乙烷 */
    Fog ETHANE_GAS_FOG = new Fog(0xB2D6DE, 2.0f, false);
    /** 乙烯 */
    Fog ETHYLENE_GAS_FOG = new Fog(0xB4DEDC, 2.0f, false);
    /** 丙烷 */
    Fog PROPANE_GAS_FOG = new Fog(0x9FC8D2, 2.0f, false);
    /** 正丁烷 */
    Fog BUTANE_GAS_FOG = new Fog(0x8CBAC6, 2.0f, false);
    Fog HYDROGEN_SULFIDE_GAS_FOG = new Fog(0xFFE3E6A8, 2.0f, false);
    Fog ACETYLENE_GAS_FOG = new Fog(0xFFD8E4F0, 2.0f, false);
    /** 一氧化碳 */
    Fog CARBON_MONOXIDE_GAS_FOG = new Fog(0xC0C4C8, 2.0f, false);
    /** 二氧化碳 */
    Fog CARBON_DIOXIDE_GAS_FOG = new Fog(0xD8DEE4, 2.0f, false);
    /** 一氧化氮 */
    Fog NITROGEN_MONOXIDE_GAS_FOG = new Fog(0xAEB4BA, 2.0f, false);
    /** 二氧化氮 */
    Fog NITROGEN_DIOXIDE_GAS_FOG = new Fog(0xB04A24, 2.0f, false);
    /** 氟化氢 */
    Fog HYDROGEN_FLUORIDE_GAS_FOG = new Fog(0xE6E8E6, 2.0f, false);
    /** 三氧化二砷 */
    Fog ARSENIC_TRIOXIDE_GAS_FOG = new Fog(0xE4E4E0, 2.0f, false);
    /** 二氧化硒 */
    Fog SELENIUM_DIOXIDE_GAS_FOG = new Fog(0xE8E4D2, 2.0f, false);
    /** 铷 */
    Fog RUBIDIUM_GAS_FOG = new Fog(0x93A874, 2.0f, false);
    /** 铯 */
    Fog CESIUM_GAS_FOG = new Fog(0x7FB8A6, 2.0f, false);
    /** 铕 */
    Fog EUROPIUM_GAS_FOG = new Fog(0xC98A96, 2.0f, false);
    /** 汞 */
    Fog MERCURY_GAS_FOG = new Fog(0xAFB2B8, 2.0f, false);
    /** 氨 */
    Fog AMMONIA_GAS_FOG = new Fog(0xDCE4E8, 2.0f, false);
    /** 石油气 */
    Fog PETROLEUM_GAS_FOG = new Fog(0xD3C9B4, 2.0f, false);
    /** 天然气 */
    Fog NATURAL_GAS_FOG = new Fog(0xCFDAC8, 2.0f, false);
    /** D-T燃料 */
    Fog D_T_FUEL_GAS_FOG = new Fog(0xC88ABE, 2.0f, false);
    /** 中子流 */
    Fog NEUTRON_FLUX_GAS_FOG = new Fog(0x8FE0C8, 2.0f, false);

    // ==================== 材料液体/气体 ====================
    /** 重氧水 */
    Fog HEAVY_OXYGEN_WATER_FOG = new Fog(0xD2E6EA, 2.0f, false);
    /** 海水 */
    Fog SEAWATER_FOG = new Fog(0x2F5F7A, 2.0f, false);
    /** 盐水 */
    Fog BRINE_FOG = new Fog(0xD8D4C8, 2.0f, false);
    /** 液化空气 */
    Fog LIQUID_AIR_FOG = new Fog(0xB4CDE0, 2.0f, false);
    /** 核废料 */
    Fog NUCLEAR_WASTE_FOG = new Fog(0x7FCB6A, 2.0f, false);
    /** 石油 */
    Fog PETROLEUM_FOG = new Fog(0x2E2A22, 2.0f, false);
    /** 液化石油气 */
    Fog LIQUEFIED_PETROLEUM_GAS_FOG = new Fog(0xE0D2A8, 2.0f, false);
    /** 尘垢杂质 */
    Fog GRIME_IMPURITIES_FOG = new Fog(0x474747, 2.0f, false);
    /** 沥青 */
    Fog ASPHALT_FOG = new Fog(0x1A1A1A, 2.0f, false);
    /** 液态乙烯 */
    Fog LIQUID_ETHYLENE_FOG = new Fog(0xD6E8DC, 2.0f, false);
    /** 氨水 */
    Fog DICHLOROETHANE_FOG = new Fog(0xDCDCE8, 2.0f, false);
    /** 水蒸气 */
    Fog STEAM_GAS_FOG = new Fog(0xF5F6F8, 2.0f, false);
    /** 乙醇 */
    Fog ETHANOL_GAS_FOG = new Fog(0xE6EEF2, 2.0f, false);

    // ==================== 流体客户端扩展配色表 ====================
    /** 默认颜色 */
    Fog DEFAULT_FOG = new Fog(0xFFFFFF, 2.0f, false);

    Map<String, Fog> FOGS = buildFogs();

    private static Map<String, Fog> buildFogs() {
        Map<String, Fog> map = new HashMap<>(512);
        map.put("liquid_hydrogen", HYDROGEN_FOG.asTranslucent());
        map.put("liquid_helium", HELIUM_FOG.asTranslucent());
        map.put("liquid_lithium", LITHIUM_FOG);
        map.put("liquid_beryllium", BERYLLIUM_FOG);
        map.put("liquid_boron", BORON_FOG);
        map.put("liquid_carbon", CARBON_FOG);
        map.put("liquid_nitrogen", LIQUID_NITROGEN_FOG);
        map.put("liquid_oxygen", OXYGEN_FOG.asTranslucent());
        map.put("liquid_fluorine", FLUORINE_FOG);
        map.put("liquid_neon", NEON_FOG);
        map.put("liquid_sodium", SODIUM_FOG);
        map.put("liquid_magnesium", MAGNESIUM_FOG);
        map.put("liquid_aluminum", ALUMINUM_FOG);
        map.put("liquid_silicon", SILICON_FOG);
        map.put("liquid_phosphorus", PHOSPHORUS_FOG);
        map.put("liquid_sulfur", SULFUR_FOG);
        map.put("liquid_chlorine", CHLORINE_FOG);
        map.put("liquid_argon", ARGON_FOG);
        map.put("liquid_potassium", POTASSIUM_FOG);
        map.put("liquid_calcium", CALCIUM_FOG);
        map.put("liquid_scandium", SCANDIUM_FOG);
        map.put("liquid_titanium", TITANIUM_FOG);
        map.put("liquid_vanadium", VANADIUM_FOG);
        map.put("liquid_chromium", CHROMIUM_FOG);
        map.put("liquid_manganese", MANGANESE_FOG);
        map.put("liquid_iron", IRON_FOG);
        map.put("liquid_cobalt", COBALT_FOG);
        map.put("liquid_nickel", NICKEL_FOG);
        map.put("liquid_copper", COPPER_FOG);
        map.put("liquid_zinc", ZINC_FOG);
        map.put("liquid_gallium", GALLIUM_FOG);
        map.put("liquid_germanium", GERMANIUM_FOG);
        map.put("liquid_arsenic", ARSENIC_FOG);
        map.put("liquid_selenium", SELENIUM_FOG);
        map.put("bromine", BROMINE_FOG);
        map.put("liquid_krypton", KRYPTON_FOG);
        map.put("liquid_rubidium", RUBIDIUM_FOG);
        map.put("liquid_strontium", STRONTIUM_FOG);
        map.put("liquid_yttrium", YTTRIUM_FOG);
        map.put("liquid_zirconium", ZIRCONIUM_FOG);
        map.put("liquid_niobium", NIOBIUM_FOG);
        map.put("liquid_molybdenum", MOLYBDENUM_FOG);
        map.put("liquid_technetium", TECHNETIUM_FOG);
        map.put("liquid_ruthenium", RUTHENIUM_FOG);
        map.put("liquid_rhodium", RHODIUM_FOG);
        map.put("liquid_palladium", PALLADIUM_FOG);
        map.put("liquid_silver", SILVER_FOG);
        map.put("liquid_cadmium", CADMIUM_FOG);
        map.put("liquid_indium", INDIUM_FOG);
        map.put("liquid_tin", TIN_FOG);
        map.put("liquid_antimony", ANTIMONY_FOG);
        map.put("liquid_tellurium", TELLURIUM_FOG);
        map.put("liquid_iodine", IODINE_FOG);
        map.put("liquid_xenon", XENON_FOG);
        map.put("liquid_cesium", CESIUM_FOG);
        map.put("liquid_barium", BARIUM_FOG);
        map.put("liquid_lanthanum", LANTHANUM_FOG);
        map.put("liquid_cerium", CERIUM_FOG);
        map.put("liquid_praseodymium", PRASEODYMIUM_FOG);
        map.put("liquid_neodymium", NEODYMIUM_FOG);
        map.put("liquid_promethium", PROMETHIUM_FOG);
        map.put("liquid_samarium", SAMARIUM_FOG);
        map.put("liquid_europium", EUROPIUM_FOG);
        map.put("liquid_gadolinium", GADOLINIUM_FOG);
        map.put("liquid_terbium", TERBIUM_FOG);
        map.put("liquid_dysprosium", DYSPROSIUM_FOG);
        map.put("liquid_holmium", HOLMIUM_FOG);
        map.put("liquid_erbium", ERBIUM_FOG);
        map.put("liquid_thulium", THULIUM_FOG);
        map.put("liquid_ytterbium", YTTERBIUM_FOG);
        map.put("liquid_lutetium", LUTETIUM_FOG);
        map.put("liquid_hafnium", HAFNIUM_FOG);
        map.put("liquid_tantalum", TANTALUM_FOG);
        map.put("liquid_tungsten", TUNGSTEN_FOG);
        map.put("liquid_rhenium", RHENIUM_FOG);
        map.put("liquid_osmium", OSMIUM_FOG);
        map.put("liquid_iridium", IRIDIUM_FOG);
        map.put("liquid_platinum", PLATINUM_FOG);
        map.put("liquid_gold", GOLD_FOG);
        map.put("mercury", MERCURY_FOG);
        map.put("liquid_thallium", THALLIUM_FOG);
        map.put("liquid_lead", LEAD_FOG);
        map.put("liquid_bismuth", BISMUTH_FOG);
        map.put("liquid_polonium", POLONIUM_FOG);
        map.put("liquid_astatine", ASTATINE_FOG);
        map.put("liquid_radon", RADON_FOG);
        map.put("liquid_francium", FRANCIUM_FOG);
        map.put("liquid_radium", RADIUM_FOG);
        map.put("liquid_actinium", ACTINIUM_FOG);
        map.put("liquid_thorium", THORIUM_FOG);
        map.put("liquid_protactinium", PROTACTINIUM_FOG);
        map.put("liquid_uranium", URANIUM_FOG);
        map.put("liquid_neptunium", NEPTUNIUM_FOG);
        map.put("liquid_plutonium", PLUTONIUM_FOG);
        map.put("liquid_americium", AMERICIUM_FOG);
        map.put("liquid_curium", CURIUM_FOG);
        map.put("liquid_berkelium", BERKELIUM_FOG);
        map.put("liquid_californium", CALIFORNIUM_FOG);
        map.put("liquid_einsteinium", EINSTEINIUM_FOG);
        map.put("liquid_fermium", FERMIUM_FOG);
        map.put("liquid_mendelevium", MENDELEVIUM_FOG);
        map.put("liquid_nobelium", NOBELIUM_FOG);
        map.put("liquid_lawrencium", LAWRENCIUM_FOG);
        map.put("liquid_rutherfordium", RUTHERFORDIUM_FOG);
        map.put("liquid_dubnium", DUBNIUM_FOG);
        map.put("liquid_seaborgium", SEABORGIUM_FOG);
        map.put("liquid_bohrium", BOHRIUM_FOG);
        map.put("liquid_hassium", HASSIUM_FOG);
        map.put("liquid_meitnerium", MEITNERIUM_FOG);
        map.put("liquid_darmstadtium", DARMSTADTIUM_FOG);
        map.put("liquid_roentgenium", ROENTGENIUM_FOG);
        map.put("liquid_copernicium", COPERNICIUM_FOG);
        map.put("liquid_nihonium", NIHONIUM_FOG);
        map.put("liquid_flerovium", FLEROVIUM_FOG);
        map.put("liquid_moscovium", MOSCOVIUM_FOG);
        map.put("liquid_livermorium", LIVERMORIUM_FOG);
        map.put("liquid_tennessine", TENNESSINE_FOG);
        map.put("liquid_oganesson", OGANESSON_FOG);
        map.put("liquid_longium", LONGIUM_FOG);
        map.put("liquid_mysterium", MYSTERIUM_FOG);
        map.put("liquid_lithium-7", LIQUID_LITHIUM_7_FOG);
        map.put("bromine-79", BROMINE_79_FOG);
        map.put("liquid_strontium-88", LIQUID_STRONTIUM_88_FOG);
        map.put("liquid_molybdenum-98", LIQUID_MOLYBDENUM_98_FOG);
        map.put("liquid_molybdenum-99", LIQUID_MOLYBDENUM_99_FOG);
        map.put("liquid_tellurium-129", LIQUID_TELLURIUM_129_FOG);
        map.put("cesium-137_solution", CESIUM_137_SOLUTION_FOG);
        map.put("liquid_gold-197", LIQUID_GOLD_197_FOG);
        map.put("hydrargyrum-196", HYDRARGYRUM_196_FOG);
        map.put("hydrargyrum-197", HYDRARGYRUM_197_FOG);
        map.put("hydrargyrum-198", HYDRARGYRUM_198_FOG);
        map.put("liquid_lead-208", LIQUID_LEAD_208_FOG);
        map.put("liquid_bismuth-209", LIQUID_BISMUTH_209_FOG);
        map.put("liquid_radium-226", LIQUID_RADIUM_226_FOG);
        map.put("liquid_thorium-230", LIQUID_THORIUM_230_FOG);
        map.put("liquid_uranium-235", LIQUID_URANIUM_235_FOG);
        map.put("liquid_uranium-238", LIQUID_URANIUM_238_FOG);
        map.put("liquid_plutonium-239", LIQUID_PLUTONIUM_239_FOG);
        map.put("liquid_plutonium-244", LIQUID_PLUTONIUM_244_FOG);
        map.put("liquid_americium-243", LIQUID_AMERICIUM_243_FOG);
        map.put("liquid_curium-244", LIQUID_CURIUM_244_FOG);
        map.put("liquid_curium-248", LIQUID_CURIUM_248_FOG);
        map.put("liquid_berkelium-249", LIQUID_BERKELIUM_249_FOG);
        map.put("liquid_californium-249", LIQUID_CALIFORNIUM_249_FOG);
        map.put("liquid_californium-252", LIQUID_CALIFORNIUM_252_FOG);
        map.put("liquid_einsteinium-253", LIQUID_EINSTEINIUM_253_FOG);
        map.put("liquid_einsteinium-254", LIQUID_EINSTEINIUM_254_FOG);
        map.put("hydrochloric_acid", HYDROCHLORIC_ACID_FOG.asTranslucent());
        map.put("dilute_hydrochloric_acid", DILUTE_HYDROCHLORIC_ACID_FOG.asTranslucent());
        map.put("concentrated_hydrochloric_acid", CONCENTRATED_HYDROCHLORIC_ACID_FOG.asTranslucent());
        map.put("hydrogen_peroxide", HYDROGEN_PEROXIDE_FOG.asTranslucent());
        map.put("hydrogen_cyanide", HYDROGEN_CYANIDE_FOG.asTranslucent());
        map.put("lithium_sulfate_solution", LITHIUM_SULFATE_SOLUTION_FOG);
        map.put("lithium_carbonate_solution", LITHIUM_CARBONATE_SOLUTION_FOG);
        map.put("lithium_chloride_solution", LITHIUM_CHLORIDE_SOLUTION_FOG);
        map.put("boric_acid_solution", BORIC_ACID_SOLUTION_FOG.asTranslucent());
        map.put("hydrofluoric_acid", HYDROFLUORIC_ACID_FOG.asTranslucent());
        map.put("sodium_carbonate_solution", SODIUM_CARBONATE_SOLUTION_FOG);
        map.put("sodium_hydroxide_solution", SODIUM_HYDROXIDE_SOLUTION_FOG);
        map.put("saturated_sodium_chloride_solution", SATURATED_SODIUM_CHLORIDE_SOLUTION_FOG);
        map.put("sodium_peroxide_sodium_hydroxide_mixed_solution", SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_FOG);
        map.put("magnesium_chloride_solution", MAGNESIUM_CHLORIDE_SOLUTION_FOG);
        map.put("liquid_white_phosphorus", LIQUID_WHITE_PHOSPHORUS_FOG);
        map.put("sulfuric_acid", SULFURIC_ACID_FOG.asTranslucent());
        map.put("dilute_sulfuric_acid", DILUTE_SULFURIC_ACID_FOG.asTranslucent());
        map.put("concentrated_sulfuric_acid", CONCENTRATED_SULFURIC_ACID_FOG.asTranslucent());
        map.put("trichlorosilane", TRICHLOROSILANE_FOG);
        map.put("phosphoric_acid", PHOSPHORIC_ACID_FOG.asTranslucent());
        map.put("sulfur_dioxide", SULFUR_DIOXIDE_FOG);
        map.put("sulfur_trioxide", SULFUR_TRIOXIDE_FOG);
        map.put("potassium_chloride_solution", POTASSIUM_CHLORIDE_SOLUTION_FOG);
        map.put("titanium_tetrachloride_solution", TITANIUM_TETRACHLORIDE_SOLUTION_FOG);
        map.put("sodium_chromate_solution", SODIUM_CHROMATE_SOLUTION_FOG);
        map.put("manganese_sulfate_solution", MANGANESE_SULFATE_SOLUTION_FOG);
        map.put("cobaltous_sulfate_solution", COBALTOUS_SULFATE_SOLUTION_FOG);
        map.put("gallium_hydroxide_solution", GALLIUM_HYDROXIDE_SOLUTION_FOG);
        map.put("germanium_tetrachloride", GERMANIUM_TETRACHLORIDE_FOG);
        map.put("selenious_acid_solution", SELENIOUS_ACID_SOLUTION_FOG);
        map.put("hydrobromic_acid", HYDROBROMIC_ACID_FOG.asTranslucent());
        map.put("bromobenzene", BROMOBENZENE_FOG);
        map.put("zirconium_tetrachloride", ZIRCONIUM_TETRACHLORIDE_FOG);
        map.put("fluoroniobic_acid", FLUORONIOBIC_ACID_FOG);
        map.put("niobium_containing_solution", NIOBIUM_CONTAINING_SOLUTION_FOG);
        map.put("chloropalladic_acid", CHLOROPALLADIC_ACID_FOG);
        map.put("lanthanum_rich_organic_phase", LANTHANUM_RICH_ORGANIC_PHASE_FOG);
        map.put("cerium_rich_organic_phase", CERIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("praseodymium_rich_organic_phase", PRASEODYMIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("neodymium_rich_organic_phase", NEODYMIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("samarium_rich_organic_phase", SAMARIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("europium_rich_organic_phase", EUROPIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("gadolinium_rich_organic_phase", GADOLINIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("terbium_rich_organic_phase", TERBIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("dysprosium_rich_organic_phase", DYSPROSIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("holmium_rich_organic_phase", HOLMIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("erbium_rich_organic_phase", ERBIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("thulium_rich_organic_phase", THULIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("ytterbium_rich_organic_phase", YTTERBIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("lutetium_rich_organic_phase", LUTETIUM_RICH_ORGANIC_PHASE_FOG);
        map.put("hafnium_tetrachloride", HAFNIUM_TETRACHLORIDE_FOG);
        map.put("fluorotantalic_acid", FLUOROTANTALIC_ACID_FOG);
        map.put("tantalum_containing_solution", TANTALUM_CONTAINING_SOLUTION_FOG);
        map.put("ammonium_tungstate_solution", AMMONIUM_TUNGSTATE_SOLUTION_FOG);
        map.put("chloroplatinic_acid", CHLOROPLATINIC_ACID_FOG);
        map.put("liquid_mercury", LIQUID_MERCURY_FOG);
        map.put("thallium_sulfate_solution", THALLIUM_SULFATE_SOLUTION_FOG);
        map.put("silver_astatide_solution", SILVER_ASTATIDE_SOLUTION_FOG);
        map.put("radium_bromide_solution", RADIUM_BROMIDE_SOLUTION_FOG);
        map.put("uranium_filtrate", URANIUM_FILTRATE_FOG);
        map.put("uranium_238_solution", URANIUM_238_SOLUTION_FOG);
        map.put("curium_nitrate", CURIUM_NITRATE_FOG);
        map.put("berkelium_nitrate", BERKELIUM_NITRATE_FOG);
        map.put("californium_nitrate", CALIFORNIUM_NITRATE_FOG);
        map.put("einsteinium_nitrate", EINSTEINIUM_NITRATE_FOG);
        map.put("fermium_nitrate", FERMIUM_NITRATE_FOG);
        map.put("mendelevium_nitrate", MENDELEVIUM_NITRATE_FOG);
        map.put("nobelium_nitrate", NOBELIUM_NITRATE_FOG);
        map.put("lawrencium_nitrate", LAWRENCIUM_NITRATE_FOG);
        map.put("rutherfordium_nitrate", RUTHERFORDIUM_NITRATE_FOG);
        map.put("dubnium_nitrate", DUBNIUM_NITRATE_FOG);
        map.put("seaborgium_nitrate", SEABORGIUM_NITRATE_FOG);
        map.put("bohrium_nitrate", BOHRIUM_NITRATE_FOG);
        map.put("hassium_nitrate", HASSIUM_NITRATE_FOG);
        map.put("meitnerium_nitrate", MEITNERIUM_NITRATE_FOG);
        map.put("darmstadtium_nitrate", DARMSTADTIUM_NITRATE_FOG);
        map.put("roentgenium_nitrate", ROENTGENIUM_NITRATE_FOG);
        map.put("copernicium_nitrate", COPERNICIUM_NITRATE_FOG);
        map.put("nihonium_nitrate", NIHONIUM_NITRATE_FOG);
        map.put("flerovium_nitrate", FLEROVIUM_NITRATE_FOG);
        map.put("moscovium_nitrate", MOSCOVIUM_NITRATE_FOG);
        map.put("livermorium_nitrate", LIVERMORIUM_NITRATE_FOG);
        map.put("tennessine_nitrate", TENNESSINE_NITRATE_FOG);
        map.put("oganesson_nitrate", OGANESSON_NITRATE_FOG);
        map.put("longium_nitrate", LONGIUM_NITRATE_FOG);
        map.put("mysterium_nitrate", MYSTERIUM_NITRATE_FOG);
        map.put("liquefied_ammonia", LIQUEFIED_AMMONIA_FOG.asTranslucent());
        map.put("ammonia_water", AMMONIA_WATER_FOG.asTranslucent());
        map.put("nitric_acid", NITRIC_ACID_FOG.asTranslucent());
        map.put("dilute_nitric_acid", DILUTE_NITRIC_ACID_FOG.asTranslucent());
        map.put("concentrated_nitric_acid", CONCENTRATED_NITRIC_ACID_FOG.asTranslucent());
        map.put("aqua_regia", AQUA_REGIA_FOG.asTranslucent());
        map.put("ethylene_oxide_gas", ETHYLENE_OXIDE_FOG.asTranslucent());
        map.put("ethylene_glycol", ETHYLENE_GLYCOL_FOG.asTranslucent());
        map.put("alcohol", ALCOHOL_FOG.asTranslucent());
        map.put("alcohol_95", ALCOHOL_95_FOG.asTranslucent());
        map.put("alcohol_75", ALCOHOL_75_FOG.asTranslucent());
        map.put("methylbenzene", METHYLBENZENE_FOG.asTranslucent());
        map.put("xylenes", XYLENES_FOG.asTranslucent());
        map.put("benzene", BENZENE_FOG.asTranslucent());
        map.put("styrene", STYRENE_FOG.asTranslucent());
        map.put("gasoline", GASOLINE_FOG);
        map.put("naphtha", NAPHTHA_FOG);
        map.put("kerosene", KEROSENE_FOG);
        map.put("diesel_oil", DIESEL_OIL_FOG);
        map.put("heavy_fuel_oil", HEAVY_FUEL_OIL_FOG);
        map.put("lubricating_oil", LUBRICATING_OIL_FOG);
        map.put("liquefied_natural_gas", LIQUEFIED_NATURAL_GAS_FOG.asTranslucent());
        map.put("t_bambp", T_BAMBP_FOG);
        map.put("distilled_water", DISTILLED_WATER_FOG.asTranslucent());
        map.put("liquid_chelating_agent", LIQUID_CHELATING_AGENT_FOG);
        map.put("coolant", COOLANT_FOG);
        map.put("anisole", ANISOLE_FOG.asTranslucent());
        map.put("deionized_water", DEIONIZED_WATER_FOG.asTranslucent());
        map.put("methyl_isobutyl_ketone", METHYL_ISOBUTYL_KETONE_FOG.asTranslucent());
        map.put("acetone", ACETONE_FOG.asTranslucent());
        map.put("tributyl_phosphate", TRIBUTYL_PHOSPHATE_FOG);
        map.put("p507", P507_FOG);
        map.put("high_level_liquid_waste", HIGH_LEVEL_LIQUID_WASTE_FOG);
        map.put("hydrogen_gas", HYDROGEN_FOG.asTranslucent());
        map.put("helium_gas", HELIUM_FOG.asTranslucent());
        map.put("lithium_vapor", LITHIUM_FOG.asTranslucent());
        map.put("beryllium_vapor", BERYLLIUM_FOG.asTranslucent());
        map.put("boron_vapor", BORON_FOG.asTranslucent());
        map.put("carbon_vapor", CARBON_FOG.asTranslucent());
        map.put("nitrogen_gas", NITROGEN_FOG.asTranslucent());
        map.put("oxygen_gas", OXYGEN_FOG.asTranslucent());
        map.put("fluorine_gas", FLUORINE_FOG.asTranslucent());
        map.put("neon_gas", NEON_FOG.asTranslucent());
        map.put("sodium_vapor", SODIUM_FOG.asTranslucent());
        map.put("magnesium_vapor", MAGNESIUM_FOG.asTranslucent());
        map.put("aluminum_vapor", ALUMINUM_FOG.asTranslucent());
        map.put("silicon_vapor", SILICON_FOG.asTranslucent());
        map.put("phosphorus_vapor", PHOSPHORUS_FOG.asTranslucent());
        map.put("sulfur_vapor", SULFUR_FOG.asTranslucent());
        map.put("chlorine_gas", CHLORINE_FOG.asTranslucent());
        map.put("argon_gas", ARGON_FOG.asTranslucent());
        map.put("potassium_vapor", POTASSIUM_FOG.asTranslucent());
        map.put("calcium_vapor", CALCIUM_FOG.asTranslucent());
        map.put("scandium_vapor", SCANDIUM_FOG.asTranslucent());
        map.put("titanium_vapor", TITANIUM_FOG.asTranslucent());
        map.put("vanadium_vapor", VANADIUM_FOG.asTranslucent());
        map.put("chromium_vapor", CHROMIUM_FOG.asTranslucent());
        map.put("manganese_vapor", MANGANESE_FOG.asTranslucent());
        map.put("iron_vapor", IRON_FOG.asTranslucent());
        map.put("cobalt_vapor", COBALT_FOG.asTranslucent());
        map.put("nickel_vapor", NICKEL_FOG.asTranslucent());
        map.put("copper_vapor", COPPER_FOG.asTranslucent());
        map.put("zinc_vapor", ZINC_FOG.asTranslucent());
        map.put("gallium_vapor", GALLIUM_FOG.asTranslucent());
        map.put("germanium_vapor", GERMANIUM_FOG.asTranslucent());
        map.put("arsenic_vapor", ARSENIC_FOG.asTranslucent());
        map.put("selenium_vapor", SELENIUM_FOG.asTranslucent());
        map.put("bromine_vapor", BROMINE_FOG.asTranslucent());
        map.put("krypton_gas", KRYPTON_FOG.asTranslucent());
        map.put("rubidium_vapor", RUBIDIUM_FOG.asTranslucent());
        map.put("strontium_vapor", STRONTIUM_FOG.asTranslucent());
        map.put("yttrium_vapor", YTTRIUM_FOG.asTranslucent());
        map.put("zirconium_vapor", ZIRCONIUM_FOG.asTranslucent());
        map.put("niobium_vapor", NIOBIUM_FOG.asTranslucent());
        map.put("molybdenum_vapor", MOLYBDENUM_FOG.asTranslucent());
        map.put("technetium_vapor", TECHNETIUM_FOG.asTranslucent());
        map.put("ruthenium_vapor", RUTHENIUM_FOG.asTranslucent());
        map.put("rhodium_vapor", RHODIUM_FOG.asTranslucent());
        map.put("palladium_vapor", PALLADIUM_FOG.asTranslucent());
        map.put("silver_vapor", SILVER_FOG.asTranslucent());
        map.put("cadmium_vapor", CADMIUM_FOG.asTranslucent());
        map.put("indium_vapor", INDIUM_FOG.asTranslucent());
        map.put("tin_vapor", TIN_FOG.asTranslucent());
        map.put("antimony_vapor", ANTIMONY_FOG.asTranslucent());
        map.put("tellurium_vapor", TELLURIUM_FOG.asTranslucent());
        map.put("iodine_vapor", IODINE_FOG.asTranslucent());
        map.put("xenon_gas", XENON_FOG.asTranslucent());
        map.put("cesium_vapor", CESIUM_FOG.asTranslucent());
        map.put("barium_vapor", BARIUM_FOG.asTranslucent());
        map.put("lanthanum_vapor", LANTHANUM_FOG.asTranslucent());
        map.put("cerium_vapor", CERIUM_FOG.asTranslucent());
        map.put("praseodymium_vapor", PRASEODYMIUM_FOG.asTranslucent());
        map.put("neodymium_vapor", NEODYMIUM_FOG.asTranslucent());
        map.put("promethium_vapor", PROMETHIUM_FOG.asTranslucent());
        map.put("samarium_vapor", SAMARIUM_FOG.asTranslucent());
        map.put("europium_vapor", EUROPIUM_FOG.asTranslucent());
        map.put("gadolinium_vapor", GADOLINIUM_FOG.asTranslucent());
        map.put("terbium_vapor", TERBIUM_FOG.asTranslucent());
        map.put("dysprosium_vapor", DYSPROSIUM_FOG.asTranslucent());
        map.put("holmium_vapor", HOLMIUM_FOG.asTranslucent());
        map.put("erbium_vapor", ERBIUM_FOG.asTranslucent());
        map.put("thulium_vapor", THULIUM_FOG.asTranslucent());
        map.put("ytterbium_vapor", YTTERBIUM_FOG.asTranslucent());
        map.put("lutetium_vapor", LUTETIUM_FOG.asTranslucent());
        map.put("hafnium_vapor", HAFNIUM_FOG.asTranslucent());
        map.put("tantalum_vapor", TANTALUM_FOG.asTranslucent());
        map.put("tungsten_vapor", TUNGSTEN_FOG.asTranslucent());
        map.put("rhenium_vapor", RHENIUM_FOG.asTranslucent());
        map.put("osmium_vapor", OSMIUM_FOG.asTranslucent());
        map.put("iridium_vapor", IRIDIUM_FOG.asTranslucent());
        map.put("platinum_vapor", PLATINUM_FOG.asTranslucent());
        map.put("gold_vapor", GOLD_FOG.asTranslucent());
        map.put("mercury_vapor", MERCURY_FOG.asTranslucent());
        map.put("thallium_vapor", THALLIUM_FOG.asTranslucent());
        map.put("lead_vapor", LEAD_FOG.asTranslucent());
        map.put("bismuth_vapor", BISMUTH_FOG.asTranslucent());
        map.put("polonium_vapor", POLONIUM_FOG.asTranslucent());
        map.put("astatine_vapor", ASTATINE_FOG.asTranslucent());
        map.put("radon_gas", RADON_FOG.asTranslucent());
        map.put("francium_vapor", FRANCIUM_FOG.asTranslucent());
        map.put("radium_vapor", RADIUM_FOG.asTranslucent());
        map.put("actinium_vapor", ACTINIUM_FOG.asTranslucent());
        map.put("thorium_vapor", THORIUM_FOG.asTranslucent());
        map.put("protactinium_vapor", PROTACTINIUM_FOG.asTranslucent());
        map.put("uranium_vapor", URANIUM_FOG.asTranslucent());
        map.put("neptunium_vapor", NEPTUNIUM_FOG.asTranslucent());
        map.put("plutonium_vapor", PLUTONIUM_FOG.asTranslucent());
        map.put("americium_vapor", AMERICIUM_FOG.asTranslucent());
        map.put("curium_vapor", CURIUM_FOG.asTranslucent());
        map.put("berkelium_vapor", BERKELIUM_FOG.asTranslucent());
        map.put("californium_vapor", CALIFORNIUM_FOG.asTranslucent());
        map.put("einsteinium_vapor", EINSTEINIUM_FOG.asTranslucent());
        map.put("fermium_vapor", FERMIUM_FOG.asTranslucent());
        map.put("mendelevium_vapor", MENDELEVIUM_FOG.asTranslucent());
        map.put("nobelium_vapor", NOBELIUM_FOG.asTranslucent());
        map.put("lawrencium_vapor", LAWRENCIUM_FOG.asTranslucent());
        map.put("rutherfordium_vapor", RUTHERFORDIUM_FOG.asTranslucent());
        map.put("dubnium_vapor", DUBNIUM_FOG.asTranslucent());
        map.put("seaborgium_vapor", SEABORGIUM_FOG.asTranslucent());
        map.put("bohrium_vapor", BOHRIUM_FOG.asTranslucent());
        map.put("hassium_vapor", HASSIUM_FOG.asTranslucent());
        map.put("meitnerium_vapor", MEITNERIUM_FOG.asTranslucent());
        map.put("darmstadtium_vapor", DARMSTADTIUM_FOG.asTranslucent());
        map.put("roentgenium_vapor", ROENTGENIUM_FOG.asTranslucent());
        map.put("copernicium_vapor", COPERNICIUM_FOG.asTranslucent());
        map.put("nihonium_vapor", NIHONIUM_FOG.asTranslucent());
        map.put("flerovium_vapor", FLEROVIUM_FOG.asTranslucent());
        map.put("moscovium_vapor", MOSCOVIUM_FOG.asTranslucent());
        map.put("livermorium_vapor", LIVERMORIUM_FOG.asTranslucent());
        map.put("tennessine_vapor", TENNESSINE_FOG.asTranslucent());
        map.put("oganesson_gas", OGANESSON_FOG.asTranslucent());
        map.put("longium_vapor", LONGIUM_FOG.asTranslucent());
        map.put("mysterium_vapor", MYSTERIUM_FOG.asTranslucent());
        map.put("hydrogen-2_gas", HYDROGEN_2_FOG.asTranslucent());
        map.put("hydrogen-3_gas", HYDROGEN_3_FOG.asTranslucent());
        map.put("helium-4_gas", HELIUM_4_FOG.asTranslucent());
        map.put("nitrogen-14_gas", NITROGEN_14_FOG.asTranslucent());
        map.put("nitrogen-15_gas", NITROGEN_15_FOG.asTranslucent());
        map.put("oxygen-18_gas", OXYGEN_18_FOG.asTranslucent());
        map.put("neon-20_gas", NEON_20_FOG.asTranslucent());
        map.put("argon-40_gas", ARGON_40_FOG.asTranslucent());
        map.put("titanium-48_gas", TITANIUM_48_GAS_FOG.asTranslucent());
        map.put("titanium-50_gas", TITANIUM_50_GAS_FOG.asTranslucent());
        map.put("krypton-84_gas", KRYPTON_84_FOG.asTranslucent());
        map.put("xenon-132_gas", XENON_132_FOG.asTranslucent());
        map.put("radon-222_gas", RADON_222_FOG.asTranslucent());
        map.put("copernicium-285_gas", COPERNICIUM_285_GAS_FOG.asTranslucent());
        map.put("oganesson-294_gas", OGANESSON_294_FOG.asTranslucent());
        map.put("hydrogen_chloride_gas", HYDROGEN_CHLORIDE_GAS_FOG.asTranslucent());
        map.put("methane_gas", METHANE_GAS_FOG.asTranslucent());
        map.put("ethane_gas", ETHANE_GAS_FOG.asTranslucent());
        map.put("ethylene_gas", ETHYLENE_GAS_FOG.asTranslucent());
        map.put("propane_gas", PROPANE_GAS_FOG.asTranslucent());
        map.put("butane", BUTANE_GAS_FOG.asTranslucent());
        map.put("hydrogen_sulfide", HYDROGEN_SULFIDE_GAS_FOG.asTranslucent());
        map.put("acetylene", ACETYLENE_GAS_FOG.asTranslucent());
        map.put("carbon_monoxide_gas", CARBON_MONOXIDE_GAS_FOG.asTranslucent());
        map.put("carbon_dioxide_gas", CARBON_DIOXIDE_GAS_FOG.asTranslucent());
        map.put("nitrogen_monoxide_gas", NITROGEN_MONOXIDE_GAS_FOG.asTranslucent());
        map.put("nitrogen_dioxide_gas", NITROGEN_DIOXIDE_GAS_FOG.asTranslucent());
        map.put("hydrogen_fluoride_gas", HYDROGEN_FLUORIDE_GAS_FOG.asTranslucent());
        map.put("arsenic_trioxide_gas", ARSENIC_TRIOXIDE_GAS_FOG.asTranslucent());
        map.put("selenium_dioxide_gas", SELENIUM_DIOXIDE_GAS_FOG.asTranslucent());
        map.put("rubidium_gas", RUBIDIUM_GAS_FOG.asTranslucent());
        map.put("cesium_gas", CESIUM_GAS_FOG.asTranslucent());
        map.put("europium_gas", EUROPIUM_GAS_FOG.asTranslucent());
        map.put("mercury_gas", MERCURY_GAS_FOG.asTranslucent());
        map.put("ammonia_gas", AMMONIA_GAS_FOG.asTranslucent());
        map.put("petroleum_gas", PETROLEUM_GAS_FOG.asTranslucent());
        map.put("natural_gas", NATURAL_GAS_FOG.asTranslucent());
        map.put("d_t_fuel_gas", D_T_FUEL_GAS_FOG.asTranslucent());
        map.put("neutron_flux_gas", NEUTRON_FLUX_GAS_FOG.asTranslucent());

        // 材料液体/气体
        map.put("heavy_oxygen_water", HEAVY_OXYGEN_WATER_FOG.asTranslucent());
        map.put("seawater", SEAWATER_FOG.asTranslucent());
        map.put("brine", BRINE_FOG.asTranslucent());
        map.put("liquid_air", LIQUID_AIR_FOG);
        map.put("nuclear_waste", NUCLEAR_WASTE_FOG);
        map.put("petroleum", PETROLEUM_FOG);
        map.put("liquefied_petroleum_gas", LIQUEFIED_PETROLEUM_GAS_FOG.asTranslucent());
        map.put("asphalt", ASPHALT_FOG);
        map.put("liquid_ethylene", LIQUID_ETHYLENE_FOG);
        map.put("dichloroethane", DICHLOROETHANE_FOG);
        map.put("steam_gas", STEAM_GAS_FOG.asTranslucent());
        map.put("water_vapor", STEAM_GAS_FOG.asTranslucent());
        map.put("d-t_fuel", D_T_FUEL_GAS_FOG.asTranslucent());
        map.put("ethanol_gas", ETHANOL_GAS_FOG.asTranslucent());
        map.put("liquid_grime_impurities", GRIME_IMPURITIES_FOG);
        map.put("grime_impurities_gas", GRIME_IMPURITIES_FOG.asTranslucent());
        return Map.copyOf(map);
    }

    static void renderTintedTexture(GuiGraphicsExtractor graphics, Identifier texture,
                                    int textureWidth, int textureHeight,
                                    int x, int y, int width, int height, int color) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, 0.0F, 0.0F, width, height, textureWidth, textureHeight,
                (color & 0xFFFFFF) | 0xFF000000);
    }

    static void renderGasTinted(GuiGraphicsExtractor graphics, int x, int y, int width, int height, int color) {
        int frame = (int) ((System.currentTimeMillis() / 64L) % 10);
        float v = frame * 16.0F;
        graphics.blit(RenderPipelines.GUI_TEXTURED, GAS_TEXTURE, x, y, 0.0F, v, width, height, 16, 160,
                (color & 0xFFFFFF) | 0xFF000000);
    }

    static void renderGasIcon(GuiGraphicsExtractor graphics, int x, int y, int width, int height, int color) {
        renderGasTinted(graphics, x, y, width, height, color);
    }
}
