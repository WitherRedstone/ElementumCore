package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.fluid.GasFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


/** 化合物气体 */
public interface ECCompoundGases {
    DeferredRegister<Fluid> GASID = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 氯化氢 */
    DeferredHolder<Fluid, GasFluid> HYDROGEN_CHLORIDE_GAS = GASID.register("hydrogen_chloride", () -> new GasFluid(ECElementGasTypes.HYDROGEN_CHLORIDE_GAS_TYPE, ECCompoundItems.HYDROGEN_CHLORIDE_GAS_BUCKET));
    /** 甲烷 */
    DeferredHolder<Fluid, GasFluid> METHANE_GAS = GASID.register("methane", () -> new GasFluid(ECElementGasTypes.METHANE_GAS_TYPE, ECCompoundItems.METHANE_GAS_BUCKET));
    /** 乙烷 */
    DeferredHolder<Fluid, GasFluid> ETHANE_GAS = GASID.register("ethane", () -> new GasFluid(ECElementGasTypes.ETHANE_GAS_TYPE, ECCompoundItems.ETHANE_GAS_BUCKET));
    /** 乙烯 */
    DeferredHolder<Fluid, GasFluid> ETHYLENE_GAS = GASID.register("ethylene", () -> new GasFluid(ECElementGasTypes.ETHYLENE_GAS_TYPE, ECCompoundItems.ETHYLENE_GAS_BUCKET));
    /** 环氧乙烷 */
    DeferredHolder<Fluid, GasFluid> ETHYLENE_OXIDE_GAS = GASID.register("ethylene_oxide", () -> new GasFluid(ECElementGasTypes.ETHYLENE_OXIDE_GAS_TYPE, ECCompoundItems.ETHYLENE_OXIDE_GAS_BUCKET));
    /** 丙烷 */
    DeferredHolder<Fluid, GasFluid> PROPANE_GAS = GASID.register("propane", () -> new GasFluid(ECElementGasTypes.PROPANE_GAS_TYPE, ECCompoundItems.PROPANE_GAS_BUCKET));
    /** 丁烷 */
    DeferredHolder<Fluid, GasFluid> BUTANE_GAS = GASID.register("butane", () -> new GasFluid(ECElementGasTypes.BUTANE_GAS_TYPE, ECCompoundItems.BUTANE_GAS_BUCKET));
    /** 硫化氢 */
    DeferredHolder<Fluid, GasFluid> HYDROGEN_SULFIDE_GAS = GASID.register("hydrogen_sulfide", () -> new GasFluid(ECElementGasTypes.HYDROGEN_SULFIDE_GAS_TYPE, ECCompoundItems.HYDROGEN_SULFIDE_GAS_BUCKET));
    /** 乙炔 */
    DeferredHolder<Fluid, GasFluid> ACETYLENE_GAS = GASID.register("acetylene", () -> new GasFluid(ECElementGasTypes.ACETYLENE_GAS_TYPE, ECCompoundItems.ACETYLENE_GAS_BUCKET));
    /** 一氧化碳 */
    DeferredHolder<Fluid, GasFluid> CARBON_MONOXIDE_GAS = GASID.register("carbon_monoxide", () -> new GasFluid(ECElementGasTypes.CARBON_MONOXIDE_GAS_TYPE, ECCompoundItems.CARBON_MONOXIDE_GAS_BUCKET));
    /** 二氧化碳 */
    DeferredHolder<Fluid, GasFluid> CARBON_DIOXIDE_GAS = GASID.register("carbon_dioxide", () -> new GasFluid(ECElementGasTypes.CARBON_DIOXIDE_GAS_TYPE, ECCompoundItems.CARBON_DIOXIDE_GAS_BUCKET));
    /** 一氧化氮 */
    DeferredHolder<Fluid, GasFluid> NITROGEN_MONOXIDE_GAS = GASID.register("nitrogen_monoxide", () -> new GasFluid(ECElementGasTypes.NITROGEN_MONOXIDE_GAS_TYPE, ECCompoundItems.NITROGEN_MONOXIDE_GAS_BUCKET));
    /** 二氧化氮 */
    DeferredHolder<Fluid, GasFluid> NITROGEN_DIOXIDE_GAS = GASID.register("nitrogen_dioxide", () -> new GasFluid(ECElementGasTypes.NITROGEN_DIOXIDE_GAS_TYPE, ECCompoundItems.NITROGEN_DIOXIDE_GAS_BUCKET));
    /** 氟化氢 */
    DeferredHolder<Fluid, GasFluid> HYDROGEN_FLUORIDE_GAS = GASID.register("hydrogen_fluoride", () -> new GasFluid(ECElementGasTypes.HYDROGEN_FLUORIDE_GAS_TYPE, ECCompoundItems.HYDROGEN_FLUORIDE_GAS_BUCKET));
    /** 三氧化二砷 */
    DeferredHolder<Fluid, GasFluid> ARSENIC_TRIOXIDE_GAS = GASID.register("arsenic_trioxide_gas", () -> new GasFluid(ECElementGasTypes.ARSENIC_TRIOXIDE_GAS_TYPE, ECCompoundItems.ARSENIC_TRIOXIDE_GAS_BUCKET));
    /** 二氧化硒蒸气 */
    DeferredHolder<Fluid, GasFluid> SELENIUM_DIOXIDE_GAS = GASID.register("selenium_dioxide_gas", () -> new GasFluid(ECElementGasTypes.SELENIUM_DIOXIDE_GAS_TYPE, ECCompoundItems.SELENIUM_DIOXIDE_GAS_BUCKET));
    /** 铷蒸气 */
    DeferredHolder<Fluid, GasFluid> RUBIDIUM_GAS = GASID.register("rubidium_gas", () -> new GasFluid(ECElementGasTypes.RUBIDIUM_GAS_TYPE, ECCompoundItems.RUBIDIUM_GAS_BUCKET));
    /** 铯蒸汽 */
    DeferredHolder<Fluid, GasFluid> CESIUM_GAS = GASID.register("cesium_gas", () -> new GasFluid(ECElementGasTypes.CESIUM_GAS_TYPE, ECCompoundItems.CESIUM_GAS_BUCKET));
    /** 铕蒸汽 */
    DeferredHolder<Fluid, GasFluid> EUROPIUM_GAS = GASID.register("europium_gas", () -> new GasFluid(ECElementGasTypes.EUROPIUM_GAS_TYPE, ECCompoundItems.EUROPIUM_GAS_BUCKET));
    /** 汞蒸气 */
    DeferredHolder<Fluid, GasFluid> MERCURY_GAS = GASID.register("mercury_gas", () -> new GasFluid(ECElementGasTypes.MERCURY_GAS_TYPE, ECCompoundItems.MERCURY_GAS_BUCKET));
    /** 石油气 */
    DeferredHolder<Fluid, GasFluid> PETROLEUM_GAS = GASID.register("petroleum_gas", () -> new GasFluid(ECElementGasTypes.PETROLEUM_GAS_TYPE, ECCompoundItems.PETROLEUM_GAS_BUCKET));
    /** 天然气 */
    DeferredHolder<Fluid, GasFluid> NATURAL_GAS = GASID.register("natural_gas", () -> new GasFluid(ECElementGasTypes.NATURAL_GAS_TYPE, ECCompoundItems.NATURAL_GAS_BUCKET));
    /** D-T燃料 */
    DeferredHolder<Fluid, GasFluid> D_T_FUEL_GAS = GASID.register("d-t_fuel", () -> new GasFluid(ECElementGasTypes.D_T_FUEL_GAS_TYPE, ECCompoundItems.D_T_FUEL_GAS_BUCKET));
    /** 中子流 */
    DeferredHolder<Fluid, GasFluid> NEUTRON_FLUX_GAS = GASID.register("neutron_flux", () -> new GasFluid(ECElementGasTypes.NEUTRON_FLUX_GAS_TYPE, ECCompoundItems.NEUTRON_FLUX_GAS_BUCKET));


}
