package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.FluidContainerItem;
import com.chinaex123.elementum_core.item.GasBucketItem;
import com.chinaex123.elementum_core.item.GlassBarItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


/** 材料 */
public interface ECMaterialItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);

    // ==================== 气瓶 ====================
    /** 气瓶 */
    DeferredItem<Item> GAS_CYLINDER = ITEMS.registerItem("gas_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氢气瓶 */
    DeferredItem<Item> HYDROGEN_CYLINDER = ITEMS.registerItem("hydrogen_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氦气瓶 */
    DeferredItem<Item> HELIUM_CYLINDER = ITEMS.registerItem("helium_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氮气瓶 */
    DeferredItem<Item> NITROGEN_CYLINDER = ITEMS.registerItem("nitrogen_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氧气瓶 */
    DeferredItem<Item> OXYGEN_CYLINDER = ITEMS.registerItem("oxygen_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氟气瓶 */
    DeferredItem<Item> FLUORINE_CYLINDER = ITEMS.registerItem("fluorine_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氖气瓶 */
    DeferredItem<Item> NEON_CYLINDER = ITEMS.registerItem("neon_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氯气瓶 */
    DeferredItem<Item> CHLORINE_CYLINDER = ITEMS.registerItem("chlorine_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氩气瓶 */
    DeferredItem<Item> ARGON_CYLINDER = ITEMS.registerItem("argon_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氪气瓶 */
    DeferredItem<Item> KRYPTON_CYLINDER = ITEMS.registerItem("krypton_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氙气瓶 */
    DeferredItem<Item> XENON_CYLINDER = ITEMS.registerItem("xenon_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氡气瓶 */
    DeferredItem<Item> RADON_CYLINDER = ITEMS.registerItem("radon_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 鿫气瓶 */
    DeferredItem<Item> OGANESSON_CYLINDER = ITEMS.registerItem("oganesson_cylinder", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));

    // ==================== 核素 ====================
    /** 氦核 */
    DeferredItem<Item> HELIUM_NUCLEI = ITEMS.registerItem("helium_nuclei", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氘核 */
    DeferredItem<Item> DEUTERON = ITEMS.registerItem("deuteron", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氚核 */
    DeferredItem<Item> TRITON = ITEMS.registerItem("triton", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 质子束 */
    DeferredItem<Item> PROTON_BEAM = ITEMS.registerItem("proton_beam", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氚核(β) */
    DeferredItem<Item> TRITIUM_NUCLEUS = ITEMS.registerItem("tritium_nucleus", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 氦-4核(α) */
    DeferredItem<Item> HELIUM_4_NUCLEUS = ITEMS.registerItem("helium-4_nucleus", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** D-T中子源 */
    DeferredItem<Item> D_T_NEUTRON_SOURCE = ITEMS.registerItem("d-t_neutron_source", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));

    // ==================== 精矿 ====================
    /** 镍精矿 */
    DeferredItem<Item> NICKEL_CONCENTRATE = ITEMS.registerItem("nickel_concentrate", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 铜精矿 */
    DeferredItem<Item> COPPER_CONCENTRATE = ITEMS.registerItem("copper_concentrate", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 锌精矿 */
    DeferredItem<Item> ZINC_CONCENTRATE = ITEMS.registerItem("zinc_concentrate", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 银精矿 */
    DeferredItem<Item> SILVER_CONCENTRATE = ITEMS.registerItem("silver_concentrate", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 锑精矿 */
    DeferredItem<Item> ANTIMONY_CONCENTRATE = ITEMS.registerItem("antimony_concentrate", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 铂精矿 */
    DeferredItem<Item> PLATINUM_CONCENTRATE = ITEMS.registerItem("platinum_concentrate", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));

    // ==================== 靶材 ====================
    /** 靶材(锂-7) */
    DeferredItem<Item> TARGET_MATERIAL_LITHIUM_7 = ITEMS.registerItem("target_material-lithium-7", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(钙粉) */
    DeferredItem<Item> TARGET_MATERIAL_CALCIUM_DUST = ITEMS.registerItem("target_material-calcium_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铬粉) */
    DeferredItem<Item> TARGET_MATERIAL_CHROMIUM_DUST = ITEMS.registerItem("target_material-chromium_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锰粉) */
    DeferredItem<Item> TARGET_MATERIAL_MANGANESE_DUST = ITEMS.registerItem("target_material-manganese_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铁粉) */
    DeferredItem<Item> TARGET_MATERIAL_IRON_DUST = ITEMS.registerItem("target_material-iron_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锶-88) */
    DeferredItem<Item> TARGET_MATERIAL_STRONTIUM_88 = ITEMS.registerItem("target_material-strontium-88", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(钼-98) */
    DeferredItem<Item> TARGET_MATERIAL_MOLYBDENUM_98 = ITEMS.registerItem("target_material-molybdenum-98", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(碲-129) */
    DeferredItem<Item> TARGET_MATERIAL_TELLURIUM_129 = ITEMS.registerItem("target_material-tellurium-129", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(砷粉) */
    DeferredItem<Item> TARGET_MATERIAL_ARSENIC_DUST = ITEMS.registerItem("target_material-arsenic_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锆粉) */
    DeferredItem<Item> TARGET_MATERIAL_ZIRCONIUM_DUST = ITEMS.registerItem("target_material-zirconium_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(金-197) */
    DeferredItem<Item> TARGET_MATERIAL_GOLD_197 = ITEMS.registerItem("target_material-gold-197", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(汞-198) */
    DeferredItem<Item> TARGET_MATERIAL_MERCURY_198 = ITEMS.registerItem("target_material-mercury-198", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(汞粉) */
    DeferredItem<Item> TARGET_MATERIAL_MERCURY_DUST = ITEMS.registerItem("target_material-mercury_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铅-208) */
    DeferredItem<Item> TARGET_MATERIAL_LEAD_208 = ITEMS.registerItem("target_material-lead-208", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铋-209) */
    DeferredItem<Item> TARGET_MATERIAL_BISMUTH_209 = ITEMS.registerItem("target_material-bismuth-209", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铋粉) */
    DeferredItem<Item> TARGET_MATERIAL_BISMUTH_DUST = ITEMS.registerItem("target_material-bismuth_dust", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(镭-226) */
    DeferredItem<Item> TARGET_MATERIAL_RADIUM_226 = ITEMS.registerItem("target_material-radium-226", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(钍-230) */
    DeferredItem<Item> TARGET_MATERIAL_THORIUM_230 = ITEMS.registerItem("target_material-thorium-230", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铀-235) */
    DeferredItem<Item> TARGET_MATERIAL_URANIUM_235 = ITEMS.registerItem("target_material-uranium-235", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(铀-238) */
    DeferredItem<Item> TARGET_MATERIAL_URANIUM_238 = ITEMS.registerItem("target_material-uranium-238", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(钚-239) */
    DeferredItem<Item> TARGET_MATERIAL_PLUTONIUM_239 = ITEMS.registerItem("target_material-plutonium-239", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(钚-244) */
    DeferredItem<Item> TARGET_MATERIAL_PLUTONIUM_244 = ITEMS.registerItem("target_material-plutonium-244", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(镅-243) */
    DeferredItem<Item> TARGET_MATERIAL_AMERICIUM_243 = ITEMS.registerItem("target_material-americium-243", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锔-244) */
    DeferredItem<Item> TARGET_MATERIAL_CURIUM_244 = ITEMS.registerItem("target_material-curium-244", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锔-248) */
    DeferredItem<Item> TARGET_MATERIAL_CURIUM_248 = ITEMS.registerItem("target_material-curium-248", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锫-249) */
    DeferredItem<Item> TARGET_MATERIAL_BERKELIUM_249 = ITEMS.registerItem("target_material-berkelium-249", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锎-249) */
    DeferredItem<Item> TARGET_MATERIAL_CALIFORNIUM_249 = ITEMS.registerItem("target_material-californium-249", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锎-252) */
    DeferredItem<Item> TARGET_MATERIAL_CALIFORNIUM_252 = ITEMS.registerItem("target_material-californium-252", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锿-253) */
    DeferredItem<Item> TARGET_MATERIAL_EINSTEINIUM_253 = ITEMS.registerItem("target_material-einsteinium-253", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(锿-254) */
    DeferredItem<Item> TARGET_MATERIAL_EINSTEINIUM_254 = ITEMS.registerItem("target_material-einsteinium-254", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));
    /** 靶材(氚核(β)) */
    DeferredItem<Item> TARGET_MATERIAL_TRITIUM_NUCLEUS = ITEMS.registerItem("target_material-tritium_nucleus", Item::new, () -> new Item.Properties().rarity(Rarity.RARE));

    // ==================== 实验器皿 ====================
    /** 1ml 滴管 */
    DeferredItem<Item> GAUGE_DROPPER_1ML = ITEMS.registerItem("gauge_dropper_1ml", props -> new FluidContainerItem(1,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 5ml 量筒 */
    DeferredItem<Item> GRADUATED_CYLINDER_5ML = ITEMS.registerItem("graduated_cylinder_5ml", props -> new FluidContainerItem(5,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 10ml 量筒 */
    DeferredItem<Item> GRADUATED_CYLINDER_10ML = ITEMS.registerItem("graduated_cylinder_10ml", props -> new FluidContainerItem(10,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 25ml 量筒 */
    DeferredItem<Item> GRADUATED_CYLINDER_25ML = ITEMS.registerItem("graduated_cylinder_25ml", props -> new FluidContainerItem(25,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 50ml 烧杯 */
    DeferredItem<Item> BEAKER_50ML = ITEMS.registerItem("beaker_50ml", props -> new FluidContainerItem(50,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 100ml 烧杯 */
    DeferredItem<Item> BEAKER_100ML = ITEMS.registerItem("beaker_100ml", props -> new FluidContainerItem(100,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 250ml 烧杯 */
    DeferredItem<Item> BEAKER_250ML = ITEMS.registerItem("beaker_250ml", props -> new FluidContainerItem(250,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 500ml 烧杯 */
    DeferredItem<Item> BEAKER_500ML = ITEMS.registerItem("beaker_500ml", props -> new FluidContainerItem(500,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 玻璃罐 */
    DeferredItem<Item> GLASS_BAR = ITEMS.registerItem("glass_bar", props -> new GlassBarItem(ECLabwareBlocks.GLASS_BAR, 1000,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
    /** 大型玻璃罐 */
    DeferredItem<Item> LARGE_GLASS_BAR = ITEMS.registerItem("large_glass_bar", props -> new GlassBarItem(ECLabwareBlocks.LARGE_GLASS_BAR, 2000,props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));

    // ==================== 材料物品 ====================
    /** 橡胶 */
    DeferredItem<Item> RUBBER = ITEMS.registerItem("rubber", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 萃取剂(t-BAMBP) */
    DeferredItem<Item> T_BAMBP = ITEMS.registerItem("t-bambp", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 生物质 */
    DeferredItem<Item> BIOMASS = ITEMS.registerItem("biomass", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 树皮 */
    DeferredItem<Item> TREE_BARK = ITEMS.registerItem("tree_bark", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 尘垢杂质 */
    DeferredItem<Item> GRIME_IMPURITIES = ITEMS.registerItem("grime_impurities", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 稀土 */
    DeferredItem<Item> RARE_EARTH = ITEMS.registerItem("rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 氯化稀土 */
    DeferredItem<Item> RARE_EARTH_CHLORIDE = ITEMS.registerItem("rare_earth_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 镧稀土 */
    DeferredItem<Item> LANTHANUM_RARE_EARTH = ITEMS.registerItem("lanthanum_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 铈稀土 */
    DeferredItem<Item> CERIUM_RARE_EARTH = ITEMS.registerItem("cerium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 镨稀土 */
    DeferredItem<Item> PRASEODYMIUM_RARE_EARTH = ITEMS.registerItem("praseodymium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 钕稀土 */
    DeferredItem<Item> NEODYMIUM_RARE_EARTH = ITEMS.registerItem("neodymium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 钐稀土 */
    DeferredItem<Item> SAMARIUM_RARE_EARTH = ITEMS.registerItem("samarium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 铕稀土 */
    DeferredItem<Item> EUROPIUM_RARE_EARTH = ITEMS.registerItem("europium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 钆稀土 */
    DeferredItem<Item> GADOLINIUM_RARE_EARTH = ITEMS.registerItem("gadolinium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 铽稀土 */
    DeferredItem<Item> TERBIUM_RARE_EARTH = ITEMS.registerItem("terbium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 镝稀土 */
    DeferredItem<Item> DYSPROSIUM_RARE_EARTH = ITEMS.registerItem("dysprosium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 钬稀土 */
    DeferredItem<Item> HOLMIUM_RARE_EARTH = ITEMS.registerItem("holmium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 铒稀土 */
    DeferredItem<Item> ERBIUM_RARE_EARTH = ITEMS.registerItem("erbium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 铥稀土 */
    DeferredItem<Item> THULIUM_RARE_EARTH = ITEMS.registerItem("thulium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 镱稀土 */
    DeferredItem<Item> YTTERBIUM_RARE_EARTH = ITEMS.registerItem("ytterbium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 镥稀土 */
    DeferredItem<Item> LUTETIUM_RARE_EARTH = ITEMS.registerItem("lutetium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 钍稀土 */
    DeferredItem<Item> THORIUM_RARE_EARTH = ITEMS.registerItem("thorium_rare_earth", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 惰性中微子 */
    DeferredItem<Item> STERILE_NEUTRINO = ITEMS.registerItem("sterile_neutrino", Item::new, () -> new Item.Properties().rarity(Rarity.COMMON));

    // ==================== 材料液体桶 ====================
    /** 重氧水桶 */
    DeferredItem<BucketItem> HEAVY_OXYGEN_WATER_BUCKET = ITEMS.registerItem("heavy_oxygen_water_bucket", props -> new BucketItem(ECMaterialFluids.HEAVY_OXYGEN_WATER.source.get(),props), ECElementItems::bucketProps);
    /** 海水桶 */
    DeferredItem<BucketItem> SEAWATER_BUCKET = ITEMS.registerItem("seawater_bucket", props -> new BucketItem(ECMaterialFluids.SEAWATER.source.get(),props), ECElementItems::bucketProps);
    /** 盐水桶 */
    DeferredItem<BucketItem> BRINE_BUCKET = ITEMS.registerItem("brine_bucket", props -> new BucketItem(ECMaterialFluids.BRINE.source.get(),props), ECElementItems::bucketProps);
    /** 液化空气桶 */
    DeferredItem<BucketItem> LIQUID_AIR_BUCKET = ITEMS.registerItem("liquid_air_bucket", props -> new BucketItem(ECMaterialFluids.LIQUID_AIR.source.get(),props), ECElementItems::bucketProps);
    /** 核废料桶 */
    DeferredItem<BucketItem> NUCLEAR_WASTE_BUCKET = ITEMS.registerItem("nuclear_waste_bucket", props -> new BucketItem(ECMaterialFluids.NUCLEAR_WASTE.source.get(),props), ECElementItems::bucketProps);
    /** 石油桶 */
    DeferredItem<BucketItem> PETROLEUM_BUCKET = ITEMS.registerItem("petroleum_bucket", props -> new BucketItem(ECMaterialFluids.PETROLEUM.source.get(),props), ECElementItems::bucketProps);
    /** 液化石油气桶 */
    DeferredItem<BucketItem> LIQUEFIED_PETROLEUM_GAS_BUCKET = ITEMS.registerItem("liquefied_petroleum_gas_bucket", props -> new BucketItem(ECMaterialFluids.LIQUEFIED_PETROLEUM_GAS.source.get(),props), ECElementItems::bucketProps);
    /** 沥青桶 */
    DeferredItem<BucketItem> ASPHALT_BUCKET = ITEMS.registerItem("asphalt_bucket", props -> new BucketItem(ECMaterialFluids.ASPHALT.source.get(),props), ECElementItems::bucketProps);
    /** 液态乙烯桶 */
    DeferredItem<BucketItem> LIQUID_ETHYLENE_BUCKET = ITEMS.registerItem("liquid_ethylene_bucket", props -> new BucketItem(ECMaterialFluids.LIQUID_ETHYLENE.source.get(),props), ECElementItems::bucketProps);
    /** 二氯乙烷桶 */
    DeferredItem<BucketItem> DICHLOROETHANE_BUCKET = ITEMS.registerItem("dichloroethane_bucket", props -> new BucketItem(ECMaterialFluids.DICHLOROETHANE.source.get(),props), ECElementItems::bucketProps);
    /** 液氨桶 */
    DeferredItem<BucketItem> LIQUEFIED_AMMONIA_BUCKET = ITEMS.registerItem("liquefied_ammonia_bucket", props -> new BucketItem(ECMaterialFluids.LIQUEFIED_AMMONIA.source.get(),props), ECElementItems::bucketProps);
    /** 氨水桶 */
    DeferredItem<BucketItem> AMMONIA_WATER_BUCKET = ITEMS.registerItem("ammonia_water_bucket", props -> new BucketItem(ECMaterialFluids.AMMONIA_WATER.source.get(),props), ECElementItems::bucketProps);
    /** 硝酸桶 */
    DeferredItem<BucketItem> NITRIC_ACID_BUCKET = ITEMS.registerItem("nitric_acid_bucket", props -> new BucketItem(ECMaterialFluids.NITRIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 稀硝酸桶 */
    DeferredItem<BucketItem> DILUTE_NITRIC_ACID_BUCKET = ITEMS.registerItem("dilute_nitric_acid_bucket", props -> new BucketItem(ECMaterialFluids.DILUTE_NITRIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 浓硝酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_NITRIC_ACID_BUCKET = ITEMS.registerItem("concentrated_nitric_acid_bucket", props -> new BucketItem(ECMaterialFluids.CONCENTRATED_NITRIC_ACID.source.get(),props), ECElementItems::bucketProps);
    /** 王水桶 */
    DeferredItem<BucketItem> AQUA_REGIA_BUCKET = ITEMS.registerItem("aqua_regia_bucket", props -> new BucketItem(ECMaterialFluids.AQUA_REGIA.source.get(),props), ECElementItems::bucketProps);
    /** 钨酸铵溶液桶 */
    DeferredItem<BucketItem> AMMONIUM_TUNGSTATE_SOLUTION_BUCKET = ITEMS.registerItem("ammonium_tungstate_solution_bucket", props -> new BucketItem(ECMaterialFluids.AMMONIUM_TUNGSTATE_SOLUTION.source.get(),props), ECElementItems::bucketProps);

    // ==================== 材料气体桶 ====================
    /** 水蒸气桶 */
    DeferredItem<GasBucketItem> STEAM_GAS_BUCKET = ITEMS.registerItem("steam_gas_bucket", props -> new GasBucketItem(ECMaterialGases.STEAM_GAS.get(),props), ECElementItems::bucketProps);
    /** 乙醇桶 */
    DeferredItem<GasBucketItem> ETHANOL_GAS_BUCKET = ITEMS.registerItem("ethanol_gas_bucket", props -> new GasBucketItem(ECMaterialGases.ETHANOL_GAS.get(),props), ECElementItems::bucketProps);
    /** 氨气桶 */
    DeferredItem<GasBucketItem> AMMONIA_GAS_BUCKET = ITEMS.registerItem("ammonia_gas_bucket", props -> new GasBucketItem(ECMaterialGases.AMMONIA_GAS.get(),props), ECElementItems::bucketProps);

    // ==================== 化工材料 ====================
    /** 邻苯酚 */
    DeferredItem<Item> BIPHENYL_2_OL = ITEMS.registerItem("biphenyl-2-ol", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 络合剂 */
    DeferredItem<Item> COMPLEXING_AGENT = ITEMS.registerItem("complexing_agent", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 晶硅棒(高纯度) */
    DeferredItem<Item> MONOCRYSTALLINE_SILICON_STICK_PURE = ITEMS.registerItem("monocrystalline_silicon_stick-pure", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 硫化橡胶 */
    DeferredItem<Item> CURED_RUBBER = ITEMS.registerItem("cured_rubber", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 聚氯乙烯 */
    DeferredItem<Item> POLYVINYL_CHLORIDE = ITEMS.registerItem("polyvinyl_chloride", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 核燃料棒 */
    DeferredItem<Item> NUCLEAR_FUEL_ROD = ITEMS.registerItem("nuclear_fuel_rod", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 核燃料棒(铀钚镎) */
    DeferredItem<Item> NUCLEAR_FUEL_ROD_U_PU_NP = ITEMS.registerItem("nuclear_fuel_rod-u_pu_np", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 丹宁酸 */
    DeferredItem<Item> TANNIC_ACID = ITEMS.registerItem("tannic_acid", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 丹宁-锗络合物 */
    DeferredItem<Item> TANNIC_ACID_GERMANIUM_COMPLEX = ITEMS.registerItem("tannic_acid-germanium_complex", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 黄钾铁矾 */
    DeferredItem<Item> JAROSITE = ITEMS.registerItem("jarosite", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 富集氢氧化稀土 */
    DeferredItem<Item> RARE_EARTH_EARTH_HYDROXIDE = ITEMS.registerItem("rare_earth_earth_hydroxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 树脂 */
    DeferredItem<Item> RESIN = ITEMS.registerItem("resin", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 离子交换树脂 */
    DeferredItem<Item> ION_EXCHANGE_RESIN = ITEMS.registerItem("ion-exchange_resin", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 磷酸二铵 */
    DeferredItem<Item> DIAMMONIUM_PHOSPHATE = ITEMS.registerItem("diammonium_phosphate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 尿素 */
    DeferredItem<Item> UREA = ITEMS.registerItem("urea", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));

    // ==================== 材料方块物品 ====================
    /** 可燃冰 */
    DeferredItem<BlockItem> COMBUSTIBLE_ICE = ITEMS.registerItem("combustible_ice", props -> new BlockItem(ECMaterialBlocks.COMBUSTIBLE_ICE.get(),props), () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 干冰 */
    DeferredItem<BlockItem> DRY_ICE = ITEMS.registerItem("dry_ice", props -> new BlockItem(ECMaterialBlocks.DRY_ICE.get(),props), () -> new Item.Properties().rarity(Rarity.EPIC));
    // ==================== 钨材料 ====================
    /** 钨酸钠 */
    DeferredItem<Item> SODIUM_TUNGSTATE = ITEMS.registerItem("sodium_tungstate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钨酸钙 */
    DeferredItem<Item> CALCIUM_TUNGSTATE = ITEMS.registerItem("calcium_tungstate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 钨酸(粗) */
    DeferredItem<Item> CRUDE_TUNGSTIC_ACID = ITEMS.registerItem("crude_tungstic_acid", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 仲钨酸铵 */
    DeferredItem<Item> AMMONIUM_PARATUNGSTATE = ITEMS.registerItem("ammonium_paratungstate", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 氧化钨 */
    DeferredItem<Item> TUNGSTEN_OXIDE = ITEMS.registerItem("tungsten_oxide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    /** 碳化钨 */
    DeferredItem<Item> TUNGSTEN_CARBIDE = ITEMS.registerItem("tungsten_carbide", Item::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    // ==================== 尘垢杂质 ====================
    /** 尘垢杂质方块 */
    DeferredItem<BlockItem> GRIME_IMPURITIES_BLOCK = ITEMS.registerItem("grime_impurities_block", props -> new BlockItem(ECMaterialBlocks.GRIME_IMPURITIES_BLOCK.get(),props), () -> new Item.Properties().rarity(Rarity.COMMON));
    /** 液态尘垢杂质桶 */
    DeferredItem<BucketItem> LIQUID_GRIME_IMPURITIES_BUCKET = ITEMS.registerItem("liquid_grime_impurities_bucket", props -> new BucketItem(ECMaterialFluids.LIQUID_GRIME_IMPURITIES.source.get(),props), ECElementItems::bucketProps);
    /** 气态尘垢杂质桶 */
    DeferredItem<GasBucketItem> GRIME_IMPURITIES_GAS_BUCKET = ITEMS.registerItem("grime_impurities_gas_bucket", props -> new GasBucketItem(ECMaterialGases.GRIME_IMPURITIES_GAS.get(),props), ECElementItems::bucketProps);
}
