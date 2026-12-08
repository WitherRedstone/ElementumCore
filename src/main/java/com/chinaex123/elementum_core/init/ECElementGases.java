package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.fluid.GasFluid;
import com.chinaex123.elementum_core.util.FluidTypesUtil;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** 120个元素气体 */
public interface ECElementGases {
    DeferredRegister<Fluid> GASID = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 氢气 */
    DeferredHolder<Fluid, GasFluid> HYDROGEN_GAS = GASID.register("hydrogen_gas", () -> new GasFluid(ECElementGasTypes.HYDROGEN_GAS_TYPE, ECElementItems.HYDROGEN_GAS_BUCKET));
    /** 氦气 */
    DeferredHolder<Fluid, GasFluid> HELIUM_GAS = GASID.register("helium_gas", () -> new GasFluid(ECElementGasTypes.HELIUM_GAS_TYPE, ECElementItems.HELIUM_GAS_BUCKET));
    /** 锂蒸气 */
    DeferredHolder<Fluid, GasFluid> LITHIUM_VAPOR = GASID.register("lithium_vapor", () -> new GasFluid(ECElementGasTypes.LITHIUM_VAPOR_TYPE, ECElementItems.LITHIUM_VAPOR_BUCKET));
    /** 铍蒸气 */
    DeferredHolder<Fluid, GasFluid> BERYLLIUM_VAPOR = GASID.register("beryllium_vapor", () -> new GasFluid(ECElementGasTypes.BERYLLIUM_VAPOR_TYPE, ECElementItems.BERYLLIUM_VAPOR_BUCKET));
    /** 硼蒸气 */
    DeferredHolder<Fluid, GasFluid> BORON_VAPOR = GASID.register("boron_vapor", () -> new GasFluid(ECElementGasTypes.BORON_VAPOR_TYPE, ECElementItems.BORON_VAPOR_BUCKET));
    /** 碳蒸气 */
    DeferredHolder<Fluid, GasFluid> CARBON_VAPOR = GASID.register("carbon_vapor", () -> new GasFluid(ECElementGasTypes.CARBON_VAPOR_TYPE, ECElementItems.CARBON_VAPOR_BUCKET));
    /** 氮气 */
    DeferredHolder<Fluid, GasFluid> NITROGEN_GAS = GASID.register("nitrogen_gas", () -> new GasFluid(ECElementGasTypes.NITROGEN_GAS_TYPE, ECElementItems.NITROGEN_GAS_BUCKET));
    /** 氧气 */
    DeferredHolder<Fluid, GasFluid> OXYGEN_GAS = GASID.register("oxygen_gas", () -> new GasFluid(ECElementGasTypes.OXYGEN_GAS_TYPE, ECElementItems.OXYGEN_GAS_BUCKET));
    /** 氟气 */
    DeferredHolder<Fluid, GasFluid> FLUORINE_GAS = GASID.register("fluorine_gas", () -> new GasFluid(ECElementGasTypes.FLUORINE_GAS_TYPE, ECElementItems.FLUORINE_GAS_BUCKET));
    /** 氖气 */
    DeferredHolder<Fluid, GasFluid> NEON_GAS = GASID.register("neon_gas", () -> new GasFluid(ECElementGasTypes.NEON_GAS_TYPE, ECElementItems.NEON_GAS_BUCKET));
    /** 钠蒸气 */
    DeferredHolder<Fluid, GasFluid> SODIUM_VAPOR = GASID.register("sodium_vapor", () -> new GasFluid(ECElementGasTypes.SODIUM_VAPOR_TYPE, ECElementItems.SODIUM_VAPOR_BUCKET));
    /** 镁蒸气 */
    DeferredHolder<Fluid, GasFluid> MAGNESIUM_VAPOR = GASID.register("magnesium_vapor", () -> new GasFluid(ECElementGasTypes.MAGNESIUM_VAPOR_TYPE, ECElementItems.MAGNESIUM_VAPOR_BUCKET));
    /** 铝蒸气 */
    DeferredHolder<Fluid, GasFluid> ALUMINUM_VAPOR = GASID.register("aluminum_vapor", () -> new GasFluid(ECElementGasTypes.ALUMINUM_VAPOR_TYPE, ECElementItems.ALUMINUM_VAPOR_BUCKET));
    /** 硅蒸气 */
    DeferredHolder<Fluid, GasFluid> SILICON_VAPOR = GASID.register("silicon_vapor", () -> new GasFluid(ECElementGasTypes.SILICON_VAPOR_TYPE, ECElementItems.SILICON_VAPOR_BUCKET));
    /** 磷蒸气 */
    DeferredHolder<Fluid, GasFluid> PHOSPHORUS_VAPOR = GASID.register("phosphorus_vapor", () -> new GasFluid(ECElementGasTypes.PHOSPHORUS_VAPOR_TYPE, ECElementItems.PHOSPHORUS_VAPOR_BUCKET));
    /** 硫蒸气 */
    DeferredHolder<Fluid, GasFluid> SULFUR_VAPOR = GASID.register("sulfur_vapor", () -> new GasFluid(ECElementGasTypes.SULFUR_VAPOR_TYPE, ECElementItems.SULFUR_VAPOR_BUCKET));
    /** 氯气 */
    DeferredHolder<Fluid, GasFluid> CHLORINE_GAS = GASID.register("chlorine_gas", () -> new GasFluid(ECElementGasTypes.CHLORINE_GAS_TYPE, ECElementItems.CHLORINE_GAS_BUCKET));
    /** 氩气 */
    DeferredHolder<Fluid, GasFluid> ARGON_GAS = GASID.register("argon_gas", () -> new GasFluid(ECElementGasTypes.ARGON_GAS_TYPE, ECElementItems.ARGON_GAS_BUCKET));
    /** 钾蒸气 */
    DeferredHolder<Fluid, GasFluid> POTASSIUM_VAPOR = GASID.register("potassium_vapor", () -> new GasFluid(ECElementGasTypes.POTASSIUM_VAPOR_TYPE, ECElementItems.POTASSIUM_VAPOR_BUCKET));
    /** 钙蒸气 */
    DeferredHolder<Fluid, GasFluid> CALCIUM_VAPOR = GASID.register("calcium_vapor", () -> new GasFluid(ECElementGasTypes.CALCIUM_VAPOR_TYPE, ECElementItems.CALCIUM_VAPOR_BUCKET));
    /** 钪蒸气 */
    DeferredHolder<Fluid, GasFluid> SCANDIUM_VAPOR = GASID.register("scandium_vapor", () -> new GasFluid(ECElementGasTypes.SCANDIUM_VAPOR_TYPE, ECElementItems.SCANDIUM_VAPOR_BUCKET));
    /** 钛蒸气 */
    DeferredHolder<Fluid, GasFluid> TITANIUM_VAPOR = GASID.register("titanium_vapor", () -> new GasFluid(ECElementGasTypes.TITANIUM_VAPOR_TYPE, ECElementItems.TITANIUM_VAPOR_BUCKET));
    /** 钒蒸气 */
    DeferredHolder<Fluid, GasFluid> VANADIUM_VAPOR = GASID.register("vanadium_vapor", () -> new GasFluid(ECElementGasTypes.VANADIUM_VAPOR_TYPE, ECElementItems.VANADIUM_VAPOR_BUCKET));
    /** 铬蒸气 */
    DeferredHolder<Fluid, GasFluid> CHROMIUM_VAPOR = GASID.register("chromium_vapor", () -> new GasFluid(ECElementGasTypes.CHROMIUM_VAPOR_TYPE, ECElementItems.CHROMIUM_VAPOR_BUCKET));
    /** 锰蒸气 */
    DeferredHolder<Fluid, GasFluid> MANGANESE_VAPOR = GASID.register("manganese_vapor", () -> new GasFluid(ECElementGasTypes.MANGANESE_VAPOR_TYPE, ECElementItems.MANGANESE_VAPOR_BUCKET));
    /** 铁蒸气 */
    DeferredHolder<Fluid, GasFluid> IRON_VAPOR = GASID.register("iron_vapor", () -> new GasFluid(ECElementGasTypes.IRON_VAPOR_TYPE, ECElementItems.IRON_VAPOR_BUCKET));
    /** 钴蒸气 */
    DeferredHolder<Fluid, GasFluid> COBALT_VAPOR = GASID.register("cobalt_vapor", () -> new GasFluid(ECElementGasTypes.COBALT_VAPOR_TYPE, ECElementItems.COBALT_VAPOR_BUCKET));
    /** 镍蒸气 */
    DeferredHolder<Fluid, GasFluid> NICKEL_VAPOR = GASID.register("nickel_vapor", () -> new GasFluid(ECElementGasTypes.NICKEL_VAPOR_TYPE, ECElementItems.NICKEL_VAPOR_BUCKET));
    /** 铜蒸气 */
    DeferredHolder<Fluid, GasFluid> COPPER_VAPOR = GASID.register("copper_vapor", () -> new GasFluid(ECElementGasTypes.COPPER_VAPOR_TYPE, ECElementItems.COPPER_VAPOR_BUCKET));
    /** 锌蒸气 */
    DeferredHolder<Fluid, GasFluid> ZINC_VAPOR = GASID.register("zinc_vapor", () -> new GasFluid(ECElementGasTypes.ZINC_VAPOR_TYPE, ECElementItems.ZINC_VAPOR_BUCKET));
    /** 镓蒸气 */
    DeferredHolder<Fluid, GasFluid> GALLIUM_VAPOR = GASID.register("gallium_vapor", () -> new GasFluid(ECElementGasTypes.GALLIUM_VAPOR_TYPE, ECElementItems.GALLIUM_VAPOR_BUCKET));
    /** 锗蒸气 */
    DeferredHolder<Fluid, GasFluid> GERMANIUM_VAPOR = GASID.register("germanium_vapor", () -> new GasFluid(ECElementGasTypes.GERMANIUM_VAPOR_TYPE, ECElementItems.GERMANIUM_VAPOR_BUCKET));
    /** 砷蒸气 */
    DeferredHolder<Fluid, GasFluid> ARSENIC_VAPOR = GASID.register("arsenic_vapor", () -> new GasFluid(ECElementGasTypes.ARSENIC_VAPOR_TYPE, ECElementItems.ARSENIC_VAPOR_BUCKET));
    /** 硒蒸气 */
    DeferredHolder<Fluid, GasFluid> SELENIUM_VAPOR = GASID.register("selenium_vapor", () -> new GasFluid(ECElementGasTypes.SELENIUM_VAPOR_TYPE, ECElementItems.SELENIUM_VAPOR_BUCKET));
    /** 溴蒸气 */
    DeferredHolder<Fluid, GasFluid> BROMINE_VAPOR = GASID.register("bromine_vapor", () -> new GasFluid(ECElementGasTypes.BROMINE_VAPOR_TYPE, ECElementItems.BROMINE_VAPOR_BUCKET));
    /** 氪气 */
    DeferredHolder<Fluid, GasFluid> KRYPTON_GAS = GASID.register("krypton_gas", () -> new GasFluid(ECElementGasTypes.KRYPTON_GAS_TYPE, ECElementItems.KRYPTON_GAS_BUCKET));
    /** 铷蒸气 */
    DeferredHolder<Fluid, GasFluid> RUBIDIUM_VAPOR = GASID.register("rubidium_vapor", () -> new GasFluid(ECElementGasTypes.RUBIDIUM_VAPOR_TYPE, ECElementItems.RUBIDIUM_VAPOR_BUCKET));
    /** 锶蒸气 */
    DeferredHolder<Fluid, GasFluid> STRONTIUM_VAPOR = GASID.register("strontium_vapor", () -> new GasFluid(ECElementGasTypes.STRONTIUM_VAPOR_TYPE, ECElementItems.STRONTIUM_VAPOR_BUCKET));
    /** 钇蒸气 */
    DeferredHolder<Fluid, GasFluid> YTTRIUM_VAPOR = GASID.register("yttrium_vapor", () -> new GasFluid(ECElementGasTypes.YTTRIUM_VAPOR_TYPE, ECElementItems.YTTRIUM_VAPOR_BUCKET));
    /** 锆蒸气 */
    DeferredHolder<Fluid, GasFluid> ZIRCONIUM_VAPOR = GASID.register("zirconium_vapor", () -> new GasFluid(ECElementGasTypes.ZIRCONIUM_VAPOR_TYPE, ECElementItems.ZIRCONIUM_VAPOR_BUCKET));
    /** 铌蒸气 */
    DeferredHolder<Fluid, GasFluid> NIOBIUM_VAPOR = GASID.register("niobium_vapor", () -> new GasFluid(ECElementGasTypes.NIOBIUM_VAPOR_TYPE, ECElementItems.NIOBIUM_VAPOR_BUCKET));
    /** 钼蒸气 */
    DeferredHolder<Fluid, GasFluid> MOLYBDENUM_VAPOR = GASID.register("molybdenum_vapor", () -> new GasFluid(ECElementGasTypes.MOLYBDENUM_VAPOR_TYPE, ECElementItems.MOLYBDENUM_VAPOR_BUCKET));
    /** 锝蒸气 */
    DeferredHolder<Fluid, GasFluid> TECHNETIUM_VAPOR = GASID.register("technetium_vapor", () -> new GasFluid(ECElementGasTypes.TECHNETIUM_VAPOR_TYPE, ECElementItems.TECHNETIUM_VAPOR_BUCKET));
    /** 钌蒸气 */
    DeferredHolder<Fluid, GasFluid> RUTHENIUM_VAPOR = GASID.register("ruthenium_vapor", () -> new GasFluid(ECElementGasTypes.RUTHENIUM_VAPOR_TYPE, ECElementItems.RUTHENIUM_VAPOR_BUCKET));
    /** 铑蒸气 */
    DeferredHolder<Fluid, GasFluid> RHODIUM_VAPOR = GASID.register("rhodium_vapor", () -> new GasFluid(ECElementGasTypes.RHODIUM_VAPOR_TYPE, ECElementItems.RHODIUM_VAPOR_BUCKET));
    /** 钯蒸气 */
    DeferredHolder<Fluid, GasFluid> PALLADIUM_VAPOR = GASID.register("palladium_vapor", () -> new GasFluid(ECElementGasTypes.PALLADIUM_VAPOR_TYPE, ECElementItems.PALLADIUM_VAPOR_BUCKET));
    /** 银蒸气 */
    DeferredHolder<Fluid, GasFluid> SILVER_VAPOR = GASID.register("silver_vapor", () -> new GasFluid(ECElementGasTypes.SILVER_VAPOR_TYPE, ECElementItems.SILVER_VAPOR_BUCKET));
    /** 镉蒸气 */
    DeferredHolder<Fluid, GasFluid> CADMIUM_VAPOR = GASID.register("cadmium_vapor", () -> new GasFluid(ECElementGasTypes.CADMIUM_VAPOR_TYPE, ECElementItems.CADMIUM_VAPOR_BUCKET));
    /** 铟蒸气 */
    DeferredHolder<Fluid, GasFluid> INDIUM_VAPOR = GASID.register("indium_vapor", () -> new GasFluid(ECElementGasTypes.INDIUM_VAPOR_TYPE, ECElementItems.INDIUM_VAPOR_BUCKET));
    /** 锡蒸气 */
    DeferredHolder<Fluid, GasFluid> TIN_VAPOR = GASID.register("tin_vapor", () -> new GasFluid(ECElementGasTypes.TIN_VAPOR_TYPE, ECElementItems.TIN_VAPOR_BUCKET));
    /** 锑蒸气 */
    DeferredHolder<Fluid, GasFluid> ANTIMONY_VAPOR = GASID.register("antimony_vapor", () -> new GasFluid(ECElementGasTypes.ANTIMONY_VAPOR_TYPE, ECElementItems.ANTIMONY_VAPOR_BUCKET));
    /** 碲蒸气 */
    DeferredHolder<Fluid, GasFluid> TELLURIUM_VAPOR = GASID.register("tellurium_vapor", () -> new GasFluid(ECElementGasTypes.TELLURIUM_VAPOR_TYPE, ECElementItems.TELLURIUM_VAPOR_BUCKET));
    /** 碘蒸气 */
    DeferredHolder<Fluid, GasFluid> IODINE_VAPOR = GASID.register("iodine_vapor", () -> new GasFluid(ECElementGasTypes.IODINE_VAPOR_TYPE, ECElementItems.IODINE_VAPOR_BUCKET));
    /** 氙气 */
    DeferredHolder<Fluid, GasFluid> XENON_GAS = GASID.register("xenon_gas", () -> new GasFluid(ECElementGasTypes.XENON_GAS_TYPE, ECElementItems.XENON_GAS_BUCKET));
    /** 铯蒸气 */
    DeferredHolder<Fluid, GasFluid> CESIUM_VAPOR = GASID.register("cesium_vapor", () -> new GasFluid(ECElementGasTypes.CESIUM_VAPOR_TYPE, ECElementItems.CESIUM_VAPOR_BUCKET));
    /** 钡蒸气 */
    DeferredHolder<Fluid, GasFluid> BARIUM_VAPOR = GASID.register("barium_vapor", () -> new GasFluid(ECElementGasTypes.BARIUM_VAPOR_TYPE, ECElementItems.BARIUM_VAPOR_BUCKET));
    /** 镧蒸气 */
    DeferredHolder<Fluid, GasFluid> LANTHANUM_VAPOR = GASID.register("lanthanum_vapor", () -> new GasFluid(ECElementGasTypes.LANTHANUM_VAPOR_TYPE, ECElementItems.LANTHANUM_VAPOR_BUCKET));
    /** 铈蒸气 */
    DeferredHolder<Fluid, GasFluid> CERIUM_VAPOR = GASID.register("cerium_vapor", () -> new GasFluid(ECElementGasTypes.CERIUM_VAPOR_TYPE, ECElementItems.CERIUM_VAPOR_BUCKET));
    /** 镨蒸气 */
    DeferredHolder<Fluid, GasFluid> PRASEODYMIUM_VAPOR = GASID.register("praseodymium_vapor", () -> new GasFluid(ECElementGasTypes.PRASEODYMIUM_VAPOR_TYPE, ECElementItems.PRASEODYMIUM_VAPOR_BUCKET));
    /** 钕蒸气 */
    DeferredHolder<Fluid, GasFluid> NEODYMIUM_VAPOR = GASID.register("neodymium_vapor", () -> new GasFluid(ECElementGasTypes.NEODYMIUM_VAPOR_TYPE, ECElementItems.NEODYMIUM_VAPOR_BUCKET));
    /** 钷蒸气 */
    DeferredHolder<Fluid, GasFluid> PROMETHIUM_VAPOR = GASID.register("promethium_vapor", () -> new GasFluid(ECElementGasTypes.PROMETHIUM_VAPOR_TYPE, ECElementItems.PROMETHIUM_VAPOR_BUCKET));
    /** 钐蒸气 */
    DeferredHolder<Fluid, GasFluid> SAMARIUM_VAPOR = GASID.register("samarium_vapor", () -> new GasFluid(ECElementGasTypes.SAMARIUM_VAPOR_TYPE, ECElementItems.SAMARIUM_VAPOR_BUCKET));
    /** 铕蒸气 */
    DeferredHolder<Fluid, GasFluid> EUROPIUM_VAPOR = GASID.register("europium_vapor", () -> new GasFluid(ECElementGasTypes.EUROPIUM_VAPOR_TYPE, ECElementItems.EUROPIUM_VAPOR_BUCKET));
    /** 钆蒸气 */
    DeferredHolder<Fluid, GasFluid> GADOLINIUM_VAPOR = GASID.register("gadolinium_vapor", () -> new GasFluid(ECElementGasTypes.GADOLINIUM_VAPOR_TYPE, ECElementItems.GADOLINIUM_VAPOR_BUCKET));
    /** 铽蒸气 */
    DeferredHolder<Fluid, GasFluid> TERBIUM_VAPOR = GASID.register("terbium_vapor", () -> new GasFluid(ECElementGasTypes.TERBIUM_VAPOR_TYPE, ECElementItems.TERBIUM_VAPOR_BUCKET));
    /** 镝蒸气 */
    DeferredHolder<Fluid, GasFluid> DYSPROSIUM_VAPOR = GASID.register("dysprosium_vapor", () -> new GasFluid(ECElementGasTypes.DYSPROSIUM_VAPOR_TYPE, ECElementItems.DYSPROSIUM_VAPOR_BUCKET));
    /** 钬蒸气 */
    DeferredHolder<Fluid, GasFluid> HOLMIUM_VAPOR = GASID.register("holmium_vapor", () -> new GasFluid(ECElementGasTypes.HOLMIUM_VAPOR_TYPE, ECElementItems.HOLMIUM_VAPOR_BUCKET));
    /** 铒蒸气 */
    DeferredHolder<Fluid, GasFluid> ERBIUM_VAPOR = GASID.register("erbium_vapor", () -> new GasFluid(ECElementGasTypes.ERBIUM_VAPOR_TYPE, ECElementItems.ERBIUM_VAPOR_BUCKET));
    /** 铥蒸气 */
    DeferredHolder<Fluid, GasFluid> THULIUM_VAPOR = GASID.register("thulium_vapor", () -> new GasFluid(ECElementGasTypes.THULIUM_VAPOR_TYPE, ECElementItems.THULIUM_VAPOR_BUCKET));
    /** 镱蒸气 */
    DeferredHolder<Fluid, GasFluid> YTTERBIUM_VAPOR = GASID.register("ytterbium_vapor", () -> new GasFluid(ECElementGasTypes.YTTERBIUM_VAPOR_TYPE, ECElementItems.YTTERBIUM_VAPOR_BUCKET));
    /** 镥蒸气 */
    DeferredHolder<Fluid, GasFluid> LUTETIUM_VAPOR = GASID.register("lutetium_vapor", () -> new GasFluid(ECElementGasTypes.LUTETIUM_VAPOR_TYPE, ECElementItems.LUTETIUM_VAPOR_BUCKET));
    /** 铪蒸气 */
    DeferredHolder<Fluid, GasFluid> HAFNIUM_VAPOR = GASID.register("hafnium_vapor", () -> new GasFluid(ECElementGasTypes.HAFNIUM_VAPOR_TYPE, ECElementItems.HAFNIUM_VAPOR_BUCKET));
    /** 钽蒸气 */
    DeferredHolder<Fluid, GasFluid> TANTALUM_VAPOR = GASID.register("tantalum_vapor", () -> new GasFluid(ECElementGasTypes.TANTALUM_VAPOR_TYPE, ECElementItems.TANTALUM_VAPOR_BUCKET));
    /** 钨蒸气 */
    DeferredHolder<Fluid, GasFluid> TUNGSTEN_VAPOR = GASID.register("tungsten_vapor", () -> new GasFluid(ECElementGasTypes.TUNGSTEN_VAPOR_TYPE, ECElementItems.TUNGSTEN_VAPOR_BUCKET));
    /** 铼蒸气 */
    DeferredHolder<Fluid, GasFluid> RHENIUM_VAPOR = GASID.register("rhenium_vapor", () -> new GasFluid(ECElementGasTypes.RHENIUM_VAPOR_TYPE, ECElementItems.RHENIUM_VAPOR_BUCKET));
    /** 锇蒸气 */
    DeferredHolder<Fluid, GasFluid> OSMIUM_VAPOR = GASID.register("osmium_vapor", () -> new GasFluid(ECElementGasTypes.OSMIUM_VAPOR_TYPE, ECElementItems.OSMIUM_VAPOR_BUCKET));
    /** 铱蒸气 */
    DeferredHolder<Fluid, GasFluid> IRIDIUM_VAPOR = GASID.register("iridium_vapor", () -> new GasFluid(ECElementGasTypes.IRIDIUM_VAPOR_TYPE, ECElementItems.IRIDIUM_VAPOR_BUCKET));
    /** 铂蒸气 */
    DeferredHolder<Fluid, GasFluid> PLATINUM_VAPOR = GASID.register("platinum_vapor", () -> new GasFluid(ECElementGasTypes.PLATINUM_VAPOR_TYPE, ECElementItems.PLATINUM_VAPOR_BUCKET));
    /** 金蒸气 */
    DeferredHolder<Fluid, GasFluid> GOLD_VAPOR = GASID.register("gold_vapor", () -> new GasFluid(ECElementGasTypes.GOLD_VAPOR_TYPE, ECElementItems.GOLD_VAPOR_BUCKET));
    /** 汞蒸气 */
    DeferredHolder<Fluid, GasFluid> MERCURY_VAPOR = GASID.register("mercury_vapor", () -> new GasFluid(ECElementGasTypes.MERCURY_VAPOR_TYPE, ECElementItems.MERCURY_VAPOR_BUCKET));
    /** 铊蒸气 */
    DeferredHolder<Fluid, GasFluid> THALLIUM_VAPOR = GASID.register("thallium_vapor", () -> new GasFluid(ECElementGasTypes.THALLIUM_VAPOR_TYPE, ECElementItems.THALLIUM_VAPOR_BUCKET));
    /** 铅蒸气 */
    DeferredHolder<Fluid, GasFluid> LEAD_VAPOR = GASID.register("lead_vapor", () -> new GasFluid(ECElementGasTypes.LEAD_VAPOR_TYPE, ECElementItems.LEAD_VAPOR_BUCKET));
    /** 铋蒸气 */
    DeferredHolder<Fluid, GasFluid> BISMUTH_VAPOR = GASID.register("bismuth_vapor", () -> new GasFluid(ECElementGasTypes.BISMUTH_VAPOR_TYPE, ECElementItems.BISMUTH_VAPOR_BUCKET));
    /** 钋蒸气 */
    DeferredHolder<Fluid, GasFluid> POLONIUM_VAPOR = GASID.register("polonium_vapor", () -> new GasFluid(ECElementGasTypes.POLONIUM_VAPOR_TYPE, ECElementItems.POLONIUM_VAPOR_BUCKET));
    /** 砹蒸气 */
    DeferredHolder<Fluid, GasFluid> ASTATINE_VAPOR = GASID.register("astatine_vapor", () -> new GasFluid(ECElementGasTypes.ASTATINE_VAPOR_TYPE, ECElementItems.ASTATINE_VAPOR_BUCKET));
    /** 氡气 */
    DeferredHolder<Fluid, GasFluid> RADON_GAS = GASID.register("radon_gas", () -> new GasFluid(ECElementGasTypes.RADON_GAS_TYPE, ECElementItems.RADON_GAS_BUCKET));
    /** 钫蒸气 */
    DeferredHolder<Fluid, GasFluid> FRANCIUM_VAPOR = GASID.register("francium_vapor", () -> new GasFluid(ECElementGasTypes.FRANCIUM_VAPOR_TYPE, ECElementItems.FRANCIUM_VAPOR_BUCKET));
    /** 镭蒸气 */
    DeferredHolder<Fluid, GasFluid> RADIUM_VAPOR = GASID.register("radium_vapor", () -> new GasFluid(ECElementGasTypes.RADIUM_VAPOR_TYPE, ECElementItems.RADIUM_VAPOR_BUCKET));
    /** 锕蒸气 */
    DeferredHolder<Fluid, GasFluid> ACTINIUM_VAPOR = GASID.register("actinium_vapor", () -> new GasFluid(ECElementGasTypes.ACTINIUM_VAPOR_TYPE, ECElementItems.ACTINIUM_VAPOR_BUCKET));
    /** 钍蒸气 */
    DeferredHolder<Fluid, GasFluid> THORIUM_VAPOR = GASID.register("thorium_vapor", () -> new GasFluid(ECElementGasTypes.THORIUM_VAPOR_TYPE, ECElementItems.THORIUM_VAPOR_BUCKET));
    /** 镤蒸气 */
    DeferredHolder<Fluid, GasFluid> PROTACTINIUM_VAPOR = GASID.register("protactinium_vapor", () -> new GasFluid(ECElementGasTypes.PROTACTINIUM_VAPOR_TYPE, ECElementItems.PROTACTINIUM_VAPOR_BUCKET));
    /** 铀蒸气 */
    DeferredHolder<Fluid, GasFluid> URANIUM_VAPOR = GASID.register("uranium_vapor", () -> new GasFluid(ECElementGasTypes.URANIUM_VAPOR_TYPE, ECElementItems.URANIUM_VAPOR_BUCKET));
    /** 镎蒸气 */
    DeferredHolder<Fluid, GasFluid> NEPTUNIUM_VAPOR = GASID.register("neptunium_vapor", () -> new GasFluid(ECElementGasTypes.NEPTUNIUM_VAPOR_TYPE, ECElementItems.NEPTUNIUM_VAPOR_BUCKET));
    /** 钚蒸气 */
    DeferredHolder<Fluid, GasFluid> PLUTONIUM_VAPOR = GASID.register("plutonium_vapor", () -> new GasFluid(ECElementGasTypes.PLUTONIUM_VAPOR_TYPE, ECElementItems.PLUTONIUM_VAPOR_BUCKET));
    /** 镅蒸气 */
    DeferredHolder<Fluid, GasFluid> AMERICIUM_VAPOR = GASID.register("americium_vapor", () -> new GasFluid(ECElementGasTypes.AMERICIUM_VAPOR_TYPE, ECElementItems.AMERICIUM_VAPOR_BUCKET));
    /** 锔蒸气 */
    DeferredHolder<Fluid, GasFluid> CURIUM_VAPOR = GASID.register("curium_vapor", () -> new GasFluid(ECElementGasTypes.CURIUM_VAPOR_TYPE, ECElementItems.CURIUM_VAPOR_BUCKET));
    /** 锫蒸气 */
    DeferredHolder<Fluid, GasFluid> BERKELIUM_VAPOR = GASID.register("berkelium_vapor", () -> new GasFluid(ECElementGasTypes.BERKELIUM_VAPOR_TYPE, ECElementItems.BERKELIUM_VAPOR_BUCKET));
    /** 锎蒸气 */
    DeferredHolder<Fluid, GasFluid> CALIFORNIUM_VAPOR = GASID.register("californium_vapor", () -> new GasFluid(ECElementGasTypes.CALIFORNIUM_VAPOR_TYPE, ECElementItems.CALIFORNIUM_VAPOR_BUCKET));
    /** 锿蒸气 */
    DeferredHolder<Fluid, GasFluid> EINSTEINIUM_VAPOR = GASID.register("einsteinium_vapor", () -> new GasFluid(ECElementGasTypes.EINSTEINIUM_VAPOR_TYPE, ECElementItems.EINSTEINIUM_VAPOR_BUCKET));
    /** 镄蒸气 */
    DeferredHolder<Fluid, GasFluid> FERMIUM_VAPOR = GASID.register("fermium_vapor", () -> new GasFluid(ECElementGasTypes.FERMIUM_VAPOR_TYPE, ECElementItems.FERMIUM_VAPOR_BUCKET));
    /** 钔蒸气 */
    DeferredHolder<Fluid, GasFluid> MENDELEVIUM_VAPOR = GASID.register("mendelevium_vapor", () -> new GasFluid(ECElementGasTypes.MENDELEVIUM_VAPOR_TYPE, ECElementItems.MENDELEVIUM_VAPOR_BUCKET));
    /** 锘蒸气 */
    DeferredHolder<Fluid, GasFluid> NOBELIUM_VAPOR = GASID.register("nobelium_vapor", () -> new GasFluid(ECElementGasTypes.NOBELIUM_VAPOR_TYPE, ECElementItems.NOBELIUM_VAPOR_BUCKET));
    /** 铹蒸气 */
    DeferredHolder<Fluid, GasFluid> LAWRENCIUM_VAPOR = GASID.register("lawrencium_vapor", () -> new GasFluid(ECElementGasTypes.LAWRENCIUM_VAPOR_TYPE, ECElementItems.LAWRENCIUM_VAPOR_BUCKET));
    /** 𬬻蒸气 */
    DeferredHolder<Fluid, GasFluid> RUTHERFORDIUM_VAPOR = GASID.register("rutherfordium_vapor", () -> new GasFluid(ECElementGasTypes.RUTHERFORDIUM_VAPOR_TYPE, ECElementItems.RUTHERFORDIUM_VAPOR_BUCKET));
    /** 𬭊蒸气 */
    DeferredHolder<Fluid, GasFluid> DUBNIUM_VAPOR = GASID.register("dubnium_vapor", () -> new GasFluid(ECElementGasTypes.DUBNIUM_VAPOR_TYPE, ECElementItems.DUBNIUM_VAPOR_BUCKET));
    /** 𬭳蒸气 */
    DeferredHolder<Fluid, GasFluid> SEABORGIUM_VAPOR = GASID.register("seaborgium_vapor", () -> new GasFluid(ECElementGasTypes.SEABORGIUM_VAPOR_TYPE, ECElementItems.SEABORGIUM_VAPOR_BUCKET));
    /** 𬭛蒸气 */
    DeferredHolder<Fluid, GasFluid> BOHRIUM_VAPOR = GASID.register("bohrium_vapor", () -> new GasFluid(ECElementGasTypes.BOHRIUM_VAPOR_TYPE, ECElementItems.BOHRIUM_VAPOR_BUCKET));
    /** 𬭶蒸气 */
    DeferredHolder<Fluid, GasFluid> HASSIUM_VAPOR = GASID.register("hassium_vapor", () -> new GasFluid(ECElementGasTypes.HASSIUM_VAPOR_TYPE, ECElementItems.HASSIUM_VAPOR_BUCKET));
    /** 鿏蒸气 */
    DeferredHolder<Fluid, GasFluid> MEITNERIUM_VAPOR = GASID.register("meitnerium_vapor", () -> new GasFluid(ECElementGasTypes.MEITNERIUM_VAPOR_TYPE, ECElementItems.MEITNERIUM_VAPOR_BUCKET));
    /** 𫟼蒸气 */
    DeferredHolder<Fluid, GasFluid> DARMSTADTIUM_VAPOR = GASID.register("darmstadtium_vapor", () -> new GasFluid(ECElementGasTypes.DARMSTADTIUM_VAPOR_TYPE, ECElementItems.DARMSTADTIUM_VAPOR_BUCKET));
    /** 𬬭蒸气 */
    DeferredHolder<Fluid, GasFluid> ROENTGENIUM_VAPOR = GASID.register("roentgenium_vapor", () -> new GasFluid(ECElementGasTypes.ROENTGENIUM_VAPOR_TYPE, ECElementItems.ROENTGENIUM_VAPOR_BUCKET));
    /** 鿔蒸气 */
    DeferredHolder<Fluid, GasFluid> COPERNICIUM_VAPOR = GASID.register("copernicium_vapor", () -> new GasFluid(ECElementGasTypes.COPERNICIUM_VAPOR_TYPE, ECElementItems.COPERNICIUM_VAPOR_BUCKET));
    /** 鿭蒸气 */
    DeferredHolder<Fluid, GasFluid> NIHONIUM_VAPOR = GASID.register("nihonium_vapor", () -> new GasFluid(ECElementGasTypes.NIHONIUM_VAPOR_TYPE, ECElementItems.NIHONIUM_VAPOR_BUCKET));
    /** 𫓧蒸气 */
    DeferredHolder<Fluid, GasFluid> FLEROVIUM_VAPOR = GASID.register("flerovium_vapor", () -> new GasFluid(ECElementGasTypes.FLEROVIUM_VAPOR_TYPE, ECElementItems.FLEROVIUM_VAPOR_BUCKET));
    /** 镆蒸气 */
    DeferredHolder<Fluid, GasFluid> MOSCOVIUM_VAPOR = GASID.register("moscovium_vapor", () -> new GasFluid(ECElementGasTypes.MOSCOVIUM_VAPOR_TYPE, ECElementItems.MOSCOVIUM_VAPOR_BUCKET));
    /** 𫟷蒸气 */
    DeferredHolder<Fluid, GasFluid> LIVERMORIUM_VAPOR = GASID.register("livermorium_vapor", () -> new GasFluid(ECElementGasTypes.LIVERMORIUM_VAPOR_TYPE, ECElementItems.LIVERMORIUM_VAPOR_BUCKET));
    /** 鿬蒸气 */
    DeferredHolder<Fluid, GasFluid> TENNESSINE_VAPOR = GASID.register("tennessine_vapor", () -> new GasFluid(ECElementGasTypes.TENNESSINE_VAPOR_TYPE, ECElementItems.TENNESSINE_VAPOR_BUCKET));
    /** 鿫气 */
    DeferredHolder<Fluid, GasFluid> OGANESSON_GAS = GASID.register("oganesson_gas", () -> new GasFluid(ECElementGasTypes.OGANESSON_GAS_TYPE, ECElementItems.OGANESSON_GAS_BUCKET));
    /** 鑨蒸气 */
    DeferredHolder<Fluid, GasFluid> LONGIUM_VAPOR = GASID.register("longium_vapor", () -> new GasFluid(ECElementGasTypes.LONGIUM_VAPOR_TYPE, ECElementItems.LONGIUM_VAPOR_BUCKET));
    /** 镾蒸气 */
    DeferredHolder<Fluid, GasFluid> MYSTERIUM_VAPOR = GASID.register("mysterium_vapor", () -> new GasFluid(ECElementGasTypes.MYSTERIUM_VAPOR_TYPE, ECElementItems.MYSTERIUM_VAPOR_BUCKET));

    static void onRegisterGasType(RegisterClientExtensionsEvent e) {
        FluidTypesUtil.registerAll(e, ECElementGasTypes.GAS_TYPES);
    }

    static void register(IEventBus eventBus) {
        ECElementGasTypes.GAS_TYPES.register(eventBus);
        ECMaterialGases.GASID.register(eventBus);
        GASID.register(eventBus);
        ECIsotopeGases.GASID.register(eventBus);
        ECCompoundGases.GASID.register(eventBus);
    }
}