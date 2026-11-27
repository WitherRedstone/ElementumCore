package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.GasBucketItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.chinaex123.elementum_core.init.ECElementItems.BUCKET;

/** 同位素物品 */
public interface ECIsotopeItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);
    
    /** 锂-6 */
    DeferredItem<Item> LITHIUM_6 = ITEMS.register("lithium-6", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锂-7 */
    DeferredItem<Item> LITHIUM_7 = ITEMS.register("lithium-7", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铍-9 */
    DeferredItem<Item> BERYLLIUM_9 = ITEMS.register("beryllium-9", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硼-11 */
    DeferredItem<Item> BORON_11 = ITEMS.register("boron-11", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳-12 */
    DeferredItem<Item> CARBON_12 = ITEMS.register("carbon-12", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳-13 */
    DeferredItem<Item> CARBON_13 = ITEMS.register("carbon-13", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳-14 */
    DeferredItem<Item> CARBON_14 = ITEMS.register("carbon-14", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钾-39 */
    DeferredItem<Item> POTASSIUM_39 = ITEMS.register("potassium-39", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钾-40 */
    DeferredItem<Item> POTASSIUM_40 = ITEMS.register("potassium-40", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钙-40 */
    DeferredItem<Item> CALCIUM_40 = ITEMS.register("calcium-40", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钙-48 */
    DeferredItem<Item> CALCIUM_48 = ITEMS.register("calcium-48", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钛-48 */
    DeferredItem<Item> TITANIUM_48 = ITEMS.register("titanium-48", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钛-50 */
    DeferredItem<Item> TITANIUM_50 = ITEMS.register("titanium-50", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钒-51 */
    DeferredItem<Item> VANADIUM_51 = ITEMS.register("vanadium-51", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铬-54 */
    DeferredItem<Item> CHROMIUM_54 = ITEMS.register("chromium-54", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锰-55 */
    DeferredItem<Item> MANGANESE_55 = ITEMS.register("manganese-55", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铁-58 */
    DeferredItem<Item> IRON_58 = ITEMS.register("iron-58", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钴-59 */
    DeferredItem<Item> COBALT_59 = ITEMS.register("cobalt-59", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钴-60 */
    DeferredItem<Item> COBALT_60 = ITEMS.register("cobalt-60", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镍-64 */
    DeferredItem<Item> NICKEL_64 = ITEMS.register("nickel-64", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锌-64 */
    DeferredItem<Item> ZINC_64 = ITEMS.register("zinc-64", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锌-70 */
    DeferredItem<Item> ZINC_70 = ITEMS.register("zinc-70", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镓-69 */
    DeferredItem<Item> GALLIUM_69 = ITEMS.register("gallium-69", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锗-74 */
    DeferredItem<Item> GERMANIUM_74 = ITEMS.register("germanium-74", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 砷-75 */
    DeferredItem<Item> ARSENIC_75 = ITEMS.register("arsenic-75", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硒-80 */
    DeferredItem<Item> SELENIUM_80 = ITEMS.register("selenium-80", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铷-85 */
    DeferredItem<Item> RUBIDIUM_85 = ITEMS.register("rubidium-85", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锶-88 */
    DeferredItem<Item> STRONTIUM_88 = ITEMS.register("strontium-88", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钇-88 */
    DeferredItem<Item> YTTRIUM_88 = ITEMS.register("yttrium-88", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钇-89 */
    DeferredItem<Item> YTTRIUM_89 = ITEMS.register("yttrium-89", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锆-90 */
    DeferredItem<Item> ZIRCONIUM_90 = ITEMS.register("zirconium-90", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铌-93 */
    DeferredItem<Item> NIOBIUM_93 = ITEMS.register("niobium-93", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钼-98 */
    DeferredItem<Item> MOLYBDENUM_98 = ITEMS.register("molybdenum-98", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钼-99 */
    DeferredItem<Item> MOLYBDENUM_99 = ITEMS.register("molybdenum-99", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锝-98 */
    DeferredItem<Item> TECHNETIUM_98 = ITEMS.register("technetium-98", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锝-99 */
    DeferredItem<Item> TECHNETIUM_99 = ITEMS.register("technetium-99", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钌-102 */
    DeferredItem<Item> RUTHENIUM_102 = ITEMS.register("ruthenium-102", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铑-103 */
    DeferredItem<Item> RHODIUM_103 = ITEMS.register("rhodium-103", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钯-106 */
    DeferredItem<Item> PALLADIUM_106 = ITEMS.register("palladium-106", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 银-107 */
    DeferredItem<Item> SILVER_107 = ITEMS.register("silver-107", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镉-114 */
    DeferredItem<Item> CADMIUM_114 = ITEMS.register("cadmium-114", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铟-113 */
    DeferredItem<Item> INDIUM_113 = ITEMS.register("indium-113", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锡-120 */
    DeferredItem<Item> TIN_120 = ITEMS.register("tin-120", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锑-121 */
    DeferredItem<Item> ANTIMONY_121 = ITEMS.register("antimony-121", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碲-129 */
    DeferredItem<Item> TELLURIUM_129 = ITEMS.register("tellurium-129", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碲-130 */
    DeferredItem<Item> TELLURIUM_130 = ITEMS.register("tellurium-130", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碘-127 */
    DeferredItem<Item> IODINE_127 = ITEMS.register("iodine-127", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铯-133 */
    DeferredItem<Item> CESIUM_133 = ITEMS.register("cesium-133", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铯-137 */
    DeferredItem<Item> CESIUM_137 = ITEMS.register("cesium-137", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钡-133 */
    DeferredItem<Item> BARIUM_133 = ITEMS.register("barium-133", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镧-138 */
    DeferredItem<Item> LANTHANUM_138 = ITEMS.register("lanthanum-138", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镧-139 */
    DeferredItem<Item> LANTHANUM_139 = ITEMS.register("lanthanum-139", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铈-140 */
    DeferredItem<Item> CERIUM_140 = ITEMS.register("cerium-140", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镨-141 */
    DeferredItem<Item> PRASEODYMIUM_141 = ITEMS.register("praseodymium-141", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钕-145 */
    DeferredItem<Item> NEODYMIUM_145 = ITEMS.register("neodymium-145", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钷-145 */
    DeferredItem<Item> PROMETHIUM_145 = ITEMS.register("promethium-145", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钷-147 */
    DeferredItem<Item> PROMETHIUM_147 = ITEMS.register("promethium-147", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钐-145 */
    DeferredItem<Item> SAMARIUM_145 = ITEMS.register("samarium-145", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钐-152 */
    DeferredItem<Item> SAMARIUM_152 = ITEMS.register("samarium-152", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铕-153 */
    DeferredItem<Item> EUROPIUM_153 = ITEMS.register("europium-153", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钆-158 */
    DeferredItem<Item> GADOLINIUM_158 = ITEMS.register("gadolinium-158", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铽-159 */
    DeferredItem<Item> TERBIUM_159 = ITEMS.register("terbium-159", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镝-164 */
    DeferredItem<Item> DYSPROSIUM_164 = ITEMS.register("dysprosium-164", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钬-165 */
    DeferredItem<Item> HOLMIUM_165 = ITEMS.register("holmium-165", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铒-166 */
    DeferredItem<Item> ERBIUM_166 = ITEMS.register("erbium-166", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铥-169 */
    DeferredItem<Item> THULIUM_169 = ITEMS.register("thulium-169", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镱-174 */
    DeferredItem<Item> YTTERBIUM_174 = ITEMS.register("ytterbium-174", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镥-175 */
    DeferredItem<Item> LUTETIUM_175 = ITEMS.register("lutetium-175", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铪-180 */
    DeferredItem<Item> HAFNIUM_180 = ITEMS.register("hafnium-180", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钽-181 */
    DeferredItem<Item> TANTALUM_181 = ITEMS.register("tantalum-181", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钨-184 */
    DeferredItem<Item> TUNGSTEN_184 = ITEMS.register("tungsten-184", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铼-185 */
    DeferredItem<Item> RHENIUM_185 = ITEMS.register("rhenium-185", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锇-192 */
    DeferredItem<Item> OSMIUM_192 = ITEMS.register("osmium-192", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铱-192 */
    DeferredItem<Item> IRIDIUM_192 = ITEMS.register("iridium-192", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铱-193 */
    DeferredItem<Item> IRIDIUM_193 = ITEMS.register("iridium-193", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铂-195 */
    DeferredItem<Item> PLATINUM_195 = ITEMS.register("platinum-195", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 金-197 */
    DeferredItem<Item> GOLD_197 = ITEMS.register("gold-197", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铊-205 */
    DeferredItem<Item> THALLIUM_205 = ITEMS.register("thallium-205", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铅-208 */
    DeferredItem<Item> LEAD_208 = ITEMS.register("lead-208", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铋-209 */
    DeferredItem<Item> BISMUTH_209 = ITEMS.register("bismuth-209", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钋-209 */
    DeferredItem<Item> POLONIUM_209 = ITEMS.register("polonium-209", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 砹-210 */
    DeferredItem<Item> ASTATINE_210 = ITEMS.register("astatine-210", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钫-223 */
    DeferredItem<Item> FRANCIUM_223 = ITEMS.register("francium-223", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镭-226 */
    DeferredItem<Item> RADIUM_226 = ITEMS.register("radium-226", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锕-227 */
    DeferredItem<Item> ACTINIUM_227 = ITEMS.register("actinium-227", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钍-229 */
    DeferredItem<Item> THORIUM_229 = ITEMS.register("thorium-229", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钍-230 */
    DeferredItem<Item> THORIUM_230 = ITEMS.register("thorium-230", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钍-232 */
    DeferredItem<Item> THORIUM_232 = ITEMS.register("thorium-232", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钍-233 */
    DeferredItem<Item> THORIUM_233 = ITEMS.register("thorium-233", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镤-231 */
    DeferredItem<Item> PROTACTINIUM_231 = ITEMS.register("protactinium-231", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镤-233 */
    DeferredItem<Item> PROTACTINIUM_233 = ITEMS.register("protactinium-233", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铀-233 */
    DeferredItem<Item> URANIUM_233 = ITEMS.register("uranium-233", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铀-234 */
    DeferredItem<Item> URANIUM_234 = ITEMS.register("uranium-234", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铀-235 */
    DeferredItem<Item> URANIUM_235 = ITEMS.register("uranium-235", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铀-237 */
    DeferredItem<Item> URANIUM_237 = ITEMS.register("uranium-237", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铀-238 */
    DeferredItem<Item> URANIUM_238 = ITEMS.register("uranium-238", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铀-239 */
    DeferredItem<Item> URANIUM_239 = ITEMS.register("uranium-239", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镎-237 */
    DeferredItem<Item> NEPTUNIUM_237 = ITEMS.register("neptunium-237", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镎-239 */
    DeferredItem<Item> NEPTUNIUM_239 = ITEMS.register("neptunium-239", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钚-239 */
    DeferredItem<Item> PLUTONIUM_239 = ITEMS.register("plutonium-239", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钚-242 */
    DeferredItem<Item> PLUTONIUM_242 = ITEMS.register("plutonium-242", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钚-244 */
    DeferredItem<Item> PLUTONIUM_244 = ITEMS.register("plutonium-244", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镅-243 */
    DeferredItem<Item> AMERICIUM_243 = ITEMS.register("americium-243", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锔-244 */
    DeferredItem<Item> CURIUM_244 = ITEMS.register("curium-244", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锔-247 */
    DeferredItem<Item> CURIUM_247 = ITEMS.register("curium-247", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锔-248 */
    DeferredItem<Item> CURIUM_248 = ITEMS.register("curium-248", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锫-247 */
    DeferredItem<Item> BERKELIUM_247 = ITEMS.register("berkelium-247", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锫-249 */
    DeferredItem<Item> BERKELIUM_249 = ITEMS.register("berkelium-249", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锎-249 */
    DeferredItem<Item> CALIFORNIUM_249 = ITEMS.register("californium-249", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锎-251 */
    DeferredItem<Item> CALIFORNIUM_251 = ITEMS.register("californium-251", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锎-252 */
    DeferredItem<Item> CALIFORNIUM_252 = ITEMS.register("californium-252", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锿-252 */
    DeferredItem<Item> EINSTEINIUM_252 = ITEMS.register("einsteinium-252", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锿-253 */
    DeferredItem<Item> EINSTEINIUM_253 = ITEMS.register("einsteinium-253", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锿-254 */
    DeferredItem<Item> EINSTEINIUM_254 = ITEMS.register("einsteinium-254", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镄-257 */
    DeferredItem<Item> FERMIUM_257 = ITEMS.register("fermium-257", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钔-258 */
    DeferredItem<Item> MENDELEVIUM_258 = ITEMS.register("mendelevium-258", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锘-259 */
    DeferredItem<Item> NOBELIUM_259 = ITEMS.register("nobelium-259", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铹-266 */
    DeferredItem<Item> LAWRENCIUM_266 = ITEMS.register("lawrencium-266", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𬬻-267 */
    DeferredItem<Item> RUTHERFORDIUM_267 = ITEMS.register("rutherfordium-267", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𬭊-268 */
    DeferredItem<Item> DUBNIUM_268 = ITEMS.register("dubnium-268", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𬭳-268 */
    DeferredItem<Item> SEABORGIUM_268 = ITEMS.register("seaborgium-268", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𬭛-270 */
    DeferredItem<Item> BOHRIUM_270 = ITEMS.register("bohrium-270", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𬭶-270 */
    DeferredItem<Item> HASSIUM_270 = ITEMS.register("hassium-270", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 鿏-276 */
    DeferredItem<Item> MEITNERIUM_276 = ITEMS.register("meitnerium-276", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𫟼-281 */
    DeferredItem<Item> DARMSTADTIUM_281 = ITEMS.register("darmstadtium-281", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𬬭-282 */
    DeferredItem<Item> ROENTGENIUM_282 = ITEMS.register("roentgenium-282", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 鿭-286 */
    DeferredItem<Item> NIHONIUM_286 = ITEMS.register("nihonium-286", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𫓧-289 */
    DeferredItem<Item> FLEROVIUM_289 = ITEMS.register("flerovium-289", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镆-290 */
    DeferredItem<Item> MOSCOVIUM_290 = ITEMS.register("moscovium-290", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 𫟷-293 */
    DeferredItem<Item> LIVERMORIUM_293 = ITEMS.register("livermorium-293", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 鿬-294 */
    DeferredItem<Item> TENNESSINE_294 = ITEMS.register("tennessine-294", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 鑨-299 */
    DeferredItem<Item> LONGIUM_299 = ITEMS.register("longium-299", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 鑨-302 */
    DeferredItem<Item> LONGIUM_302 = ITEMS.register("longium-302", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镾-299 */
    DeferredItem<Item> MYSTERIUM_299 = ITEMS.register("mysterium-299", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));


    // ==================== 同位素流体桶 ====================
    /** 液态锂-7 桶 */
    DeferredItem<BucketItem> LIQUID_LITHIUM_7_BUCKET = ITEMS.register("liquid_lithium-7_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_LITHIUM_7.source.get(), BUCKET));
    /** 溴-79 桶 */
    DeferredItem<BucketItem> BROMINE_79_BUCKET = ITEMS.register("bromine-79_bucket", () -> new BucketItem(ECIsotopeFluids.BROMINE_79.source.get(), BUCKET));
    /** 液态锶-88 桶 */
    DeferredItem<BucketItem> STRONTIUM_88_BUCKET = ITEMS.register("liquid_strontium-88_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_STRONTIUM_88.source.get(), BUCKET));
    /** 液态钼-98 桶 */
    DeferredItem<BucketItem> LIQUID_MOLYBDENUM_98_BUCKET = ITEMS.register("liquid_molybdenum-98_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_MOLYBDENUM_98.source.get(), BUCKET));
    /** 液态钼-99 桶 */
    DeferredItem<BucketItem> LIQUID_MOLYBDENUM_99_BUCKET = ITEMS.register("liquid_molybdenum-99_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_MOLYBDENUM_99.source.get(), BUCKET));
    /** 液态碲-129 桶 */
    DeferredItem<BucketItem> LIQUID_TELLURIUM_129_BUCKET = ITEMS.register("liquid_tellurium-129_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_TELLURIUM_129.source.get(), BUCKET));
    /** 铯-137 溶液桶 */
    DeferredItem<BucketItem> CESIUM_137_SOLUTION_BUCKET = ITEMS.register("cesium-137_solution_bucket", () -> new BucketItem(ECIsotopeFluids.CESIUM_137_SOLUTION.source.get(), BUCKET));
    /** 液态金-197 桶 */
    DeferredItem<BucketItem> LIQUID_GOLD_197_BUCKET = ITEMS.register("liquid_gold-197_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_GOLD_197.source.get(), BUCKET));
    /** 汞-196 桶 */
    DeferredItem<BucketItem> HYDRARGYRUM_196_BUCKET = ITEMS.register("hydrargyrum-196_bucket", () -> new BucketItem(ECIsotopeFluids.HYDRARGYRUM_196.source.get(), BUCKET));
    /** 汞-197 桶 */
    DeferredItem<BucketItem> HYDRARGYRUM_197_BUCKET = ITEMS.register("hydrargyrum-197_bucket", () -> new BucketItem(ECIsotopeFluids.HYDRARGYRUM_197.source.get(), BUCKET));
    /** 汞-198 桶 */
    DeferredItem<BucketItem> HYDRARGYRUM_198_BUCKET = ITEMS.register("hydrargyrum-198_bucket", () -> new BucketItem(ECIsotopeFluids.HYDRARGYRUM_198.source.get(), BUCKET));
    /** 液态铅-208 桶 */
    DeferredItem<BucketItem> LIQUID_LEAD_208_BUCKET = ITEMS.register("liquid_lead-208_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_LEAD_208.source.get(), BUCKET));
    /** 液态铋-209 桶 */
    DeferredItem<BucketItem> LIQUID_BISMUTH_209_BUCKET = ITEMS.register("liquid_bismuth-209_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_BISMUTH_209.source.get(), BUCKET));
    /** 液态镭-226 桶 */
    DeferredItem<BucketItem> LIQUID_RADIUM_226_BUCKET = ITEMS.register("liquid_radium-226_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_RADIUM_226.source.get(), BUCKET));
    /** 液态钍-230 桶 */
    DeferredItem<BucketItem> LIQUID_THORIUM_230_BUCKET = ITEMS.register("liquid_thorium-230_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_THORIUM_230.source.get(), BUCKET));
    /** 液态铀-235 桶 */
    DeferredItem<BucketItem> LIQUID_URANIUM_235_BUCKET = ITEMS.register("liquid_uranium-235_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_URANIUM_235.source.get(), BUCKET));
    /** 液态铀-238 桶 */
    DeferredItem<BucketItem> LIQUID_URANIUM_238_BUCKET = ITEMS.register("liquid_uranium-238_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_URANIUM_238.source.get(), BUCKET));
    /** 液态钚-239 桶 */
    DeferredItem<BucketItem> LIQUID_PLUTONIUM_239_BUCKET = ITEMS.register("liquid_plutonium-239_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_PLUTONIUM_239.source.get(), BUCKET));
    /** 液态钚-244 桶 */
    DeferredItem<BucketItem> LIQUID_PLUTONIUM_244_BUCKET = ITEMS.register("liquid_plutonium-244_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_PLUTONIUM_244.source.get(), BUCKET));
    /** 液态镅-243 桶 */
    DeferredItem<BucketItem> LIQUID_AMERICIUM_243_BUCKET = ITEMS.register("liquid_americium-243_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_AMERICIUM_243.source.get(), BUCKET));
    /** 液态锔-244 桶 */
    DeferredItem<BucketItem> LIQUID_CURIUM_244_BUCKET = ITEMS.register("liquid_curium-244_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_CURIUM_244.source.get(), BUCKET));
    /** 液态锔-248 桶 */
    DeferredItem<BucketItem> LIQUID_CURIUM_248_BUCKET = ITEMS.register("liquid_curium-248_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_CURIUM_248.source.get(), BUCKET));
    /** 液态锫-249 桶 */
    DeferredItem<BucketItem> LIQUID_BERKELIUM_249_BUCKET = ITEMS.register("liquid_berkelium-249_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_BERKELIUM_249.source.get(), BUCKET));
    /** 液态锎-249 桶 */
    DeferredItem<BucketItem> LIQUID_CALIFORNIUM_249_BUCKET = ITEMS.register("liquid_californium-249_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_CALIFORNIUM_249.source.get(), BUCKET));
    /** 液态锎-252 桶 */
    DeferredItem<BucketItem> LIQUID_CALIFORNIUM_252_BUCKET = ITEMS.register("liquid_californium-252_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_CALIFORNIUM_252.source.get(), BUCKET));
    /** 液态锿-253 桶 */
    DeferredItem<BucketItem> LIQUID_EINSTEINIUM_253_BUCKET = ITEMS.register("liquid_einsteinium-253_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_EINSTEINIUM_253.source.get(), BUCKET));
    /** 液态锿-254 桶 */
    DeferredItem<BucketItem> LIQUID_EINSTEINIUM_254_BUCKET = ITEMS.register("liquid_einsteinium-254_bucket", () -> new BucketItem(ECIsotopeFluids.LIQUID_EINSTEINIUM_254.source.get(), BUCKET));



    // ==================== 同位素气体桶 ====================
    /** 氘（氢-2）桶 */
    DeferredItem<GasBucketItem> HYDROGEN_2_GAS_BUCKET = ITEMS.register("hydrogen-2_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.HYDROGEN_2_GAS.get(), BUCKET));
    /** 氚（氢-3）桶 */
    DeferredItem<GasBucketItem> HYDROGEN_3_GAS_BUCKET = ITEMS.register("hydrogen-3_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.HYDROGEN_3_GAS.get(), BUCKET));
    /** 氦-4 桶 */
    DeferredItem<GasBucketItem> HELIUM_4_GAS_BUCKET = ITEMS.register("helium-4_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.HELIUM_4_GAS.get(), BUCKET));
    /** 氮-14 桶 */
    DeferredItem<GasBucketItem> NITROGEN_14_GAS_BUCKET = ITEMS.register("nitrogen-14_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.NITROGEN_14_GAS.get(), BUCKET));
    /** 氮-15 桶 */
    DeferredItem<GasBucketItem> NITROGEN_15_GAS_BUCKET = ITEMS.register("nitrogen-15_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.NITROGEN_15_GAS.get(), BUCKET));
    /** 氧-18（重氧） 桶 */
    DeferredItem<GasBucketItem> OXYGEN_18_GAS_BUCKET = ITEMS.register("oxygen-18_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.OXYGEN_18_GAS.get(), BUCKET));
    /** 氖-20 桶 */
    DeferredItem<GasBucketItem> NEON_20_GAS_BUCKET = ITEMS.register("neon-20_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.NEON_20_GAS.get(), BUCKET));
    /** 氩-40 桶 */
    DeferredItem<GasBucketItem> ARGON_40_GAS_BUCKET = ITEMS.register("argon-40_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.ARGON_40_GAS.get(), BUCKET));
    /** 气态钛-48（四氟化钛） 桶 */
    DeferredItem<GasBucketItem> TITANIUM_48_GAS_BUCKET = ITEMS.register("titanium-48_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.TITANIUM_48_GAS.get(), BUCKET));
    /** 气态钛-50（四氟化钛） 桶 */
    DeferredItem<GasBucketItem> TITANIUM_50_GAS_BUCKET = ITEMS.register("titanium-50_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.TITANIUM_50_GAS.get(), BUCKET));
    /** 氪-84 桶 */
    DeferredItem<GasBucketItem> KRYPTON_84_GAS_BUCKET = ITEMS.register("krypton-84_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.KRYPTON_84_GAS.get(), BUCKET));
    /** 氙-132 桶 */
    DeferredItem<GasBucketItem> XENON_132_GAS_BUCKET = ITEMS.register("xenon-132_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.XENON_132_GAS.get(), BUCKET));
    /** 氡-222 桶 */
    DeferredItem<GasBucketItem> RADON_222_GAS_BUCKET = ITEMS.register("radon-222_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.RADON_222_GAS.get(), BUCKET));
    /** 鿔-285 桶 */
    DeferredItem<GasBucketItem> COPERNICIUM_285_GAS_BUCKET = ITEMS.register("copernicium-285_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.COPERNICIUM_285_GAS.get(), BUCKET));
    /** 鿫-294 桶 */
    DeferredItem<GasBucketItem> OGANESSON_294_BUCKET = ITEMS.register("oganesson-294_gas_bucket", () -> new GasBucketItem(ECIsotopeGases.OGANESSON_294_GAS.get(), BUCKET));

}
