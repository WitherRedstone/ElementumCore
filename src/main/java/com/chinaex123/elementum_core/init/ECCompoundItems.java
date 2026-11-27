package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.GasBucketItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.chinaex123.elementum_core.init.ECElementItems.BUCKET;

/** 化合物物品 */
public interface ECCompoundItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);

    /** 氢化铵 */
    DeferredItem<Item> AMMONIUM_HYDRIDE = ITEMS.register("ammonium_hydride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化锂 */
    DeferredItem<Item> LITHIUM_HYDROXIDE = ITEMS.register("lithium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸锂 */
    DeferredItem<Item> LITHIUM_SULFATE = ITEMS.register("lithium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸锂 */
    DeferredItem<Item> LITHIUM_CARBONATE = ITEMS.register("lithium_carbonate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化锂 */
    DeferredItem<Item> LITHIUM_CHLORIDE = ITEMS.register("lithium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化锂 */
    DeferredItem<Item> LITHIUM_FLUORIDE = ITEMS.register("lithium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化铍 */
    DeferredItem<Item> BERYLLIUM_FLUORIDE = ITEMS.register("beryllium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硼酸 */
    DeferredItem<Item> BORIC_ACID = ITEMS.register("boric_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸钠(纯碱) */
    DeferredItem<Item> SODIUM_CARBONATE = ITEMS.register("sodium_carbonate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸钠(芒硝) */
    DeferredItem<Item> SODIUM_SULFATE = ITEMS.register("sodium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化钠 */
    DeferredItem<Item> SODIUM_HYDROXIDE = ITEMS.register("sodium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钠 */
    DeferredItem<Item> SODIUM_CHLORIDE = ITEMS.register("sodium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硅酸钠 */
    DeferredItem<Item> SODIUM_SILICATE = ITEMS.register("sodium_silicate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化钠 */
    DeferredItem<Item> SODIUM_SULFIDE = ITEMS.register("sodium_sulfide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 磷酸氢二钠(弱碱) */
    DeferredItem<Item> DISODIUM_HYDROGEN_PHOSPHATE = ITEMS.register("disodium_hydrogen_phosphate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 磷酸三钠(强碱) */
    DeferredItem<Item> TRISODIUM_PHOSPHATE = ITEMS.register("trisodium_phosphate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 过氧化钠 */
    DeferredItem<Item> SODIUM_PEROXIDE = ITEMS.register("sodium_peroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸镁 */
    DeferredItem<Item> MAGNESIUM_CARBONATE = ITEMS.register("magnesium_carbonate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化镁 */
    DeferredItem<Item> MAGNESIUM_FLUORIDE = ITEMS.register("magnesium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化镁 */
    DeferredItem<Item> MAGNESIUM_OXIDE = ITEMS.register("magnesium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镁 */
    DeferredItem<Item> MAGNESIUM_CHLORIDE = ITEMS.register("magnesium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化铝 */
    DeferredItem<Item> ALUMINUM_HYDROXIDE = ITEMS.register("aluminum_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铝酸钠 */
    DeferredItem<Item> SODIUM_ALUMINATE = ITEMS.register("sodium_aluminate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铝 */
    DeferredItem<Item> ALUMINUM_OXIDE = ITEMS.register("aluminum_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铝 */
    DeferredItem<Item> ALUMINUM_CHLORIDE = ITEMS.register("aluminum_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氯氢硅 */
    DeferredItem<Item> TRICHLOROSILANE = ITEMS.register("trichlorosilane", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 白磷 */
    DeferredItem<Item> WHITE_PHOSPHORUS = ITEMS.register("white_phosphorus", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 五氧化二磷 */
    DeferredItem<Item> PHOSPHORUS_PENTOXIDE = ITEMS.register("phosphorus_pentoxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 磷酸 */
    DeferredItem<Item> PHOSPHORIC_ACID = ITEMS.register("phosphoric_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸铵 */
    DeferredItem<Item> AMMONIUM_SULFATE = ITEMS.register("ammonium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铵 */
    DeferredItem<Item> AMMONIUM_CHLORIDE = ITEMS.register("ammonium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸钾 */
    DeferredItem<Item> POTASSIUM_CARBONATE = ITEMS.register("potassium_carbonate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钾 */
    DeferredItem<Item> POTASSIUM_CHLORIDE = ITEMS.register("potassium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸钾 */
    DeferredItem<Item> POTASSIUM_SULFATE = ITEMS.register("potassium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化钾 */
    DeferredItem<Item> POTASSIUM_HYDROXIDE = ITEMS.register("potassium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化钙 */
    DeferredItem<Item> CALCIUM_FLUORIDE = ITEMS.register("calcium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸钙(石灰石) */
    DeferredItem<Item> CALCIUM_CARBONATE_LIMESTONE = ITEMS.register("calcium_carbonate_limestone", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硅酸钙 */
    DeferredItem<Item> CALCIUM_SILICATE = ITEMS.register("calcium_silicate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二水硫酸钙 */
    DeferredItem<Item> CALCIUM_SULFATE_DIHYDRATE = ITEMS.register("calcium_sulfate_dihydrate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钙(生石灰) */
    DeferredItem<Item> CALCIUM_OXIDE_LIME = ITEMS.register("calcium_oxide_lime", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化钙(熟石灰) */
    DeferredItem<Item> CALCIUM_HYDROXIDE_SLAKED_LIME = ITEMS.register("calcium_hydroxide_slaked_lime", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钙(高纯度) */
    DeferredItem<Item> CALCIUM_PURE = ITEMS.register("calcium-pure", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钙 */
    DeferredItem<Item> CALCIUM_CHLORIDE = ITEMS.register("calcium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化钪 */
    DeferredItem<Item> SCANDIUM_HYDROXIDE = ITEMS.register("scandium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钪 */
    DeferredItem<Item> SCANDIUM_OXIDE = ITEMS.register("scandium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化钪 */
    DeferredItem<Item> SCANDIUM_FLUORIDE = ITEMS.register("scandium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 四氟化钛 */
    DeferredItem<Item> TITANIUM_TETRAFLUORIDE = ITEMS.register("titanium_tetrafluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 偏钒酸钠 */
    DeferredItem<Item> SODIUM_METAVANADATE = ITEMS.register("sodium_metavanadate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 多钒酸铵 */
    DeferredItem<Item> AMMONIUM_POLYVANADATE = ITEMS.register("ammonium_polyvanadate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 五氧化二钒 */
    DeferredItem<Item> VANADIUM_PENTOXIDE = ITEMS.register("vanadium_pentoxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铬酸钠 */
    DeferredItem<Item> SODIUM_CHROMATE = ITEMS.register("sodium_chromate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 重铬酸钠 */
    DeferredItem<Item> SODIUM_DICHROMATE = ITEMS.register("sodium_dichromate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氧化二铬 */
    DeferredItem<Item> CHROMIC_OXIDE = ITEMS.register("chromic_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氧化锰 */
    DeferredItem<Item> MANGANESE_DIOXIDE = ITEMS.register("manganese_dioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化亚锰 */
    DeferredItem<Item> MANGANOUS_OXIDE = ITEMS.register("manganous_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化锰 */
    DeferredItem<Item> MANGANESE_SULFIDE = ITEMS.register("manganese_sulfide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸锰 */
    DeferredItem<Item> MANGANESE_SULFATE = ITEMS.register("manganese_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铁 */
    DeferredItem<Item> FERRIC_OXIDE = ITEMS.register("ferric_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化亚铁 */
    DeferredItem<Item> FERROUS_SULFIDE = ITEMS.register("ferrous_sulfide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氧化二钴 */
    DeferredItem<Item> COBALTIC_OXIDE = ITEMS.register("cobaltic_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化钴 */
    DeferredItem<Item> COBALTOUS_SULFIDE = ITEMS.register("cobaltous_sulfide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸钴 */
    DeferredItem<Item> COBALTOUS_SULFATE = ITEMS.register("cobaltous_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硝酸铜 */
    DeferredItem<Item> COPPER_NITRATE = ITEMS.register("copper_nitrate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锌焙砂 */
    DeferredItem<Item> ZINC_CALCINE = ITEMS.register("zinc_calcine", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化锌 */
    DeferredItem<Item> ZINC_SULFIDE = ITEMS.register("zinc_sulfide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸锌 */
    DeferredItem<Item> ZINC_SULFATE = ITEMS.register("zinc_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氮化镓 */
    DeferredItem<Item> GALLIUM_NITRIDE = ITEMS.register("gallium_nitride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 镓酸钠 */
    DeferredItem<Item> SODIUM_GALLATE = ITEMS.register("sodium_gallate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化镓 */
    DeferredItem<Item> GALLIUM_HYDROXIDE = ITEMS.register("gallium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化锗 */
    DeferredItem<Item> GERMANIUM_MONOXIDE = ITEMS.register("germanium_monoxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氧化锗 */
    DeferredItem<Item> GERMANIUM_DIOXIDE = ITEMS.register("germanium_dioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氧化二砷(砒霜) */
    DeferredItem<Item> ARSENIC_TRIOXIDE = ITEMS.register("arsenic_trioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氧化二砷(粗) */
    DeferredItem<Item> CRUDE_ARSENIC_TRIOXIDE = ITEMS.register("crude_arsenic_trioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氧化硒 */
    DeferredItem<Item> SELENIUM_DIOXIDE = ITEMS.register("selenium_dioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 亚硒酸 */
    DeferredItem<Item> SELENIOUS_ACID = ITEMS.register("selenious_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸铷 */
    DeferredItem<Item> RUBIDIUM_SULFATE = ITEMS.register("rubidium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸锶 */
    DeferredItem<Item> STRONTIUM_CARBONATE = ITEMS.register("strontium_carbonate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化锶 */
    DeferredItem<Item> STRONTIUM_OXIDE = ITEMS.register("strontium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化钇 */
    DeferredItem<Item> YTTRIUM_HYDROXIDE = ITEMS.register("yttrium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钇 */
    DeferredItem<Item> YTTRIUM_OXIDE = ITEMS.register("yttrium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化钇 */
    DeferredItem<Item> YTTRIUM_FLUORIDE = ITEMS.register("yttrium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 锆酸钠 */
    DeferredItem<Item> SODIUM_ZIRCONATE = ITEMS.register("sodium_zirconate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯氧化锆 */
    DeferredItem<Item> ZIRCONYL_CHLORIDE = ITEMS.register("zirconyl_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化铌(铌酸) */
    DeferredItem<Item> NIOBIUM_HYDROXIDE = ITEMS.register("niobium_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 五氧化二铌 */
    DeferredItem<Item> NIOBIUM_PENTOXIDE = ITEMS.register("niobium_pentoxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氧化钼 */
    DeferredItem<Item> MOLYBDENUM_TRIOXIDE = ITEMS.register("molybdenum_trioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钼酸铵 */
    DeferredItem<Item> AMMONIUM_MOLYBDATE = ITEMS.register("ammonium_molybdate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 七钼酸铵 */
    DeferredItem<Item> AMMONIUM_HEPTAMOLYBDATE = ITEMS.register("ammonium_heptamolybdate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氧化钼 */
    DeferredItem<Item> MOLYBDENUM_DIOXIDE = ITEMS.register("molybdenum_dioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 磷钼酸铵 */
    DeferredItem<Item> AMMONIUM_PHOSPHOMOLYBDATE = ITEMS.register("ammonium_phosphomolybdate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 高锝酸铵 */
    DeferredItem<Item> AMMONIUM_PERTECHNETATE = ITEMS.register("ammonium_pertechnetate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯钌酸铵 */
    DeferredItem<Item> AMMONIUM_CHLORORUTHENATE = ITEMS.register("ammonium_chlororuthenate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯铑酸铵 */
    DeferredItem<Item> AMMONIUM_CHLORORHODATE = ITEMS.register("ammonium_chlororhodate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氯四氨钯 */
    DeferredItem<Item> TETRAMMINEPALLADIUM_DICHLORIDE = ITEMS.register("tetramminepalladium_dichloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氯二氨钯 */
    DeferredItem<Item> DIAMMINEPALLADIUM_DICHLORIDE = ITEMS.register("diamminepalladium_dichloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硝酸银 */
    DeferredItem<Item> SILVER_NITRATE = ITEMS.register("silver_nitrate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸镉 */
    DeferredItem<Item> CADMIUM_SULFATE = ITEMS.register("cadmium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 富铟渣 */
    DeferredItem<Item> INDIUM_RICH_RESIDUE = ITEMS.register("indium-rich_residue", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 富铟渣(高纯度) */
    DeferredItem<Item> INDIUM_RICH_RESIDUE_PURE = ITEMS.register("indium-rich_residue-pure", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氧化碲 */
    DeferredItem<Item> TELLURIUM_DIOXIDE = ITEMS.register("tellurium_dioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碘化钾 */
    DeferredItem<Item> POTASSIUM_IODIDE = ITEMS.register("potassium_iodide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸铯 */
    DeferredItem<Item> CESIUM_SULFATE = ITEMS.register("cesium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铯 */
    DeferredItem<Item> CESIUM_CHLORIDE = ITEMS.register("cesium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化钡 */
    DeferredItem<Item> BARIUM_SULFIDE = ITEMS.register("barium_sulfide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳酸钡 */
    DeferredItem<Item> BARIUM_CARBONATE = ITEMS.register("barium_carbonate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钡 */
    DeferredItem<Item> BARIUM_OXIDE = ITEMS.register("barium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸钡 */
    DeferredItem<Item> BARIUM_SULFATE = ITEMS.register("barium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镧 */
    DeferredItem<Item> LANTHANUM_CHLORIDE = ITEMS.register("lanthanum_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镧 */
    DeferredItem<Item> LANTHANUM_OXALATE = ITEMS.register("lanthanum_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化镧 */
    DeferredItem<Item> LANTHANUM_OXIDE = ITEMS.register("lanthanum_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铈 */
    DeferredItem<Item> CERIUM_CHLORIDE = ITEMS.register("cerium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸铈 */
    DeferredItem<Item> CERIUM_OXALATE = ITEMS.register("cerium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铈 */
    DeferredItem<Item> CERIUM_OXIDE = ITEMS.register("cerium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镨 */
    DeferredItem<Item> PRASEODYMIUM_CHLORIDE = ITEMS.register("praseodymium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镨 */
    DeferredItem<Item> PRASEODYMIUM_OXALATE = ITEMS.register("praseodymium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化镨 */
    DeferredItem<Item> PRASEODYMIUM_OXIDE = ITEMS.register("praseodymium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钕 */
    DeferredItem<Item> NEODYMIUM_CHLORIDE = ITEMS.register("neodymium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸钕 */
    DeferredItem<Item> NEODYMIUM_OXALATE = ITEMS.register("neodymium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钕 */
    DeferredItem<Item> NEODYMIUM_OXIDE = ITEMS.register("neodymium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钐 */
    DeferredItem<Item> SAMARIUM_CHLORIDE = ITEMS.register("samarium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸钐 */
    DeferredItem<Item> SAMARIUM_OXALATE = ITEMS.register("samarium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钐 */
    DeferredItem<Item> SAMARIUM_OXIDE = ITEMS.register("samarium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铕 */
    DeferredItem<Item> EUROPIUM_CHLORIDE = ITEMS.register("europium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸铕 */
    DeferredItem<Item> EUROPIUM_OXALATE = ITEMS.register("europium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铕 */
    DeferredItem<Item> EUROPIUM_OXIDE = ITEMS.register("europium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钆 */
    DeferredItem<Item> GADOLINIUM_CHLORIDE = ITEMS.register("gadolinium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸钆 */
    DeferredItem<Item> GADOLINIUM_OXALATE = ITEMS.register("gadolinium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钆 */
    DeferredItem<Item> GADOLINIUM_OXIDE = ITEMS.register("gadolinium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铽 */
    DeferredItem<Item> TERBIUM_CHLORIDE = ITEMS.register("terbium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸铽 */
    DeferredItem<Item> TERBIUM_OXALATE = ITEMS.register("terbium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铽 */
    DeferredItem<Item> TERBIUM_OXIDE = ITEMS.register("terbium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镝 */
    DeferredItem<Item> DYSPROSIUM_CHLORIDE = ITEMS.register("dysprosium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镝 */
    DeferredItem<Item> DYSPROSIUM_OXALATE = ITEMS.register("dysprosium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化镝 */
    DeferredItem<Item> DYSPROSIUM_OXIDE = ITEMS.register("dysprosium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钬 */
    DeferredItem<Item> HOLMIUM_CHLORIDE = ITEMS.register("holmium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸钬 */
    DeferredItem<Item> HOLMIUM_OXALATE = ITEMS.register("holmium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钬 */
    DeferredItem<Item> HOLMIUM_OXIDE = ITEMS.register("holmium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铒 */
    DeferredItem<Item> ERBIUM_CHLORIDE = ITEMS.register("erbium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸铒 */
    DeferredItem<Item> ERBIUM_OXALATE = ITEMS.register("erbium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铒 */
    DeferredItem<Item> ERBIUM_OXIDE = ITEMS.register("erbium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铥 */
    DeferredItem<Item> THULIUM_CHLORIDE = ITEMS.register("thulium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸铥 */
    DeferredItem<Item> THULIUM_OXALATE = ITEMS.register("thulium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铥 */
    DeferredItem<Item> THULIUM_OXIDE = ITEMS.register("thulium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镱 */
    DeferredItem<Item> YTTERBIUM_CHLORIDE = ITEMS.register("ytterbium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镱 */
    DeferredItem<Item> YTTERBIUM_OXALATE = ITEMS.register("ytterbium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化镱 */
    DeferredItem<Item> YTTERBIUM_OXIDE = ITEMS.register("ytterbium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镥 */
    DeferredItem<Item> LUTETIUM_CHLORIDE = ITEMS.register("lutetium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镥 */
    DeferredItem<Item> LUTETIUM_OXALATE = ITEMS.register("lutetium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化镥 */
    DeferredItem<Item> LUTETIUM_OXIDE = ITEMS.register("lutetium_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯氧化铪 */
    DeferredItem<Item> HAFNIUM_OXYCHLORIDE = ITEMS.register("hafnium_oxychloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氢氧化钽 */
    DeferredItem<Item> TANTALUM_HYDROXIDE = ITEMS.register("tantalum_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 五氧化二钽 */
    DeferredItem<Item> TANTALUM_PENTOXIDE = ITEMS.register("tantalum_pentoxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钨酸钠 */
    DeferredItem<Item> SODIUM_TUNGSTATE = ITEMS.register("sodium_tungstate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钨酸钙 */
    DeferredItem<Item> CALCIUM_TUNGSTATE = ITEMS.register("calcium_tungstate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 钨酸(粗) */
    DeferredItem<Item> CRUDE_TUNGSTIC_ACID = ITEMS.register("crude_tungstic_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 仲钨酸铵 */
    DeferredItem<Item> AMMONIUM_PARATUNGSTATE = ITEMS.register("ammonium_paratungstate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化钨 */
    DeferredItem<Item> TUNGSTEN_OXIDE = ITEMS.register("tungsten_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 碳化钨 */
    DeferredItem<Item> TUNGSTEN_CARBIDE = ITEMS.register("tungsten_carbide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 七氧化二铼 */
    DeferredItem<Item> RHENIUM_HEPTOXIDE = ITEMS.register("rhenium_heptoxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氧化铼 */
    DeferredItem<Item> RHENIUM_DIOXIDE = ITEMS.register("rhenium_dioxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 富铊烟尘 */
    DeferredItem<Item> THALLIUM_RICH_FUME = ITEMS.register("thallium-rich_fume", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氧化二铊 */
    DeferredItem<Item> THALLIC_OXIDE = ITEMS.register("thallic_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸铊 */
    DeferredItem<Item> THALLIUM_SULFATE = ITEMS.register("thallium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氧化铅 */
    DeferredItem<Item> LEAD_OXIDE = ITEMS.register("lead_oxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 铅酸钠 */
    DeferredItem<Item> SODIUM_PLUMBATE = ITEMS.register("sodium_plumbate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 砹化银 */
    DeferredItem<Item> SILVER_ASTATIDE = ITEMS.register("silver_astatide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 溴化镭 */
    DeferredItem<Item> RADIUM_BROMIDE = ITEMS.register("radium_bromide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫酸镭 */
    DeferredItem<Item> RADIUM_SULFATE = ITEMS.register("radium_sulfate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 富镭晶体 */
    DeferredItem<Item> RADIUM_ENRICHED_CRYSTAL = ITEMS.register("radium-enriched_crystal", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 含锕树脂 */
    DeferredItem<Item> ACTINIUM_LOADED_RESIN = ITEMS.register("actinium-loaded_resin", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸锕 */
    DeferredItem<Item> ACTINIUM_OXALATE = ITEMS.register("actinium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化锕 */
    DeferredItem<Item> ACTINIUM_TRIFLUORIDE = ITEMS.register("actinium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硝酸钍 */
    DeferredItem<Item> THORIUM_NITRATE = ITEMS.register("thorium_nitrate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钍 */
    DeferredItem<Item> THORIUM_CHLORIDE = ITEMS.register("thorium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸钍 */
    DeferredItem<Item> THORIUM_OXALATE = ITEMS.register("thorium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化钍 */
    DeferredItem<Item> THORIUM_TRIFLUORIDE = ITEMS.register("thorium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氟化钍 */
    DeferredItem<Item> THORIUM_FLUORIDE = ITEMS.register("thorium_fluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 沉淀物(镤) */
    DeferredItem<Item> PROTACTINIUM_PRECIPITATE = ITEMS.register("protactinium_precipitate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 四氟化镤 */
    DeferredItem<Item> PROTACTINIUM_TETRAFLUORIDE = ITEMS.register("protactinium_tetrafluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 六氟化铀 */
    DeferredItem<Item> URANIUM_HEXAFLUORIDE = ITEMS.register("uranium_hexafluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硝酸镎 */
    DeferredItem<Item> NEPTUNIUM_NITRATE = ITEMS.register("neptunium_nitrate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镎 */
    DeferredItem<Item> NEPTUNIUM_CHLORIDE = ITEMS.register("neptunium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镎 */
    DeferredItem<Item> NEPTUNIUM_OXALATE = ITEMS.register("neptunium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化镎 */
    DeferredItem<Item> NEPTUNIUM_TRIFLUORIDE = ITEMS.register("neptunium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镅 */
    DeferredItem<Item> AMERICIUM_OXALATE = ITEMS.register("americium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化镅 */
    DeferredItem<Item> AMERICIUM_TRIFLUORIDE = ITEMS.register("americium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化锔 */
    DeferredItem<Item> CURIUM_CHLORIDE = ITEMS.register("curium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸锔 */
    DeferredItem<Item> CURIUM_OXALATE = ITEMS.register("curium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化锔 */
    DeferredItem<Item> CURIUM_TRIFLUORIDE = ITEMS.register("curium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化锫 */
    DeferredItem<Item> BERKELIUM_CHLORIDE = ITEMS.register("berkelium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸锫 */
    DeferredItem<Item> BERKELIUM_OXALATE = ITEMS.register("berkelium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化锫 */
    DeferredItem<Item> BERKELIUM_TRIFLUORIDE = ITEMS.register("berkelium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化锎 */
    DeferredItem<Item> CALIFORNIUM_CHLORIDE = ITEMS.register("californium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸锎 */
    DeferredItem<Item> CALIFORNIUM_OXALATE = ITEMS.register("californium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化锎 */
    DeferredItem<Item> CALIFORNIUM_TRIFLUORIDE = ITEMS.register("californium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化锿 */
    DeferredItem<Item> EINSTEINIUM_CHLORIDE = ITEMS.register("einsteinium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸锿 */
    DeferredItem<Item> EINSTEINIUM_OXALATE = ITEMS.register("einsteinium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化锿 */
    DeferredItem<Item> EINSTEINIUM_TRIFLUORIDE = ITEMS.register("einsteinium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镄 */
    DeferredItem<Item> FERMIUM_CHLORIDE = ITEMS.register("fermium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镄 */
    DeferredItem<Item> FERMIUM_OXALATE = ITEMS.register("fermium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化镄 */
    DeferredItem<Item> FERMIUM_TRIFLUORIDE = ITEMS.register("fermium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化钔 */
    DeferredItem<Item> MENDELEVIUM_CHLORIDE = ITEMS.register("mendelevium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸钔 */
    DeferredItem<Item> MENDELEVIUM_OXALATE = ITEMS.register("mendelevium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化钔 */
    DeferredItem<Item> MENDELEVIUM_TRIFLUORIDE = ITEMS.register("mendelevium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化锘 */
    DeferredItem<Item> NOBELIUM_CHLORIDE = ITEMS.register("nobelium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸锘 */
    DeferredItem<Item> NOBELIUM_OXALATE = ITEMS.register("nobelium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化锘 */
    DeferredItem<Item> NOBELIUM_TRIFLUORIDE = ITEMS.register("nobelium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化铹 */
    DeferredItem<Item> LAWRENCIUM_CHLORIDE = ITEMS.register("lawrencium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸铹 */
    DeferredItem<Item> LAWRENCIUM_OXALATE = ITEMS.register("lawrencium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化铹 */
    DeferredItem<Item> LAWRENCIUM_TRIFLUORIDE = ITEMS.register("lawrencium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𬬻 */
    DeferredItem<Item> RUTHERFORDIUM_CHLORIDE = ITEMS.register("rutherfordium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𬬻 */
    DeferredItem<Item> RUTHERFORDIUM_OXALATE = ITEMS.register("rutherfordium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 四氟化𬬻 */
    DeferredItem<Item> RUTHERFORDIUM_TETRAFLUORIDE = ITEMS.register("rutherfordium_tetrafluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𬭊 */
    DeferredItem<Item> DUBNIUM_CHLORIDE = ITEMS.register("dubnium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𬭊 */
    DeferredItem<Item> DUBNIUM_OXALATE = ITEMS.register("dubnium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 五氯化𬭊 */
    DeferredItem<Item> DUBNIUM_PENTACHLORIDE = ITEMS.register("dubnium_pentachloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𬭳 */
    DeferredItem<Item> SEABORGIUM_CHLORIDE = ITEMS.register("seaborgium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𬭳 */
    DeferredItem<Item> SEABORGIUM_OXALATE = ITEMS.register("seaborgium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 六氟化𬭳 */
    DeferredItem<Item> SEABORGIUM_HEXAFLUORIDE = ITEMS.register("seaborgium_hexafluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𬭛 */
    DeferredItem<Item> BOHRIUM_CHLORIDE = ITEMS.register("bohrium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𬭛 */
    DeferredItem<Item> BOHRIUM_OXALATE = ITEMS.register("bohrium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯氧化𬭛 */
    DeferredItem<Item> BOHRIUM_OXYCHLORIDE = ITEMS.register("bohrium_oxychloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𬭶 */
    DeferredItem<Item> HASSIUM_CHLORIDE = ITEMS.register("hassium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𬭶 */
    DeferredItem<Item> HASSIUM_OXALATE = ITEMS.register("hassium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化𬭶 */
    DeferredItem<Item> HASSIUM_TRIFLUORIDE = ITEMS.register("hassium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化鿏 */
    DeferredItem<Item> MEITNERIUM_CHLORIDE = ITEMS.register("meitnerium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸鿏 */
    DeferredItem<Item> MEITNERIUM_OXALATE = ITEMS.register("meitnerium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化鿏 */
    DeferredItem<Item> MEITNERIUM_TRIFLUORIDE = ITEMS.register("meitnerium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𫟼 */
    DeferredItem<Item> DARMSTADTIUM_CHLORIDE = ITEMS.register("darmstadtium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𫟼 */
    DeferredItem<Item> DARMSTADTIUM_OXALATE = ITEMS.register("darmstadtium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化𫟼 */
    DeferredItem<Item> DARMSTADTIUM_TRIFLUORIDE = ITEMS.register("darmstadtium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𬬭 */
    DeferredItem<Item> ROENTGENIUM_CHLORIDE = ITEMS.register("roentgenium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𬬭 */
    DeferredItem<Item> ROENTGENIUM_OXALATE = ITEMS.register("roentgenium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化𬬭 */
    DeferredItem<Item> ROENTGENIUM_TRIFLUORIDE = ITEMS.register("roentgenium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化鿔 */
    DeferredItem<Item> COPERNICIUM_CHLORIDE = ITEMS.register("copernicium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸鿔 */
    DeferredItem<Item> COPERNICIUM_OXALATE = ITEMS.register("copernicium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化鿔 */
    DeferredItem<Item> COPERNICIUM_TRIFLUORIDE = ITEMS.register("copernicium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化鿭 */
    DeferredItem<Item> NIHONIUM_CHLORIDE = ITEMS.register("nihonium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸鿭 */
    DeferredItem<Item> NIHONIUM_OXALATE = ITEMS.register("nihonium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化鿭 */
    DeferredItem<Item> NIHONIUM_TRIFLUORIDE = ITEMS.register("nihonium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𫓧 */
    DeferredItem<Item> FLEROVIUM_CHLORIDE = ITEMS.register("flerovium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𫓧 */
    DeferredItem<Item> FLEROVIUM_OXALATE = ITEMS.register("flerovium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化𫓧 */
    DeferredItem<Item> FLEROVIUM_TRIFLUORIDE = ITEMS.register("flerovium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镆 */
    DeferredItem<Item> MOSCOVIUM_CHLORIDE = ITEMS.register("moscovium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镆 */
    DeferredItem<Item> MOSCOVIUM_OXALATE = ITEMS.register("moscovium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氟化镆 */
    DeferredItem<Item> MOSCOVIUM_DIFLUORIDE = ITEMS.register("moscovium_difluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化𫟷 */
    DeferredItem<Item> LIVERMORIUM_CHLORIDE = ITEMS.register("livermorium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸𫟷 */
    DeferredItem<Item> LIVERMORIUM_OXALATE = ITEMS.register("livermorium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 三氟化𫟷 */
    DeferredItem<Item> LIVERMORIUM_TRIFLUORIDE = ITEMS.register("livermorium_trifluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化鿬 */
    DeferredItem<Item> TENNESSINE_CHLORIDE = ITEMS.register("tennessine_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸鿬 */
    DeferredItem<Item> TENNESSINE_OXALATE = ITEMS.register("tennessine_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氟化鿬 */
    DeferredItem<Item> TENNESSINE_DIFLUORIDE = ITEMS.register("tennessine_difluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化鿫 */
    DeferredItem<Item> OGANESSON_CHLORIDE = ITEMS.register("oganesson_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸鿫 */
    DeferredItem<Item> OGANESSON_OXALATE = ITEMS.register("oganesson_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氟化鿫 */
    DeferredItem<Item> OGANESSON_DIFLUORIDE = ITEMS.register("oganesson_difluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化鑨 */
    DeferredItem<Item> LONGIUM_CHLORIDE = ITEMS.register("longium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸鑨 */
    DeferredItem<Item> LONGIUM_OXALATE = ITEMS.register("longium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氟化鑨 */
    DeferredItem<Item> LONGIUM_DIFLUORIDE = ITEMS.register("longium_difluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 氯化镾 */
    DeferredItem<Item> MYSTERIUM_CHLORIDE = ITEMS.register("mysterium_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸镾 */
    DeferredItem<Item> MYSTERIUM_OXALATE = ITEMS.register("mysterium_oxalate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 二氟化镾 */
    DeferredItem<Item> MYSTERIUM_DIFLUORIDE = ITEMS.register("mysterium_difluoride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 草酸 */
    DeferredItem<Item> OXALIC_ACID = ITEMS.register("oxalic_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 邻苯酚 */
    DeferredItem<Item> BIPHENYL_2_OL = ITEMS.register("biphenyl-2-ol", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 沥青 */
    DeferredItem<Item> ASPHALT = ITEMS.register("asphalt", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 络合剂 */
    DeferredItem<Item> COMPLEXING_AGENT = ITEMS.register("complexing_agent", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 可燃冰 */
    DeferredItem<Item> COMBUSTIBLE_ICE = ITEMS.register("combustible_ice", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 晶硅棒(高纯度) */
    DeferredItem<Item> MONOCRYSTALLINE_SILICON_STICK_PURE = ITEMS.register("monocrystalline_silicon_stick-pure", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化橡胶 */
    DeferredItem<Item> CURED_RUBBER = ITEMS.register("cured_rubber", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 聚氯乙烯 */
    DeferredItem<Item> POLYVINYL_CHLORIDE = ITEMS.register("polyvinyl_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 离子交换树脂 */
    DeferredItem<Item> ION_EXCHANGE_RESIN = ITEMS.register("ion-exchange_resin", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 核燃料棒 */
    DeferredItem<Item> NUCLEAR_FUEL_ROD = ITEMS.register("nuclear_fuel_rod", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 核燃料棒(铀钚镎) */
    DeferredItem<Item> NUCLEAR_FUEL_ROD_U_PU_NP = ITEMS.register("nuclear_fuel_rod-u_pu_np", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 丹宁酸 */
    DeferredItem<Item> TANNIC_ACID = ITEMS.register("tannic_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 丹宁-锗络合物 */
    DeferredItem<Item> TANNIC_ACID_GERMANIUM_COMPLEX = ITEMS.register("tannic_acid-germanium_complex", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 不溶金(铱铑钌锇) */
    DeferredItem<Item> INSOLUBLE_RESIDUE_IR_RH_RU_OS = ITEMS.register("insoluble_residue-ir_rh_ru_os", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 黄钾铁矾 */
    DeferredItem<Item> JAROSITE = ITEMS.register("jarosite", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 富集氢氧化稀土 */
    DeferredItem<Item> RARE_EARTH_EARTH_HYDROXIDE = ITEMS.register("rare_earth_earth_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 树脂 */
    DeferredItem<Item> RESIN = ITEMS.register("resin", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 磷酸二铵 */
    DeferredItem<Item> DIAMMONIUM_PHOSPHATE = ITEMS.register("diammonium_phosphate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 尿素 */
    DeferredItem<Item> UREA = ITEMS.register("urea", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 干冰 */
    DeferredItem<Item> DRY_ICE = ITEMS.register("dry_ice", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));


    // ==================== 化合物气体桶 ====================
    /** 氯化氢桶 */
    DeferredItem<GasBucketItem> HYDROGEN_CHLORIDE_GAS_BUCKET = ITEMS.register("hydrogen_chloride_gas_bucket", () -> new GasBucketItem(ECCompoundGases.HYDROGEN_CHLORIDE_GAS.get(), BUCKET));
    /** 甲烷桶 */
    DeferredItem<GasBucketItem> METHANE_GAS_BUCKET = ITEMS.register("methane_gas_bucket", () -> new GasBucketItem(ECCompoundGases.METHANE_GAS.get(), BUCKET));
    /** 乙烷桶 */
    DeferredItem<GasBucketItem> ETHANE_GAS_BUCKET = ITEMS.register("ethane_gas_bucket", () -> new GasBucketItem(ECCompoundGases.ETHANE_GAS.get(), BUCKET));
    /** 乙烯桶 */
    DeferredItem<GasBucketItem> ETHYLENE_GAS_BUCKET = ITEMS.register("ethylene_gas_bucket", () -> new GasBucketItem(ECCompoundGases.ETHYLENE_GAS.get(), BUCKET));
    /** 丙烷桶 */
    DeferredItem<GasBucketItem> PROPANE_GAS_BUCKET = ITEMS.register("propane_gas_bucket", () -> new GasBucketItem(ECCompoundGases.PROPANE_GAS.get(), BUCKET));
    /** 正丁烷桶 */
    DeferredItem<GasBucketItem> N_BUTANE_GAS_BUCKET = ITEMS.register("n_butane_gas_bucket", () -> new GasBucketItem(ECCompoundGases.N_BUTANE_GAS.get(), BUCKET));
    /** 一氧化碳桶 */
    DeferredItem<GasBucketItem> CARBON_MONOXIDE_GAS_BUCKET = ITEMS.register("carbon_monoxide_gas_bucket", () -> new GasBucketItem(ECCompoundGases.CARBON_MONOXIDE_GAS.get(), BUCKET));
    /** 二氧化碳桶 */
    DeferredItem<GasBucketItem> CARBON_DIOXIDE_GAS_BUCKET = ITEMS.register("carbon_dioxide_gas_bucket", () -> new GasBucketItem(ECCompoundGases.CARBON_DIOXIDE_GAS.get(), BUCKET));
    /** 一氧化氮桶 */
    DeferredItem<GasBucketItem> NITROGEN_MONOXIDE_GAS_BUCKET = ITEMS.register("nitrogen_monoxide_gas_bucket", () -> new GasBucketItem(ECCompoundGases.NITROGEN_MONOXIDE_GAS.get(), BUCKET));
    /** 二氧化氮桶 */
    DeferredItem<GasBucketItem> NITROGEN_DIOXIDE_GAS_BUCKET = ITEMS.register("nitrogen_dioxide_gas_bucket", () -> new GasBucketItem(ECCompoundGases.NITROGEN_DIOXIDE_GAS.get(), BUCKET));
    /** 氟化氢桶 */
    DeferredItem<GasBucketItem> HYDROGEN_FLUORIDE_GAS_BUCKET = ITEMS.register("hydrogen_fluoride_gas_bucket", () -> new GasBucketItem(ECCompoundGases.HYDROGEN_FLUORIDE_GAS.get(), BUCKET));
    /** 三氧化二砷桶 */
    DeferredItem<GasBucketItem> ARSENIC_TRIOXIDE_GAS_BUCKET = ITEMS.register("arsenic_trioxide_gas_bucket", () -> new GasBucketItem(ECCompoundGases.ARSENIC_TRIOXIDE_GAS.get(), BUCKET));
    /** 二氧化硒蒸气桶 */
    DeferredItem<GasBucketItem> SELENIUM_DIOXIDE_GAS_BUCKET = ITEMS.register("selenium_dioxide_gas_bucket", () -> new GasBucketItem(ECCompoundGases.SELENIUM_DIOXIDE_GAS.get(), BUCKET));
    /** 铷蒸气桶 */
    DeferredItem<GasBucketItem> RUBIDIUM_GAS_BUCKET = ITEMS.register("rubidium_gas_bucket", () -> new GasBucketItem(ECCompoundGases.RUBIDIUM_GAS.get(), BUCKET));
    /** 铯蒸气桶 */
    DeferredItem<GasBucketItem> CESIUM_GAS_BUCKET = ITEMS.register("cesium_gas_bucket", () -> new GasBucketItem(ECCompoundGases.CESIUM_GAS.get(), BUCKET));
    /** 铕蒸气桶 */
    DeferredItem<GasBucketItem> EUROPIUM_GAS_BUCKET = ITEMS.register("europium_gas_bucket", () -> new GasBucketItem(ECCompoundGases.EUROPIUM_GAS.get(), BUCKET));
    /** 汞蒸气桶 */
    DeferredItem<GasBucketItem> MERCURY_GAS_BUCKET = ITEMS.register("mercury_gas_bucket", () -> new GasBucketItem(ECCompoundGases.MERCURY_GAS.get(), BUCKET));
    /** 氨气桶 */
    DeferredItem<GasBucketItem> AMMONIA_GAS_BUCKET = ITEMS.register("ammonia_gas_bucket", () -> new GasBucketItem(ECCompoundGases.AMMONIA_GAS.get(), BUCKET));
    /** 石油气桶 */
    DeferredItem<GasBucketItem> PETROLEUM_GAS_BUCKET = ITEMS.register("petroleum_gas_bucket", () -> new GasBucketItem(ECCompoundGases.PETROLEUM_GAS.get(), BUCKET));
    /** 天然气桶 */
    DeferredItem<GasBucketItem> NATURAL_GAS_BUCKET = ITEMS.register("natural_gas_bucket", () -> new GasBucketItem(ECCompoundGases.NATURAL_GAS.get(), BUCKET));
    /** D-T燃料桶 */
    DeferredItem<GasBucketItem> D_T_FUEL_GAS_BUCKET = ITEMS.register("d_t_fuel_gas_bucket", () -> new GasBucketItem(ECCompoundGases.D_T_FUEL_GAS.get(), BUCKET));
    /** 中子流桶 */
    DeferredItem<GasBucketItem> NEUTRON_FLUX_GAS_BUCKET = ITEMS.register("neutron_flux_gas_bucket", () -> new GasBucketItem(ECCompoundGases.NEUTRON_FLUX_GAS.get(), BUCKET));


    // ==================== 化合物流体桶 ====================
    /** 盐酸桶 */
    DeferredItem<BucketItem> HYDROCHLORIC_ACID_BUCKET = ITEMS.register("hydrochloric_acid_bucket", () -> new BucketItem(ECCompoundFluids.HYDROCHLORIC_ACID.source.get(), BUCKET));
    /** 稀盐酸桶 */
    DeferredItem<BucketItem> DILUTE_HYDROCHLORIC_ACID_BUCKET = ITEMS.register("dilute_hydrochloric_acid_bucket", () -> new BucketItem(ECCompoundFluids.DILUTE_HYDROCHLORIC_ACID.source.get(), BUCKET));
    /** 浓盐酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_HYDROCHLORIC_ACID_BUCKET = ITEMS.register("concentrated_hydrochloric_acid_bucket", () -> new BucketItem(ECCompoundFluids.CONCENTRATED_HYDROCHLORIC_ACID.source.get(), BUCKET));
    /** 过氧化氢桶 */
    DeferredItem<BucketItem> HYDROGEN_PEROXIDE_BUCKET = ITEMS.register("hydrogen_peroxide_bucket", () -> new BucketItem(ECCompoundFluids.HYDROGEN_PEROXIDE.source.get(), BUCKET));
    /** 硫酸锂溶液桶 */
    DeferredItem<BucketItem> LITHIUM_SULFATE_SOLUTION_BUCKET = ITEMS.register("lithium_sulfate_solution_bucket", () -> new BucketItem(ECCompoundFluids.LITHIUM_SULFATE_SOLUTION.source.get(), BUCKET));
    /** 碳酸锂溶液桶 */
    DeferredItem<BucketItem> LITHIUM_CARBONATE_SOLUTION_BUCKET = ITEMS.register("lithium_carbonate_solution_bucket", () -> new BucketItem(ECCompoundFluids.LITHIUM_CARBONATE_SOLUTION.source.get(), BUCKET));
    /** 氯化锂溶液桶 */
    DeferredItem<BucketItem> LITHIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.register("lithium_chloride_solution_bucket", () -> new BucketItem(ECCompoundFluids.LITHIUM_CHLORIDE_SOLUTION.source.get(), BUCKET));
    /** 硼酸溶液桶 */
    DeferredItem<BucketItem> BORIC_ACID_SOLUTION_BUCKET = ITEMS.register("boric_acid_solution_bucket", () -> new BucketItem(ECCompoundFluids.BORIC_ACID_SOLUTION.source.get(), BUCKET));
    /** 氢氟酸桶 */
    DeferredItem<BucketItem> HYDROFLUORIC_ACID_BUCKET = ITEMS.register("hydrofluoric_acid_bucket", () -> new BucketItem(ECCompoundFluids.HYDROFLUORIC_ACID.source.get(), BUCKET));
    /** 碳酸钠溶液桶 */
    DeferredItem<BucketItem> SODIUM_CARBONATE_SOLUTION_BUCKET = ITEMS.register("sodium_carbonate_solution_bucket", () -> new BucketItem(ECCompoundFluids.SODIUM_CARBONATE_SOLUTION.source.get(), BUCKET));
    /** 氢氧化钠溶液桶 */
    DeferredItem<BucketItem> SODIUM_HYDROXIDE_SOLUTION_BUCKET = ITEMS.register("sodium_hydroxide_solution_bucket", () -> new BucketItem(ECCompoundFluids.SODIUM_HYDROXIDE_SOLUTION.source.get(), BUCKET));
    /** 饱和氯化钠溶液桶 */
    DeferredItem<BucketItem> SATURATED_SODIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.register("saturated_sodium_chloride_solution_bucket", () -> new BucketItem(ECCompoundFluids.SATURATED_SODIUM_CHLORIDE_SOLUTION.source.get(), BUCKET));
    /** 过氧化钠-氢氧化钠混合液桶 */
    DeferredItem<BucketItem> SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_BUCKET = ITEMS.register("sodium_peroxide-sodium_hydroxide_mixed_solution_bucket", () -> new BucketItem(ECCompoundFluids.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION.source.get(), BUCKET));
    /** 氯化镁溶液桶 */
    DeferredItem<BucketItem> MAGNESIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.register("magnesium_chloride_solution_bucket", () -> new BucketItem(ECCompoundFluids.MAGNESIUM_CHLORIDE_SOLUTION.source.get(), BUCKET));
    /** 液态白磷桶 */
    DeferredItem<BucketItem> LIQUID_WHITE_PHOSPHORUS_BUCKET = ITEMS.register("liquid_white_phosphorus_bucket", () -> new BucketItem(ECCompoundFluids.LIQUID_WHITE_PHOSPHORUS.source.get(), BUCKET));
    /** 硫酸桶 */
    DeferredItem<BucketItem> SULFURIC_ACID_BUCKET = ITEMS.register("sulfuric_acid_bucket", () -> new BucketItem(ECCompoundFluids.SULFURIC_ACID.source.get(), BUCKET));
    /** 稀硫酸桶 */
    DeferredItem<BucketItem> DILUTE_SULFURIC_ACID_BUCKET = ITEMS.register("dilute_sulfuric_acid_bucket", () -> new BucketItem(ECCompoundFluids.DILUTE_SULFURIC_ACID.source.get(), BUCKET));
    /** 浓硫酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_SULFURIC_ACID_BUCKET = ITEMS.register("concentrated_sulfuric_acid_bucket", () -> new BucketItem(ECCompoundFluids.CONCENTRATED_SULFURIC_ACID.source.get(), BUCKET));
    /** 液态二氧化硫桶 */
    DeferredItem<BucketItem> SULFUR_DIOXIDE_BUCKET = ITEMS.register("sulfur_dioxide_bucket", () -> new BucketItem(ECCompoundFluids.SULFUR_DIOXIDE.source.get(), BUCKET));
    /** 液态三氧化硫桶 */
    DeferredItem<BucketItem> SULFUR_TRIOXIDE_BUCKET = ITEMS.register("sulfur_trioxide_bucket", () -> new BucketItem(ECCompoundFluids.SULFUR_TRIOXIDE.source.get(), BUCKET));
    /** 氯化钾溶液桶 */
    DeferredItem<BucketItem> POTASSIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.register("potassium_chloride_solution_bucket", () -> new BucketItem(ECCompoundFluids.POTASSIUM_CHLORIDE_SOLUTION.source.get(), BUCKET));
    /** 四氯化钛溶液桶 */
    DeferredItem<BucketItem> TITANIUM_TETRACHLORIDE_SOLUTION_BUCKET = ITEMS.register("titanium_tetrachloride_solution_bucket", () -> new BucketItem(ECCompoundFluids.TITANIUM_TETRACHLORIDE_SOLUTION.source.get(), BUCKET));
    /** 铬酸钠溶液桶 */
    DeferredItem<BucketItem> SODIUM_CHROMATE_SOLUTION_BUCKET = ITEMS.register("sodium_chromate_solution_bucket", () -> new BucketItem(ECCompoundFluids.SODIUM_CHROMATE_SOLUTION.source.get(), BUCKET));
    /** 硫酸锰溶液桶 */
    DeferredItem<BucketItem> MANGANESE_SULFATE_SOLUTION_BUCKET = ITEMS.register("manganese_sulfate_solution_bucket", () -> new BucketItem(ECCompoundFluids.MANGANESE_SULFATE_SOLUTION.source.get(), BUCKET));
    /** 硫酸钴溶液桶 */
    DeferredItem<BucketItem> COBALTOUS_SULFATE_SOLUTION_BUCKET = ITEMS.register("cobaltous_sulfate_solution_bucket", () -> new BucketItem(ECCompoundFluids.COBALTOUS_SULFATE_SOLUTION.source.get(), BUCKET));
    /** 氢氧化镓溶液桶 */
    DeferredItem<BucketItem> GALLIUM_HYDROXIDE_SOLUTION_BUCKET = ITEMS.register("gallium_hydroxide_solution_bucket", () -> new BucketItem(ECCompoundFluids.GALLIUM_HYDROXIDE_SOLUTION.source.get(), BUCKET));
    /** 四氯化锗桶 */
    DeferredItem<BucketItem> GERMANIUM_TETRACHLORIDE_BUCKET = ITEMS.register("germanium_tetrachloride_bucket", () -> new BucketItem(ECCompoundFluids.GERMANIUM_TETRACHLORIDE.source.get(), BUCKET));
    /** 亚硒酸溶液桶 */
    DeferredItem<BucketItem> SELENIOUS_ACID_SOLUTION_BUCKET = ITEMS.register("selenious_acid_solution_bucket", () -> new BucketItem(ECCompoundFluids.SELENIOUS_ACID_SOLUTION.source.get(), BUCKET));
    /** 氢溴酸桶 */
    DeferredItem<BucketItem> HYDROBROMIC_ACID_BUCKET = ITEMS.register("hydrobromic_acid_bucket", () -> new BucketItem(ECCompoundFluids.HYDROBROMIC_ACID.source.get(), BUCKET));
    /** 溴苯桶 */
    DeferredItem<BucketItem> BROMOBENZENE_BUCKET = ITEMS.register("bromobenzene_bucket", () -> new BucketItem(ECCompoundFluids.BROMOBENZENE.source.get(), BUCKET));
    /** 四氯化锆桶 */
    DeferredItem<BucketItem> ZIRCONIUM_TETRACHLORIDE_BUCKET = ITEMS.register("zirconium_tetrachloride_bucket", () -> new BucketItem(ECCompoundFluids.ZIRCONIUM_TETRACHLORIDE.source.get(), BUCKET));
    /** 氟氧铌酸桶 */
    DeferredItem<BucketItem> FLUORONIOBIC_ACID_BUCKET = ITEMS.register("fluoroniobic_acid_bucket", () -> new BucketItem(ECCompoundFluids.FLUORONIOBIC_ACID.source.get(), BUCKET));
    /** 含铌溶液桶 */
    DeferredItem<BucketItem> NIOBIUM_CONTAINING_SOLUTION_BUCKET = ITEMS.register("niobium-containing_solution_bucket", () -> new BucketItem(ECCompoundFluids.NIOBIUM_CONTAINING_SOLUTION.source.get(), BUCKET));
    /** 氯钯酸桶 */
    DeferredItem<BucketItem> CHLOROPALLADIC_ACID_BUCKET = ITEMS.register("chloropalladic_acid_bucket", () -> new BucketItem(ECCompoundFluids.CHLOROPALLADIC_ACID.source.get(), BUCKET));
    /** 富镧有机相桶 */
    DeferredItem<BucketItem> LANTHANUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("lanthanum-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.LANTHANUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富铈有机相桶 */
    DeferredItem<BucketItem> CERIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("cerium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.CERIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富镨有机相桶 */
    DeferredItem<BucketItem> PRASEODYMIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("praseodymium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.PRASEODYMIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富钕有机相桶 */
    DeferredItem<BucketItem> NEODYMIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("neodymium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.NEODYMIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富钐有机相桶 */
    DeferredItem<BucketItem> SAMARIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("samarium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.SAMARIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富铕有机相桶 */
    DeferredItem<BucketItem> EUROPIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("europium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.EUROPIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富钆有机相桶 */
    DeferredItem<BucketItem> GADOLINIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("gadolinium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.GADOLINIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富铽有机相桶 */
    DeferredItem<BucketItem> TERBIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("terbium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.TERBIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富镝有机相桶 */
    DeferredItem<BucketItem> DYSPROSIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("dysprosium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.DYSPROSIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富钬有机相桶 */
    DeferredItem<BucketItem> HOLMIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("holmium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.HOLMIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富铒有机相桶 */
    DeferredItem<BucketItem> ERBIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("erbium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.ERBIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富铥有机相桶 */
    DeferredItem<BucketItem> THULIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("thulium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.THULIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富镱有机相桶 */
    DeferredItem<BucketItem> YTTERBIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("ytterbium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.YTTERBIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 富镥有机相桶 */
    DeferredItem<BucketItem> LUTETIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.register("lutetium-rich_organic_phase_bucket", () -> new BucketItem(ECCompoundFluids.LUTETIUM_RICH_ORGANIC_PHASE.source.get(), BUCKET));
    /** 四氯化铪桶 */
    DeferredItem<BucketItem> HAFNIUM_TETRACHLORIDE_BUCKET = ITEMS.register("hafnium_tetrachloride_bucket", () -> new BucketItem(ECCompoundFluids.HAFNIUM_TETRACHLORIDE.source.get(), BUCKET));
    /** 氟氧钽酸桶 */
    DeferredItem<BucketItem> FLUOROTANTALIC_ACID_BUCKET = ITEMS.register("fluorotantalic_acid_bucket", () -> new BucketItem(ECCompoundFluids.FLUOROTANTALIC_ACID.source.get(), BUCKET));
    /** 含钽溶液桶 */
    DeferredItem<BucketItem> TANTALUM_CONTAINING_SOLUTION_BUCKET = ITEMS.register("tantalum-containing_solution_bucket", () -> new BucketItem(ECCompoundFluids.TANTALUM_CONTAINING_SOLUTION.source.get(), BUCKET));
    /** 钨酸铵溶液桶 */
    DeferredItem<BucketItem> AMMONIUM_TUNGSTATE_SOLUTION_BUCKET = ITEMS.register("ammonium_tungstate_solution_bucket", () -> new BucketItem(ECCompoundFluids.AMMONIUM_TUNGSTATE_SOLUTION.source.get(), BUCKET));
    /** 氯铂酸桶 */
    DeferredItem<BucketItem> CHLOROPLATINIC_ACID_BUCKET = ITEMS.register("chloroplatinic_acid_bucket", () -> new BucketItem(ECCompoundFluids.CHLOROPLATINIC_ACID.source.get(), BUCKET));
    /** 液态汞桶 */
    DeferredItem<BucketItem> LIQUID_MERCURY_BUCKET = ITEMS.register("liquid_mercury_bucket", () -> new BucketItem(ECCompoundFluids.LIQUID_MERCURY.source.get(), BUCKET));
    /** 硫酸铊溶液桶 */
    DeferredItem<BucketItem> THALLIUM_SULFATE_SOLUTION_BUCKET = ITEMS.register("thallium_sulfate_solution_bucket", () -> new BucketItem(ECCompoundFluids.THALLIUM_SULFATE_SOLUTION.source.get(), BUCKET));
    /** 砹化银溶液桶 */
    DeferredItem<BucketItem> SILVER_ASTATIDE_SOLUTION_BUCKET = ITEMS.register("silver_astatide_solution_bucket", () -> new BucketItem(ECCompoundFluids.SILVER_ASTATIDE_SOLUTION.source.get(), BUCKET));
    /** 溴化镭溶液桶 */
    DeferredItem<BucketItem> RADIUM_BROMIDE_SOLUTION_BUCKET = ITEMS.register("radium_bromide_solution_bucket", () -> new BucketItem(ECCompoundFluids.RADIUM_BROMIDE_SOLUTION.source.get(), BUCKET));
    /** 铀滤液桶 */
    DeferredItem<BucketItem> URANIUM_FILTRATE_BUCKET = ITEMS.register("uranium_filtrate_bucket", () -> new BucketItem(ECCompoundFluids.URANIUM_FILTRATE.source.get(), BUCKET));
    /** 铀-238溶液桶 */
    DeferredItem<BucketItem> URANIUM_238_SOLUTION_BUCKET = ITEMS.register("uranium-238_solution_bucket", () -> new BucketItem(ECCompoundFluids.URANIUM_238_SOLUTION.source.get(), BUCKET));
    /** 硝酸锔桶 */
    DeferredItem<BucketItem> CURIUM_NITRATE_BUCKET = ITEMS.register("curium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.CURIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸锫桶 */
    DeferredItem<BucketItem> BERKELIUM_NITRATE_BUCKET = ITEMS.register("berkelium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.BERKELIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸锎桶 */
    DeferredItem<BucketItem> CALIFORNIUM_NITRATE_BUCKET = ITEMS.register("californium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.CALIFORNIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸锿桶 */
    DeferredItem<BucketItem> EINSTEINIUM_NITRATE_BUCKET = ITEMS.register("einsteinium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.EINSTEINIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸镄桶 */
    DeferredItem<BucketItem> FERMIUM_NITRATE_BUCKET = ITEMS.register("fermium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.FERMIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸钔桶 */
    DeferredItem<BucketItem> MENDELEVIUM_NITRATE_BUCKET = ITEMS.register("mendelevium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.MENDELEVIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸锘桶 */
    DeferredItem<BucketItem> NOBELIUM_NITRATE_BUCKET = ITEMS.register("nobelium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.NOBELIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸铹桶 */
    DeferredItem<BucketItem> LAWRENCIUM_NITRATE_BUCKET = ITEMS.register("lawrencium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.LAWRENCIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𬬻桶 */
    DeferredItem<BucketItem> RUTHERFORDIUM_NITRATE_BUCKET = ITEMS.register("rutherfordium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.RUTHERFORDIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𬭊桶 */
    DeferredItem<BucketItem> DUBNIUM_NITRATE_BUCKET = ITEMS.register("dubnium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.DUBNIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𬭳桶 */
    DeferredItem<BucketItem> SEABORGIUM_NITRATE_BUCKET = ITEMS.register("seaborgium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.SEABORGIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𬭛桶 */
    DeferredItem<BucketItem> BOHRIUM_NITRATE_BUCKET = ITEMS.register("bohrium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.BOHRIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𬭶桶 */
    DeferredItem<BucketItem> HASSIUM_NITRATE_BUCKET = ITEMS.register("hassium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.HASSIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸鿏桶 */
    DeferredItem<BucketItem> MEITNERIUM_NITRATE_BUCKET = ITEMS.register("meitnerium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.MEITNERIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𫟼桶 */
    DeferredItem<BucketItem> DARMSTADTIUM_NITRATE_BUCKET = ITEMS.register("darmstadtium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.DARMSTADTIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𬬭桶 */
    DeferredItem<BucketItem> ROENTGENIUM_NITRATE_BUCKET = ITEMS.register("roentgenium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.ROENTGENIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸鿔桶 */
    DeferredItem<BucketItem> COPERNICIUM_NITRATE_BUCKET = ITEMS.register("copernicium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.COPERNICIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸鿭桶 */
    DeferredItem<BucketItem> NIHONIUM_NITRATE_BUCKET = ITEMS.register("nihonium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.NIHONIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𫓧桶 */
    DeferredItem<BucketItem> FLEROVIUM_NITRATE_BUCKET = ITEMS.register("flerovium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.FLEROVIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸镆桶 */
    DeferredItem<BucketItem> MOSCOVIUM_NITRATE_BUCKET = ITEMS.register("moscovium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.MOSCOVIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸𫟷桶 */
    DeferredItem<BucketItem> LIVERMORIUM_NITRATE_BUCKET = ITEMS.register("livermorium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.LIVERMORIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸鿬桶 */
    DeferredItem<BucketItem> TENNESSINE_NITRATE_BUCKET = ITEMS.register("tennessine_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.TENNESSINE_NITRATE.source.get(), BUCKET));
    /** 硝酸鿫桶 */
    DeferredItem<BucketItem> OGANESSON_NITRATE_BUCKET = ITEMS.register("oganesson_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.OGANESSON_NITRATE.source.get(), BUCKET));
    /** 硝酸鑨桶 */
    DeferredItem<BucketItem> LONGIUM_NITRATE_BUCKET = ITEMS.register("longium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.LONGIUM_NITRATE.source.get(), BUCKET));
    /** 硝酸镾桶 */
    DeferredItem<BucketItem> MYSTERIUM_NITRATE_BUCKET = ITEMS.register("mysterium_nitrate_bucket", () -> new BucketItem(ECCompoundFluids.MYSTERIUM_NITRATE.source.get(), BUCKET));
    /** 液氨桶 */
    DeferredItem<BucketItem> LIQUEFIED_AMMONIA_BUCKET = ITEMS.register("liquefied_ammonia_bucket", () -> new BucketItem(ECCompoundFluids.LIQUEFIED_AMMONIA.source.get(), BUCKET));
    /** 硝酸桶 */
    DeferredItem<BucketItem> NITRIC_ACID_BUCKET = ITEMS.register("nitric_acid_bucket", () -> new BucketItem(ECCompoundFluids.NITRIC_ACID.source.get(), BUCKET));
    /** 稀硝酸桶 */
    DeferredItem<BucketItem> DILUTE_NITRIC_ACID_BUCKET = ITEMS.register("dilute_nitric_acid_bucket", () -> new BucketItem(ECCompoundFluids.DILUTE_NITRIC_ACID.source.get(), BUCKET));
    /** 浓硝酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_NITRIC_ACID_BUCKET = ITEMS.register("concentrated_nitric_acid_bucket", () -> new BucketItem(ECCompoundFluids.CONCENTRATED_NITRIC_ACID.source.get(), BUCKET));
    /** 王水桶 */
    DeferredItem<BucketItem> AQUA_REGIA_BUCKET = ITEMS.register("aqua_regia_bucket", () -> new BucketItem(ECCompoundFluids.AQUA_REGIA.source.get(), BUCKET));
    /** 环氧乙烷桶 */
    DeferredItem<BucketItem> ETHYLENE_OXIDE_BUCKET = ITEMS.register("ethylene_oxide_bucket", () -> new BucketItem(ECCompoundFluids.ETHYLENE_OXIDE.source.get(), BUCKET));
    /** 乙二醇桶 */
    DeferredItem<BucketItem> ETHYLENE_GLYCOL_BUCKET = ITEMS.register("ethylene_glycol_bucket", () -> new BucketItem(ECCompoundFluids.ETHYLENE_GLYCOL.source.get(), BUCKET));
    /** 酒精(100%)桶 */
    DeferredItem<BucketItem> ALCOHOL_BUCKET = ITEMS.register("alcohol_bucket", () -> new BucketItem(ECCompoundFluids.ALCOHOL.source.get(), BUCKET));
    /** 酒精(95%)桶 */
    DeferredItem<BucketItem> ALCOHOL_95_BUCKET = ITEMS.register("alcohol_95_bucket", () -> new BucketItem(ECCompoundFluids.ALCOHOL_95.source.get(), BUCKET));
    /** 酒精(75%)桶 */
    DeferredItem<BucketItem> ALCOHOL_75_BUCKET = ITEMS.register("alcohol_75_bucket", () -> new BucketItem(ECCompoundFluids.ALCOHOL_75.source.get(), BUCKET));
    /** 甲苯桶 */
    DeferredItem<BucketItem> METHYLBENZENE_BUCKET = ITEMS.register("methylbenzene_bucket", () -> new BucketItem(ECCompoundFluids.METHYLBENZENE.source.get(), BUCKET));
    /** 二甲苯桶 */
    DeferredItem<BucketItem> XYLENES_BUCKET = ITEMS.register("xylenes_bucket", () -> new BucketItem(ECCompoundFluids.XYLENES.source.get(), BUCKET));
    /** 苯桶 */
    DeferredItem<BucketItem> BENZENE_BUCKET = ITEMS.register("benzene_bucket", () -> new BucketItem(ECCompoundFluids.BENZENE.source.get(), BUCKET));
    /** 苯乙烯桶 */
    DeferredItem<BucketItem> STYRENE_BUCKET = ITEMS.register("styrene_bucket", () -> new BucketItem(ECCompoundFluids.STYRENE.source.get(), BUCKET));
    /** 汽油桶 */
    DeferredItem<BucketItem> GASOLINE_BUCKET = ITEMS.register("gasoline_bucket", () -> new BucketItem(ECCompoundFluids.GASOLINE.source.get(), BUCKET));
    /** 石脑油桶 */
    DeferredItem<BucketItem> NAPHTHA_BUCKET = ITEMS.register("naphtha_bucket", () -> new BucketItem(ECCompoundFluids.NAPHTHA.source.get(), BUCKET));
    /** 煤油桶 */
    DeferredItem<BucketItem> KEROSENE_BUCKET = ITEMS.register("kerosene_bucket", () -> new BucketItem(ECCompoundFluids.KEROSENE.source.get(), BUCKET));
    /** 柴油桶 */
    DeferredItem<BucketItem> DIESEL_OIL_BUCKET = ITEMS.register("diesel_oil_bucket", () -> new BucketItem(ECCompoundFluids.DIESEL_OIL.source.get(), BUCKET));
    /** 重油桶 */
    DeferredItem<BucketItem> HEAVY_FUEL_OIL_BUCKET = ITEMS.register("heavy_fuel_oil_bucket", () -> new BucketItem(ECCompoundFluids.HEAVY_FUEL_OIL.source.get(), BUCKET));
    /** 润滑油桶 */
    DeferredItem<BucketItem> LUBRICATING_OIL_BUCKET = ITEMS.register("lubricating_oil_bucket", () -> new BucketItem(ECCompoundFluids.LUBRICATING_OIL.source.get(), BUCKET));
    /** 液化天然气桶 */
    DeferredItem<BucketItem> LIQUEFIED_NATURAL_GAS_BUCKET = ITEMS.register("liquefied_natural_gas_bucket", () -> new BucketItem(ECCompoundFluids.LIQUEFIED_NATURAL_GAS.source.get(), BUCKET));
    /** 萃取剂(t-BAMBP)桶 */
    DeferredItem<BucketItem> T_BAMBP_BUCKET = ITEMS.register("t_bambp_bucket", () -> new BucketItem(ECCompoundFluids.T_BAMBP.source.get(), BUCKET));
    /** 蒸馏水桶 */
    DeferredItem<BucketItem> DISTILLED_WATER_BUCKET = ITEMS.register("distilled_water_bucket", () -> new BucketItem(ECCompoundFluids.DISTILLED_WATER.source.get(), BUCKET));
    /** 液态络合剂桶 */
    DeferredItem<BucketItem> LIQUID_CHELATING_AGENT_BUCKET = ITEMS.register("liquid_chelating_agent_bucket", () -> new BucketItem(ECCompoundFluids.LIQUID_CHELATING_AGENT.source.get(), BUCKET));
    /** 冷却液桶 */
    DeferredItem<BucketItem> COOLANT_BUCKET = ITEMS.register("coolant_bucket", () -> new BucketItem(ECCompoundFluids.COOLANT.source.get(), BUCKET));
    /** 苯甲醚桶 */
    DeferredItem<BucketItem> ANISOLE_BUCKET = ITEMS.register("anisole_bucket", () -> new BucketItem(ECCompoundFluids.ANISOLE.source.get(), BUCKET));
    /** 去离子水桶 */
    DeferredItem<BucketItem> DEIONIZED_WATER_BUCKET = ITEMS.register("deionized_water_bucket", () -> new BucketItem(ECCompoundFluids.DEIONIZED_WATER.source.get(), BUCKET));
    /** 甲基异丁基酮桶 */
    DeferredItem<BucketItem> METHYL_ISOBUTYL_KETONE_BUCKET = ITEMS.register("methyl_isobutyl_ketone_bucket", () -> new BucketItem(ECCompoundFluids.METHYL_ISOBUTYL_KETONE.source.get(), BUCKET));
    /** 丙酮桶 */
    DeferredItem<BucketItem> ACETONE_BUCKET = ITEMS.register("acetone_bucket", () -> new BucketItem(ECCompoundFluids.ACETONE.source.get(), BUCKET));
    /** 磷酸三丁酯桶 */
    DeferredItem<BucketItem> TRIBUTYL_PHOSPHATE_BUCKET = ITEMS.register("tributyl_phosphate_bucket", () -> new BucketItem(ECCompoundFluids.TRIBUTYL_PHOSPHATE.source.get(), BUCKET));
    /** 氯化稀土桶 */
    DeferredItem<BucketItem> RARE_EARTH_CHLORIDE_BUCKET = ITEMS.register("rare_earth_chloride_bucket", () -> new BucketItem(ECCompoundFluids.RARE_EARTH_CHLORIDE.source.get(), BUCKET));
    /** 乙基己基磷酸单-2-乙基己酯桶 */
    DeferredItem<BucketItem> P507_BUCKET = ITEMS.register("p507_bucket", () -> new BucketItem(ECCompoundFluids.P507.source.get(), BUCKET));
    /** 高放废液桶 */
    DeferredItem<BucketItem> HIGH_LEVEL_LIQUID_WASTE_BUCKET = ITEMS.register("high-level_liquid_waste_bucket", () -> new BucketItem(ECCompoundFluids.HIGH_LEVEL_LIQUID_WASTE.source.get(), BUCKET));

}
