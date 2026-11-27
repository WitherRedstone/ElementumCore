package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.util.ECColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.chinaex123.elementum_core.init.ECElementFluids.registerFluid;
import static com.chinaex123.elementum_core.init.ECElementFluids.registerFluidType;

/** 同位素流体 */
public interface ECIsotopeFluids {
    DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 液态锂-7 */
    ECElementFluids.FluidHolder LIQUID_LITHIUM_7 = registerFluid("liquid_lithium-7", () -> ECIsotopeItems.LIQUID_LITHIUM_7_BUCKET, () -> ECElementFluidBlocks.LIQUID_LITHIUM_7,
            ECElementFluidTypes.LIQUID_LITHIUM_7_TYPE, 100.0F, 4, 1, 10);
    /** 溴-79 */
    ECElementFluids.FluidHolder BROMINE_79 = registerFluid("bromine-79", () -> ECIsotopeItems.BROMINE_79_BUCKET, () -> ECElementFluidBlocks.BROMINE_79,
            ECElementFluidTypes.BROMINE_79_TYPE, 100.0F, 4, 1, 10);
    /** 液态锶-88 */
    ECElementFluids.FluidHolder LIQUID_STRONTIUM_88 = registerFluid("liquid_strontium-88", () -> ECIsotopeItems.STRONTIUM_88_BUCKET, () -> ECElementFluidBlocks.STRONTIUM_88,
            ECElementFluidTypes.LIQUID_STRONTIUM_88_TYPE, 100.0F, 4, 1, 10);
    /** 液态钼-98 */
    ECElementFluids.FluidHolder LIQUID_MOLYBDENUM_98 = registerFluid("liquid_molybdenum-98", () -> ECIsotopeItems.LIQUID_MOLYBDENUM_98_BUCKET, () -> ECElementFluidBlocks.LIQUID_MOLYBDENUM_98,
            ECElementFluidTypes.LIQUID_MOLYBDENUM_98_TYPE, 100.0F, 4, 1, 10);
    /** 液态钼-99 */
    ECElementFluids.FluidHolder LIQUID_MOLYBDENUM_99 = registerFluid("liquid_molybdenum-99", () -> ECIsotopeItems.LIQUID_MOLYBDENUM_99_BUCKET, () -> ECElementFluidBlocks.LIQUID_MOLYBDENUM_99,
            ECElementFluidTypes.LIQUID_MOLYBDENUM_99_TYPE, 100.0F, 4, 1, 10);
    /** 液态碲-129 */
    ECElementFluids.FluidHolder LIQUID_TELLURIUM_129 = registerFluid("liquid_tellurium-129", () -> ECIsotopeItems.LIQUID_TELLURIUM_129_BUCKET, () -> ECElementFluidBlocks.LIQUID_TELLURIUM_129,
            ECElementFluidTypes.LIQUID_TELLURIUM_129_TYPE, 100.0F, 4, 1, 10);
    /** 铯-137溶液 */
    ECElementFluids.FluidHolder CESIUM_137_SOLUTION = registerFluid("cesium-137_solution", () -> ECIsotopeItems.CESIUM_137_SOLUTION_BUCKET, () -> ECElementFluidBlocks.CESIUM_137_SOLUTION,
            ECElementFluidTypes.CESIUM_137_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 液态金-197 */
    ECElementFluids.FluidHolder LIQUID_GOLD_197 = registerFluid("liquid_gold-197", () -> ECIsotopeItems.LIQUID_GOLD_197_BUCKET, () -> ECElementFluidBlocks.LIQUID_GOLD_197,
            ECElementFluidTypes.LIQUID_GOLD_197_TYPE, 100.0F, 4, 1, 10);
    /** 汞-196 */
    ECElementFluids.FluidHolder HYDRARGYRUM_196 = registerFluid("hydrargyrum-196", () -> ECIsotopeItems.HYDRARGYRUM_196_BUCKET, () -> ECElementFluidBlocks.HYDRARGYRUM_196,
            ECElementFluidTypes.HYDRARGYRUM_196_TYPE, 100.0F, 4, 1, 10);
    /** 汞-197 */
    ECElementFluids.FluidHolder HYDRARGYRUM_197 = registerFluid("hydrargyrum-197", () -> ECIsotopeItems.HYDRARGYRUM_197_BUCKET, () -> ECElementFluidBlocks.HYDRARGYRUM_197,
            ECElementFluidTypes.HYDRARGYRUM_197_TYPE, 100.0F, 4, 1, 10);
    /** 汞-198 */
    ECElementFluids.FluidHolder HYDRARGYRUM_198 = registerFluid("hydrargyrum-198", () -> ECIsotopeItems.HYDRARGYRUM_198_BUCKET, () -> ECElementFluidBlocks.HYDRARGYRUM_198,
            ECElementFluidTypes.HYDRARGYRUM_198_TYPE, 100.0F, 4, 1, 10);
    /** 液态铅-208 */
    ECElementFluids.FluidHolder LIQUID_LEAD_208 = registerFluid("liquid_lead-208", () -> ECIsotopeItems.LIQUID_LEAD_208_BUCKET, () -> ECElementFluidBlocks.LIQUID_LEAD_208,
            ECElementFluidTypes.LIQUID_LEAD_208_TYPE, 100.0F, 4, 1, 10);
    /** 液态铋-209 */
    ECElementFluids.FluidHolder LIQUID_BISMUTH_209 = registerFluid("liquid_bismuth-209", () -> ECIsotopeItems.LIQUID_BISMUTH_209_BUCKET, () -> ECElementFluidBlocks.LIQUID_BISMUTH_209,
            ECElementFluidTypes.LIQUID_BISMUTH_209_TYPE, 100.0F, 4, 1, 10);
    /** 液态镭-226 */
    ECElementFluids.FluidHolder LIQUID_RADIUM_226 = registerFluid("liquid_radium-226", () -> ECIsotopeItems.LIQUID_RADIUM_226_BUCKET, () -> ECElementFluidBlocks.LIQUID_RADIUM_226,
            ECElementFluidTypes.LIQUID_RADIUM_226_TYPE, 100.0F, 4, 1, 10);
    /** 液态钍-230 */
    ECElementFluids.FluidHolder LIQUID_THORIUM_230 = registerFluid("liquid_thorium-230", () -> ECIsotopeItems.LIQUID_THORIUM_230_BUCKET, () -> ECElementFluidBlocks.LIQUID_THORIUM_230,
            ECElementFluidTypes.LIQUID_THORIUM_230_TYPE, 100.0F, 4, 1, 10);
    /** 液态铀-235 */
    ECElementFluids.FluidHolder LIQUID_URANIUM_235 = registerFluid("liquid_uranium-235", () -> ECIsotopeItems.LIQUID_URANIUM_235_BUCKET, () -> ECElementFluidBlocks.LIQUID_URANIUM_235,
            ECElementFluidTypes.LIQUID_URANIUM_235_TYPE, 100.0F, 4, 1, 10);
    /** 液态铀-238 */
    ECElementFluids.FluidHolder LIQUID_URANIUM_238 = registerFluid("liquid_uranium-238", () -> ECIsotopeItems.LIQUID_URANIUM_238_BUCKET, () -> ECElementFluidBlocks.LIQUID_URANIUM_238,
            ECElementFluidTypes.LIQUID_URANIUM_238_TYPE, 100.0F, 4, 1, 10);
    /** 液态钚-239 */
    ECElementFluids.FluidHolder LIQUID_PLUTONIUM_239 = registerFluid("liquid_plutonium-239", () -> ECIsotopeItems.LIQUID_PLUTONIUM_239_BUCKET, () -> ECElementFluidBlocks.LIQUID_PLUTONIUM_239,
            ECElementFluidTypes.LIQUID_PLUTONIUM_239_TYPE, 100.0F, 4, 1, 10);
    /** 液态钚-244 */
    ECElementFluids.FluidHolder LIQUID_PLUTONIUM_244 = registerFluid("liquid_plutonium-244", () -> ECIsotopeItems.LIQUID_PLUTONIUM_244_BUCKET, () -> ECElementFluidBlocks.LIQUID_PLUTONIUM_244,
            ECElementFluidTypes.LIQUID_PLUTONIUM_244_TYPE, 100.0F, 4, 1, 10);
    /** 液态镅-243 */
    ECElementFluids.FluidHolder LIQUID_AMERICIUM_243 = registerFluid("liquid_americium-243", () -> ECIsotopeItems.LIQUID_AMERICIUM_243_BUCKET, () -> ECElementFluidBlocks.LIQUID_AMERICIUM_243,
            ECElementFluidTypes.LIQUID_AMERICIUM_243_TYPE, 100.0F, 4, 1, 10);
    /** 液态锔-244 */
    ECElementFluids.FluidHolder LIQUID_CURIUM_244 = registerFluid("liquid_curium-244", () -> ECIsotopeItems.LIQUID_CURIUM_244_BUCKET, () -> ECElementFluidBlocks.LIQUID_CURIUM_244,
            ECElementFluidTypes.LIQUID_CURIUM_244_TYPE, 100.0F, 4, 1, 10);
    /** 液态锔-248 */
    ECElementFluids.FluidHolder LIQUID_CURIUM_248 = registerFluid("liquid_curium-248", () -> ECIsotopeItems.LIQUID_CURIUM_248_BUCKET, () -> ECElementFluidBlocks.LIQUID_CURIUM_248,
            ECElementFluidTypes.LIQUID_CURIUM_248_TYPE, 100.0F, 4, 1, 10);
    /** 液态锫-249 */
    ECElementFluids.FluidHolder LIQUID_BERKELIUM_249 = registerFluid("liquid_berkelium-249", () -> ECIsotopeItems.LIQUID_BERKELIUM_249_BUCKET, () -> ECElementFluidBlocks.LIQUID_BERKELIUM_249,
            ECElementFluidTypes.LIQUID_BERKELIUM_249_TYPE, 100.0F, 4, 1, 10);
    /** 液态锎-249 */
    ECElementFluids.FluidHolder LIQUID_CALIFORNIUM_249 = registerFluid("liquid_californium-249", () -> ECIsotopeItems.LIQUID_CALIFORNIUM_249_BUCKET, () -> ECElementFluidBlocks.LIQUID_CALIFORNIUM_249,
            ECElementFluidTypes.LIQUID_CALIFORNIUM_249_TYPE, 100.0F, 4, 1, 10);
    /** 液态锎-252 */
    ECElementFluids.FluidHolder LIQUID_CALIFORNIUM_252 = registerFluid("liquid_californium-252", () -> ECIsotopeItems.LIQUID_CALIFORNIUM_252_BUCKET, () -> ECElementFluidBlocks.LIQUID_CALIFORNIUM_252,
            ECElementFluidTypes.LIQUID_CALIFORNIUM_252_TYPE, 100.0F, 4, 1, 10);
    /** 液态锿-253 */
    ECElementFluids.FluidHolder LIQUID_EINSTEINIUM_253 = registerFluid("liquid_einsteinium-253", () -> ECIsotopeItems.LIQUID_EINSTEINIUM_253_BUCKET, () -> ECElementFluidBlocks.LIQUID_EINSTEINIUM_253,
            ECElementFluidTypes.LIQUID_EINSTEINIUM_253_TYPE, 100.0F, 4, 1, 10);
    /** 液态锿-254 */
    ECElementFluids.FluidHolder LIQUID_EINSTEINIUM_254 = registerFluid("liquid_einsteinium-254", () -> ECIsotopeItems.LIQUID_EINSTEINIUM_254_BUCKET, () -> ECElementFluidBlocks.LIQUID_EINSTEINIUM_254,
            ECElementFluidTypes.LIQUID_EINSTEINIUM_254_TYPE, 100.0F, 4, 1, 10);


    static void onRegisterFluidType(RegisterClientExtensionsEvent e) {
        registerFluidType(e, ECElementFluidTypes.LIQUID_LITHIUM_7_TYPE, ECColors.LIQUID_LITHIUM_7_FOG);
        registerFluidType(e, ECElementFluidTypes.BROMINE_79_TYPE, ECColors.BROMINE_79_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_STRONTIUM_88_TYPE, ECColors.LIQUID_STRONTIUM_88_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_MOLYBDENUM_98_TYPE, ECColors.LIQUID_MOLYBDENUM_98_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_TELLURIUM_129_TYPE, ECColors.LIQUID_TELLURIUM_129_FOG);
        registerFluidType(e, ECElementFluidTypes.CESIUM_137_SOLUTION_TYPE, ECColors.CESIUM_137_SOLUTION_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_GOLD_197_TYPE, ECColors.LIQUID_GOLD_197_FOG);
        registerFluidType(e, ECElementFluidTypes.HYDRARGYRUM_196_TYPE, ECColors.HYDRARGYRUM_196_FOG);
        registerFluidType(e, ECElementFluidTypes.HYDRARGYRUM_197_TYPE, ECColors.HYDRARGYRUM_197_FOG);
        registerFluidType(e, ECElementFluidTypes.HYDRARGYRUM_198_TYPE, ECColors.HYDRARGYRUM_198_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_LEAD_208_TYPE, ECColors.LIQUID_LEAD_208_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_BISMUTH_209_TYPE, ECColors.LIQUID_BISMUTH_209_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_RADIUM_226_TYPE, ECColors.LIQUID_RADIUM_226_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_THORIUM_230_TYPE, ECColors.LIQUID_THORIUM_230_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_URANIUM_235_TYPE, ECColors.LIQUID_URANIUM_235_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_URANIUM_238_TYPE, ECColors.LIQUID_URANIUM_238_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_PLUTONIUM_239_TYPE, ECColors.LIQUID_PLUTONIUM_239_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_PLUTONIUM_244_TYPE, ECColors.LIQUID_PLUTONIUM_244_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_AMERICIUM_243_TYPE, ECColors.LIQUID_AMERICIUM_243_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_CURIUM_244_TYPE, ECColors.LIQUID_CURIUM_244_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_CURIUM_248_TYPE, ECColors.LIQUID_CURIUM_248_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_BERKELIUM_249_TYPE, ECColors.LIQUID_BERKELIUM_249_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_CALIFORNIUM_249_TYPE, ECColors.LIQUID_CALIFORNIUM_249_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_CALIFORNIUM_252_TYPE, ECColors.LIQUID_CALIFORNIUM_252_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_EINSTEINIUM_253_TYPE, ECColors.LIQUID_EINSTEINIUM_253_FOG);
        registerFluidType(e, ECElementFluidTypes.LIQUID_EINSTEINIUM_254_TYPE, ECColors.LIQUID_EINSTEINIUM_254_FOG);

    }
}
