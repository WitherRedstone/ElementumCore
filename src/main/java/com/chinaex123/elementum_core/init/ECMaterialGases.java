package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.fluid.GasFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** 材料气体 */
public interface ECMaterialGases {
    DeferredRegister<Fluid> GASID = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 水蒸气 */
    DeferredHolder<Fluid, GasFluid> STEAM_GAS = GASID.register("steam", () -> new GasFluid(ECElementGasTypes.STEAM_GAS_TYPE, ECMaterialItems.STEAM_GAS_BUCKET));
    /** 乙醇 */
    DeferredHolder<Fluid, GasFluid> ETHANOL_GAS = GASID.register("ethanol", () -> new GasFluid(ECElementGasTypes.ETHANOL_GAS_TYPE, ECMaterialItems.ETHANOL_GAS_BUCKET));
    /** 氨气 */
    DeferredHolder<Fluid, GasFluid> AMMONIA_GAS = GASID.register("ammonia", () -> new GasFluid(ECElementGasTypes.AMMONIA_GAS_TYPE, ECMaterialItems.AMMONIA_GAS_BUCKET));
    /** 气态尘垢杂质 */
    DeferredHolder<Fluid, GasFluid> GRIME_IMPURITIES_GAS = GASID.register("grime_impurities_gas", () -> new GasFluid(ECElementGasTypes.GRIME_IMPURITIES_GAS_TYPE, ECMaterialItems.GRIME_IMPURITIES_GAS_BUCKET));

}
