package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.chinaex123.elementum_core.init.ECElementFluids.registerFluid;

/** 化合物液体 */
public interface ECCompoundFluids {
    DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 盐酸 */
    ECElementFluids.FluidHolder HYDROCHLORIC_ACID = registerFluid("hydrochloric_acid", () -> ECCompoundItems.HYDROCHLORIC_ACID_BUCKET, () -> ECElementFluidBlocks.HYDROCHLORIC_ACID,
            ECElementFluidTypes.HYDROCHLORIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 稀盐酸 */
    ECElementFluids.FluidHolder DILUTE_HYDROCHLORIC_ACID = registerFluid("dilute_hydrochloric_acid", () -> ECCompoundItems.DILUTE_HYDROCHLORIC_ACID_BUCKET, () -> ECElementFluidBlocks.DILUTE_HYDROCHLORIC_ACID,
            ECElementFluidTypes.DILUTE_HYDROCHLORIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 浓盐酸 */
    ECElementFluids.FluidHolder CONCENTRATED_HYDROCHLORIC_ACID = registerFluid("concentrated_hydrochloric_acid", () -> ECCompoundItems.CONCENTRATED_HYDROCHLORIC_ACID_BUCKET, () -> ECElementFluidBlocks.CONCENTRATED_HYDROCHLORIC_ACID,
            ECElementFluidTypes.CONCENTRATED_HYDROCHLORIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 过氧化氢 */
    ECElementFluids.FluidHolder HYDROGEN_PEROXIDE = registerFluid("hydrogen_peroxide", () -> ECCompoundItems.HYDROGEN_PEROXIDE_BUCKET, () -> ECElementFluidBlocks.HYDROGEN_PEROXIDE,
            ECElementFluidTypes.HYDROGEN_PEROXIDE_TYPE, 100.0F, 4, 1, 10);
    /** 硫酸锂溶液 */
    ECElementFluids.FluidHolder LITHIUM_SULFATE_SOLUTION = registerFluid("lithium_sulfate_solution", () -> ECCompoundItems.LITHIUM_SULFATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.LITHIUM_SULFATE_SOLUTION,
            ECElementFluidTypes.LITHIUM_SULFATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 碳酸锂溶液 */
    ECElementFluids.FluidHolder LITHIUM_CARBONATE_SOLUTION = registerFluid("lithium_carbonate_solution", () -> ECCompoundItems.LITHIUM_CARBONATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.LITHIUM_CARBONATE_SOLUTION,
            ECElementFluidTypes.LITHIUM_CARBONATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氯化锂溶液 */
    ECElementFluids.FluidHolder LITHIUM_CHLORIDE_SOLUTION = registerFluid("lithium_chloride_solution", () -> ECCompoundItems.LITHIUM_CHLORIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.LITHIUM_CHLORIDE_SOLUTION,
            ECElementFluidTypes.LITHIUM_CHLORIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 硼酸溶液 */
    ECElementFluids.FluidHolder BORIC_ACID_SOLUTION = registerFluid("boric_acid_solution", () -> ECCompoundItems.BORIC_ACID_SOLUTION_BUCKET, () -> ECElementFluidBlocks.BORIC_ACID_SOLUTION,
            ECElementFluidTypes.BORIC_ACID_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氢氟酸 */
    ECElementFluids.FluidHolder HYDROFLUORIC_ACID = registerFluid("hydrofluoric_acid", () -> ECCompoundItems.HYDROFLUORIC_ACID_BUCKET, () -> ECElementFluidBlocks.HYDROFLUORIC_ACID,
            ECElementFluidTypes.HYDROFLUORIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 液态纯碱 */
    ECElementFluids.FluidHolder SODIUM_CARBONATE_SOLUTION = registerFluid("sodium_carbonate_solution", () -> ECCompoundItems.SODIUM_CARBONATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SODIUM_CARBONATE_SOLUTION,
            ECElementFluidTypes.SODIUM_CARBONATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氢氧化钠溶液 */
    ECElementFluids.FluidHolder SODIUM_HYDROXIDE_SOLUTION = registerFluid("sodium_hydroxide_solution", () -> ECCompoundItems.SODIUM_HYDROXIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SODIUM_HYDROXIDE_SOLUTION,
            ECElementFluidTypes.SODIUM_HYDROXIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 饱和氯化钠 */
    ECElementFluids.FluidHolder SATURATED_SODIUM_CHLORIDE_SOLUTION = registerFluid("saturated_sodium_chloride_solution", () -> ECCompoundItems.SATURATED_SODIUM_CHLORIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SATURATED_SODIUM_CHLORIDE_SOLUTION,
            ECElementFluidTypes.SATURATED_SODIUM_CHLORIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 过氧化钠-氢氧化钠混合溶液 */
    ECElementFluids.FluidHolder SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION = registerFluid("sodium_peroxide-sodium_hydroxide_mixed_solution", () -> ECCompoundItems.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION,
            ECElementFluidTypes.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氯化镁溶液 */
    ECElementFluids.FluidHolder MAGNESIUM_CHLORIDE_SOLUTION = registerFluid("magnesium_chloride_solution", () -> ECCompoundItems.MAGNESIUM_CHLORIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.MAGNESIUM_CHLORIDE_SOLUTION,
            ECElementFluidTypes.MAGNESIUM_CHLORIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 液态白磷 */
    ECElementFluids.FluidHolder LIQUID_WHITE_PHOSPHORUS = registerFluid("liquid_white_phosphorus", () -> ECCompoundItems.LIQUID_WHITE_PHOSPHORUS_BUCKET, () -> ECElementFluidBlocks.LIQUID_WHITE_PHOSPHORUS,
            ECElementFluidTypes.LIQUID_WHITE_PHOSPHORUS_TYPE, 100.0F, 4, 1, 10);
    /** 硫酸 */
    ECElementFluids.FluidHolder SULFURIC_ACID = registerFluid("sulfuric_acid", () -> ECCompoundItems.SULFURIC_ACID_BUCKET, () -> ECElementFluidBlocks.SULFURIC_ACID,
            ECElementFluidTypes.SULFURIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 稀硫酸 */
    ECElementFluids.FluidHolder DILUTE_SULFURIC_ACID = registerFluid("dilute_sulfuric_acid", () -> ECCompoundItems.DILUTE_SULFURIC_ACID_BUCKET, () -> ECElementFluidBlocks.DILUTE_SULFURIC_ACID,
            ECElementFluidTypes.DILUTE_SULFURIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 浓硫酸 */
    ECElementFluids.FluidHolder CONCENTRATED_SULFURIC_ACID = registerFluid("concentrated_sulfuric_acid", () -> ECCompoundItems.CONCENTRATED_SULFURIC_ACID_BUCKET, () -> ECElementFluidBlocks.CONCENTRATED_SULFURIC_ACID,
            ECElementFluidTypes.CONCENTRATED_SULFURIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 二氧化硫 */
    ECElementFluids.FluidHolder SULFUR_DIOXIDE = registerFluid("sulfur_dioxide", () -> ECCompoundItems.SULFUR_DIOXIDE_BUCKET, () -> ECElementFluidBlocks.SULFUR_DIOXIDE,
            ECElementFluidTypes.SULFUR_DIOXIDE_TYPE, 100.0F, 4, 1, 10);
    /** 三氧化硫 */
    ECElementFluids.FluidHolder SULFUR_TRIOXIDE = registerFluid("sulfur_trioxide", () -> ECCompoundItems.SULFUR_TRIOXIDE_BUCKET, () -> ECElementFluidBlocks.SULFUR_TRIOXIDE,
            ECElementFluidTypes.SULFUR_TRIOXIDE_TYPE, 100.0F, 4, 1, 10);
    /** 氯化钾溶液 */
    ECElementFluids.FluidHolder POTASSIUM_CHLORIDE_SOLUTION = registerFluid("potassium_chloride_solution", () -> ECCompoundItems.POTASSIUM_CHLORIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.POTASSIUM_CHLORIDE_SOLUTION,
            ECElementFluidTypes.POTASSIUM_CHLORIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 四氯化钛溶液 */
    ECElementFluids.FluidHolder TITANIUM_TETRACHLORIDE_SOLUTION = registerFluid("titanium_tetrachloride_solution", () -> ECCompoundItems.TITANIUM_TETRACHLORIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.TITANIUM_TETRACHLORIDE_SOLUTION,
            ECElementFluidTypes.TITANIUM_TETRACHLORIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 铬酸钠溶液 */
    ECElementFluids.FluidHolder SODIUM_CHROMATE_SOLUTION = registerFluid("sodium_chromate_solution", () -> ECCompoundItems.SODIUM_CHROMATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SODIUM_CHROMATE_SOLUTION,
            ECElementFluidTypes.SODIUM_CHROMATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 硫酸锰溶液 */
    ECElementFluids.FluidHolder MANGANESE_SULFATE_SOLUTION = registerFluid("manganese_sulfate_solution", () -> ECCompoundItems.MANGANESE_SULFATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.MANGANESE_SULFATE_SOLUTION,
            ECElementFluidTypes.MANGANESE_SULFATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 硫酸钴溶液 */
    ECElementFluids.FluidHolder COBALTOUS_SULFATE_SOLUTION = registerFluid("cobaltous_sulfate_solution", () -> ECCompoundItems.COBALTOUS_SULFATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.COBALTOUS_SULFATE_SOLUTION,
            ECElementFluidTypes.COBALTOUS_SULFATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氢氧化镓溶液 */
    ECElementFluids.FluidHolder GALLIUM_HYDROXIDE_SOLUTION = registerFluid("gallium_hydroxide_solution", () -> ECCompoundItems.GALLIUM_HYDROXIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.GALLIUM_HYDROXIDE_SOLUTION,
            ECElementFluidTypes.GALLIUM_HYDROXIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 四氯化锗 */
    ECElementFluids.FluidHolder GERMANIUM_TETRACHLORIDE = registerFluid("germanium_tetrachloride", () -> ECCompoundItems.GERMANIUM_TETRACHLORIDE_BUCKET, () -> ECElementFluidBlocks.GERMANIUM_TETRACHLORIDE,
            ECElementFluidTypes.GERMANIUM_TETRACHLORIDE_TYPE, 100.0F, 4, 1, 10);
    /** 亚硒酸溶液 */
    ECElementFluids.FluidHolder SELENIOUS_ACID_SOLUTION = registerFluid("selenious_acid_solution", () -> ECCompoundItems.SELENIOUS_ACID_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SELENIOUS_ACID_SOLUTION,
            ECElementFluidTypes.SELENIOUS_ACID_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氢溴酸 */
    ECElementFluids.FluidHolder HYDROBROMIC_ACID = registerFluid("hydrobromic_acid", () -> ECCompoundItems.HYDROBROMIC_ACID_BUCKET, () -> ECElementFluidBlocks.HYDROBROMIC_ACID,
            ECElementFluidTypes.HYDROBROMIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 溴苯 */
    ECElementFluids.FluidHolder BROMOBENZENE = registerFluid("bromobenzene", () -> ECCompoundItems.BROMOBENZENE_BUCKET, () -> ECElementFluidBlocks.BROMOBENZENE,
            ECElementFluidTypes.BROMOBENZENE_TYPE, 100.0F, 4, 1, 10);
    /** 四氯化锆 */
    ECElementFluids.FluidHolder ZIRCONIUM_TETRACHLORIDE = registerFluid("zirconium_tetrachloride", () -> ECCompoundItems.ZIRCONIUM_TETRACHLORIDE_BUCKET, () -> ECElementFluidBlocks.ZIRCONIUM_TETRACHLORIDE,
            ECElementFluidTypes.ZIRCONIUM_TETRACHLORIDE_TYPE, 100.0F, 4, 1, 10);
    /** 氟氧铌酸 */
    ECElementFluids.FluidHolder FLUORONIOBIC_ACID = registerFluid("fluoroniobic_acid", () -> ECCompoundItems.FLUORONIOBIC_ACID_BUCKET, () -> ECElementFluidBlocks.FLUORONIOBIC_ACID,
            ECElementFluidTypes.FLUORONIOBIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 含铌溶液 */
    ECElementFluids.FluidHolder NIOBIUM_CONTAINING_SOLUTION = registerFluid("niobium-containing_solution", () -> ECCompoundItems.NIOBIUM_CONTAINING_SOLUTION_BUCKET, () -> ECElementFluidBlocks.NIOBIUM_CONTAINING_SOLUTION,
            ECElementFluidTypes.NIOBIUM_CONTAINING_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氯钯酸 */
    ECElementFluids.FluidHolder CHLOROPALLADIC_ACID = registerFluid("chloropalladic_acid", () -> ECCompoundItems.CHLOROPALLADIC_ACID_BUCKET, () -> ECElementFluidBlocks.CHLOROPALLADIC_ACID,
            ECElementFluidTypes.CHLOROPALLADIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 富镧有机相 */
    ECElementFluids.FluidHolder LANTHANUM_RICH_ORGANIC_PHASE = registerFluid("lanthanum-rich_organic_phase", () -> ECCompoundItems.LANTHANUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.LANTHANUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.LANTHANUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富铈有机相 */
    ECElementFluids.FluidHolder CERIUM_RICH_ORGANIC_PHASE = registerFluid("cerium-rich_organic_phase", () -> ECCompoundItems.CERIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.CERIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.CERIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富镨有机相 */
    ECElementFluids.FluidHolder PRASEODYMIUM_RICH_ORGANIC_PHASE = registerFluid("praseodymium-rich_organic_phase", () -> ECCompoundItems.PRASEODYMIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.PRASEODYMIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.PRASEODYMIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富钕有机相 */
    ECElementFluids.FluidHolder NEODYMIUM_RICH_ORGANIC_PHASE = registerFluid("neodymium-rich_organic_phase", () -> ECCompoundItems.NEODYMIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.NEODYMIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.NEODYMIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富钐有机相 */
    ECElementFluids.FluidHolder SAMARIUM_RICH_ORGANIC_PHASE = registerFluid("samarium-rich_organic_phase", () -> ECCompoundItems.SAMARIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.SAMARIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.SAMARIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富铕有机相 */
    ECElementFluids.FluidHolder EUROPIUM_RICH_ORGANIC_PHASE = registerFluid("europium-rich_organic_phase", () -> ECCompoundItems.EUROPIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.EUROPIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.EUROPIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富钆有机相 */
    ECElementFluids.FluidHolder GADOLINIUM_RICH_ORGANIC_PHASE = registerFluid("gadolinium-rich_organic_phase", () -> ECCompoundItems.GADOLINIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.GADOLINIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.GADOLINIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富铽有机相 */
    ECElementFluids.FluidHolder TERBIUM_RICH_ORGANIC_PHASE = registerFluid("terbium-rich_organic_phase", () -> ECCompoundItems.TERBIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.TERBIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.TERBIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富镝有机相 */
    ECElementFluids.FluidHolder DYSPROSIUM_RICH_ORGANIC_PHASE = registerFluid("dysprosium-rich_organic_phase", () -> ECCompoundItems.DYSPROSIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.DYSPROSIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.DYSPROSIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富钬有机相 */
    ECElementFluids.FluidHolder HOLMIUM_RICH_ORGANIC_PHASE = registerFluid("holmium-rich_organic_phase", () -> ECCompoundItems.HOLMIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.HOLMIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.HOLMIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富铒有机相 */
    ECElementFluids.FluidHolder ERBIUM_RICH_ORGANIC_PHASE = registerFluid("erbium-rich_organic_phase", () -> ECCompoundItems.ERBIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.ERBIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.ERBIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富铥有机相 */
    ECElementFluids.FluidHolder THULIUM_RICH_ORGANIC_PHASE = registerFluid("thulium-rich_organic_phase", () -> ECCompoundItems.THULIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.THULIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.THULIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富镱有机相 */
    ECElementFluids.FluidHolder YTTERBIUM_RICH_ORGANIC_PHASE = registerFluid("ytterbium-rich_organic_phase", () -> ECCompoundItems.YTTERBIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.YTTERBIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.YTTERBIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 富镥有机相 */
    ECElementFluids.FluidHolder LUTETIUM_RICH_ORGANIC_PHASE = registerFluid("lutetium-rich_organic_phase", () -> ECCompoundItems.LUTETIUM_RICH_ORGANIC_PHASE_BUCKET, () -> ECElementFluidBlocks.LUTETIUM_RICH_ORGANIC_PHASE,
            ECElementFluidTypes.LUTETIUM_RICH_ORGANIC_PHASE_TYPE, 100.0F, 4, 1, 10);
    /** 四氯化铪 */
    ECElementFluids.FluidHolder HAFNIUM_TETRACHLORIDE = registerFluid("hafnium_tetrachloride", () -> ECCompoundItems.HAFNIUM_TETRACHLORIDE_BUCKET, () -> ECElementFluidBlocks.HAFNIUM_TETRACHLORIDE,
            ECElementFluidTypes.HAFNIUM_TETRACHLORIDE_TYPE, 100.0F, 4, 1, 10);
    /** 氟氧钽酸 */
    ECElementFluids.FluidHolder FLUOROTANTALIC_ACID = registerFluid("fluorotantalic_acid", () -> ECCompoundItems.FLUOROTANTALIC_ACID_BUCKET, () -> ECElementFluidBlocks.FLUOROTANTALIC_ACID,
            ECElementFluidTypes.FLUOROTANTALIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 含钽溶液 */
    ECElementFluids.FluidHolder TANTALUM_CONTAINING_SOLUTION = registerFluid("tantalum-containing_solution", () -> ECCompoundItems.TANTALUM_CONTAINING_SOLUTION_BUCKET, () -> ECElementFluidBlocks.TANTALUM_CONTAINING_SOLUTION,
            ECElementFluidTypes.TANTALUM_CONTAINING_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 钨酸铵溶液 */
    ECElementFluids.FluidHolder AMMONIUM_TUNGSTATE_SOLUTION = registerFluid("ammonium_tungstate_solution", () -> ECCompoundItems.AMMONIUM_TUNGSTATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.AMMONIUM_TUNGSTATE_SOLUTION,
            ECElementFluidTypes.AMMONIUM_TUNGSTATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 氯铂酸 */
    ECElementFluids.FluidHolder CHLOROPLATINIC_ACID = registerFluid("chloroplatinic_acid", () -> ECCompoundItems.CHLOROPLATINIC_ACID_BUCKET, () -> ECElementFluidBlocks.CHLOROPLATINIC_ACID,
            ECElementFluidTypes.CHLOROPLATINIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 液态汞 */
    ECElementFluids.FluidHolder LIQUID_MERCURY = registerFluid("liquid_mercury", () -> ECCompoundItems.LIQUID_MERCURY_BUCKET, () -> ECElementFluidBlocks.LIQUID_MERCURY,
            ECElementFluidTypes.LIQUID_MERCURY_TYPE, 100.0F, 4, 1, 10);
    /** 硫酸铊溶液 */
    ECElementFluids.FluidHolder THALLIUM_SULFATE_SOLUTION = registerFluid("thallium_sulfate_solution", () -> ECCompoundItems.THALLIUM_SULFATE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.THALLIUM_SULFATE_SOLUTION,
            ECElementFluidTypes.THALLIUM_SULFATE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 砹化银溶液 */
    ECElementFluids.FluidHolder SILVER_ASTATIDE_SOLUTION = registerFluid("silver_astatide_solution", () -> ECCompoundItems.SILVER_ASTATIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.SILVER_ASTATIDE_SOLUTION,
            ECElementFluidTypes.SILVER_ASTATIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 溴化镭溶液 */
    ECElementFluids.FluidHolder RADIUM_BROMIDE_SOLUTION = registerFluid("radium_bromide_solution", () -> ECCompoundItems.RADIUM_BROMIDE_SOLUTION_BUCKET, () -> ECElementFluidBlocks.RADIUM_BROMIDE_SOLUTION,
            ECElementFluidTypes.RADIUM_BROMIDE_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 铀滤液 */
    ECElementFluids.FluidHolder URANIUM_FILTRATE = registerFluid("uranium_filtrate", () -> ECCompoundItems.URANIUM_FILTRATE_BUCKET, () -> ECElementFluidBlocks.URANIUM_FILTRATE,
            ECElementFluidTypes.URANIUM_FILTRATE_TYPE, 100.0F, 4, 1, 10);
    /** 铀-238溶液 */
    ECElementFluids.FluidHolder URANIUM_238_SOLUTION = registerFluid("uranium-238_solution", () -> ECCompoundItems.URANIUM_238_SOLUTION_BUCKET, () -> ECElementFluidBlocks.URANIUM_238_SOLUTION,
            ECElementFluidTypes.URANIUM_238_SOLUTION_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸锔 */
    ECElementFluids.FluidHolder CURIUM_NITRATE = registerFluid("curium_nitrate", () -> ECCompoundItems.CURIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.CURIUM_NITRATE,
            ECElementFluidTypes.CURIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸锫 */
    ECElementFluids.FluidHolder BERKELIUM_NITRATE = registerFluid("berkelium_nitrate", () -> ECCompoundItems.BERKELIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.BERKELIUM_NITRATE,
            ECElementFluidTypes.BERKELIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸锎 */
    ECElementFluids.FluidHolder CALIFORNIUM_NITRATE = registerFluid("californium_nitrate", () -> ECCompoundItems.CALIFORNIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.CALIFORNIUM_NITRATE,
            ECElementFluidTypes.CALIFORNIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸锿 */
    ECElementFluids.FluidHolder EINSTEINIUM_NITRATE = registerFluid("einsteinium_nitrate", () -> ECCompoundItems.EINSTEINIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.EINSTEINIUM_NITRATE,
            ECElementFluidTypes.EINSTEINIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸镄 */
    ECElementFluids.FluidHolder FERMIUM_NITRATE = registerFluid("fermium_nitrate", () -> ECCompoundItems.FERMIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.FERMIUM_NITRATE,
            ECElementFluidTypes.FERMIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸钔 */
    ECElementFluids.FluidHolder MENDELEVIUM_NITRATE = registerFluid("mendelevium_nitrate", () -> ECCompoundItems.MENDELEVIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.MENDELEVIUM_NITRATE,
            ECElementFluidTypes.MENDELEVIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸锘 */
    ECElementFluids.FluidHolder NOBELIUM_NITRATE = registerFluid("nobelium_nitrate", () -> ECCompoundItems.NOBELIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.NOBELIUM_NITRATE,
            ECElementFluidTypes.NOBELIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸铹 */
    ECElementFluids.FluidHolder LAWRENCIUM_NITRATE = registerFluid("lawrencium_nitrate", () -> ECCompoundItems.LAWRENCIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.LAWRENCIUM_NITRATE,
            ECElementFluidTypes.LAWRENCIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𬬻 */
    ECElementFluids.FluidHolder RUTHERFORDIUM_NITRATE = registerFluid("rutherfordium_nitrate", () -> ECCompoundItems.RUTHERFORDIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.RUTHERFORDIUM_NITRATE,
            ECElementFluidTypes.RUTHERFORDIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𬭊 */
    ECElementFluids.FluidHolder DUBNIUM_NITRATE = registerFluid("dubnium_nitrate", () -> ECCompoundItems.DUBNIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.DUBNIUM_NITRATE,
            ECElementFluidTypes.DUBNIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𬭳 */
    ECElementFluids.FluidHolder SEABORGIUM_NITRATE = registerFluid("seaborgium_nitrate", () -> ECCompoundItems.SEABORGIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.SEABORGIUM_NITRATE,
            ECElementFluidTypes.SEABORGIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𬭛 */
    ECElementFluids.FluidHolder BOHRIUM_NITRATE = registerFluid("bohrium_nitrate", () -> ECCompoundItems.BOHRIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.BOHRIUM_NITRATE,
            ECElementFluidTypes.BOHRIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𬭶 */
    ECElementFluids.FluidHolder HASSIUM_NITRATE = registerFluid("hassium_nitrate", () -> ECCompoundItems.HASSIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.HASSIUM_NITRATE,
            ECElementFluidTypes.HASSIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸鿏 */
    ECElementFluids.FluidHolder MEITNERIUM_NITRATE = registerFluid("meitnerium_nitrate", () -> ECCompoundItems.MEITNERIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.MEITNERIUM_NITRATE,
            ECElementFluidTypes.MEITNERIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𫟼 */
    ECElementFluids.FluidHolder DARMSTADTIUM_NITRATE = registerFluid("darmstadtium_nitrate", () -> ECCompoundItems.DARMSTADTIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.DARMSTADTIUM_NITRATE,
            ECElementFluidTypes.DARMSTADTIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𬬭 */
    ECElementFluids.FluidHolder ROENTGENIUM_NITRATE = registerFluid("roentgenium_nitrate", () -> ECCompoundItems.ROENTGENIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.ROENTGENIUM_NITRATE,
            ECElementFluidTypes.ROENTGENIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸鿔 */
    ECElementFluids.FluidHolder COPERNICIUM_NITRATE = registerFluid("copernicium_nitrate", () -> ECCompoundItems.COPERNICIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.COPERNICIUM_NITRATE,
            ECElementFluidTypes.COPERNICIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸鿭 */
    ECElementFluids.FluidHolder NIHONIUM_NITRATE = registerFluid("nihonium_nitrate", () -> ECCompoundItems.NIHONIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.NIHONIUM_NITRATE,
            ECElementFluidTypes.NIHONIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𫓧 */
    ECElementFluids.FluidHolder FLEROVIUM_NITRATE = registerFluid("flerovium_nitrate", () -> ECCompoundItems.FLEROVIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.FLEROVIUM_NITRATE,
            ECElementFluidTypes.FLEROVIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸镆 */
    ECElementFluids.FluidHolder MOSCOVIUM_NITRATE = registerFluid("moscovium_nitrate", () -> ECCompoundItems.MOSCOVIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.MOSCOVIUM_NITRATE,
            ECElementFluidTypes.MOSCOVIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸𫟷 */
    ECElementFluids.FluidHolder LIVERMORIUM_NITRATE = registerFluid("livermorium_nitrate", () -> ECCompoundItems.LIVERMORIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.LIVERMORIUM_NITRATE,
            ECElementFluidTypes.LIVERMORIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸鿬 */
    ECElementFluids.FluidHolder TENNESSINE_NITRATE = registerFluid("tennessine_nitrate", () -> ECCompoundItems.TENNESSINE_NITRATE_BUCKET, () -> ECElementFluidBlocks.TENNESSINE_NITRATE,
            ECElementFluidTypes.TENNESSINE_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸鿫 */
    ECElementFluids.FluidHolder OGANESSON_NITRATE = registerFluid("oganesson_nitrate", () -> ECCompoundItems.OGANESSON_NITRATE_BUCKET, () -> ECElementFluidBlocks.OGANESSON_NITRATE,
            ECElementFluidTypes.OGANESSON_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸鑨 */
    ECElementFluids.FluidHolder LONGIUM_NITRATE = registerFluid("longium_nitrate", () -> ECCompoundItems.LONGIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.LONGIUM_NITRATE,
            ECElementFluidTypes.LONGIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸镾 */
    ECElementFluids.FluidHolder MYSTERIUM_NITRATE = registerFluid("mysterium_nitrate", () -> ECCompoundItems.MYSTERIUM_NITRATE_BUCKET, () -> ECElementFluidBlocks.MYSTERIUM_NITRATE,
            ECElementFluidTypes.MYSTERIUM_NITRATE_TYPE, 100.0F, 4, 1, 10);
    /** 氨水 */
    ECElementFluids.FluidHolder LIQUEFIED_AMMONIA = registerFluid("liquefied_ammonia", () -> ECCompoundItems.LIQUEFIED_AMMONIA_BUCKET, () -> ECElementFluidBlocks.LIQUEFIED_AMMONIA,
            ECElementFluidTypes.LIQUEFIED_AMMONIA_TYPE, 100.0F, 4, 1, 10);
    /** 硝酸 */
    ECElementFluids.FluidHolder NITRIC_ACID = registerFluid("nitric_acid", () -> ECCompoundItems.NITRIC_ACID_BUCKET, () -> ECElementFluidBlocks.NITRIC_ACID,
            ECElementFluidTypes.NITRIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 稀硝酸 */
    ECElementFluids.FluidHolder DILUTE_NITRIC_ACID = registerFluid("dilute_nitric_acid", () -> ECCompoundItems.DILUTE_NITRIC_ACID_BUCKET, () -> ECElementFluidBlocks.DILUTE_NITRIC_ACID,
            ECElementFluidTypes.DILUTE_NITRIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 浓硝酸 */
    ECElementFluids.FluidHolder CONCENTRATED_NITRIC_ACID = registerFluid("concentrated_nitric_acid", () -> ECCompoundItems.CONCENTRATED_NITRIC_ACID_BUCKET, () -> ECElementFluidBlocks.CONCENTRATED_NITRIC_ACID,
            ECElementFluidTypes.CONCENTRATED_NITRIC_ACID_TYPE, 100.0F, 4, 1, 10);
    /** 王水 */
    ECElementFluids.FluidHolder AQUA_REGIA = registerFluid("aqua_regia", () -> ECCompoundItems.AQUA_REGIA_BUCKET, () -> ECElementFluidBlocks.AQUA_REGIA,
            ECElementFluidTypes.AQUA_REGIA_TYPE, 100.0F, 4, 1, 10);
    /** 环氧乙烷 */
    ECElementFluids.FluidHolder ETHYLENE_OXIDE = registerFluid("ethylene_oxide", () -> ECCompoundItems.ETHYLENE_OXIDE_BUCKET, () -> ECElementFluidBlocks.ETHYLENE_OXIDE,
            ECElementFluidTypes.ETHYLENE_OXIDE_TYPE, 100.0F, 4, 1, 10);
    /** 乙二醇 */
    ECElementFluids.FluidHolder ETHYLENE_GLYCOL = registerFluid("ethylene_glycol", () -> ECCompoundItems.ETHYLENE_GLYCOL_BUCKET, () -> ECElementFluidBlocks.ETHYLENE_GLYCOL,
            ECElementFluidTypes.ETHYLENE_GLYCOL_TYPE, 100.0F, 4, 1, 10);
    /** 酒精(100%) */
    ECElementFluids.FluidHolder ALCOHOL = registerFluid("alcohol", () -> ECCompoundItems.ALCOHOL_BUCKET, () -> ECElementFluidBlocks.ALCOHOL,
            ECElementFluidTypes.ALCOHOL_TYPE, 100.0F, 4, 1, 10);
    /** 酒精(95%) */
    ECElementFluids.FluidHolder ALCOHOL_95 = registerFluid("alcohol_95", () -> ECCompoundItems.ALCOHOL_95_BUCKET, () -> ECElementFluidBlocks.ALCOHOL_95,
            ECElementFluidTypes.ALCOHOL_95_TYPE, 100.0F, 4, 1, 10);
    /** 酒精(75%) */
    ECElementFluids.FluidHolder ALCOHOL_75 = registerFluid("alcohol_75", () -> ECCompoundItems.ALCOHOL_75_BUCKET, () -> ECElementFluidBlocks.ALCOHOL_75,
            ECElementFluidTypes.ALCOHOL_75_TYPE, 100.0F, 4, 1, 10);
    /** 甲苯 */
    ECElementFluids.FluidHolder METHYLBENZENE = registerFluid("methylbenzene", () -> ECCompoundItems.METHYLBENZENE_BUCKET, () -> ECElementFluidBlocks.METHYLBENZENE,
            ECElementFluidTypes.METHYLBENZENE_TYPE, 100.0F, 4, 1, 10);
    /** 二甲苯 */
    ECElementFluids.FluidHolder XYLENES = registerFluid("xylenes", () -> ECCompoundItems.XYLENES_BUCKET, () -> ECElementFluidBlocks.XYLENES,
            ECElementFluidTypes.XYLENES_TYPE, 100.0F, 4, 1, 10);
    /** 苯 */
    ECElementFluids.FluidHolder BENZENE = registerFluid("benzene", () -> ECCompoundItems.BENZENE_BUCKET, () -> ECElementFluidBlocks.BENZENE,
            ECElementFluidTypes.BENZENE_TYPE, 100.0F, 4, 1, 10);
    /** 苯乙烯 */
    ECElementFluids.FluidHolder STYRENE = registerFluid("styrene", () -> ECCompoundItems.STYRENE_BUCKET, () -> ECElementFluidBlocks.STYRENE,
            ECElementFluidTypes.STYRENE_TYPE, 100.0F, 4, 1, 10);
    /** 汽油 */
    ECElementFluids.FluidHolder GASOLINE = registerFluid("gasoline", () -> ECCompoundItems.GASOLINE_BUCKET, () -> ECElementFluidBlocks.GASOLINE,
            ECElementFluidTypes.GASOLINE_TYPE, 100.0F, 4, 1, 10);
    /** 石脑油(轻油) */
    ECElementFluids.FluidHolder NAPHTHA = registerFluid("naphtha", () -> ECCompoundItems.NAPHTHA_BUCKET, () -> ECElementFluidBlocks.NAPHTHA,
            ECElementFluidTypes.NAPHTHA_TYPE, 100.0F, 4, 1, 10);
    /** 煤油 */
    ECElementFluids.FluidHolder KEROSENE = registerFluid("kerosene", () -> ECCompoundItems.KEROSENE_BUCKET, () -> ECElementFluidBlocks.KEROSENE,
            ECElementFluidTypes.KEROSENE_TYPE, 100.0F, 4, 1, 10);
    /** 柴油 */
    ECElementFluids.FluidHolder DIESEL_OIL = registerFluid("diesel_oil", () -> ECCompoundItems.DIESEL_OIL_BUCKET, () -> ECElementFluidBlocks.DIESEL_OIL,
            ECElementFluidTypes.DIESEL_OIL_TYPE, 100.0F, 4, 1, 10);
    /** 重油 */
    ECElementFluids.FluidHolder HEAVY_FUEL_OIL = registerFluid("heavy_fuel_oil", () -> ECCompoundItems.HEAVY_FUEL_OIL_BUCKET, () -> ECElementFluidBlocks.HEAVY_FUEL_OIL,
            ECElementFluidTypes.HEAVY_FUEL_OIL_TYPE, 100.0F, 4, 1, 10);
    /** 润滑油 */
    ECElementFluids.FluidHolder LUBRICATING_OIL = registerFluid("lubricating_oil", () -> ECCompoundItems.LUBRICATING_OIL_BUCKET, () -> ECElementFluidBlocks.LUBRICATING_OIL,
            ECElementFluidTypes.LUBRICATING_OIL_TYPE, 100.0F, 4, 1, 10);
    /** 液化天然气 */
    ECElementFluids.FluidHolder LIQUEFIED_NATURAL_GAS = registerFluid("liquefied_natural_gas", () -> ECCompoundItems.LIQUEFIED_NATURAL_GAS_BUCKET, () -> ECElementFluidBlocks.LIQUEFIED_NATURAL_GAS,
            ECElementFluidTypes.LIQUEFIED_NATURAL_GAS_TYPE, 100.0F, 4, 1, 10);
    /** 萃取剂(t-BAMBP) */
    ECElementFluids.FluidHolder T_BAMBP = registerFluid("t_bambp", () -> ECCompoundItems.T_BAMBP_BUCKET, () -> ECElementFluidBlocks.T_BAMBP,
            ECElementFluidTypes.T_BAMBP_TYPE, 100.0F, 4, 1, 10);
    /** 蒸馏水 */
    ECElementFluids.FluidHolder DISTILLED_WATER = registerFluid("distilled_water", () -> ECCompoundItems.DISTILLED_WATER_BUCKET, () -> ECElementFluidBlocks.DISTILLED_WATER,
            ECElementFluidTypes.DISTILLED_WATER_TYPE, 100.0F, 4, 1, 10);
    /** 液态络合剂 */
    ECElementFluids.FluidHolder LIQUID_CHELATING_AGENT = registerFluid("liquid_chelating_agent", () -> ECCompoundItems.LIQUID_CHELATING_AGENT_BUCKET, () -> ECElementFluidBlocks.LIQUID_CHELATING_AGENT,
            ECElementFluidTypes.LIQUID_CHELATING_AGENT_TYPE, 100.0F, 4, 1, 10);
    /** 冷却液 */
    ECElementFluids.FluidHolder COOLANT = registerFluid("coolant", () -> ECCompoundItems.COOLANT_BUCKET, () -> ECElementFluidBlocks.COOLANT,
            ECElementFluidTypes.COOLANT_TYPE, 100.0F, 4, 1, 10);
    /** 苯甲醚 */
    ECElementFluids.FluidHolder ANISOLE = registerFluid("anisole", () -> ECCompoundItems.ANISOLE_BUCKET, () -> ECElementFluidBlocks.ANISOLE,
            ECElementFluidTypes.ANISOLE_TYPE, 100.0F, 4, 1, 10);
    /** 去离子水 */
    ECElementFluids.FluidHolder DEIONIZED_WATER = registerFluid("deionized_water", () -> ECCompoundItems.DEIONIZED_WATER_BUCKET, () -> ECElementFluidBlocks.DEIONIZED_WATER,
            ECElementFluidTypes.DEIONIZED_WATER_TYPE, 100.0F, 4, 1, 10);
    /** 甲基异丁基酮 */
    ECElementFluids.FluidHolder METHYL_ISOBUTYL_KETONE = registerFluid("methyl_isobutyl_ketone", () -> ECCompoundItems.METHYL_ISOBUTYL_KETONE_BUCKET, () -> ECElementFluidBlocks.METHYL_ISOBUTYL_KETONE,
            ECElementFluidTypes.METHYL_ISOBUTYL_KETONE_TYPE, 100.0F, 4, 1, 10);
    /** 丙酮 */
    ECElementFluids.FluidHolder ACETONE = registerFluid("acetone", () -> ECCompoundItems.ACETONE_BUCKET, () -> ECElementFluidBlocks.ACETONE,
            ECElementFluidTypes.ACETONE_TYPE, 100.0F, 4, 1, 10);
    /** 磷酸三丁酯 */
    ECElementFluids.FluidHolder TRIBUTYL_PHOSPHATE = registerFluid("tributyl_phosphate", () -> ECCompoundItems.TRIBUTYL_PHOSPHATE_BUCKET, () -> ECElementFluidBlocks.TRIBUTYL_PHOSPHATE,
            ECElementFluidTypes.TRIBUTYL_PHOSPHATE_TYPE, 100.0F, 4, 1, 10);
    /** 氯化稀土 */
    ECElementFluids.FluidHolder RARE_EARTH_CHLORIDE = registerFluid("rare_earth_chloride", () -> ECCompoundItems.RARE_EARTH_CHLORIDE_BUCKET, () -> ECElementFluidBlocks.RARE_EARTH_CHLORIDE,
            ECElementFluidTypes.RARE_EARTH_CHLORIDE_TYPE, 100.0F, 4, 1, 10);
    /** 乙基己基磷酸单-2-乙基己酯 */
    ECElementFluids.FluidHolder P507 = registerFluid("p507", () -> ECCompoundItems.P507_BUCKET, () -> ECElementFluidBlocks.P507,
            ECElementFluidTypes.P507_TYPE, 100.0F, 4, 1, 10);
    /** 高放废液 */
    ECElementFluids.FluidHolder HIGH_LEVEL_LIQUID_WASTE = registerFluid("high-level_liquid_waste", () -> ECCompoundItems.HIGH_LEVEL_LIQUID_WASTE_BUCKET, () -> ECElementFluidBlocks.HIGH_LEVEL_LIQUID_WASTE,
            ECElementFluidTypes.HIGH_LEVEL_LIQUID_WASTE_TYPE, 100.0F, 4, 1, 10);

}
