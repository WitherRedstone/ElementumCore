package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.chinaex123.elementum_core.init.ECElementFluids.registerFluid;

/** 材料液体 */
public interface ECMaterialFluids {
    DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 重氧水 */
    ECElementFluids.FluidHolder HEAVY_OXYGEN_WATER = registerFluid("heavy_oxygen_water", () -> ECMaterialItems.HEAVY_OXYGEN_WATER_BUCKET, () -> ECElementFluidBlocks.HEAVY_OXYGEN_WATER,
            ECElementFluidTypes.HEAVY_OXYGEN_WATER_TYPE, 100.0F, 4, 1, 10);
    /** 海水 */
    ECElementFluids.FluidHolder SEAWATER = registerFluid("seawater", () -> ECMaterialItems.SEAWATER_BUCKET, () -> ECElementFluidBlocks.SEAWATER,
            ECElementFluidTypes.SEAWATER_TYPE, 100.0F, 4, 1, 10);
    /** 盐水 */
    ECElementFluids.FluidHolder BRINE = registerFluid("brine", () -> ECMaterialItems.BRINE_BUCKET, () -> ECElementFluidBlocks.BRINE,
            ECElementFluidTypes.BRINE_TYPE, 100.0F, 4, 1, 10);
    /** 液化空气 */
    ECElementFluids.FluidHolder LIQUID_AIR = registerFluid("liquid_air", () -> ECMaterialItems.LIQUID_AIR_BUCKET, () -> ECElementFluidBlocks.LIQUID_AIR,
            ECElementFluidTypes.LIQUID_AIR_TYPE, 100.0F, 4, 1, 10);
    /** 核废料 */
    ECElementFluids.FluidHolder NUCLEAR_WASTE = registerFluid("nuclear_waste", () -> ECMaterialItems.NUCLEAR_WASTE_BUCKET, () -> ECElementFluidBlocks.NUCLEAR_WASTE,
            ECElementFluidTypes.NUCLEAR_WASTE_TYPE, 100.0F, 4, 1, 10);
    /** 石油 */
    ECElementFluids.FluidHolder PETROLEUM = registerFluid("petroleum", () -> ECMaterialItems.PETROLEUM_BUCKET, () -> ECElementFluidBlocks.PETROLEUM,
            ECElementFluidTypes.PETROLEUM_TYPE, 100.0F, 4, 1, 10);
    /** 液化石油气 */
    ECElementFluids.FluidHolder LIQUEFIED_PETROLEUM_GAS = registerFluid("liquefied_petroleum_gas", () -> ECMaterialItems.LIQUEFIED_PETROLEUM_GAS_BUCKET, () -> ECElementFluidBlocks.LIQUEFIED_PETROLEUM_GAS,
            ECElementFluidTypes.LIQUEFIED_PETROLEUM_GAS_TYPE, 100.0F, 4, 1, 10);
    /** 沥青 */
    ECElementFluids.FluidHolder ASPHALT = registerFluid("asphalt", () -> ECMaterialItems.ASPHALT_BUCKET, () -> ECElementFluidBlocks.ASPHALT,
            ECElementFluidTypes.ASPHALT_TYPE, 100.0F, 4, 1, 10);
    /** 液态乙烯 */
    ECElementFluids.FluidHolder LIQUID_ETHYLENE = registerFluid("liquid_ethylene", () -> ECMaterialItems.LIQUID_ETHYLENE_BUCKET, () -> ECElementFluidBlocks.LIQUID_ETHYLENE,
            ECElementFluidTypes.LIQUID_ETHYLENE_TYPE, 100.0F, 4, 1, 10);
    /** 二氯乙烷 */
    ECElementFluids.FluidHolder DICHLOROETHANE = registerFluid("dichloroethane", () -> ECMaterialItems.DICHLOROETHANE_BUCKET, () -> ECElementFluidBlocks.DICHLOROETHANE,
            ECElementFluidTypes.DICHLOROETHANE_TYPE, 100.0F, 4, 1, 10);
    /** 液氨 */
    ECElementFluids.FluidHolder LIQUEFIED_AMMONIA = registerFluid("liquefied_ammonia", () -> ECMaterialItems.LIQUEFIED_AMMONIA_BUCKET, () -> ECElementFluidBlocks.LIQUEFIED_AMMONIA,
            ECElementFluidTypes.LIQUEFIED_AMMONIA_TYPE, 100.0F, 4, 1, 10);
    /** 氨水 */
    ECElementFluids.FluidHolder AMMONIA_WATER = registerFluid("ammonia_water", () -> ECMaterialItems.AMMONIA_WATER_BUCKET, () -> ECElementFluidBlocks.AMMONIA_WATER,
            ECElementFluidTypes.AMMONIA_WATER_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸 */
    ECElementFluids.FluidHolder NITRIC_ACID = registerFluid("nitric_acid", () -> ECMaterialItems.NITRIC_ACID_BUCKET, () -> ECElementFluidBlocks.NITRIC_ACID,
            ECElementFluidTypes.NITRIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 稀硝酸 */
    ECElementFluids.FluidHolder DILUTE_NITRIC_ACID = registerFluid("dilute_nitric_acid", () -> ECMaterialItems.DILUTE_NITRIC_ACID_BUCKET, () -> ECElementFluidBlocks.DILUTE_NITRIC_ACID,
            ECElementFluidTypes.DILUTE_NITRIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 浓硝酸 */
    ECElementFluids.FluidHolder CONCENTRATED_NITRIC_ACID = registerFluid("concentrated_nitric_acid", () -> ECMaterialItems.CONCENTRATED_NITRIC_ACID_BUCKET, () -> ECElementFluidBlocks.CONCENTRATED_NITRIC_ACID,
            ECElementFluidTypes.CONCENTRATED_NITRIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 王水 */
    ECElementFluids.FluidHolder AQUA_REGIA = registerFluid("aqua_regia", () -> ECMaterialItems.AQUA_REGIA_BUCKET, () -> ECElementFluidBlocks.AQUA_REGIA,
            ECElementFluidTypes.AQUA_REGIA_TYPE, 100.0F, 4, 1, 10);
    /** 钨酸铵溶液 */
    ECElementFluids.FluidHolder AMMONIUM_TUNGSTATE_SOLUTION = registerFluid("ammonium_tungstate_solution", () -> ECMaterialItems.AMMONIUM_TUNGSTATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.AMMONIUM_TUNGSTATE_SOLUTION,
            ECElementFluidTypes.AMMONIUM_TUNGSTATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 液态尘垢杂质 */
    ECElementFluids.FluidHolder LIQUID_GRIME_IMPURITIES = registerFluid("liquid_grime_impurities", () -> ECMaterialItems.LIQUID_GRIME_IMPURITIES_BUCKET, () -> ECElementFluidBlocks.LIQUID_GRIME_IMPURITIES,
            ECElementFluidTypes.LIQUID_GRIME_IMPURITIES_TYPE, 100.0F, 4, 1, 10);

}
