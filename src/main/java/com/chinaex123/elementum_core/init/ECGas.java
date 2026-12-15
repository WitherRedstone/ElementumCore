package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.api.gas.GasBuilder;
import com.chinaex123.elementum_core.util.ECColors;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

public final class ECGas {
    public static final ResourceKey<Registry<Gas>> GAS_REGISTRY_KEY = ResourceKey.createRegistryKey(ElementumCore.id("gas"));
    public static final DeferredRegister<Gas> GASES = DeferredRegister.create(GAS_REGISTRY_KEY, ElementumCore.MODID);

    /** 乙炔 */
    public static final DeferredHolder<Gas, Gas> ACETYLENE = register("acetylene");
    /** 锕蒸气 */
    public static final DeferredHolder<Gas, Gas> ACTINIUM_VAPOR = register("actinium_vapor");
    /** 铝蒸气 */
    public static final DeferredHolder<Gas, Gas> ALUMINUM_VAPOR = register("aluminum_vapor");
    /** 镅蒸气 */
    public static final DeferredHolder<Gas, Gas> AMERICIUM_VAPOR = register("americium_vapor");
    /** 氨气 */
    public static final DeferredHolder<Gas, Gas> AMMONIA = register("ammonia");
    /** 锑蒸气 */
    public static final DeferredHolder<Gas, Gas> ANTIMONY_VAPOR = register("antimony_vapor");
    /** 氩气 */
    public static final DeferredHolder<Gas, Gas> ARGON_GAS = register("argon_gas");
    /** 氩-40 气 */
    public static final DeferredHolder<Gas, Gas> ARGON_40_GAS = register("argon-40_gas");
    /** 三氧化二砷气 */
    public static final DeferredHolder<Gas, Gas> ARSENIC_TRIOXIDE_GAS = register("arsenic_trioxide_gas");
    /** 砷蒸气 */
    public static final DeferredHolder<Gas, Gas> ARSENIC_VAPOR = register("arsenic_vapor");
    /** 砹蒸气 */
    public static final DeferredHolder<Gas, Gas> ASTATINE_VAPOR = register("astatine_vapor");
    /** 钡蒸气 */
    public static final DeferredHolder<Gas, Gas> BARIUM_VAPOR = register("barium_vapor");
    /** 锫蒸气 */
    public static final DeferredHolder<Gas, Gas> BERKELIUM_VAPOR = register("berkelium_vapor");
    /** 铍蒸气 */
    public static final DeferredHolder<Gas, Gas> BERYLLIUM_VAPOR = register("beryllium_vapor");
    /** 铋蒸气 */
    public static final DeferredHolder<Gas, Gas> BISMUTH_VAPOR = register("bismuth_vapor");
    /** 𬭛蒸气 */
    public static final DeferredHolder<Gas, Gas> BOHRIUM_VAPOR = register("bohrium_vapor");
    /** 硼蒸气 */
    public static final DeferredHolder<Gas, Gas> BORON_VAPOR = register("boron_vapor");
    /** 溴蒸气 */
    public static final DeferredHolder<Gas, Gas> BROMINE_VAPOR = register("bromine_vapor");
    /** 丁烷 */
    public static final DeferredHolder<Gas, Gas> BUTANE = register("butane");
    /** 镉蒸气 */
    public static final DeferredHolder<Gas, Gas> CADMIUM_VAPOR = register("cadmium_vapor");
    /** 钙蒸气 */
    public static final DeferredHolder<Gas, Gas> CALCIUM_VAPOR = register("calcium_vapor");
    /** 锎蒸气 */
    public static final DeferredHolder<Gas, Gas> CALIFORNIUM_VAPOR = register("californium_vapor");
    /** 二氧化碳 */
    public static final DeferredHolder<Gas, Gas> CARBON_DIOXIDE = register("carbon_dioxide");
    /** 一氧化碳 */
    public static final DeferredHolder<Gas, Gas> CARBON_MONOXIDE = register("carbon_monoxide");
    /** 碳蒸气 */
    public static final DeferredHolder<Gas, Gas> CARBON_VAPOR = register("carbon_vapor");
    /** 铈蒸气 */
    public static final DeferredHolder<Gas, Gas> CERIUM_VAPOR = register("cerium_vapor");
    /** 铯气 */
    public static final DeferredHolder<Gas, Gas> CESIUM_GAS = register("cesium_gas");
    /** 铯蒸气 */
    public static final DeferredHolder<Gas, Gas> CESIUM_VAPOR = register("cesium_vapor");
    /** 氯气 */
    public static final DeferredHolder<Gas, Gas> CHLORINE_GAS = register("chlorine_gas");
    /** 铬蒸气 */
    public static final DeferredHolder<Gas, Gas> CHROMIUM_VAPOR = register("chromium_vapor");
    /** 钴蒸气 */
    public static final DeferredHolder<Gas, Gas> COBALT_VAPOR = register("cobalt_vapor");
    /** 鿔蒸气 */
    public static final DeferredHolder<Gas, Gas> COPERNICIUM_VAPOR = register("copernicium_vapor");
    /** 鿔-285 气 */
    public static final DeferredHolder<Gas, Gas> COPERNICIUM_285_GAS = register("copernicium-285_gas");
    /** 铜蒸气 */
    public static final DeferredHolder<Gas, Gas> COPPER_VAPOR = register("copper_vapor");
    /** 锔蒸气 */
    public static final DeferredHolder<Gas, Gas> CURIUM_VAPOR = register("curium_vapor");
    /** 𫟼蒸气 */
    public static final DeferredHolder<Gas, Gas> DARMSTADTIUM_VAPOR = register("darmstadtium_vapor");
    /** 氘氚燃料 */
    public static final DeferredHolder<Gas, Gas> D_T_FUEL = register("d-t_fuel");
    /** 𬭊蒸气 */
    public static final DeferredHolder<Gas, Gas> DUBNIUM_VAPOR = register("dubnium_vapor");
    /** 镝蒸气 */
    public static final DeferredHolder<Gas, Gas> DYSPROSIUM_VAPOR = register("dysprosium_vapor");
    /** 锿蒸气 */
    public static final DeferredHolder<Gas, Gas> EINSTEINIUM_VAPOR = register("einsteinium_vapor");
    /** 铒蒸气 */
    public static final DeferredHolder<Gas, Gas> ERBIUM_VAPOR = register("erbium_vapor");
    /** 乙烷 */
    public static final DeferredHolder<Gas, Gas> ETHANE = register("ethane");
    /** 乙醇气 */
    public static final DeferredHolder<Gas, Gas> ETHANOL = register("ethanol");
    /** 乙烯 */
    public static final DeferredHolder<Gas, Gas> ETHYLENE = register("ethylene");
    /** 环氧乙烷 */
    public static final DeferredHolder<Gas, Gas> ETHYLENE_OXIDE = register("ethylene_oxide");
    /** 铕气 */
    public static final DeferredHolder<Gas, Gas> EUROPIUM_GAS = register("europium_gas");
    /** 铕蒸气 */
    public static final DeferredHolder<Gas, Gas> EUROPIUM_VAPOR = register("europium_vapor");
    /** 镄蒸气 */
    public static final DeferredHolder<Gas, Gas> FERMIUM_VAPOR = register("fermium_vapor");
    /** 𫓧蒸气 */
    public static final DeferredHolder<Gas, Gas> FLEROVIUM_VAPOR = register("flerovium_vapor");
    /** 氟气 */
    public static final DeferredHolder<Gas, Gas> FLUORINE_GAS = register("fluorine_gas");
    /** 钫蒸气 */
    public static final DeferredHolder<Gas, Gas> FRANCIUM_VAPOR = register("francium_vapor");
    /** 钆蒸气 */
    public static final DeferredHolder<Gas, Gas> GADOLINIUM_VAPOR = register("gadolinium_vapor");
    /** 镓蒸气 */
    public static final DeferredHolder<Gas, Gas> GALLIUM_VAPOR = register("gallium_vapor");
    /** 锗蒸气 */
    public static final DeferredHolder<Gas, Gas> GERMANIUM_VAPOR = register("germanium_vapor");
    /** 金蒸气 */
    public static final DeferredHolder<Gas, Gas> GOLD_VAPOR = register("gold_vapor");
    /** 污垢杂质气 */
    public static final DeferredHolder<Gas, Gas> GRIME_IMPURITIES_GAS = register("grime_impurities_gas");
    /** 铪蒸气 */
    public static final DeferredHolder<Gas, Gas> HAFNIUM_VAPOR = register("hafnium_vapor");
    /** 𬭶蒸气 */
    public static final DeferredHolder<Gas, Gas> HASSIUM_VAPOR = register("hassium_vapor");
    /** 氦气 */
    public static final DeferredHolder<Gas, Gas> HELIUM_GAS = register("helium_gas");
    /** 氦-4 气 */
    public static final DeferredHolder<Gas, Gas> HELIUM_4_GAS = register("helium-4_gas");
    /** 钬蒸气 */
    public static final DeferredHolder<Gas, Gas> HOLMIUM_VAPOR = register("holmium_vapor");
    /** 氯化氢 */
    public static final DeferredHolder<Gas, Gas> HYDROGEN_CHLORIDE = register("hydrogen_chloride");
    /** 氟化氢 */
    public static final DeferredHolder<Gas, Gas> HYDROGEN_FLUORIDE = register("hydrogen_fluoride");
    /** 氢气 */
    public static final DeferredHolder<Gas, Gas> HYDROGEN_GAS = register("hydrogen_gas");
    /** 硫化氢 */
    public static final DeferredHolder<Gas, Gas> HYDROGEN_SULFIDE = register("hydrogen_sulfide");
    /** 氢-2 气 */
    public static final DeferredHolder<Gas, Gas> HYDROGEN_2_GAS = register("hydrogen-2_gas");
    /** 氢-3 气 */
    public static final DeferredHolder<Gas, Gas> HYDROGEN_3_GAS = register("hydrogen-3_gas");
    /** 铟蒸气 */
    public static final DeferredHolder<Gas, Gas> INDIUM_VAPOR = register("indium_vapor");
    /** 碘蒸气 */
    public static final DeferredHolder<Gas, Gas> IODINE_VAPOR = register("iodine_vapor");
    /** 铱蒸气 */
    public static final DeferredHolder<Gas, Gas> IRIDIUM_VAPOR = register("iridium_vapor");
    /** 铁蒸气 */
    public static final DeferredHolder<Gas, Gas> IRON_VAPOR = register("iron_vapor");
    /** 氪气 */
    public static final DeferredHolder<Gas, Gas> KRYPTON_GAS = register("krypton_gas");
    /** 氪-84 气 */
    public static final DeferredHolder<Gas, Gas> KRYPTON_84_GAS = register("krypton-84_gas");
    /** 镧蒸气 */
    public static final DeferredHolder<Gas, Gas> LANTHANUM_VAPOR = register("lanthanum_vapor");
    /** 铹蒸气 */
    public static final DeferredHolder<Gas, Gas> LAWRENCIUM_VAPOR = register("lawrencium_vapor");
    /** 铅蒸气 */
    public static final DeferredHolder<Gas, Gas> LEAD_VAPOR = register("lead_vapor");
    /** 锂蒸气 */
    public static final DeferredHolder<Gas, Gas> LITHIUM_VAPOR = register("lithium_vapor");
    /** 𫟷蒸气 */
    public static final DeferredHolder<Gas, Gas> LIVERMORIUM_VAPOR = register("livermorium_vapor");
    /** longium蒸气 */
    public static final DeferredHolder<Gas, Gas> LONGIUM_VAPOR = register("longium_vapor");
    /** 镥蒸气 */
    public static final DeferredHolder<Gas, Gas> LUTETIUM_VAPOR = register("lutetium_vapor");
    /** 镁蒸气 */
    public static final DeferredHolder<Gas, Gas> MAGNESIUM_VAPOR = register("magnesium_vapor");
    /** 锰蒸气 */
    public static final DeferredHolder<Gas, Gas> MANGANESE_VAPOR = register("manganese_vapor");
    /** 鿏蒸气 */
    public static final DeferredHolder<Gas, Gas> MEITNERIUM_VAPOR = register("meitnerium_vapor");
    /** 钔蒸气 */
    public static final DeferredHolder<Gas, Gas> MENDELEVIUM_VAPOR = register("mendelevium_vapor");
    /** 汞气 */
    public static final DeferredHolder<Gas, Gas> MERCURY_GAS = register("mercury_gas");
    /** 汞蒸气 */
    public static final DeferredHolder<Gas, Gas> MERCURY_VAPOR = register("mercury_vapor");
    /** 甲烷 */
    public static final DeferredHolder<Gas, Gas> METHANE = register("methane");
    /** 钼蒸气 */
    public static final DeferredHolder<Gas, Gas> MOLYBDENUM_VAPOR = register("molybdenum_vapor");
    /** 镆蒸气 */
    public static final DeferredHolder<Gas, Gas> MOSCOVIUM_VAPOR = register("moscovium_vapor");
    /** mysterium蒸气 */
    public static final DeferredHolder<Gas, Gas> MYSTERIUM_VAPOR = register("mysterium_vapor");
    /** natural气 */
    public static final DeferredHolder<Gas, Gas> NATURAL_GAS = register("natural_gas");
    /** 钕蒸气 */
    public static final DeferredHolder<Gas, Gas> NEODYMIUM_VAPOR = register("neodymium_vapor");
    /** 氖气 */
    public static final DeferredHolder<Gas, Gas> NEON_GAS = register("neon_gas");
    /** 氖-20 气 */
    public static final DeferredHolder<Gas, Gas> NEON_20_GAS = register("neon-20_gas");
    /** 镎蒸气 */
    public static final DeferredHolder<Gas, Gas> NEPTUNIUM_VAPOR = register("neptunium_vapor");
    /** 中子流 */
    public static final DeferredHolder<Gas, Gas> NEUTRON_FLUX = register("neutron_flux");
    /** 镍蒸气 */
    public static final DeferredHolder<Gas, Gas> NICKEL_VAPOR = register("nickel_vapor");
    /** 鿭蒸气 */
    public static final DeferredHolder<Gas, Gas> NIHONIUM_VAPOR = register("nihonium_vapor");
    /** 铌蒸气 */
    public static final DeferredHolder<Gas, Gas> NIOBIUM_VAPOR = register("niobium_vapor");
    /** 二氧化氮 */
    public static final DeferredHolder<Gas, Gas> NITROGEN_DIOXIDE = register("nitrogen_dioxide");
    /** 氮气 */
    public static final DeferredHolder<Gas, Gas> NITROGEN_GAS = register("nitrogen_gas");
    /** 一氧化氮 */
    public static final DeferredHolder<Gas, Gas> NITROGEN_MONOXIDE = register("nitrogen_monoxide");
    /** 氮-14 气 */
    public static final DeferredHolder<Gas, Gas> NITROGEN_14_GAS = register("nitrogen-14_gas");
    /** 氮-15 气 */
    public static final DeferredHolder<Gas, Gas> NITROGEN_15_GAS = register("nitrogen-15_gas");
    /** 锘蒸气 */
    public static final DeferredHolder<Gas, Gas> NOBELIUM_VAPOR = register("nobelium_vapor");
    /** 鿫气 */
    public static final DeferredHolder<Gas, Gas> OGANESSON_GAS = register("oganesson_gas");
    /** 鿫-294 气 */
    public static final DeferredHolder<Gas, Gas> OGANESSON_294_GAS = register("oganesson-294_gas");
    /** 锇蒸气 */
    public static final DeferredHolder<Gas, Gas> OSMIUM_VAPOR = register("osmium_vapor");
    /** 氧气 */
    public static final DeferredHolder<Gas, Gas> OXYGEN_GAS = register("oxygen_gas");
    /** 氧-18 气 */
    public static final DeferredHolder<Gas, Gas> OXYGEN_18_GAS = register("oxygen-18_gas");
    /** 钯蒸气 */
    public static final DeferredHolder<Gas, Gas> PALLADIUM_VAPOR = register("palladium_vapor");
    /** petroleum气 */
    public static final DeferredHolder<Gas, Gas> PETROLEUM_GAS = register("petroleum_gas");
    /** 磷蒸气 */
    public static final DeferredHolder<Gas, Gas> PHOSPHORUS_VAPOR = register("phosphorus_vapor");
    /** 铂蒸气 */
    public static final DeferredHolder<Gas, Gas> PLATINUM_VAPOR = register("platinum_vapor");
    /** 钚蒸气 */
    public static final DeferredHolder<Gas, Gas> PLUTONIUM_VAPOR = register("plutonium_vapor");
    /** 钋蒸气 */
    public static final DeferredHolder<Gas, Gas> POLONIUM_VAPOR = register("polonium_vapor");
    /** 钾蒸气 */
    public static final DeferredHolder<Gas, Gas> POTASSIUM_VAPOR = register("potassium_vapor");
    /** 镨蒸气 */
    public static final DeferredHolder<Gas, Gas> PRASEODYMIUM_VAPOR = register("praseodymium_vapor");
    /** 钷蒸气 */
    public static final DeferredHolder<Gas, Gas> PROMETHIUM_VAPOR = register("promethium_vapor");
    /** 丙烷 */
    public static final DeferredHolder<Gas, Gas> PROPANE = register("propane");
    /** 镤蒸气 */
    public static final DeferredHolder<Gas, Gas> PROTACTINIUM_VAPOR = register("protactinium_vapor");
    /** 镭蒸气 */
    public static final DeferredHolder<Gas, Gas> RADIUM_VAPOR = register("radium_vapor");
    /** 氡气 */
    public static final DeferredHolder<Gas, Gas> RADON_GAS = register("radon_gas");
    /** 氡-222 气 */
    public static final DeferredHolder<Gas, Gas> RADON_222_GAS = register("radon-222_gas");
    /** 铼蒸气 */
    public static final DeferredHolder<Gas, Gas> RHENIUM_VAPOR = register("rhenium_vapor");
    /** 铑蒸气 */
    public static final DeferredHolder<Gas, Gas> RHODIUM_VAPOR = register("rhodium_vapor");
    /** 𫟿蒸气 */
    public static final DeferredHolder<Gas, Gas> ROENTGENIUM_VAPOR = register("roentgenium_vapor");
    /** 铷气 */
    public static final DeferredHolder<Gas, Gas> RUBIDIUM_GAS = register("rubidium_gas");
    /** 铷蒸气 */
    public static final DeferredHolder<Gas, Gas> RUBIDIUM_VAPOR = register("rubidium_vapor");
    /** 钌蒸气 */
    public static final DeferredHolder<Gas, Gas> RUTHENIUM_VAPOR = register("ruthenium_vapor");
    /** 𬬻蒸气 */
    public static final DeferredHolder<Gas, Gas> RUTHERFORDIUM_VAPOR = register("rutherfordium_vapor");
    /** 钐蒸气 */
    public static final DeferredHolder<Gas, Gas> SAMARIUM_VAPOR = register("samarium_vapor");
    /** 钪蒸气 */
    public static final DeferredHolder<Gas, Gas> SCANDIUM_VAPOR = register("scandium_vapor");
    /** 𬭳蒸气 */
    public static final DeferredHolder<Gas, Gas> SEABORGIUM_VAPOR = register("seaborgium_vapor");
    /** 二氧化硒气 */
    public static final DeferredHolder<Gas, Gas> SELENIUM_DIOXIDE_GAS = register("selenium_dioxide_gas");
    /** 硒蒸气 */
    public static final DeferredHolder<Gas, Gas> SELENIUM_VAPOR = register("selenium_vapor");
    /** 硅蒸气 */
    public static final DeferredHolder<Gas, Gas> SILICON_VAPOR = register("silicon_vapor");
    /** 银蒸气 */
    public static final DeferredHolder<Gas, Gas> SILVER_VAPOR = register("silver_vapor");
    /** 钠蒸气 */
    public static final DeferredHolder<Gas, Gas> SODIUM_VAPOR = register("sodium_vapor");
    /** 蒸汽 */
    public static final DeferredHolder<Gas, Gas> STEAM = register("steam");
    /** 锶蒸气 */
    public static final DeferredHolder<Gas, Gas> STRONTIUM_VAPOR = register("strontium_vapor");
    /** 硫蒸气 */
    public static final DeferredHolder<Gas, Gas> SULFUR_VAPOR = register("sulfur_vapor");
    /** 钽蒸气 */
    public static final DeferredHolder<Gas, Gas> TANTALUM_VAPOR = register("tantalum_vapor");
    /** 锝蒸气 */
    public static final DeferredHolder<Gas, Gas> TECHNETIUM_VAPOR = register("technetium_vapor");
    /** 碲蒸气 */
    public static final DeferredHolder<Gas, Gas> TELLURIUM_VAPOR = register("tellurium_vapor");
    /** 鿬蒸气 */
    public static final DeferredHolder<Gas, Gas> TENNESSINE_VAPOR = register("tennessine_vapor");
    /** 铽蒸气 */
    public static final DeferredHolder<Gas, Gas> TERBIUM_VAPOR = register("terbium_vapor");
    /** 铊蒸气 */
    public static final DeferredHolder<Gas, Gas> THALLIUM_VAPOR = register("thallium_vapor");
    /** 钍蒸气 */
    public static final DeferredHolder<Gas, Gas> THORIUM_VAPOR = register("thorium_vapor");
    /** 铥蒸气 */
    public static final DeferredHolder<Gas, Gas> THULIUM_VAPOR = register("thulium_vapor");
    /** 锡蒸气 */
    public static final DeferredHolder<Gas, Gas> TIN_VAPOR = register("tin_vapor");
    /** 钛蒸气 */
    public static final DeferredHolder<Gas, Gas> TITANIUM_VAPOR = register("titanium_vapor");
    /** 钛-48 气 */
    public static final DeferredHolder<Gas, Gas> TITANIUM_48_GAS = register("titanium-48_gas");
    /** 钛-50 气 */
    public static final DeferredHolder<Gas, Gas> TITANIUM_50_GAS = register("titanium-50_gas");
    /** 钨蒸气 */
    public static final DeferredHolder<Gas, Gas> TUNGSTEN_VAPOR = register("tungsten_vapor");
    /** 铀蒸气 */
    public static final DeferredHolder<Gas, Gas> URANIUM_VAPOR = register("uranium_vapor");
    /** 钒蒸气 */
    public static final DeferredHolder<Gas, Gas> VANADIUM_VAPOR = register("vanadium_vapor");
    /** 水蒸气 */
    public static final DeferredHolder<Gas, Gas> WATER_VAPOR = register("water_vapor");
    /** 氙气 */
    public static final DeferredHolder<Gas, Gas> XENON_GAS = register("xenon_gas");
    /** 氙-132 气 */
    public static final DeferredHolder<Gas, Gas> XENON_132_GAS = register("xenon-132_gas");
    /** 镱蒸气 */
    public static final DeferredHolder<Gas, Gas> YTTERBIUM_VAPOR = register("ytterbium_vapor");
    /** 钇蒸气 */
    public static final DeferredHolder<Gas, Gas> YTTRIUM_VAPOR = register("yttrium_vapor");
    /** 锌蒸气 */
    public static final DeferredHolder<Gas, Gas> ZINC_VAPOR = register("zinc_vapor");
    /** 锆蒸气 */
    public static final DeferredHolder<Gas, Gas> ZIRCONIUM_VAPOR = register("zirconium_vapor");

    private static DeferredHolder<Gas, Gas> register(String name) {
        return GASES.register(name, () -> GasBuilder.create(name).tint(colorOf(name)).build());
    }

    private static int colorOf(String name) {
        ECColors.Fog fog = ECColors.FOGS.get(name);
        if (fog == null) {
            fog = ECColors.FOGS.get(name.endsWith("_gas") ? name : name + "_gas");
        }
        return fog == null ? 0xFFFFFF : fog.color();
    }

    public static void register(IEventBus eventBus) {
        GASES.register(eventBus);
    }

    public static void registerRegistry(NewRegistryEvent event) {
        event.create(new RegistryBuilder<Gas>(GAS_REGISTRY_KEY).sync(true));
    }
}