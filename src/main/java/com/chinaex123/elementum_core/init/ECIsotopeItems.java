package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.GasBucketItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


/** 同位素物品 */
public interface ECIsotopeItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);
    
    /** 锂-6 */
    DeferredItem<Item> LITHIUM_6 = ITEMS.registerItem("lithium-6", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锂-7 */
    DeferredItem<Item> LITHIUM_7 = ITEMS.registerItem("lithium-7", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铍-9 */
    DeferredItem<Item> BERYLLIUM_9 = ITEMS.registerItem("beryllium-9", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硼-11 */
    DeferredItem<Item> BORON_11 = ITEMS.registerItem("boron-11", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳-12 */
    DeferredItem<Item> CARBON_12 = ITEMS.registerItem("carbon-12", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳-13 */
    DeferredItem<Item> CARBON_13 = ITEMS.registerItem("carbon-13", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳-14 */
    DeferredItem<Item> CARBON_14 = ITEMS.registerItem("carbon-14", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钾-39 */
    DeferredItem<Item> POTASSIUM_39 = ITEMS.registerItem("potassium-39", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钾-40 */
    DeferredItem<Item> POTASSIUM_40 = ITEMS.registerItem("potassium-40", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钙-40 */
    DeferredItem<Item> CALCIUM_40 = ITEMS.registerItem("calcium-40", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钙-48 */
    DeferredItem<Item> CALCIUM_48 = ITEMS.registerItem("calcium-48", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钛-48 */
    DeferredItem<Item> TITANIUM_48 = ITEMS.registerItem("titanium-48", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钛-50 */
    DeferredItem<Item> TITANIUM_50 = ITEMS.registerItem("titanium-50", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钒-51 */
    DeferredItem<Item> VANADIUM_51 = ITEMS.registerItem("vanadium-51", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铬-54 */
    DeferredItem<Item> CHROMIUM_54 = ITEMS.registerItem("chromium-54", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锰-55 */
    DeferredItem<Item> MANGANESE_55 = ITEMS.registerItem("manganese-55", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铁-58 */
    DeferredItem<Item> IRON_58 = ITEMS.registerItem("iron-58", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钴-59 */
    DeferredItem<Item> COBALT_59 = ITEMS.registerItem("cobalt-59", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钴-60 */
    DeferredItem<Item> COBALT_60 = ITEMS.registerItem("cobalt-60", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镍-64 */
    DeferredItem<Item> NICKEL_64 = ITEMS.registerItem("nickel-64", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锌-64 */
    DeferredItem<Item> ZINC_64 = ITEMS.registerItem("zinc-64", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锌-70 */
    DeferredItem<Item> ZINC_70 = ITEMS.registerItem("zinc-70", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镓-69 */
    DeferredItem<Item> GALLIUM_69 = ITEMS.registerItem("gallium-69", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锗-74 */
    DeferredItem<Item> GERMANIUM_74 = ITEMS.registerItem("germanium-74", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 砷-75 */
    DeferredItem<Item> ARSENIC_75 = ITEMS.registerItem("arsenic-75", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硒-80 */
    DeferredItem<Item> SELENIUM_80 = ITEMS.registerItem("selenium-80", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铷-85 */
    DeferredItem<Item> RUBIDIUM_85 = ITEMS.registerItem("rubidium-85", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锶-88 */
    DeferredItem<Item> STRONTIUM_88 = ITEMS.registerItem("strontium-88", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钇-88 */
    DeferredItem<Item> YTTRIUM_88 = ITEMS.registerItem("yttrium-88", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钇-89 */
    DeferredItem<Item> YTTRIUM_89 = ITEMS.registerItem("yttrium-89", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锆-90 */
    DeferredItem<Item> ZIRCONIUM_90 = ITEMS.registerItem("zirconium-90", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铌-93 */
    DeferredItem<Item> NIOBIUM_93 = ITEMS.registerItem("niobium-93", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钼-98 */
    DeferredItem<Item> MOLYBDENUM_98 = ITEMS.registerItem("molybdenum-98", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钼-99 */
    DeferredItem<Item> MOLYBDENUM_99 = ITEMS.registerItem("molybdenum-99", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锝-98 */
    DeferredItem<Item> TECHNETIUM_98 = ITEMS.registerItem("technetium-98", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锝-99 */
    DeferredItem<Item> TECHNETIUM_99 = ITEMS.registerItem("technetium-99", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钌-102 */
    DeferredItem<Item> RUTHENIUM_102 = ITEMS.registerItem("ruthenium-102", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铑-103 */
    DeferredItem<Item> RHODIUM_103 = ITEMS.registerItem("rhodium-103", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钯-106 */
    DeferredItem<Item> PALLADIUM_106 = ITEMS.registerItem("palladium-106", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 银-107 */
    DeferredItem<Item> SILVER_107 = ITEMS.registerItem("silver-107", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镉-114 */
    DeferredItem<Item> CADMIUM_114 = ITEMS.registerItem("cadmium-114", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铟-113 */
    DeferredItem<Item> INDIUM_113 = ITEMS.registerItem("indium-113", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锡-120 */
    DeferredItem<Item> TIN_120 = ITEMS.registerItem("tin-120", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锑-121 */
    DeferredItem<Item> ANTIMONY_121 = ITEMS.registerItem("antimony-121", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碲-129 */
    DeferredItem<Item> TELLURIUM_129 = ITEMS.registerItem("tellurium-129", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碲-130 */
    DeferredItem<Item> TELLURIUM_130 = ITEMS.registerItem("tellurium-130", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碘-127 */
    DeferredItem<Item> IODINE_127 = ITEMS.registerItem("iodine-127", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铯-133 */
    DeferredItem<Item> CESIUM_133 = ITEMS.registerItem("cesium-133", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铯-137 */
    DeferredItem<Item> CESIUM_137 = ITEMS.registerItem("cesium-137", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钡-133 */
    DeferredItem<Item> BARIUM_133 = ITEMS.registerItem("barium-133", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镧-138 */
    DeferredItem<Item> LANTHANUM_138 = ITEMS.registerItem("lanthanum-138", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镧-139 */
    DeferredItem<Item> LANTHANUM_139 = ITEMS.registerItem("lanthanum-139", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铈-140 */
    DeferredItem<Item> CERIUM_140 = ITEMS.registerItem("cerium-140", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镨-141 */
    DeferredItem<Item> PRASEODYMIUM_141 = ITEMS.registerItem("praseodymium-141", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钕-145 */
    DeferredItem<Item> NEODYMIUM_145 = ITEMS.registerItem("neodymium-145", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钷-145 */
    DeferredItem<Item> PROMETHIUM_145 = ITEMS.registerItem("promethium-145", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钷-147 */
    DeferredItem<Item> PROMETHIUM_147 = ITEMS.registerItem("promethium-147", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钐-145 */
    DeferredItem<Item> SAMARIUM_145 = ITEMS.registerItem("samarium-145", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钐-152 */
    DeferredItem<Item> SAMARIUM_152 = ITEMS.registerItem("samarium-152", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铕-153 */
    DeferredItem<Item> EUROPIUM_153 = ITEMS.registerItem("europium-153", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钆-158 */
    DeferredItem<Item> GADOLINIUM_158 = ITEMS.registerItem("gadolinium-158", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铽-159 */
    DeferredItem<Item> TERBIUM_159 = ITEMS.registerItem("terbium-159", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镝-164 */
    DeferredItem<Item> DYSPROSIUM_164 = ITEMS.registerItem("dysprosium-164", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钬-165 */
    DeferredItem<Item> HOLMIUM_165 = ITEMS.registerItem("holmium-165", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铒-166 */
    DeferredItem<Item> ERBIUM_166 = ITEMS.registerItem("erbium-166", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铥-169 */
    DeferredItem<Item> THULIUM_169 = ITEMS.registerItem("thulium-169", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镱-174 */
    DeferredItem<Item> YTTERBIUM_174 = ITEMS.registerItem("ytterbium-174", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镥-175 */
    DeferredItem<Item> LUTETIUM_175 = ITEMS.registerItem("lutetium-175", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铪-180 */
    DeferredItem<Item> HAFNIUM_180 = ITEMS.registerItem("hafnium-180", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钽-181 */
    DeferredItem<Item> TANTALUM_181 = ITEMS.registerItem("tantalum-181", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钨-184 */
    DeferredItem<Item> TUNGSTEN_184 = ITEMS.registerItem("tungsten-184", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铼-185 */
    DeferredItem<Item> RHENIUM_185 = ITEMS.registerItem("rhenium-185", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锇-192 */
    DeferredItem<Item> OSMIUM_192 = ITEMS.registerItem("osmium-192", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铱-192 */
    DeferredItem<Item> IRIDIUM_192 = ITEMS.registerItem("iridium-192", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铱-193 */
    DeferredItem<Item> IRIDIUM_193 = ITEMS.registerItem("iridium-193", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铂-195 */
    DeferredItem<Item> PLATINUM_195 = ITEMS.registerItem("platinum-195", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 金-197 */
    DeferredItem<Item> GOLD_197 = ITEMS.registerItem("gold-197", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铊-205 */
    DeferredItem<Item> THALLIUM_205 = ITEMS.registerItem("thallium-205", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铅-208 */
    DeferredItem<Item> LEAD_208 = ITEMS.registerItem("lead-208", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铋-209 */
    DeferredItem<Item> BISMUTH_209 = ITEMS.registerItem("bismuth-209", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钋-209 */
    DeferredItem<Item> POLONIUM_209 = ITEMS.registerItem("polonium-209", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 砹-210 */
    DeferredItem<Item> ASTATINE_210 = ITEMS.registerItem("astatine-210", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钫-223 */
    DeferredItem<Item> FRANCIUM_223 = ITEMS.registerItem("francium-223", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镭-226 */
    DeferredItem<Item> RADIUM_226 = ITEMS.registerItem("radium-226", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锕-227 */
    DeferredItem<Item> ACTINIUM_227 = ITEMS.registerItem("actinium-227", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钍-229 */
    DeferredItem<Item> THORIUM_229 = ITEMS.registerItem("thorium-229", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钍-230 */
    DeferredItem<Item> THORIUM_230 = ITEMS.registerItem("thorium-230", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钍-232 */
    DeferredItem<Item> THORIUM_232 = ITEMS.registerItem("thorium-232", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钍-233 */
    DeferredItem<Item> THORIUM_233 = ITEMS.registerItem("thorium-233", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镤-231 */
    DeferredItem<Item> PROTACTINIUM_231 = ITEMS.registerItem("protactinium-231", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镤-233 */
    DeferredItem<Item> PROTACTINIUM_233 = ITEMS.registerItem("protactinium-233", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铀-233 */
    DeferredItem<Item> URANIUM_233 = ITEMS.registerItem("uranium-233", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铀-234 */
    DeferredItem<Item> URANIUM_234 = ITEMS.registerItem("uranium-234", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铀-235 */
    DeferredItem<Item> URANIUM_235 = ITEMS.registerItem("uranium-235", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铀-237 */
    DeferredItem<Item> URANIUM_237 = ITEMS.registerItem("uranium-237", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铀-238 */
    DeferredItem<Item> URANIUM_238 = ITEMS.registerItem("uranium-238", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铀-239 */
    DeferredItem<Item> URANIUM_239 = ITEMS.registerItem("uranium-239", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镎-237 */
    DeferredItem<Item> NEPTUNIUM_237 = ITEMS.registerItem("neptunium-237", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镎-239 */
    DeferredItem<Item> NEPTUNIUM_239 = ITEMS.registerItem("neptunium-239", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钚-239 */
    DeferredItem<Item> PLUTONIUM_239 = ITEMS.registerItem("plutonium-239", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钚-242 */
    DeferredItem<Item> PLUTONIUM_242 = ITEMS.registerItem("plutonium-242", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钚-244 */
    DeferredItem<Item> PLUTONIUM_244 = ITEMS.registerItem("plutonium-244", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镅-243 */
    DeferredItem<Item> AMERICIUM_243 = ITEMS.registerItem("americium-243", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锔-244 */
    DeferredItem<Item> CURIUM_244 = ITEMS.registerItem("curium-244", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锔-247 */
    DeferredItem<Item> CURIUM_247 = ITEMS.registerItem("curium-247", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锔-248 */
    DeferredItem<Item> CURIUM_248 = ITEMS.registerItem("curium-248", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锫-247 */
    DeferredItem<Item> BERKELIUM_247 = ITEMS.registerItem("berkelium-247", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锫-249 */
    DeferredItem<Item> BERKELIUM_249 = ITEMS.registerItem("berkelium-249", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锎-249 */
    DeferredItem<Item> CALIFORNIUM_249 = ITEMS.registerItem("californium-249", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锎-251 */
    DeferredItem<Item> CALIFORNIUM_251 = ITEMS.registerItem("californium-251", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锎-252 */
    DeferredItem<Item> CALIFORNIUM_252 = ITEMS.registerItem("californium-252", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锿-252 */
    DeferredItem<Item> EINSTEINIUM_252 = ITEMS.registerItem("einsteinium-252", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锿-253 */
    DeferredItem<Item> EINSTEINIUM_253 = ITEMS.registerItem("einsteinium-253", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锿-254 */
    DeferredItem<Item> EINSTEINIUM_254 = ITEMS.registerItem("einsteinium-254", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镄-257 */
    DeferredItem<Item> FERMIUM_257 = ITEMS.registerItem("fermium-257", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钔-258 */
    DeferredItem<Item> MENDELEVIUM_258 = ITEMS.registerItem("mendelevium-258", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锘-259 */
    DeferredItem<Item> NOBELIUM_259 = ITEMS.registerItem("nobelium-259", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铹-266 */
    DeferredItem<Item> LAWRENCIUM_266 = ITEMS.registerItem("lawrencium-266", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𬬻-267 */
    DeferredItem<Item> RUTHERFORDIUM_267 = ITEMS.registerItem("rutherfordium-267", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𬭊-268 */
    DeferredItem<Item> DUBNIUM_268 = ITEMS.registerItem("dubnium-268", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𬭳-268 */
    DeferredItem<Item> SEABORGIUM_268 = ITEMS.registerItem("seaborgium-268", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𬭛-270 */
    DeferredItem<Item> BOHRIUM_270 = ITEMS.registerItem("bohrium-270", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𬭶-270 */
    DeferredItem<Item> HASSIUM_270 = ITEMS.registerItem("hassium-270", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 鿏-276 */
    DeferredItem<Item> MEITNERIUM_276 = ITEMS.registerItem("meitnerium-276", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𫟼-281 */
    DeferredItem<Item> DARMSTADTIUM_281 = ITEMS.registerItem("darmstadtium-281", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𬬭-282 */
    DeferredItem<Item> ROENTGENIUM_282 = ITEMS.registerItem("roentgenium-282", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 鿭-286 */
    DeferredItem<Item> NIHONIUM_286 = ITEMS.registerItem("nihonium-286", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𫓧-289 */
    DeferredItem<Item> FLEROVIUM_289 = ITEMS.registerItem("flerovium-289", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镆-290 */
    DeferredItem<Item> MOSCOVIUM_290 = ITEMS.registerItem("moscovium-290", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 𫟷-293 */
    DeferredItem<Item> LIVERMORIUM_293 = ITEMS.registerItem("livermorium-293", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 鿬-294 */
    DeferredItem<Item> TENNESSINE_294 = ITEMS.registerItem("tennessine-294", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 鑨-299 */
    DeferredItem<Item> LONGIUM_299 = ITEMS.registerItem("longium-299", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 鑨-302 */
    DeferredItem<Item> LONGIUM_302 = ITEMS.registerItem("longium-302", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镾-299 */
    DeferredItem<Item> MYSTERIUM_299 = ITEMS.registerItem("mysterium-299", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));


    // ==================== 同位素流体桶 ====================
    /** 液态锂-7 桶 */
    DeferredItem<BucketItem> LIQUID_LITHIUM_7_BUCKET = ITEMS.registerItem("liquid_lithium-7_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_LITHIUM_7.source.get(),props), ECElementItems::bucketProps);
    /** 溴-79 桶 */
    DeferredItem<BucketItem> BROMINE_79_BUCKET = ITEMS.registerItem("bromine-79_bucket", props -> new BucketItem(ECIsotopeFluids.BROMINE_79.source.get(),props), ECElementItems::bucketProps);
    /** 液态锶-88 桶 */
    DeferredItem<BucketItem> STRONTIUM_88_BUCKET = ITEMS.registerItem("liquid_strontium-88_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_STRONTIUM_88.source.get(),props), ECElementItems::bucketProps);
    /** 液态钼-98 桶 */
    DeferredItem<BucketItem> LIQUID_MOLYBDENUM_98_BUCKET = ITEMS.registerItem("liquid_molybdenum-98_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_MOLYBDENUM_98.source.get(),props), ECElementItems::bucketProps);
    /** 液态钼-99 桶 */
    DeferredItem<BucketItem> LIQUID_MOLYBDENUM_99_BUCKET = ITEMS.registerItem("liquid_molybdenum-99_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_MOLYBDENUM_99.source.get(),props), ECElementItems::bucketProps);
    /** 液态碲-129 桶 */
    DeferredItem<BucketItem> LIQUID_TELLURIUM_129_BUCKET = ITEMS.registerItem("liquid_tellurium-129_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_TELLURIUM_129.source.get(),props), ECElementItems::bucketProps);
    /** 铯-137 溶液桶 */
    DeferredItem<BucketItem> CESIUM_137_SOLUTION_BUCKET = ITEMS.registerItem("cesium-137_solution_bucket", props -> new BucketItem(ECIsotopeFluids.CESIUM_137_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 液态金-197 桶 */
    DeferredItem<BucketItem> LIQUID_GOLD_197_BUCKET = ITEMS.registerItem("liquid_gold-197_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_GOLD_197.source.get(),props), ECElementItems::bucketProps);
    /** 汞-196 桶 */
    DeferredItem<BucketItem> HYDRARGYRUM_196_BUCKET = ITEMS.registerItem("hydrargyrum-196_bucket", props -> new BucketItem(ECIsotopeFluids.HYDRARGYRUM_196.source.get(),props), ECElementItems::bucketProps);
    /** 汞-197 桶 */
    DeferredItem<BucketItem> HYDRARGYRUM_197_BUCKET = ITEMS.registerItem("hydrargyrum-197_bucket", props -> new BucketItem(ECIsotopeFluids.HYDRARGYRUM_197.source.get(),props), ECElementItems::bucketProps);
    /** 汞-198 桶 */
    DeferredItem<BucketItem> HYDRARGYRUM_198_BUCKET = ITEMS.registerItem("hydrargyrum-198_bucket", props -> new BucketItem(ECIsotopeFluids.HYDRARGYRUM_198.source.get(),props), ECElementItems::bucketProps);
    /** 液态铅-208 桶 */
    DeferredItem<BucketItem> LIQUID_LEAD_208_BUCKET = ITEMS.registerItem("liquid_lead-208_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_LEAD_208.source.get(),props), ECElementItems::bucketProps);
    /** 液态铋-209 桶 */
    DeferredItem<BucketItem> LIQUID_BISMUTH_209_BUCKET = ITEMS.registerItem("liquid_bismuth-209_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_BISMUTH_209.source.get(),props), ECElementItems::bucketProps);
    /** 液态镭-226 桶 */
    DeferredItem<BucketItem> LIQUID_RADIUM_226_BUCKET = ITEMS.registerItem("liquid_radium-226_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_RADIUM_226.source.get(),props), ECElementItems::bucketProps);
    /** 液态钍-230 桶 */
    DeferredItem<BucketItem> LIQUID_THORIUM_230_BUCKET = ITEMS.registerItem("liquid_thorium-230_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_THORIUM_230.source.get(),props), ECElementItems::bucketProps);
    /** 液态铀-235 桶 */
    DeferredItem<BucketItem> LIQUID_URANIUM_235_BUCKET = ITEMS.registerItem("liquid_uranium-235_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_URANIUM_235.source.get(),props), ECElementItems::bucketProps);
    /** 液态铀-238 桶 */
    DeferredItem<BucketItem> LIQUID_URANIUM_238_BUCKET = ITEMS.registerItem("liquid_uranium-238_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_URANIUM_238.source.get(),props), ECElementItems::bucketProps);
    /** 液态钚-239 桶 */
    DeferredItem<BucketItem> LIQUID_PLUTONIUM_239_BUCKET = ITEMS.registerItem("liquid_plutonium-239_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_PLUTONIUM_239.source.get(),props), ECElementItems::bucketProps);
    /** 液态钚-244 桶 */
    DeferredItem<BucketItem> LIQUID_PLUTONIUM_244_BUCKET = ITEMS.registerItem("liquid_plutonium-244_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_PLUTONIUM_244.source.get(),props), ECElementItems::bucketProps);
    /** 液态镅-243 桶 */
    DeferredItem<BucketItem> LIQUID_AMERICIUM_243_BUCKET = ITEMS.registerItem("liquid_americium-243_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_AMERICIUM_243.source.get(),props), ECElementItems::bucketProps);
    /** 液态锔-244 桶 */
    DeferredItem<BucketItem> LIQUID_CURIUM_244_BUCKET = ITEMS.registerItem("liquid_curium-244_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_CURIUM_244.source.get(),props), ECElementItems::bucketProps);
    /** 液态锔-248 桶 */
    DeferredItem<BucketItem> LIQUID_CURIUM_248_BUCKET = ITEMS.registerItem("liquid_curium-248_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_CURIUM_248.source.get(),props), ECElementItems::bucketProps);
    /** 液态锫-249 桶 */
    DeferredItem<BucketItem> LIQUID_BERKELIUM_249_BUCKET = ITEMS.registerItem("liquid_berkelium-249_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_BERKELIUM_249.source.get(),props), ECElementItems::bucketProps);
    /** 液态锎-249 桶 */
    DeferredItem<BucketItem> LIQUID_CALIFORNIUM_249_BUCKET = ITEMS.registerItem("liquid_californium-249_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_CALIFORNIUM_249.source.get(),props), ECElementItems::bucketProps);
    /** 液态锎-252 桶 */
    DeferredItem<BucketItem> LIQUID_CALIFORNIUM_252_BUCKET = ITEMS.registerItem("liquid_californium-252_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_CALIFORNIUM_252.source.get(),props), ECElementItems::bucketProps);
    /** 液态锿-253 桶 */
    DeferredItem<BucketItem> LIQUID_EINSTEINIUM_253_BUCKET = ITEMS.registerItem("liquid_einsteinium-253_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_EINSTEINIUM_253.source.get(),props), ECElementItems::bucketProps);
    /** 液态锿-254 桶 */
    DeferredItem<BucketItem> LIQUID_EINSTEINIUM_254_BUCKET = ITEMS.registerItem("liquid_einsteinium-254_bucket", props -> new BucketItem(ECIsotopeFluids.LIQUID_EINSTEINIUM_254.source.get(),props), ECElementItems::bucketProps);


    // ==================== 同位素气体桶 ====================
    /** 氘（氢-2）桶 */
    DeferredItem<GasBucketItem> HYDROGEN_2_GAS_BUCKET = ITEMS.registerItem("hydrogen-2_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.HYDROGEN_2_GAS.get(),props), ECElementItems::bucketProps);
    /** 氚（氢-3）桶 */
    DeferredItem<GasBucketItem> HYDROGEN_3_GAS_BUCKET = ITEMS.registerItem("hydrogen-3_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.HYDROGEN_3_GAS.get(),props), ECElementItems::bucketProps);
    /** 氦-4 桶 */
    DeferredItem<GasBucketItem> HELIUM_4_GAS_BUCKET = ITEMS.registerItem("helium-4_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.HELIUM_4_GAS.get(),props), ECElementItems::bucketProps);
    /** 氮-14 桶 */
    DeferredItem<GasBucketItem> NITROGEN_14_GAS_BUCKET = ITEMS.registerItem("nitrogen-14_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.NITROGEN_14_GAS.get(),props), ECElementItems::bucketProps);
    /** 氮-15 桶 */
    DeferredItem<GasBucketItem> NITROGEN_15_GAS_BUCKET = ITEMS.registerItem("nitrogen-15_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.NITROGEN_15_GAS.get(),props), ECElementItems::bucketProps);
    /** 氧-18（重氧） 桶 */
    DeferredItem<GasBucketItem> OXYGEN_18_GAS_BUCKET = ITEMS.registerItem("oxygen-18_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.OXYGEN_18_GAS.get(),props), ECElementItems::bucketProps);
    /** 氖-20 桶 */
    DeferredItem<GasBucketItem> NEON_20_GAS_BUCKET = ITEMS.registerItem("neon-20_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.NEON_20_GAS.get(),props), ECElementItems::bucketProps);
    /** 氩-40 桶 */
    DeferredItem<GasBucketItem> ARGON_40_GAS_BUCKET = ITEMS.registerItem("argon-40_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.ARGON_40_GAS.get(),props), ECElementItems::bucketProps);
    /** 气态钛-48（四氟化钛） 桶 */
    DeferredItem<GasBucketItem> TITANIUM_48_GAS_BUCKET = ITEMS.registerItem("titanium-48_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.TITANIUM_48_GAS.get(),props), ECElementItems::bucketProps);
    /** 气态钛-50（四氟化钛） 桶 */
    DeferredItem<GasBucketItem> TITANIUM_50_GAS_BUCKET = ITEMS.registerItem("titanium-50_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.TITANIUM_50_GAS.get(),props), ECElementItems::bucketProps);
    /** 氪-84 桶 */
    DeferredItem<GasBucketItem> KRYPTON_84_GAS_BUCKET = ITEMS.registerItem("krypton-84_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.KRYPTON_84_GAS.get(),props), ECElementItems::bucketProps);
    /** 氙-132 桶 */
    DeferredItem<GasBucketItem> XENON_132_GAS_BUCKET = ITEMS.registerItem("xenon-132_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.XENON_132_GAS.get(),props), ECElementItems::bucketProps);
    /** 氡-222 桶 */
    DeferredItem<GasBucketItem> RADON_222_GAS_BUCKET = ITEMS.registerItem("radon-222_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.RADON_222_GAS.get(),props), ECElementItems::bucketProps);
    /** 鿔-285 桶 */
    DeferredItem<GasBucketItem> COPERNICIUM_285_GAS_BUCKET = ITEMS.registerItem("copernicium-285_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.COPERNICIUM_285_GAS.get(),props), ECElementItems::bucketProps);
    /** 鿫-294 桶 */
    DeferredItem<GasBucketItem> OGANESSON_294_BUCKET = ITEMS.registerItem("oganesson-294_gas_bucket", props -> new GasBucketItem(ECIsotopeGases.OGANESSON_294_GAS.get(),props), ECElementItems::bucketProps);

}
