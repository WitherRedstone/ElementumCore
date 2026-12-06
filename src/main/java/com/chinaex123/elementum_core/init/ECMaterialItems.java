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

import static com.chinaex123.elementum_core.init.ECElementItems.BUCKET;

/** 材料 */
public interface ECMaterialItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);

    // ==================== 气瓶 ====================
    /** 气瓶 */
    DeferredItem<Item> GAS_CYLINDER = ITEMS.register("gas_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氢气瓶 */
    DeferredItem<Item> HYDROGEN_CYLINDER = ITEMS.register("hydrogen_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氦气瓶 */
    DeferredItem<Item> HELIUM_CYLINDER = ITEMS.register("helium_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氮气瓶 */
    DeferredItem<Item> NITROGEN_CYLINDER = ITEMS.register("nitrogen_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氧气瓶 */
    DeferredItem<Item> OXYGEN_CYLINDER = ITEMS.register("oxygen_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氟气瓶 */
    DeferredItem<Item> FLUORINE_CYLINDER = ITEMS.register("fluorine_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氖气瓶 */
    DeferredItem<Item> NEON_CYLINDER = ITEMS.register("neon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氯气瓶 */
    DeferredItem<Item> CHLORINE_CYLINDER = ITEMS.register("chlorine_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氩气瓶 */
    DeferredItem<Item> ARGON_CYLINDER = ITEMS.register("argon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氪气瓶 */
    DeferredItem<Item> KRYPTON_CYLINDER = ITEMS.register("krypton_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氙气瓶 */
    DeferredItem<Item> XENON_CYLINDER = ITEMS.register("xenon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氡气瓶 */
    DeferredItem<Item> RADON_CYLINDER = ITEMS.register("radon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 鿫气瓶 */
    DeferredItem<Item> OGANESSON_CYLINDER = ITEMS.register("oganesson_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 核素 ====================
    /** 氦核 */
    DeferredItem<Item> HELIUM_NUCLEI = ITEMS.register("helium_nuclei", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氘核 */
    DeferredItem<Item> DEUTERON = ITEMS.register("deuteron", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氚核 */
    DeferredItem<Item> TRITON = ITEMS.register("triton", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 质子束 */
    DeferredItem<Item> PROTON_BEAM = ITEMS.register("proton_beam", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氚核(β) */
    DeferredItem<Item> TRITIUM_NUCLEUS = ITEMS.register("tritium_nucleus", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氦-4核(α) */
    DeferredItem<Item> HELIUM_4_NUCLEUS = ITEMS.register("helium-4_nucleus", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** D-T中子源 */
    DeferredItem<Item> D_T_NEUTRON_SOURCE = ITEMS.register("d-t_neutron_source", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 精矿 ====================
    /** 镍精矿 */
    DeferredItem<Item> NICKEL_CONCENTRATE = ITEMS.register("nickel_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 铜精矿 */
    DeferredItem<Item> COPPER_CONCENTRATE = ITEMS.register("copper_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 锌精矿 */
    DeferredItem<Item> ZINC_CONCENTRATE = ITEMS.register("zinc_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 银精矿 */
    DeferredItem<Item> SILVER_CONCENTRATE = ITEMS.register("silver_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 锑精矿 */
    DeferredItem<Item> ANTIMONY_CONCENTRATE = ITEMS.register("antimony_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 铂精矿 */
    DeferredItem<Item> PLATINUM_CONCENTRATE = ITEMS.register("platinum_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 靶材 ====================
    /** 靶材(锂-7) */
    DeferredItem<Item> TARGET_MATERIAL_LITHIUM_7 = ITEMS.register("target_material-lithium-7", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钙粉) */
    DeferredItem<Item> TARGET_MATERIAL_CALCIUM_DUST = ITEMS.register("target_material-calcium_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铬粉) */
    DeferredItem<Item> TARGET_MATERIAL_CHROMIUM_DUST = ITEMS.register("target_material-chromium_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锰粉) */
    DeferredItem<Item> TARGET_MATERIAL_MANGANESE_DUST = ITEMS.register("target_material-manganese_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铁粉) */
    DeferredItem<Item> TARGET_MATERIAL_IRON_DUST = ITEMS.register("target_material-iron_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锶-88) */
    DeferredItem<Item> TARGET_MATERIAL_STRONTIUM_88 = ITEMS.register("target_material-strontium-88", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钼-98) */
    DeferredItem<Item> TARGET_MATERIAL_MOLYBDENUM_98 = ITEMS.register("target_material-molybdenum-98", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(碲-129) */
    DeferredItem<Item> TARGET_MATERIAL_TELLURIUM_129 = ITEMS.register("target_material-tellurium-129", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(砷粉) */
    DeferredItem<Item> TARGET_MATERIAL_ARSENIC_DUST = ITEMS.register("target_material-arsenic_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锆粉) */
    DeferredItem<Item> TARGET_MATERIAL_ZIRCONIUM_DUST = ITEMS.register("target_material-zirconium_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(金-197) */
    DeferredItem<Item> TARGET_MATERIAL_GOLD_197 = ITEMS.register("target_material-gold-197", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(汞-198) */
    DeferredItem<Item> TARGET_MATERIAL_MERCURY_198 = ITEMS.register("target_material-mercury-198", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(汞粉) */
    DeferredItem<Item> TARGET_MATERIAL_MERCURY_DUST = ITEMS.register("target_material-mercury_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铅-208) */
    DeferredItem<Item> TARGET_MATERIAL_LEAD_208 = ITEMS.register("target_material-lead-208", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铋-209) */
    DeferredItem<Item> TARGET_MATERIAL_BISMUTH_209 = ITEMS.register("target_material-bismuth-209", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铋粉) */
    DeferredItem<Item> TARGET_MATERIAL_BISMUTH_DUST = ITEMS.register("target_material-bismuth_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(镭-226) */
    DeferredItem<Item> TARGET_MATERIAL_RADIUM_226 = ITEMS.register("target_material-radium-226", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钍-230) */
    DeferredItem<Item> TARGET_MATERIAL_THORIUM_230 = ITEMS.register("target_material-thorium-230", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铀-235) */
    DeferredItem<Item> TARGET_MATERIAL_URANIUM_235 = ITEMS.register("target_material-uranium-235", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铀-238) */
    DeferredItem<Item> TARGET_MATERIAL_URANIUM_238 = ITEMS.register("target_material-uranium-238", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钚-239) */
    DeferredItem<Item> TARGET_MATERIAL_PLUTONIUM_239 = ITEMS.register("target_material-plutonium-239", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钚-244) */
    DeferredItem<Item> TARGET_MATERIAL_PLUTONIUM_244 = ITEMS.register("target_material-plutonium-244", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(镅-243) */
    DeferredItem<Item> TARGET_MATERIAL_AMERICIUM_243 = ITEMS.register("target_material-americium-243", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锔-244) */
    DeferredItem<Item> TARGET_MATERIAL_CURIUM_244 = ITEMS.register("target_material-curium-244", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锔-248) */
    DeferredItem<Item> TARGET_MATERIAL_CURIUM_248 = ITEMS.register("target_material-curium-248", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锫-249) */
    DeferredItem<Item> TARGET_MATERIAL_BERKELIUM_249 = ITEMS.register("target_material-berkelium-249", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锎-249) */
    DeferredItem<Item> TARGET_MATERIAL_CALIFORNIUM_249 = ITEMS.register("target_material-californium-249", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锎-252) */
    DeferredItem<Item> TARGET_MATERIAL_CALIFORNIUM_252 = ITEMS.register("target_material-californium-252", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锿-253) */
    DeferredItem<Item> TARGET_MATERIAL_EINSTEINIUM_253 = ITEMS.register("target_material-einsteinium-253", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锿-254) */
    DeferredItem<Item> TARGET_MATERIAL_EINSTEINIUM_254 = ITEMS.register("target_material-einsteinium-254", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(氚核(β)) */
    DeferredItem<Item> TARGET_MATERIAL_TRITIUM_NUCLEUS = ITEMS.register("target_material-tritium_nucleus", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 实验器皿 ====================
    /** 1ml 滴管 */
    DeferredItem<Item> GAUGE_DROPPER_1ML = ITEMS.register("gauge_dropper_1ml", () -> new FluidContainerItem(1, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 5ml 量筒 */
    DeferredItem<Item> GRADUATED_CYLINDER_5ML = ITEMS.register("graduated_cylinder_5ml", () -> new FluidContainerItem(5, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 10ml 量筒 */
    DeferredItem<Item> GRADUATED_CYLINDER_10ML = ITEMS.register("graduated_cylinder_10ml", () -> new FluidContainerItem(10, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 25ml 量筒 */
    DeferredItem<Item> GRADUATED_CYLINDER_25ML = ITEMS.register("graduated_cylinder_25ml", () -> new FluidContainerItem(25, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 50ml 烧杯 */
    DeferredItem<Item> BEAKER_50ML = ITEMS.register("beaker_50ml", () -> new FluidContainerItem(50, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 100ml 烧杯 */
    DeferredItem<Item> BEAKER_100ML = ITEMS.register("beaker_100ml", () -> new FluidContainerItem(100, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 250ml 烧杯 */
    DeferredItem<Item> BEAKER_250ML = ITEMS.register("beaker_250ml", () -> new FluidContainerItem(250, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 500ml 烧杯 */
    DeferredItem<Item> BEAKER_500ML = ITEMS.register("beaker_500ml", () -> new FluidContainerItem(500, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 玻璃罐 */
    DeferredItem<Item> GLASS_BAR = ITEMS.register("glass_bar", () -> new GlassBarItem(ECLabwareBlocks.GLASS_BAR, 1000, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
    /** 大型玻璃罐 */
    DeferredItem<Item> LARGE_GLASS_BAR = ITEMS.register("large_glass_bar", () -> new GlassBarItem(ECLabwareBlocks.LARGE_GLASS_BAR, 2000, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));

    // ==================== 材料物品 ====================
    /** 橡胶 */
    DeferredItem<Item> RUBBER = ITEMS.register("rubber", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 萃取剂(t-BAMBP) */
    DeferredItem<Item> T_BAMBP = ITEMS.register("t-bambp", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 生物质 */
    DeferredItem<Item> BIOMASS = ITEMS.register("biomass", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 树皮 */
    DeferredItem<Item> TREE_BARK = ITEMS.register("tree_bark", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 尘垢杂质 */
    DeferredItem<Item> GRIME_IMPURITIES = ITEMS.register("grime_impurities", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 稀土 */
    DeferredItem<Item> RARE_EARTH = ITEMS.register("rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 氯化稀土 */
    DeferredItem<Item> RARE_EARTH_CHLORIDE = ITEMS.register("rare_earth_chloride", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 镧稀土 */
    DeferredItem<Item> LANTHANUM_RARE_EARTH = ITEMS.register("lanthanum_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 铈稀土 */
    DeferredItem<Item> CERIUM_RARE_EARTH = ITEMS.register("cerium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 镨稀土 */
    DeferredItem<Item> PRASEODYMIUM_RARE_EARTH = ITEMS.register("praseodymium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 钕稀土 */
    DeferredItem<Item> NEODYMIUM_RARE_EARTH = ITEMS.register("neodymium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 钐稀土 */
    DeferredItem<Item> SAMARIUM_RARE_EARTH = ITEMS.register("samarium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 铕稀土 */
    DeferredItem<Item> EUROPIUM_RARE_EARTH = ITEMS.register("europium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 钆稀土 */
    DeferredItem<Item> GADOLINIUM_RARE_EARTH = ITEMS.register("gadolinium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 铽稀土 */
    DeferredItem<Item> TERBIUM_RARE_EARTH = ITEMS.register("terbium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 镝稀土 */
    DeferredItem<Item> DYSPROSIUM_RARE_EARTH = ITEMS.register("dysprosium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 钬稀土 */
    DeferredItem<Item> HOLMIUM_RARE_EARTH = ITEMS.register("holmium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 铒稀土 */
    DeferredItem<Item> ERBIUM_RARE_EARTH = ITEMS.register("erbium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 铥稀土 */
    DeferredItem<Item> THULIUM_RARE_EARTH = ITEMS.register("thulium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 镱稀土 */
    DeferredItem<Item> YTTERBIUM_RARE_EARTH = ITEMS.register("ytterbium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 镥稀土 */
    DeferredItem<Item> LUTETIUM_RARE_EARTH = ITEMS.register("lutetium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 钍稀土 */
    DeferredItem<Item> THORIUM_RARE_EARTH = ITEMS.register("thorium_rare_earth", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
    /** 惰性中微子 */
    DeferredItem<Item> STERILE_NEUTRINO = ITEMS.register("sterile_neutrino", () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));

    // ==================== 材料液体桶 ====================
    /** 重氧水桶 */
    DeferredItem<BucketItem> HEAVY_OXYGEN_WATER_BUCKET = ITEMS.register("heavy_oxygen_water_bucket", () -> new BucketItem(ECMaterialFluids.HEAVY_OXYGEN_WATER.source.get(), BUCKET));
    /** 海水桶 */
    DeferredItem<BucketItem> SEAWATER_BUCKET = ITEMS.register("seawater_bucket", () -> new BucketItem(ECMaterialFluids.SEAWATER.source.get(), BUCKET));
    /** 盐水桶 */
    DeferredItem<BucketItem> BRINE_BUCKET = ITEMS.register("brine_bucket", () -> new BucketItem(ECMaterialFluids.BRINE.source.get(), BUCKET));
    /** 液化空气桶 */
    DeferredItem<BucketItem> LIQUID_AIR_BUCKET = ITEMS.register("liquid_air_bucket", () -> new BucketItem(ECMaterialFluids.LIQUID_AIR.source.get(), BUCKET));
    /** 核废料桶 */
    DeferredItem<BucketItem> NUCLEAR_WASTE_BUCKET = ITEMS.register("nuclear_waste_bucket", () -> new BucketItem(ECMaterialFluids.NUCLEAR_WASTE.source.get(), BUCKET));
    /** 石油桶 */
    DeferredItem<BucketItem> PETROLEUM_BUCKET = ITEMS.register("petroleum_bucket", () -> new BucketItem(ECMaterialFluids.PETROLEUM.source.get(), BUCKET));
    /** 液化石油气桶 */
    DeferredItem<BucketItem> LIQUEFIED_PETROLEUM_GAS_BUCKET = ITEMS.register("liquefied_petroleum_gas_bucket", () -> new BucketItem(ECMaterialFluids.LIQUEFIED_PETROLEUM_GAS.source.get(), BUCKET));
    /** 沥青桶 */
    DeferredItem<BucketItem> ASPHALT_BUCKET = ITEMS.register("asphalt_bucket", () -> new BucketItem(ECMaterialFluids.ASPHALT.source.get(), BUCKET));
    /** 液态乙烯桶 */
    DeferredItem<BucketItem> LIQUID_ETHYLENE_BUCKET = ITEMS.register("liquid_ethylene_bucket", () -> new BucketItem(ECMaterialFluids.LIQUID_ETHYLENE.source.get(), BUCKET));
    /** 二氯乙烷桶 */
    DeferredItem<BucketItem> DICHLOROETHANE_BUCKET = ITEMS.register("dichloroethane_bucket", () -> new BucketItem(ECMaterialFluids.DICHLOROETHANE.source.get(), BUCKET));
    /** 液氨桶 */
    DeferredItem<BucketItem> LIQUEFIED_AMMONIA_BUCKET = ITEMS.register("liquefied_ammonia_bucket", () -> new BucketItem(ECMaterialFluids.LIQUEFIED_AMMONIA.source.get(), BUCKET));
    /** 氨水桶 */
    DeferredItem<BucketItem> AMMONIA_WATER_BUCKET = ITEMS.register("ammonia_water_bucket", () -> new BucketItem(ECMaterialFluids.AMMONIA_WATER.source.get(), BUCKET));
    /** 硝酸桶 */
    DeferredItem<BucketItem> NITRIC_ACID_BUCKET = ITEMS.register("nitric_acid_bucket", () -> new BucketItem(ECMaterialFluids.NITRIC_ACID.source.get(), BUCKET));
    /** 稀硝酸桶 */
    DeferredItem<BucketItem> DILUTE_NITRIC_ACID_BUCKET = ITEMS.register("dilute_nitric_acid_bucket", () -> new BucketItem(ECMaterialFluids.DILUTE_NITRIC_ACID.source.get(), BUCKET));
    /** 浓硝酸桶 */
    DeferredItem<BucketItem> CONCENTRATED_NITRIC_ACID_BUCKET = ITEMS.register("concentrated_nitric_acid_bucket", () -> new BucketItem(ECMaterialFluids.CONCENTRATED_NITRIC_ACID.source.get(), BUCKET));
    /** 王水桶 */
    DeferredItem<BucketItem> AQUA_REGIA_BUCKET = ITEMS.register("aqua_regia_bucket", () -> new BucketItem(ECMaterialFluids.AQUA_REGIA.source.get(), BUCKET));
    /** 钨酸铵溶液桶 */
    DeferredItem<BucketItem> AMMONIUM_TUNGSTATE_SOLUTION_BUCKET = ITEMS.register("ammonium_tungstate_solution_bucket", () -> new BucketItem(ECMaterialFluids.AMMONIUM_TUNGSTATE_SOLUTION.source.get(), BUCKET));

    // ==================== 材料气体桶 ====================
    /** 水蒸气桶 */
    DeferredItem<GasBucketItem> STEAM_GAS_BUCKET = ITEMS.register("steam_gas_bucket", () -> new GasBucketItem(ECMaterialGases.STEAM_GAS.get(), BUCKET));
    /** 乙醇桶 */
    DeferredItem<GasBucketItem> ETHANOL_GAS_BUCKET = ITEMS.register("ethanol_gas_bucket", () -> new GasBucketItem(ECMaterialGases.ETHANOL_GAS.get(), BUCKET));
    /** 氨气桶 */
    DeferredItem<GasBucketItem> AMMONIA_GAS_BUCKET = ITEMS.register("ammonia_gas_bucket", () -> new GasBucketItem(ECMaterialGases.AMMONIA_GAS.get(), BUCKET));

    // ==================== 化工材料 ====================
    /** 邻苯酚 */
    DeferredItem<Item> BIPHENYL_2_OL = ITEMS.register("biphenyl-2-ol", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 络合剂 */
    DeferredItem<Item> COMPLEXING_AGENT = ITEMS.register("complexing_agent", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 晶硅棒(高纯度) */
    DeferredItem<Item> MONOCRYSTALLINE_SILICON_STICK_PURE = ITEMS.register("monocrystalline_silicon_stick-pure", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 硫化橡胶 */
    DeferredItem<Item> CURED_RUBBER = ITEMS.register("cured_rubber", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 聚氯乙烯 */
    DeferredItem<Item> POLYVINYL_CHLORIDE = ITEMS.register("polyvinyl_chloride", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 核燃料棒 */
    DeferredItem<Item> NUCLEAR_FUEL_ROD = ITEMS.register("nuclear_fuel_rod", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 核燃料棒(铀钚镎) */
    DeferredItem<Item> NUCLEAR_FUEL_ROD_U_PU_NP = ITEMS.register("nuclear_fuel_rod-u_pu_np", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 丹宁酸 */
    DeferredItem<Item> TANNIC_ACID = ITEMS.register("tannic_acid", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 丹宁-锗络合物 */
    DeferredItem<Item> TANNIC_ACID_GERMANIUM_COMPLEX = ITEMS.register("tannic_acid-germanium_complex", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 黄钾铁矾 */
    DeferredItem<Item> JAROSITE = ITEMS.register("jarosite", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 富集氢氧化稀土 */
    DeferredItem<Item> RARE_EARTH_EARTH_HYDROXIDE = ITEMS.register("rare_earth_earth_hydroxide", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 树脂 */
    DeferredItem<Item> RESIN = ITEMS.register("resin", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 离子交换树脂 */
    DeferredItem<Item> ION_EXCHANGE_RESIN = ITEMS.register("ion-exchange_resin", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 磷酸二铵 */
    DeferredItem<Item> DIAMMONIUM_PHOSPHATE = ITEMS.register("diammonium_phosphate", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    /** 尿素 */
    DeferredItem<Item> UREA = ITEMS.register("urea", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));

    // ==================== 材料方块物品 ====================
    /** 可燃冰 */
    DeferredItem<BlockItem> COMBUSTIBLE_ICE = ITEMS.register("combustible_ice", () -> new BlockItem(ECMaterialBlocks.COMBUSTIBLE_ICE.get(), new Item.Properties().rarity(Rarity.EPIC)));
    /** 干冰 */
    DeferredItem<BlockItem> DRY_ICE = ITEMS.register("dry_ice", () -> new BlockItem(ECMaterialBlocks.DRY_ICE.get(), new Item.Properties().rarity(Rarity.EPIC)));
    // ==================== 钨材料 ====================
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
    // ==================== 尘垢杂质 ====================
    /** 尘垢杂质方块 */
    DeferredItem<BlockItem> GRIME_IMPURITIES_BLOCK = ITEMS.register("grime_impurities_block", () -> new BlockItem(ECMaterialBlocks.GRIME_IMPURITIES_BLOCK.get(), new Item.Properties().rarity(Rarity.COMMON)));
    /** 液态尘垢杂质桶 */
    DeferredItem<BucketItem> LIQUID_GRIME_IMPURITIES_BUCKET = ITEMS.register("liquid_grime_impurities_bucket", () -> new BucketItem(ECMaterialFluids.LIQUID_GRIME_IMPURITIES.source.get(), BUCKET));
    /** 气态尘垢杂质桶 */
    DeferredItem<GasBucketItem> GRIME_IMPURITIES_GAS_BUCKET = ITEMS.register("grime_impurities_gas_bucket", () -> new GasBucketItem(ECMaterialGases.GRIME_IMPURITIES_GAS.get(), BUCKET));
}
