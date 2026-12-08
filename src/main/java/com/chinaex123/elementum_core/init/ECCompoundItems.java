package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.GasBucketItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


/** 化合物物品 */
public interface ECCompoundItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);

    /** 氢化铵 */
    DeferredItem<Item> AMMONIUM_HYDRIDE = ITEMS.registerItem("ammonium_hydride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化锂 */
    DeferredItem<Item> LITHIUM_HYDROXIDE = ITEMS.registerItem("lithium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸锂 */
    DeferredItem<Item> LITHIUM_SULFATE = ITEMS.registerItem("lithium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸锂 */
    DeferredItem<Item> LITHIUM_CARBONATE = ITEMS.registerItem("lithium_carbonate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化锂 */
    DeferredItem<Item> LITHIUM_CHLORIDE = ITEMS.registerItem("lithium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化锂 */
    DeferredItem<Item> LITHIUM_FLUORIDE = ITEMS.registerItem("lithium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化铍 */
    DeferredItem<Item> BERYLLIUM_FLUORIDE = ITEMS.registerItem("beryllium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硼酸 */
    DeferredItem<Item> BORIC_ACID = ITEMS.registerItem("boric_acid", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸钠(纯碱) */
    DeferredItem<Item> SODIUM_CARBONATE = ITEMS.registerItem("sodium_carbonate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸钠(芒硝) */
    DeferredItem<Item> SODIUM_SULFATE = ITEMS.registerItem("sodium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化钠 */
    DeferredItem<Item> SODIUM_HYDROXIDE = ITEMS.registerItem("sodium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钠 */
    DeferredItem<Item> SODIUM_CHLORIDE = ITEMS.registerItem("sodium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硅酸钠 */
    DeferredItem<Item> SODIUM_SILICATE = ITEMS.registerItem("sodium_silicate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化钠 */
    DeferredItem<Item> SODIUM_SULFIDE = ITEMS.registerItem("sodium_sulfide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 磷酸氢二钠(弱碱) */
    DeferredItem<Item> DISODIUM_HYDROGEN_PHOSPHATE = ITEMS.registerItem("disodium_hydrogen_phosphate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 磷酸三钠(强碱) */
    DeferredItem<Item> TRISODIUM_PHOSPHATE = ITEMS.registerItem("trisodium_phosphate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 过氧化钠 */
    DeferredItem<Item> SODIUM_PEROXIDE = ITEMS.registerItem("sodium_peroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氰化钾 */
    DeferredItem<Item> POTASSIUM_CYANIDE = ITEMS.registerItem("potassium_cyanide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氰化钠 */
    DeferredItem<Item> SODIUM_CYANIDE = ITEMS.registerItem("sodium_cyanide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸镁 */
    DeferredItem<Item> MAGNESIUM_CARBONATE = ITEMS.registerItem("magnesium_carbonate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化镁 */
    DeferredItem<Item> MAGNESIUM_FLUORIDE = ITEMS.registerItem("magnesium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化镁 */
    DeferredItem<Item> MAGNESIUM_OXIDE = ITEMS.registerItem("magnesium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镁 */
    DeferredItem<Item> MAGNESIUM_CHLORIDE = ITEMS.registerItem("magnesium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化铝 */
    DeferredItem<Item> ALUMINUM_HYDROXIDE = ITEMS.registerItem("aluminum_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铝酸钠 */
    DeferredItem<Item> SODIUM_ALUMINATE = ITEMS.registerItem("sodium_aluminate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铝 */
    DeferredItem<Item> ALUMINUM_OXIDE = ITEMS.registerItem("aluminum_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铝 */
    DeferredItem<Item> ALUMINUM_CHLORIDE = ITEMS.registerItem("aluminum_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 白磷 */
    DeferredItem<Item> WHITE_PHOSPHORUS = ITEMS.registerItem("white_phosphorus", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 五氧化二磷 */
    DeferredItem<Item> PHOSPHORUS_PENTOXIDE = ITEMS.registerItem("phosphorus_pentoxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸铵 */
    DeferredItem<Item> AMMONIUM_SULFATE = ITEMS.registerItem("ammonium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铵 */
    DeferredItem<Item> AMMONIUM_CHLORIDE = ITEMS.registerItem("ammonium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸钾 */
    DeferredItem<Item> POTASSIUM_CARBONATE = ITEMS.registerItem("potassium_carbonate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钾 */
    DeferredItem<Item> POTASSIUM_CHLORIDE = ITEMS.registerItem("potassium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸钾 */
    DeferredItem<Item> POTASSIUM_SULFATE = ITEMS.registerItem("potassium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化钾 */
    DeferredItem<Item> POTASSIUM_HYDROXIDE = ITEMS.registerItem("potassium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化钙 */
    DeferredItem<Item> CALCIUM_FLUORIDE = ITEMS.registerItem("calcium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸钙(石灰石) */
    DeferredItem<Item> CALCIUM_CARBONATE_LIMESTONE = ITEMS.registerItem("calcium_carbonate_limestone", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硅酸钙 */
    DeferredItem<Item> CALCIUM_SILICATE = ITEMS.registerItem("calcium_silicate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二水硫酸钙 */
    DeferredItem<Item> CALCIUM_SULFATE_DIHYDRATE = ITEMS.registerItem("calcium_sulfate_dihydrate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钙(生石灰) */
    DeferredItem<Item> CALCIUM_OXIDE_LIME = ITEMS.registerItem("calcium_oxide_lime", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化钙(熟石灰) */
    DeferredItem<Item> CALCIUM_HYDROXIDE_SLAKED_LIME = ITEMS.registerItem("calcium_hydroxide_slaked_lime", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钙(高纯度) */
    DeferredItem<Item> CALCIUM_PURE = ITEMS.registerItem("calcium-pure", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钙 */
    DeferredItem<Item> CALCIUM_CHLORIDE = ITEMS.registerItem("calcium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化钪 */
    DeferredItem<Item> SCANDIUM_HYDROXIDE = ITEMS.registerItem("scandium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钪 */
    DeferredItem<Item> SCANDIUM_OXIDE = ITEMS.registerItem("scandium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化钪 */
    DeferredItem<Item> SCANDIUM_FLUORIDE = ITEMS.registerItem("scandium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 四氟化钛 */
    DeferredItem<Item> TITANIUM_TETRAFLUORIDE = ITEMS.registerItem("titanium_tetrafluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 偏钒酸钠 */
    DeferredItem<Item> SODIUM_METAVANADATE = ITEMS.registerItem("sodium_metavanadate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 多钒酸铵 */
    DeferredItem<Item> AMMONIUM_POLYVANADATE = ITEMS.registerItem("ammonium_polyvanadate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 五氧化二钒 */
    DeferredItem<Item> VANADIUM_PENTOXIDE = ITEMS.registerItem("vanadium_pentoxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铬酸钠 */
    DeferredItem<Item> SODIUM_CHROMATE = ITEMS.registerItem("sodium_chromate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 重铬酸钠 */
    DeferredItem<Item> SODIUM_DICHROMATE = ITEMS.registerItem("sodium_dichromate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氧化二铬 */
    DeferredItem<Item> CHROMIC_OXIDE = ITEMS.registerItem("chromic_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氧化锰 */
    DeferredItem<Item> MANGANESE_DIOXIDE = ITEMS.registerItem("manganese_dioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化亚锰 */
    DeferredItem<Item> MANGANOUS_OXIDE = ITEMS.registerItem("manganous_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化锰 */
    DeferredItem<Item> MANGANESE_SULFIDE = ITEMS.registerItem("manganese_sulfide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸锰 */
    DeferredItem<Item> MANGANESE_SULFATE = ITEMS.registerItem("manganese_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铁 */
    DeferredItem<Item> FERRIC_OXIDE = ITEMS.registerItem("ferric_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化亚铁 */
    DeferredItem<Item> FERROUS_SULFIDE = ITEMS.registerItem("ferrous_sulfide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氧化二钴 */
    DeferredItem<Item> COBALTIC_OXIDE = ITEMS.registerItem("cobaltic_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化钴 */
    DeferredItem<Item> COBALTOUS_SULFIDE = ITEMS.registerItem("cobaltous_sulfide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸钴 */
    DeferredItem<Item> COBALTOUS_SULFATE = ITEMS.registerItem("cobaltous_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硝酸铜 */
    DeferredItem<Item> COPPER_NITRATE = ITEMS.registerItem("copper_nitrate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锌焙砂 */
    DeferredItem<Item> ZINC_CALCINE = ITEMS.registerItem("zinc_calcine", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化锌 */
    DeferredItem<Item> ZINC_SULFIDE = ITEMS.registerItem("zinc_sulfide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸锌 */
    DeferredItem<Item> ZINC_SULFATE = ITEMS.registerItem("zinc_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氮化镓 */
    DeferredItem<Item> GALLIUM_NITRIDE = ITEMS.registerItem("gallium_nitride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 镓酸钠 */
    DeferredItem<Item> SODIUM_GALLATE = ITEMS.registerItem("sodium_gallate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化镓 */
    DeferredItem<Item> GALLIUM_HYDROXIDE = ITEMS.registerItem("gallium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化锗 */
    DeferredItem<Item> GERMANIUM_MONOXIDE = ITEMS.registerItem("germanium_monoxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氧化锗 */
    DeferredItem<Item> GERMANIUM_DIOXIDE = ITEMS.registerItem("germanium_dioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氧化二砷(砒霜) */
    DeferredItem<Item> ARSENIC_TRIOXIDE = ITEMS.registerItem("arsenic_trioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氧化二砷(粗) */
    DeferredItem<Item> CRUDE_ARSENIC_TRIOXIDE = ITEMS.registerItem("crude_arsenic_trioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氧化硒 */
    DeferredItem<Item> SELENIUM_DIOXIDE = ITEMS.registerItem("selenium_dioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 亚硒酸 */
    DeferredItem<Item> SELENIOUS_ACID = ITEMS.registerItem("selenious_acid", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸铷 */
    DeferredItem<Item> RUBIDIUM_SULFATE = ITEMS.registerItem("rubidium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸锶 */
    DeferredItem<Item> STRONTIUM_CARBONATE = ITEMS.registerItem("strontium_carbonate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化锶 */
    DeferredItem<Item> STRONTIUM_OXIDE = ITEMS.registerItem("strontium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化钇 */
    DeferredItem<Item> YTTRIUM_HYDROXIDE = ITEMS.registerItem("yttrium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钇 */
    DeferredItem<Item> YTTRIUM_OXIDE = ITEMS.registerItem("yttrium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化钇 */
    DeferredItem<Item> YTTRIUM_FLUORIDE = ITEMS.registerItem("yttrium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 锆酸钠 */
    DeferredItem<Item> SODIUM_ZIRCONATE = ITEMS.registerItem("sodium_zirconate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯氧化锆 */
    DeferredItem<Item> ZIRCONYL_CHLORIDE = ITEMS.registerItem("zirconyl_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化铌(铌酸) */
    DeferredItem<Item> NIOBIUM_HYDROXIDE = ITEMS.registerItem("niobium_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 五氧化二铌 */
    DeferredItem<Item> NIOBIUM_PENTOXIDE = ITEMS.registerItem("niobium_pentoxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氧化钼 */
    DeferredItem<Item> MOLYBDENUM_TRIOXIDE = ITEMS.registerItem("molybdenum_trioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钼酸铵 */
    DeferredItem<Item> AMMONIUM_MOLYBDATE = ITEMS.registerItem("ammonium_molybdate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 七钼酸铵 */
    DeferredItem<Item> AMMONIUM_HEPTAMOLYBDATE = ITEMS.registerItem("ammonium_heptamolybdate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氧化钼 */
    DeferredItem<Item> MOLYBDENUM_DIOXIDE = ITEMS.registerItem("molybdenum_dioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 磷钼酸铵 */
    DeferredItem<Item> AMMONIUM_PHOSPHOMOLYBDATE = ITEMS.registerItem("ammonium_phosphomolybdate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 高锝酸铵 */
    DeferredItem<Item> AMMONIUM_PERTECHNETATE = ITEMS.registerItem("ammonium_pertechnetate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯钌酸铵 */
    DeferredItem<Item> AMMONIUM_CHLORORUTHENATE = ITEMS.registerItem("ammonium_chlororuthenate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯铑酸铵 */
    DeferredItem<Item> AMMONIUM_CHLORORHODATE = ITEMS.registerItem("ammonium_chlororhodate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氯四氨钯 */
    DeferredItem<Item> TETRAMMINEPALLADIUM_DICHLORIDE = ITEMS.registerItem("tetramminepalladium_dichloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氯二氨钯 */
    DeferredItem<Item> DIAMMINEPALLADIUM_DICHLORIDE = ITEMS.registerItem("diamminepalladium_dichloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硝酸银 */
    DeferredItem<Item> SILVER_NITRATE = ITEMS.registerItem("silver_nitrate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸镉 */
    DeferredItem<Item> CADMIUM_SULFATE = ITEMS.registerItem("cadmium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 富铟渣 */
    DeferredItem<Item> INDIUM_RICH_RESIDUE = ITEMS.registerItem("indium-rich_residue", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 富铟渣(高纯度) */
    DeferredItem<Item> INDIUM_RICH_RESIDUE_PURE = ITEMS.registerItem("indium-rich_residue-pure", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氧化碲 */
    DeferredItem<Item> TELLURIUM_DIOXIDE = ITEMS.registerItem("tellurium_dioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碘化钾 */
    DeferredItem<Item> POTASSIUM_IODIDE = ITEMS.registerItem("potassium_iodide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸铯 */
    DeferredItem<Item> CESIUM_SULFATE = ITEMS.registerItem("cesium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铯 */
    DeferredItem<Item> CESIUM_CHLORIDE = ITEMS.registerItem("cesium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化钡 */
    DeferredItem<Item> BARIUM_SULFIDE = ITEMS.registerItem("barium_sulfide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳酸钡 */
    DeferredItem<Item> BARIUM_CARBONATE = ITEMS.registerItem("barium_carbonate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钡 */
    DeferredItem<Item> BARIUM_OXIDE = ITEMS.registerItem("barium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸钡 */
    DeferredItem<Item> BARIUM_SULFATE = ITEMS.registerItem("barium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镧 */
    DeferredItem<Item> LANTHANUM_CHLORIDE = ITEMS.registerItem("lanthanum_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镧 */
    DeferredItem<Item> LANTHANUM_OXALATE = ITEMS.registerItem("lanthanum_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化镧 */
    DeferredItem<Item> LANTHANUM_OXIDE = ITEMS.registerItem("lanthanum_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铈 */
    DeferredItem<Item> CERIUM_CHLORIDE = ITEMS.registerItem("cerium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸铈 */
    DeferredItem<Item> CERIUM_OXALATE = ITEMS.registerItem("cerium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铈 */
    DeferredItem<Item> CERIUM_OXIDE = ITEMS.registerItem("cerium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镨 */
    DeferredItem<Item> PRASEODYMIUM_CHLORIDE = ITEMS.registerItem("praseodymium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镨 */
    DeferredItem<Item> PRASEODYMIUM_OXALATE = ITEMS.registerItem("praseodymium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化镨 */
    DeferredItem<Item> PRASEODYMIUM_OXIDE = ITEMS.registerItem("praseodymium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钕 */
    DeferredItem<Item> NEODYMIUM_CHLORIDE = ITEMS.registerItem("neodymium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸钕 */
    DeferredItem<Item> NEODYMIUM_OXALATE = ITEMS.registerItem("neodymium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钕 */
    DeferredItem<Item> NEODYMIUM_OXIDE = ITEMS.registerItem("neodymium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钐 */
    DeferredItem<Item> SAMARIUM_CHLORIDE = ITEMS.registerItem("samarium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸钐 */
    DeferredItem<Item> SAMARIUM_OXALATE = ITEMS.registerItem("samarium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钐 */
    DeferredItem<Item> SAMARIUM_OXIDE = ITEMS.registerItem("samarium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铕 */
    DeferredItem<Item> EUROPIUM_CHLORIDE = ITEMS.registerItem("europium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸铕 */
    DeferredItem<Item> EUROPIUM_OXALATE = ITEMS.registerItem("europium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铕 */
    DeferredItem<Item> EUROPIUM_OXIDE = ITEMS.registerItem("europium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钆 */
    DeferredItem<Item> GADOLINIUM_CHLORIDE = ITEMS.registerItem("gadolinium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸钆 */
    DeferredItem<Item> GADOLINIUM_OXALATE = ITEMS.registerItem("gadolinium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钆 */
    DeferredItem<Item> GADOLINIUM_OXIDE = ITEMS.registerItem("gadolinium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铽 */
    DeferredItem<Item> TERBIUM_CHLORIDE = ITEMS.registerItem("terbium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸铽 */
    DeferredItem<Item> TERBIUM_OXALATE = ITEMS.registerItem("terbium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铽 */
    DeferredItem<Item> TERBIUM_OXIDE = ITEMS.registerItem("terbium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镝 */
    DeferredItem<Item> DYSPROSIUM_CHLORIDE = ITEMS.registerItem("dysprosium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镝 */
    DeferredItem<Item> DYSPROSIUM_OXALATE = ITEMS.registerItem("dysprosium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化镝 */
    DeferredItem<Item> DYSPROSIUM_OXIDE = ITEMS.registerItem("dysprosium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钬 */
    DeferredItem<Item> HOLMIUM_CHLORIDE = ITEMS.registerItem("holmium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸钬 */
    DeferredItem<Item> HOLMIUM_OXALATE = ITEMS.registerItem("holmium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钬 */
    DeferredItem<Item> HOLMIUM_OXIDE = ITEMS.registerItem("holmium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铒 */
    DeferredItem<Item> ERBIUM_CHLORIDE = ITEMS.registerItem("erbium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸铒 */
    DeferredItem<Item> ERBIUM_OXALATE = ITEMS.registerItem("erbium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铒 */
    DeferredItem<Item> ERBIUM_OXIDE = ITEMS.registerItem("erbium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铥 */
    DeferredItem<Item> THULIUM_CHLORIDE = ITEMS.registerItem("thulium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸铥 */
    DeferredItem<Item> THULIUM_OXALATE = ITEMS.registerItem("thulium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铥 */
    DeferredItem<Item> THULIUM_OXIDE = ITEMS.registerItem("thulium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镱 */
    DeferredItem<Item> YTTERBIUM_CHLORIDE = ITEMS.registerItem("ytterbium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镱 */
    DeferredItem<Item> YTTERBIUM_OXALATE = ITEMS.registerItem("ytterbium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化镱 */
    DeferredItem<Item> YTTERBIUM_OXIDE = ITEMS.registerItem("ytterbium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镥 */
    DeferredItem<Item> LUTETIUM_CHLORIDE = ITEMS.registerItem("lutetium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镥 */
    DeferredItem<Item> LUTETIUM_OXALATE = ITEMS.registerItem("lutetium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化镥 */
    DeferredItem<Item> LUTETIUM_OXIDE = ITEMS.registerItem("lutetium_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯氧化铪 */
    DeferredItem<Item> HAFNIUM_OXYCHLORIDE = ITEMS.registerItem("hafnium_oxychloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氢氧化钽 */
    DeferredItem<Item> TANTALUM_HYDROXIDE = ITEMS.registerItem("tantalum_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 五氧化二钽 */
    DeferredItem<Item> TANTALUM_PENTOXIDE = ITEMS.registerItem("tantalum_pentoxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 七氧化二铼 */
    DeferredItem<Item> RHENIUM_HEPTOXIDE = ITEMS.registerItem("rhenium_heptoxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氧化铼 */
    DeferredItem<Item> RHENIUM_DIOXIDE = ITEMS.registerItem("rhenium_dioxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 富铊烟尘 */
    DeferredItem<Item> THALLIUM_RICH_FUME = ITEMS.registerItem("thallium-rich_fume", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氧化二铊 */
    DeferredItem<Item> THALLIC_OXIDE = ITEMS.registerItem("thallic_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸铊 */
    DeferredItem<Item> THALLIUM_SULFATE = ITEMS.registerItem("thallium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化铅 */
    DeferredItem<Item> LEAD_OXIDE = ITEMS.registerItem("lead_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 铅酸钠 */
    DeferredItem<Item> SODIUM_PLUMBATE = ITEMS.registerItem("sodium_plumbate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 砹化银 */
    DeferredItem<Item> SILVER_ASTATIDE = ITEMS.registerItem("silver_astatide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 溴化镭 */
    DeferredItem<Item> RADIUM_BROMIDE = ITEMS.registerItem("radium_bromide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫酸镭 */
    DeferredItem<Item> RADIUM_SULFATE = ITEMS.registerItem("radium_sulfate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 富镭晶体 */
    DeferredItem<Item> RADIUM_ENRICHED_CRYSTAL = ITEMS.registerItem("radium-enriched_crystal", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 含锕树脂 */
    DeferredItem<Item> ACTINIUM_LOADED_RESIN = ITEMS.registerItem("actinium-loaded_resin", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸锕 */
    DeferredItem<Item> ACTINIUM_OXALATE = ITEMS.registerItem("actinium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化锕 */
    DeferredItem<Item> ACTINIUM_TRIFLUORIDE = ITEMS.registerItem("actinium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硝酸钍 */
    DeferredItem<Item> THORIUM_NITRATE = ITEMS.registerItem("thorium_nitrate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钍 */
    DeferredItem<Item> THORIUM_CHLORIDE = ITEMS.registerItem("thorium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸钍 */
    DeferredItem<Item> THORIUM_OXALATE = ITEMS.registerItem("thorium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化钍 */
    DeferredItem<Item> THORIUM_TRIFLUORIDE = ITEMS.registerItem("thorium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氟化钍 */
    DeferredItem<Item> THORIUM_FLUORIDE = ITEMS.registerItem("thorium_fluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 沉淀物(镤) */
    DeferredItem<Item> PROTACTINIUM_PRECIPITATE = ITEMS.registerItem("protactinium_precipitate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 四氟化镤 */
    DeferredItem<Item> PROTACTINIUM_TETRAFLUORIDE = ITEMS.registerItem("protactinium_tetrafluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 六氟化铀 */
    DeferredItem<Item> URANIUM_HEXAFLUORIDE = ITEMS.registerItem("uranium_hexafluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硝酸镎 */
    DeferredItem<Item> NEPTUNIUM_NITRATE = ITEMS.registerItem("neptunium_nitrate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镎 */
    DeferredItem<Item> NEPTUNIUM_CHLORIDE = ITEMS.registerItem("neptunium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镎 */
    DeferredItem<Item> NEPTUNIUM_OXALATE = ITEMS.registerItem("neptunium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化镎 */
    DeferredItem<Item> NEPTUNIUM_TRIFLUORIDE = ITEMS.registerItem("neptunium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镅 */
    DeferredItem<Item> AMERICIUM_OXALATE = ITEMS.registerItem("americium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化镅 */
    DeferredItem<Item> AMERICIUM_TRIFLUORIDE = ITEMS.registerItem("americium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化锔 */
    DeferredItem<Item> CURIUM_CHLORIDE = ITEMS.registerItem("curium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸锔 */
    DeferredItem<Item> CURIUM_OXALATE = ITEMS.registerItem("curium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化锔 */
    DeferredItem<Item> CURIUM_TRIFLUORIDE = ITEMS.registerItem("curium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化锫 */
    DeferredItem<Item> BERKELIUM_CHLORIDE = ITEMS.registerItem("berkelium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸锫 */
    DeferredItem<Item> BERKELIUM_OXALATE = ITEMS.registerItem("berkelium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化锫 */
    DeferredItem<Item> BERKELIUM_TRIFLUORIDE = ITEMS.registerItem("berkelium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化锎 */
    DeferredItem<Item> CALIFORNIUM_CHLORIDE = ITEMS.registerItem("californium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸锎 */
    DeferredItem<Item> CALIFORNIUM_OXALATE = ITEMS.registerItem("californium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化锎 */
    DeferredItem<Item> CALIFORNIUM_TRIFLUORIDE = ITEMS.registerItem("californium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化锿 */
    DeferredItem<Item> EINSTEINIUM_CHLORIDE = ITEMS.registerItem("einsteinium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸锿 */
    DeferredItem<Item> EINSTEINIUM_OXALATE = ITEMS.registerItem("einsteinium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化锿 */
    DeferredItem<Item> EINSTEINIUM_TRIFLUORIDE = ITEMS.registerItem("einsteinium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镄 */
    DeferredItem<Item> FERMIUM_CHLORIDE = ITEMS.registerItem("fermium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镄 */
    DeferredItem<Item> FERMIUM_OXALATE = ITEMS.registerItem("fermium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化镄 */
    DeferredItem<Item> FERMIUM_TRIFLUORIDE = ITEMS.registerItem("fermium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化钔 */
    DeferredItem<Item> MENDELEVIUM_CHLORIDE = ITEMS.registerItem("mendelevium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸钔 */
    DeferredItem<Item> MENDELEVIUM_OXALATE = ITEMS.registerItem("mendelevium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化钔 */
    DeferredItem<Item> MENDELEVIUM_TRIFLUORIDE = ITEMS.registerItem("mendelevium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化锘 */
    DeferredItem<Item> NOBELIUM_CHLORIDE = ITEMS.registerItem("nobelium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸锘 */
    DeferredItem<Item> NOBELIUM_OXALATE = ITEMS.registerItem("nobelium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化锘 */
    DeferredItem<Item> NOBELIUM_TRIFLUORIDE = ITEMS.registerItem("nobelium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化铹 */
    DeferredItem<Item> LAWRENCIUM_CHLORIDE = ITEMS.registerItem("lawrencium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸铹 */
    DeferredItem<Item> LAWRENCIUM_OXALATE = ITEMS.registerItem("lawrencium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化铹 */
    DeferredItem<Item> LAWRENCIUM_TRIFLUORIDE = ITEMS.registerItem("lawrencium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𬬻 */
    DeferredItem<Item> RUTHERFORDIUM_CHLORIDE = ITEMS.registerItem("rutherfordium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𬬻 */
    DeferredItem<Item> RUTHERFORDIUM_OXALATE = ITEMS.registerItem("rutherfordium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 四氟化𬬻 */
    DeferredItem<Item> RUTHERFORDIUM_TETRAFLUORIDE = ITEMS.registerItem("rutherfordium_tetrafluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𬭊 */
    DeferredItem<Item> DUBNIUM_CHLORIDE = ITEMS.registerItem("dubnium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𬭊 */
    DeferredItem<Item> DUBNIUM_OXALATE = ITEMS.registerItem("dubnium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 五氯化𬭊 */
    DeferredItem<Item> DUBNIUM_PENTACHLORIDE = ITEMS.registerItem("dubnium_pentachloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𬭳 */
    DeferredItem<Item> SEABORGIUM_CHLORIDE = ITEMS.registerItem("seaborgium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𬭳 */
    DeferredItem<Item> SEABORGIUM_OXALATE = ITEMS.registerItem("seaborgium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 六氟化𬭳 */
    DeferredItem<Item> SEABORGIUM_HEXAFLUORIDE = ITEMS.registerItem("seaborgium_hexafluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𬭛 */
    DeferredItem<Item> BOHRIUM_CHLORIDE = ITEMS.registerItem("bohrium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𬭛 */
    DeferredItem<Item> BOHRIUM_OXALATE = ITEMS.registerItem("bohrium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯氧化𬭛 */
    DeferredItem<Item> BOHRIUM_OXYCHLORIDE = ITEMS.registerItem("bohrium_oxychloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𬭶 */
    DeferredItem<Item> HASSIUM_CHLORIDE = ITEMS.registerItem("hassium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𬭶 */
    DeferredItem<Item> HASSIUM_OXALATE = ITEMS.registerItem("hassium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化𬭶 */
    DeferredItem<Item> HASSIUM_TRIFLUORIDE = ITEMS.registerItem("hassium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化鿏 */
    DeferredItem<Item> MEITNERIUM_CHLORIDE = ITEMS.registerItem("meitnerium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸鿏 */
    DeferredItem<Item> MEITNERIUM_OXALATE = ITEMS.registerItem("meitnerium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化鿏 */
    DeferredItem<Item> MEITNERIUM_TRIFLUORIDE = ITEMS.registerItem("meitnerium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𫟼 */
    DeferredItem<Item> DARMSTADTIUM_CHLORIDE = ITEMS.registerItem("darmstadtium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𫟼 */
    DeferredItem<Item> DARMSTADTIUM_OXALATE = ITEMS.registerItem("darmstadtium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化𫟼 */
    DeferredItem<Item> DARMSTADTIUM_TRIFLUORIDE = ITEMS.registerItem("darmstadtium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𬬭 */
    DeferredItem<Item> ROENTGENIUM_CHLORIDE = ITEMS.registerItem("roentgenium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𬬭 */
    DeferredItem<Item> ROENTGENIUM_OXALATE = ITEMS.registerItem("roentgenium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化𬬭 */
    DeferredItem<Item> ROENTGENIUM_TRIFLUORIDE = ITEMS.registerItem("roentgenium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化鿔 */
    DeferredItem<Item> COPERNICIUM_CHLORIDE = ITEMS.registerItem("copernicium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸鿔 */
    DeferredItem<Item> COPERNICIUM_OXALATE = ITEMS.registerItem("copernicium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化鿔 */
    DeferredItem<Item> COPERNICIUM_TRIFLUORIDE = ITEMS.registerItem("copernicium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化鿭 */
    DeferredItem<Item> NIHONIUM_CHLORIDE = ITEMS.registerItem("nihonium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸鿭 */
    DeferredItem<Item> NIHONIUM_OXALATE = ITEMS.registerItem("nihonium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化鿭 */
    DeferredItem<Item> NIHONIUM_TRIFLUORIDE = ITEMS.registerItem("nihonium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𫓧 */
    DeferredItem<Item> FLEROVIUM_CHLORIDE = ITEMS.registerItem("flerovium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𫓧 */
    DeferredItem<Item> FLEROVIUM_OXALATE = ITEMS.registerItem("flerovium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化𫓧 */
    DeferredItem<Item> FLEROVIUM_TRIFLUORIDE = ITEMS.registerItem("flerovium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镆 */
    DeferredItem<Item> MOSCOVIUM_CHLORIDE = ITEMS.registerItem("moscovium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镆 */
    DeferredItem<Item> MOSCOVIUM_OXALATE = ITEMS.registerItem("moscovium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氟化镆 */
    DeferredItem<Item> MOSCOVIUM_DIFLUORIDE = ITEMS.registerItem("moscovium_difluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化𫟷 */
    DeferredItem<Item> LIVERMORIUM_CHLORIDE = ITEMS.registerItem("livermorium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸𫟷 */
    DeferredItem<Item> LIVERMORIUM_OXALATE = ITEMS.registerItem("livermorium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 三氟化𫟷 */
    DeferredItem<Item> LIVERMORIUM_TRIFLUORIDE = ITEMS.registerItem("livermorium_trifluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化鿬 */
    DeferredItem<Item> TENNESSINE_CHLORIDE = ITEMS.registerItem("tennessine_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸鿬 */
    DeferredItem<Item> TENNESSINE_OXALATE = ITEMS.registerItem("tennessine_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氟化鿬 */
    DeferredItem<Item> TENNESSINE_DIFLUORIDE = ITEMS.registerItem("tennessine_difluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化鿫 */
    DeferredItem<Item> OGANESSON_CHLORIDE = ITEMS.registerItem("oganesson_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸鿫 */
    DeferredItem<Item> OGANESSON_OXALATE = ITEMS.registerItem("oganesson_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氟化鿫 */
    DeferredItem<Item> OGANESSON_DIFLUORIDE = ITEMS.registerItem("oganesson_difluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化鑨 */
    DeferredItem<Item> LONGIUM_CHLORIDE = ITEMS.registerItem("longium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸鑨 */
    DeferredItem<Item> LONGIUM_OXALATE = ITEMS.registerItem("longium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氟化鑨 */
    DeferredItem<Item> LONGIUM_DIFLUORIDE = ITEMS.registerItem("longium_difluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氯化镾 */
    DeferredItem<Item> MYSTERIUM_CHLORIDE = ITEMS.registerItem("mysterium_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸镾 */
    DeferredItem<Item> MYSTERIUM_OXALATE = ITEMS.registerItem("mysterium_oxalate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 二氟化镾 */
    DeferredItem<Item> MYSTERIUM_DIFLUORIDE = ITEMS.registerItem("mysterium_difluoride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 草酸 */
    DeferredItem<Item> OXALIC_ACID = ITEMS.registerItem("oxalic_acid", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 不溶金(铱铑钌锇) */
    DeferredItem<Item> INSOLUBLE_RESIDUE_IR_RH_RU_OS = ITEMS.registerItem("insoluble_residue-ir_rh_ru_os", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));


    // ==================== 化合物气体桶 ====================
    /** 氯化氢桶 */
    DeferredItem<GasBucketItem> HYDROGEN_CHLORIDE_GAS_BUCKET = ITEMS.registerItem("hydrogen_chloride_gas_bucket", props -> new GasBucketItem(ECCompoundGases.HYDROGEN_CHLORIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 甲烷桶 */
    DeferredItem<GasBucketItem> METHANE_GAS_BUCKET = ITEMS.registerItem("methane_gas_bucket", props -> new GasBucketItem(ECCompoundGases.METHANE_GAS.get(),props), ECElementItems::bucketProps);
    /** 乙烷桶 */
    DeferredItem<GasBucketItem> ETHANE_GAS_BUCKET = ITEMS.registerItem("ethane_gas_bucket", props -> new GasBucketItem(ECCompoundGases.ETHANE_GAS.get(),props), ECElementItems::bucketProps);
    /** 乙烯桶 */
    DeferredItem<GasBucketItem> ETHYLENE_GAS_BUCKET = ITEMS.registerItem("ethylene_gas_bucket", props -> new GasBucketItem(ECCompoundGases.ETHYLENE_GAS.get(),props), ECElementItems::bucketProps);
    /** 环氧乙烷 */
    DeferredItem<GasBucketItem> ETHYLENE_OXIDE_GAS_BUCKET = ITEMS.registerItem("ethylene_oxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.ETHYLENE_OXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 丙烷桶 */
    DeferredItem<GasBucketItem> PROPANE_GAS_BUCKET = ITEMS.registerItem("propane_gas_bucket", props -> new GasBucketItem(ECCompoundGases.PROPANE_GAS.get(),props), ECElementItems::bucketProps);
    /** 正丁烷桶 */
    DeferredItem<GasBucketItem> BUTANE_GAS_BUCKET = ITEMS.registerItem("butane_gas_bucket", props -> new GasBucketItem(ECCompoundGases.BUTANE_GAS.get(),props), ECElementItems::bucketProps);
    DeferredItem<GasBucketItem> HYDROGEN_SULFIDE_GAS_BUCKET = ITEMS.registerItem("hydrogen_sulfide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.HYDROGEN_SULFIDE_GAS.get(),props), ECElementItems::bucketProps);
    DeferredItem<GasBucketItem> ACETYLENE_GAS_BUCKET = ITEMS.registerItem("acetylene_gas_bucket", props -> new GasBucketItem(ECCompoundGases.ACETYLENE_GAS.get(),props), ECElementItems::bucketProps);
    /** 一氧化碳桶 */
    DeferredItem<GasBucketItem> CARBON_MONOXIDE_GAS_BUCKET = ITEMS.registerItem("carbon_monoxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.CARBON_MONOXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 二氧化碳桶 */
    DeferredItem<GasBucketItem> CARBON_DIOXIDE_GAS_BUCKET = ITEMS.registerItem("carbon_dioxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.CARBON_DIOXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 一氧化氮桶 */
    DeferredItem<GasBucketItem> NITROGEN_MONOXIDE_GAS_BUCKET = ITEMS.registerItem("nitrogen_monoxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.NITROGEN_MONOXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 二氧化氮桶 */
    DeferredItem<GasBucketItem> NITROGEN_DIOXIDE_GAS_BUCKET = ITEMS.registerItem("nitrogen_dioxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.NITROGEN_DIOXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 氟化氢桶 */
    DeferredItem<GasBucketItem> HYDROGEN_FLUORIDE_GAS_BUCKET = ITEMS.registerItem("hydrogen_fluoride_gas_bucket", props -> new GasBucketItem(ECCompoundGases.HYDROGEN_FLUORIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 三氧化二砷桶 */
    DeferredItem<GasBucketItem> ARSENIC_TRIOXIDE_GAS_BUCKET = ITEMS.registerItem("arsenic_trioxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.ARSENIC_TRIOXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 二氧化硒蒸气桶 */
    DeferredItem<GasBucketItem> SELENIUM_DIOXIDE_GAS_BUCKET = ITEMS.registerItem("selenium_dioxide_gas_bucket", props -> new GasBucketItem(ECCompoundGases.SELENIUM_DIOXIDE_GAS.get(),props), ECElementItems::bucketProps);
    /** 铷蒸气桶 */
    DeferredItem<GasBucketItem> RUBIDIUM_GAS_BUCKET = ITEMS.registerItem("rubidium_gas_bucket", props -> new GasBucketItem(ECCompoundGases.RUBIDIUM_GAS.get(),props), ECElementItems::bucketProps);
    /** 铯蒸气桶 */
    DeferredItem<GasBucketItem> CESIUM_GAS_BUCKET = ITEMS.registerItem("cesium_gas_bucket", props -> new GasBucketItem(ECCompoundGases.CESIUM_GAS.get(),props), ECElementItems::bucketProps);
    /** 铕蒸气桶 */
    DeferredItem<GasBucketItem> EUROPIUM_GAS_BUCKET = ITEMS.registerItem("europium_gas_bucket", props -> new GasBucketItem(ECCompoundGases.EUROPIUM_GAS.get(),props), ECElementItems::bucketProps);
    /** 汞蒸气桶 */
    DeferredItem<GasBucketItem> MERCURY_GAS_BUCKET = ITEMS.registerItem("mercury_gas_bucket", props -> new GasBucketItem(ECCompoundGases.MERCURY_GAS.get(),props), ECElementItems::bucketProps);
    /** 石油气桶 */
    DeferredItem<GasBucketItem> PETROLEUM_GAS_BUCKET = ITEMS.registerItem("petroleum_gas_bucket", props -> new GasBucketItem(ECCompoundGases.PETROLEUM_GAS.get(),props), ECElementItems::bucketProps);
    /** 天然气桶 */
    DeferredItem<GasBucketItem> NATURAL_GAS_BUCKET = ITEMS.registerItem("natural_gas_bucket", props -> new GasBucketItem(ECCompoundGases.NATURAL_GAS.get(),props), ECElementItems::bucketProps);
    /** D-T燃料桶 */
    DeferredItem<GasBucketItem> D_T_FUEL_GAS_BUCKET = ITEMS.registerItem("d_t_fuel_gas_bucket", props -> new GasBucketItem(ECCompoundGases.D_T_FUEL_GAS.get(),props), ECElementItems::bucketProps);
    /** 中子流桶 */
    DeferredItem<GasBucketItem> NEUTRON_FLUX_GAS_BUCKET = ITEMS.registerItem("neutron_flux_gas_bucket", props -> new GasBucketItem(ECCompoundGases.NEUTRON_FLUX_GAS.get(),props), ECElementItems::bucketProps);


    // ==================== 化合物流体桶 ====================
    /** 盐酸桶 */
    DeferredItem<BucketItem> HYDROCHLORIC_ACID_BUCKET = ITEMS.registerItem("hydrochloric_acid_bucket", props -> new BucketItem(ECCompoundFluids.HYDROCHLORIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 稀盐酸桶 */
    DeferredItem<BucketItem> DILUTE_HYDROCHLORIC_ACID_BUCKET = ITEMS.registerItem("dilute_hydrochloric_acid_bucket", props -> new BucketItem(ECCompoundFluids.DILUTE_HYDROCHLORIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 浓盐酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_HYDROCHLORIC_ACID_BUCKET = ITEMS.registerItem("concentrated_hydrochloric_acid_bucket", props -> new BucketItem(ECCompoundFluids.CONCENTRATED_HYDROCHLORIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 过氧化氢桶 */
    DeferredItem<BucketItem> HYDROGEN_PEROXIDE_BUCKET = ITEMS.registerItem("hydrogen_peroxide_bucket", props -> new BucketItem(ECCompoundFluids.HYDROGEN_PEROXIDE.source.get(),props), ECElementItems::bucketProps);
    /** 氰化氢桶 */
    DeferredItem<BucketItem> HYDROGEN_CYANIDE_BUCKET = ITEMS.registerItem("hydrogen_cyanide_bucket", props -> new BucketItem(ECCompoundFluids.HYDROGEN_CYANIDE.source.get(),props), ECElementItems::bucketProps);
    /** 硫酸锂溶液桶 */
    DeferredItem<BucketItem> LITHIUM_SULFATE_SOLUTION_BUCKET = ITEMS.registerItem("lithium_sulfate_solution_bucket", props -> new BucketItem(ECCompoundFluids.LITHIUM_SULFATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 碳酸锂溶液桶 */
    DeferredItem<BucketItem> LITHIUM_CARBONATE_SOLUTION_BUCKET = ITEMS.registerItem("lithium_carbonate_solution_bucket", props -> new BucketItem(ECCompoundFluids.LITHIUM_CARBONATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氯化锂溶液桶 */
    DeferredItem<BucketItem> LITHIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.registerItem("lithium_chloride_solution_bucket", props -> new BucketItem(ECCompoundFluids.LITHIUM_CHLORIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 硼酸溶液桶 */
    DeferredItem<BucketItem> BORIC_ACID_SOLUTION_BUCKET = ITEMS.registerItem("boric_acid_solution_bucket", props -> new BucketItem(ECCompoundFluids.BORIC_ACID_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氢氟酸桶 */
    DeferredItem<BucketItem> HYDROFLUORIC_ACID_BUCKET = ITEMS.registerItem("hydrofluoric_acid_bucket", props -> new BucketItem(ECCompoundFluids.HYDROFLUORIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 碳酸钠溶液桶 */
    DeferredItem<BucketItem> SODIUM_CARBONATE_SOLUTION_BUCKET = ITEMS.registerItem("sodium_carbonate_solution_bucket", props -> new BucketItem(ECCompoundFluids.SODIUM_CARBONATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氢氧化钠溶液桶 */
    DeferredItem<BucketItem> SODIUM_HYDROXIDE_SOLUTION_BUCKET = ITEMS.registerItem("sodium_hydroxide_solution_bucket", props -> new BucketItem(ECCompoundFluids.SODIUM_HYDROXIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 饱和氯化钠溶液桶 */
    DeferredItem<BucketItem> SATURATED_SODIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.registerItem("saturated_sodium_chloride_solution_bucket", props -> new BucketItem(ECCompoundFluids.SATURATED_SODIUM_CHLORIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 过氧化钠-氢氧化钠混合液桶 */
    DeferredItem<BucketItem> SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_BUCKET = ITEMS.registerItem("sodium_peroxide-sodium_hydroxide_mixed_solution_bucket", props -> new BucketItem(ECCompoundFluids.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氯化镁溶液桶 */
    DeferredItem<BucketItem> MAGNESIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.registerItem("magnesium_chloride_solution_bucket", props -> new BucketItem(ECCompoundFluids.MAGNESIUM_CHLORIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 液态白磷桶 */
    DeferredItem<BucketItem> LIQUID_WHITE_PHOSPHORUS_BUCKET = ITEMS.registerItem("liquid_white_phosphorus_bucket", props -> new BucketItem(ECCompoundFluids.LIQUID_WHITE_PHOSPHORUS.source.get(),props), ECElementItems::bucketProps);
    /** 硫酸桶 */
    DeferredItem<BucketItem> SULFURIC_ACID_BUCKET = ITEMS.registerItem("sulfuric_acid_bucket", props -> new BucketItem(ECCompoundFluids.SULFURIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 稀硫酸桶 */
    DeferredItem<BucketItem> DILUTE_SULFURIC_ACID_BUCKET = ITEMS.registerItem("dilute_sulfuric_acid_bucket", props -> new BucketItem(ECCompoundFluids.DILUTE_SULFURIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 浓硫酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_SULFURIC_ACID_BUCKET = ITEMS.registerItem("concentrated_sulfuric_acid_bucket", props -> new BucketItem(ECCompoundFluids.CONCENTRATED_SULFURIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 三氯氢硅桶 */
    DeferredItem<BucketItem> TRICHLOROSILANE_BUCKET = ITEMS.registerItem("trichlorosilane_bucket", props -> new BucketItem(ECCompoundFluids.TRICHLOROSILANE.source.get(),props), ECElementItems::bucketProps);
    /** 磷酸桶 */
    DeferredItem<BucketItem> PHOSPHORIC_ACID_BUCKET = ITEMS.registerItem("phosphoric_acid_bucket", props -> new BucketItem(ECCompoundFluids.PHOSPHORIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 液态二氧化硫桶 */
    DeferredItem<BucketItem> SULFUR_DIOXIDE_BUCKET = ITEMS.registerItem("sulfur_dioxide_bucket", props -> new BucketItem(ECCompoundFluids.SULFUR_DIOXIDE.source.get(),props), ECElementItems::bucketProps);
    /** 液态三氧化硫桶 */
    DeferredItem<BucketItem> SULFUR_TRIOXIDE_BUCKET = ITEMS.registerItem("sulfur_trioxide_bucket", props -> new BucketItem(ECCompoundFluids.SULFUR_TRIOXIDE.source.get(),props), ECElementItems::bucketProps);
    /** 氯化钾溶液桶 */
    DeferredItem<BucketItem> POTASSIUM_CHLORIDE_SOLUTION_BUCKET = ITEMS.registerItem("potassium_chloride_solution_bucket", props -> new BucketItem(ECCompoundFluids.POTASSIUM_CHLORIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 四氯化钛溶液桶 */
    DeferredItem<BucketItem> TITANIUM_TETRACHLORIDE_SOLUTION_BUCKET = ITEMS.registerItem("titanium_tetrachloride_solution_bucket", props -> new BucketItem(ECCompoundFluids.TITANIUM_TETRACHLORIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 铬酸钠溶液桶 */
    DeferredItem<BucketItem> SODIUM_CHROMATE_SOLUTION_BUCKET = ITEMS.registerItem("sodium_chromate_solution_bucket", props -> new BucketItem(ECCompoundFluids.SODIUM_CHROMATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 硫酸锰溶液桶 */
    DeferredItem<BucketItem> MANGANESE_SULFATE_SOLUTION_BUCKET = ITEMS.registerItem("manganese_sulfate_solution_bucket", props -> new BucketItem(ECCompoundFluids.MANGANESE_SULFATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 硫酸钴溶液桶 */
    DeferredItem<BucketItem> COBALTOUS_SULFATE_SOLUTION_BUCKET = ITEMS.registerItem("cobaltous_sulfate_solution_bucket", props -> new BucketItem(ECCompoundFluids.COBALTOUS_SULFATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氢氧化镓溶液桶 */
    DeferredItem<BucketItem> GALLIUM_HYDROXIDE_SOLUTION_BUCKET = ITEMS.registerItem("gallium_hydroxide_solution_bucket", props -> new BucketItem(ECCompoundFluids.GALLIUM_HYDROXIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 四氯化锗桶 */
    DeferredItem<BucketItem> GERMANIUM_TETRACHLORIDE_BUCKET = ITEMS.registerItem("germanium_tetrachloride_bucket", props -> new BucketItem(ECCompoundFluids.GERMANIUM_TETRACHLORIDE.source.get(),props), ECElementItems::bucketProps);
    /** 亚硒酸溶液桶 */
    DeferredItem<BucketItem> SELENIOUS_ACID_SOLUTION_BUCKET = ITEMS.registerItem("selenious_acid_solution_bucket", props -> new BucketItem(ECCompoundFluids.SELENIOUS_ACID_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氢溴酸桶 */
    DeferredItem<BucketItem> HYDROBROMIC_ACID_BUCKET = ITEMS.registerItem("hydrobromic_acid_bucket", props -> new BucketItem(ECCompoundFluids.HYDROBROMIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 溴苯桶 */
    DeferredItem<BucketItem> BROMOBENZENE_BUCKET = ITEMS.registerItem("bromobenzene_bucket", props -> new BucketItem(ECCompoundFluids.BROMOBENZENE.source.get(),props), ECElementItems::bucketProps);
    /** 四氯化锆桶 */
    DeferredItem<BucketItem> ZIRCONIUM_TETRACHLORIDE_BUCKET = ITEMS.registerItem("zirconium_tetrachloride_bucket", props -> new BucketItem(ECCompoundFluids.ZIRCONIUM_TETRACHLORIDE.source.get(),props), ECElementItems::bucketProps);
    /** 氟氧铌酸桶 */
    DeferredItem<BucketItem> FLUORONIOBIC_ACID_BUCKET = ITEMS.registerItem("fluoroniobic_acid_bucket", props -> new BucketItem(ECCompoundFluids.FLUORONIOBIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 含铌溶液桶 */
    DeferredItem<BucketItem> NIOBIUM_CONTAINING_SOLUTION_BUCKET = ITEMS.registerItem("niobium-containing_solution_bucket", props -> new BucketItem(ECCompoundFluids.NIOBIUM_CONTAINING_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氯钯酸桶 */
    DeferredItem<BucketItem> CHLOROPALLADIC_ACID_BUCKET = ITEMS.registerItem("chloropalladic_acid_bucket", props -> new BucketItem(ECCompoundFluids.CHLOROPALLADIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 富镧有机相桶 */
    DeferredItem<BucketItem> LANTHANUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("lanthanum-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.LANTHANUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富铈有机相桶 */
    DeferredItem<BucketItem> CERIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("cerium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.CERIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富镨有机相桶 */
    DeferredItem<BucketItem> PRASEODYMIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("praseodymium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.PRASEODYMIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富钕有机相桶 */
    DeferredItem<BucketItem> NEODYMIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("neodymium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.NEODYMIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富钐有机相桶 */
    DeferredItem<BucketItem> SAMARIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("samarium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.SAMARIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富铕有机相桶 */
    DeferredItem<BucketItem> EUROPIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("europium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.EUROPIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富钆有机相桶 */
    DeferredItem<BucketItem> GADOLINIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("gadolinium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.GADOLINIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富铽有机相桶 */
    DeferredItem<BucketItem> TERBIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("terbium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.TERBIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富镝有机相桶 */
    DeferredItem<BucketItem> DYSPROSIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("dysprosium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.DYSPROSIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富钬有机相桶 */
    DeferredItem<BucketItem> HOLMIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("holmium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.HOLMIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富铒有机相桶 */
    DeferredItem<BucketItem> ERBIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("erbium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.ERBIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富铥有机相桶 */
    DeferredItem<BucketItem> THULIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("thulium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.THULIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富镱有机相桶 */
    DeferredItem<BucketItem> YTTERBIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("ytterbium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.YTTERBIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 富镥有机相桶 */
    DeferredItem<BucketItem> LUTETIUM_RICH_ORGANIC_PHASE_BUCKET = ITEMS.registerItem("lutetium-rich_organic_phase_bucket", props -> new BucketItem(ECCompoundFluids.LUTETIUM_RICH_ORGANIC_PHASE.source.get(),props), ECElementItems::bucketProps);
    /** 四氯化铪桶 */
    DeferredItem<BucketItem> HAFNIUM_TETRACHLORIDE_BUCKET = ITEMS.registerItem("hafnium_tetrachloride_bucket", props -> new BucketItem(ECCompoundFluids.HAFNIUM_TETRACHLORIDE.source.get(),props), ECElementItems::bucketProps);
    /** 氟氧钽酸桶 */
    DeferredItem<BucketItem> FLUOROTANTALIC_ACID_BUCKET = ITEMS.registerItem("fluorotantalic_acid_bucket", props -> new BucketItem(ECCompoundFluids.FLUOROTANTALIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 含钽溶液桶 */
    DeferredItem<BucketItem> TANTALUM_CONTAINING_SOLUTION_BUCKET = ITEMS.registerItem("tantalum-containing_solution_bucket", props -> new BucketItem(ECCompoundFluids.TANTALUM_CONTAINING_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 氯铂酸桶 */
    DeferredItem<BucketItem> CHLOROPLATINIC_ACID_BUCKET = ITEMS.registerItem("chloroplatinic_acid_bucket", props -> new BucketItem(ECCompoundFluids.CHLOROPLATINIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 液态汞桶 */
    DeferredItem<BucketItem> LIQUID_MERCURY_BUCKET = ITEMS.registerItem("liquid_mercury_bucket", props -> new BucketItem(ECCompoundFluids.LIQUID_MERCURY.source.get(),props), ECElementItems::bucketProps);
    /** 硫酸铊溶液桶 */
    DeferredItem<BucketItem> THALLIUM_SULFATE_SOLUTION_BUCKET = ITEMS.registerItem("thallium_sulfate_solution_bucket", props -> new BucketItem(ECCompoundFluids.THALLIUM_SULFATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 砹化银溶液桶 */
    DeferredItem<BucketItem> SILVER_ASTATIDE_SOLUTION_BUCKET = ITEMS.registerItem("silver_astatide_solution_bucket", props -> new BucketItem(ECCompoundFluids.SILVER_ASTATIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 溴化镭溶液桶 */
    DeferredItem<BucketItem> RADIUM_BROMIDE_SOLUTION_BUCKET = ITEMS.registerItem("radium_bromide_solution_bucket", props -> new BucketItem(ECCompoundFluids.RADIUM_BROMIDE_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 铀滤液桶 */
    DeferredItem<BucketItem> URANIUM_FILTRATE_BUCKET = ITEMS.registerItem("uranium_filtrate_bucket", props -> new BucketItem(ECCompoundFluids.URANIUM_FILTRATE.source.get(),props), ECElementItems::bucketProps);
    /** 铀-238溶液桶 */
    DeferredItem<BucketItem> URANIUM_238_SOLUTION_BUCKET = ITEMS.registerItem("uranium-238_solution_bucket", props -> new BucketItem(ECCompoundFluids.URANIUM_238_SOLUTION.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸锔桶 */
    DeferredItem<BucketItem> CURIUM_NITRATE_BUCKET = ITEMS.registerItem("curium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.CURIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸锫桶 */
    DeferredItem<BucketItem> BERKELIUM_NITRATE_BUCKET = ITEMS.registerItem("berkelium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.BERKELIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸锎桶 */
    DeferredItem<BucketItem> CALIFORNIUM_NITRATE_BUCKET = ITEMS.registerItem("californium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.CALIFORNIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸锿桶 */
    DeferredItem<BucketItem> EINSTEINIUM_NITRATE_BUCKET = ITEMS.registerItem("einsteinium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.EINSTEINIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸镄桶 */
    DeferredItem<BucketItem> FERMIUM_NITRATE_BUCKET = ITEMS.registerItem("fermium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.FERMIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸钔桶 */
    DeferredItem<BucketItem> MENDELEVIUM_NITRATE_BUCKET = ITEMS.registerItem("mendelevium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.MENDELEVIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸锘桶 */
    DeferredItem<BucketItem> NOBELIUM_NITRATE_BUCKET = ITEMS.registerItem("nobelium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.NOBELIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸铹桶 */
    DeferredItem<BucketItem> LAWRENCIUM_NITRATE_BUCKET = ITEMS.registerItem("lawrencium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.LAWRENCIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𬬻桶 */
    DeferredItem<BucketItem> RUTHERFORDIUM_NITRATE_BUCKET = ITEMS.registerItem("rutherfordium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.RUTHERFORDIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𬭊桶 */
    DeferredItem<BucketItem> DUBNIUM_NITRATE_BUCKET = ITEMS.registerItem("dubnium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.DUBNIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𬭳桶 */
    DeferredItem<BucketItem> SEABORGIUM_NITRATE_BUCKET = ITEMS.registerItem("seaborgium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.SEABORGIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𬭛桶 */
    DeferredItem<BucketItem> BOHRIUM_NITRATE_BUCKET = ITEMS.registerItem("bohrium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.BOHRIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𬭶桶 */
    DeferredItem<BucketItem> HASSIUM_NITRATE_BUCKET = ITEMS.registerItem("hassium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.HASSIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸鿏桶 */
    DeferredItem<BucketItem> MEITNERIUM_NITRATE_BUCKET = ITEMS.registerItem("meitnerium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.MEITNERIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𫟼桶 */
    DeferredItem<BucketItem> DARMSTADTIUM_NITRATE_BUCKET = ITEMS.registerItem("darmstadtium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.DARMSTADTIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𬬭桶 */
    DeferredItem<BucketItem> ROENTGENIUM_NITRATE_BUCKET = ITEMS.registerItem("roentgenium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.ROENTGENIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸鿔桶 */
    DeferredItem<BucketItem> COPERNICIUM_NITRATE_BUCKET = ITEMS.registerItem("copernicium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.COPERNICIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸鿭桶 */
    DeferredItem<BucketItem> NIHONIUM_NITRATE_BUCKET = ITEMS.registerItem("nihonium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.NIHONIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𫓧桶 */
    DeferredItem<BucketItem> FLEROVIUM_NITRATE_BUCKET = ITEMS.registerItem("flerovium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.FLEROVIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸镆桶 */
    DeferredItem<BucketItem> MOSCOVIUM_NITRATE_BUCKET = ITEMS.registerItem("moscovium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.MOSCOVIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸𫟷桶 */
    DeferredItem<BucketItem> LIVERMORIUM_NITRATE_BUCKET = ITEMS.registerItem("livermorium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.LIVERMORIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸鿬桶 */
    DeferredItem<BucketItem> TENNESSINE_NITRATE_BUCKET = ITEMS.registerItem("tennessine_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.TENNESSINE_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸鿫桶 */
    DeferredItem<BucketItem> OGANESSON_NITRATE_BUCKET = ITEMS.registerItem("oganesson_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.OGANESSON_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸鑨桶 */
    DeferredItem<BucketItem> LONGIUM_NITRATE_BUCKET = ITEMS.registerItem("longium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.LONGIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸镾桶 */
    DeferredItem<BucketItem> MYSTERIUM_NITRATE_BUCKET = ITEMS.registerItem("mysterium_nitrate_bucket", props -> new BucketItem(ECCompoundFluids.MYSTERIUM_NITRATE.source.get(),props), ECElementItems::bucketProps);
    /** 乙二醇桶 */
    DeferredItem<BucketItem> ETHYLENE_GLYCOL_BUCKET = ITEMS.registerItem("ethylene_glycol_bucket", props -> new BucketItem(ECCompoundFluids.ETHYLENE_GLYCOL.source.get(),props), ECElementItems::bucketProps);
    /** 酒精(100%)桶 */
    DeferredItem<BucketItem> ALCOHOL_BUCKET = ITEMS.registerItem("alcohol_bucket", props -> new BucketItem(ECCompoundFluids.ALCOHOL.source.get(),props), ECElementItems::bucketProps);
    /** 酒精(95%)桶 */
    DeferredItem<BucketItem> ALCOHOL_95_BUCKET = ITEMS.registerItem("alcohol_95_bucket", props -> new BucketItem(ECCompoundFluids.ALCOHOL_95.source.get(),props), ECElementItems::bucketProps);
    /** 酒精(75%)桶 */
    DeferredItem<BucketItem> ALCOHOL_75_BUCKET = ITEMS.registerItem("alcohol_75_bucket", props -> new BucketItem(ECCompoundFluids.ALCOHOL_75.source.get(),props), ECElementItems::bucketProps);
    /** 甲苯桶 */
    DeferredItem<BucketItem> METHYLBENZENE_BUCKET = ITEMS.registerItem("methylbenzene_bucket", props -> new BucketItem(ECCompoundFluids.METHYLBENZENE.source.get(),props), ECElementItems::bucketProps);
    /** 二甲苯桶 */
    DeferredItem<BucketItem> XYLENES_BUCKET = ITEMS.registerItem("xylenes_bucket", props -> new BucketItem(ECCompoundFluids.XYLENES.source.get(),props), ECElementItems::bucketProps);
    /** 苯桶 */
    DeferredItem<BucketItem> BENZENE_BUCKET = ITEMS.registerItem("benzene_bucket", props -> new BucketItem(ECCompoundFluids.BENZENE.source.get(),props), ECElementItems::bucketProps);
    /** 苯乙烯桶 */
    DeferredItem<BucketItem> STYRENE_BUCKET = ITEMS.registerItem("styrene_bucket", props -> new BucketItem(ECCompoundFluids.STYRENE.source.get(),props), ECElementItems::bucketProps);
    /** 汽油桶 */
    DeferredItem<BucketItem> GASOLINE_BUCKET = ITEMS.registerItem("gasoline_bucket", props -> new BucketItem(ECCompoundFluids.GASOLINE.source.get(),props), ECElementItems::bucketProps);
    /** 石脑油桶 */
    DeferredItem<BucketItem> NAPHTHA_BUCKET = ITEMS.registerItem("naphtha_bucket", props -> new BucketItem(ECCompoundFluids.NAPHTHA.source.get(),props), ECElementItems::bucketProps);
    /** 煤油桶 */
    DeferredItem<BucketItem> KEROSENE_BUCKET = ITEMS.registerItem("kerosene_bucket", props -> new BucketItem(ECCompoundFluids.KEROSENE.source.get(),props), ECElementItems::bucketProps);
    /** 柴油桶 */
    DeferredItem<BucketItem> DIESEL_OIL_BUCKET = ITEMS.registerItem("diesel_oil_bucket", props -> new BucketItem(ECCompoundFluids.DIESEL_OIL.source.get(),props), ECElementItems::bucketProps);
    /** 重油桶 */
    DeferredItem<BucketItem> HEAVY_FUEL_OIL_BUCKET = ITEMS.registerItem("heavy_fuel_oil_bucket", props -> new BucketItem(ECCompoundFluids.HEAVY_FUEL_OIL.source.get(),props), ECElementItems::bucketProps);
    /** 润滑油桶 */
    DeferredItem<BucketItem> LUBRICATING_OIL_BUCKET = ITEMS.registerItem("lubricating_oil_bucket", props -> new BucketItem(ECCompoundFluids.LUBRICATING_OIL.source.get(),props), ECElementItems::bucketProps);
    /** 液化天然气桶 */
    DeferredItem<BucketItem> LIQUEFIED_NATURAL_GAS_BUCKET = ITEMS.registerItem("liquefied_natural_gas_bucket", props -> new BucketItem(ECCompoundFluids.LIQUEFIED_NATURAL_GAS.source.get(),props), ECElementItems::bucketProps);
    /** 萃取剂(t-BAMBP)桶 */
    DeferredItem<BucketItem> T_BAMBP_BUCKET = ITEMS.registerItem("t_bambp_bucket", props -> new BucketItem(ECCompoundFluids.T_BAMBP.source.get(),props), ECElementItems::bucketProps);
    /** 蒸馏水桶 */
    DeferredItem<BucketItem> DISTILLED_WATER_BUCKET = ITEMS.registerItem("distilled_water_bucket", props -> new BucketItem(ECCompoundFluids.DISTILLED_WATER.source.get(),props), ECElementItems::bucketProps);
    /** 液态络合剂桶 */
    DeferredItem<BucketItem> LIQUID_CHELATING_AGENT_BUCKET = ITEMS.registerItem("liquid_chelating_agent_bucket", props -> new BucketItem(ECCompoundFluids.LIQUID_CHELATING_AGENT.source.get(),props), ECElementItems::bucketProps);
    /** 冷却液桶 */
    DeferredItem<BucketItem> COOLANT_BUCKET = ITEMS.registerItem("coolant_bucket", props -> new BucketItem(ECCompoundFluids.COOLANT.source.get(),props), ECElementItems::bucketProps);
    /** 苯甲醚桶 */
    DeferredItem<BucketItem> ANISOLE_BUCKET = ITEMS.registerItem("anisole_bucket", props -> new BucketItem(ECCompoundFluids.ANISOLE.source.get(),props), ECElementItems::bucketProps);
    /** 去离子水桶 */
    DeferredItem<BucketItem> DEIONIZED_WATER_BUCKET = ITEMS.registerItem("deionized_water_bucket", props -> new BucketItem(ECCompoundFluids.DEIONIZED_WATER.source.get(),props), ECElementItems::bucketProps);
    /** 甲基异丁基酮桶 */
    DeferredItem<BucketItem> METHYL_ISOBUTYL_KETONE_BUCKET = ITEMS.registerItem("methyl_isobutyl_ketone_bucket", props -> new BucketItem(ECCompoundFluids.METHYL_ISOBUTYL_KETONE.source.get(),props), ECElementItems::bucketProps);
    /** 丙酮桶 */
    DeferredItem<BucketItem> ACETONE_BUCKET = ITEMS.registerItem("acetone_bucket", props -> new BucketItem(ECCompoundFluids.ACETONE.source.get(),props), ECElementItems::bucketProps);
    /** 磷酸三丁酯桶 */
    DeferredItem<BucketItem> TRIBUTYL_PHOSPHATE_BUCKET = ITEMS.registerItem("tributyl_phosphate_bucket", props -> new BucketItem(ECCompoundFluids.TRIBUTYL_PHOSPHATE.source.get(),props), ECElementItems::bucketProps);
    /** 乙基己基磷酸单-2-乙基己酯桶 */
    DeferredItem<BucketItem> P507_BUCKET = ITEMS.registerItem("p507_bucket", props -> new BucketItem(ECCompoundFluids.P507.source.get(),props), ECElementItems::bucketProps);
    /** 高放废液桶 */
    DeferredItem<BucketItem> HIGH_LEVEL_LIQUID_WASTE_BUCKET = ITEMS.registerItem("high-level_liquid_waste_bucket", props -> new BucketItem(ECCompoundFluids.HIGH_LEVEL_LIQUID_WASTE.source.get(),props), ECElementItems::bucketProps);

}
