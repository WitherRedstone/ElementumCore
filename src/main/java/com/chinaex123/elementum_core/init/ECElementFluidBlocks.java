package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.block.CoreLiquidBlock;
import com.chinaex123.elementum_core.block.LiquidNitrogenBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

/** 120个元素流体块 */
public interface ECElementFluidBlocks {
    /** 氢流体 */
    DeferredBlock<LiquidBlock> LIQUID_HYDROGEN = register("liquid_hydrogen", ECElementFluids.LIQUID_HYDROGEN.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.COLOR_LIGHT_BLUE);
    /** 氦流体 */
    DeferredBlock<LiquidBlock> LIQUID_HELIUM = register("liquid_helium", ECElementFluids.LIQUID_HELIUM.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 锂流体 */
    DeferredBlock<LiquidBlock> LIQUID_LITHIUM = register("liquid_lithium", ECElementFluids.LIQUID_LITHIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 铍流体 */
    DeferredBlock<LiquidBlock> LIQUID_BERYLLIUM = register("liquid_beryllium", ECElementFluids.LIQUID_BERYLLIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 硼流体 */
    DeferredBlock<LiquidBlock> LIQUID_BORON = register("liquid_boron", ECElementFluids.LIQUID_BORON.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_BLACK);
    /** 碳流体 */
    DeferredBlock<LiquidBlock> LIQUID_CARBON = register("liquid_carbon", ECElementFluids.LIQUID_CARBON.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_BLACK);
    /** 氮流体 */
    DeferredBlock<LiquidBlock> LIQUID_NITROGEN = ECElementBlocks.BLOCKS.registerBlock("liquid_nitrogen",
            props -> new LiquidNitrogenBlock(ECElementFluids.LIQUID_NITROGEN.source.get(), props),
            () -> BlockBehaviour.Properties.of()
                    .noLootTable().liquid().replaceable().noCollision().strength(100.0F).friction(0.95F)
                    .speedFactor(0.95F).jumpFactor(0.95F).mapColor(MapColor.COLOR_LIGHT_BLUE).sound(SoundType.EMPTY));
    /** 氧流体 */
    DeferredBlock<LiquidBlock> LIQUID_OXYGEN = register("liquid_oxygen", ECElementFluids.LIQUID_OXYGEN.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.COLOR_LIGHT_BLUE);
    /** 氟流体 */
    DeferredBlock<LiquidBlock> LIQUID_FLUORINE = register("liquid_fluorine", ECElementFluids.LIQUID_FLUORINE.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.COLOR_YELLOW);
    /** 氖流体 */
    DeferredBlock<LiquidBlock> LIQUID_NEON = register("liquid_neon", ECElementFluids.LIQUID_NEON.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 钠流体 */
    DeferredBlock<LiquidBlock> LIQUID_SODIUM = register("liquid_sodium", ECElementFluids.LIQUID_SODIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 镁流体 */
    DeferredBlock<LiquidBlock> LIQUID_MAGNESIUM = register("liquid_magnesium", ECElementFluids.LIQUID_MAGNESIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铝流体 */
    DeferredBlock<LiquidBlock> LIQUID_ALUMINUM = register("liquid_aluminum", ECElementFluids.LIQUID_ALUMINUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 硅流体 */
    DeferredBlock<LiquidBlock> LIQUID_SILICON = register("liquid_silicon", ECElementFluids.LIQUID_SILICON.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_GRAY);
    /** 磷流体 */
    DeferredBlock<LiquidBlock> LIQUID_PHOSPHORUS = register("liquid_phosphorus", ECElementFluids.LIQUID_PHOSPHORUS.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_YELLOW);
    /** 硫流体 */
    DeferredBlock<LiquidBlock> LIQUID_SULFUR = register("liquid_sulfur", ECElementFluids.LIQUID_SULFUR.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_YELLOW);
    /** 氯流体 */
    DeferredBlock<LiquidBlock> LIQUID_CHLORINE = register("liquid_chlorine", ECElementFluids.LIQUID_CHLORINE.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.COLOR_LIGHT_GREEN);
    /** 氩流体 */
    DeferredBlock<LiquidBlock> LIQUID_ARGON = register("liquid_argon", ECElementFluids.LIQUID_ARGON.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 钾流体 */
    DeferredBlock<LiquidBlock> LIQUID_POTASSIUM = register("liquid_potassium", ECElementFluids.LIQUID_POTASSIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 钙流体 */
    DeferredBlock<LiquidBlock> LIQUID_CALCIUM = register("liquid_calcium", ECElementFluids.LIQUID_CALCIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 钪流体 */
    DeferredBlock<LiquidBlock> LIQUID_SCANDIUM = register("liquid_scandium", ECElementFluids.LIQUID_SCANDIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钛流体 */
    DeferredBlock<LiquidBlock> LIQUID_TITANIUM = register("liquid_titanium", ECElementFluids.LIQUID_TITANIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钒流体 */
    DeferredBlock<LiquidBlock> LIQUID_VANADIUM = register("liquid_vanadium", ECElementFluids.LIQUID_VANADIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铬流体 */
    DeferredBlock<LiquidBlock> LIQUID_CHROMIUM = register("liquid_chromium", ECElementFluids.LIQUID_CHROMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锰流体 */
    DeferredBlock<LiquidBlock> LIQUID_MANGANESE = register("liquid_manganese", ECElementFluids.LIQUID_MANGANESE.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铁流体 */
    DeferredBlock<LiquidBlock> LIQUID_IRON = register("liquid_iron", ECElementFluids.LIQUID_IRON.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钴流体 */
    DeferredBlock<LiquidBlock> LIQUID_COBALT = register("liquid_cobalt", ECElementFluids.LIQUID_COBALT.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.COLOR_BLUE);
    /** 镍流体 */
    DeferredBlock<LiquidBlock> LIQUID_NICKEL = register("liquid_nickel", ECElementFluids.LIQUID_NICKEL.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铜流体 */
    DeferredBlock<LiquidBlock> LIQUID_COPPER = register("liquid_copper", ECElementFluids.LIQUID_COPPER.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.COLOR_ORANGE);
    /** 锌流体 */
    DeferredBlock<LiquidBlock> LIQUID_ZINC = register("liquid_zinc", ECElementFluids.LIQUID_ZINC.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镓流体 */
    DeferredBlock<LiquidBlock> LIQUID_GALLIUM = register("liquid_gallium", ECElementFluids.LIQUID_GALLIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 锗流体 */
    DeferredBlock<LiquidBlock> LIQUID_GERMANIUM = register("liquid_germanium", ECElementFluids.LIQUID_GERMANIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 砷流体 */
    DeferredBlock<LiquidBlock> LIQUID_ARSENIC = register("liquid_arsenic", ECElementFluids.LIQUID_ARSENIC.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_GRAY);
    /** 硒流体 */
    DeferredBlock<LiquidBlock> LIQUID_SELENIUM = register("liquid_selenium", ECElementFluids.LIQUID_SELENIUM.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_BLACK);
    /** 溴流体 */
    DeferredBlock<LiquidBlock> BROMINE = register("bromine", ECElementFluids.BROMINE.source, 100.0F, 0.80F, 0.75F, 0.80F, MapColor.COLOR_RED);
    /** 氪流体 */
    DeferredBlock<LiquidBlock> LIQUID_KRYPTON = register("liquid_krypton", ECElementFluids.LIQUID_KRYPTON.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 铷流体 */
    DeferredBlock<LiquidBlock> LIQUID_RUBIDIUM = register("liquid_rubidium", ECElementFluids.LIQUID_RUBIDIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 锶流体 */
    DeferredBlock<LiquidBlock> LIQUID_STRONTIUM = register("liquid_strontium", ECElementFluids.LIQUID_STRONTIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 钇流体 */
    DeferredBlock<LiquidBlock> LIQUID_YTTRIUM = register("liquid_yttrium", ECElementFluids.LIQUID_YTTRIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锆流体 */
    DeferredBlock<LiquidBlock> LIQUID_ZIRCONIUM = register("liquid_zirconium", ECElementFluids.LIQUID_ZIRCONIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铌流体 */
    DeferredBlock<LiquidBlock> LIQUID_NIOBIUM = register("liquid_niobium", ECElementFluids.LIQUID_NIOBIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钼流体 */
    DeferredBlock<LiquidBlock> LIQUID_MOLYBDENUM = register("liquid_molybdenum", ECElementFluids.LIQUID_MOLYBDENUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锝流体 */
    DeferredBlock<LiquidBlock> LIQUID_TECHNETIUM = register("liquid_technetium", ECElementFluids.LIQUID_TECHNETIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钌流体 */
    DeferredBlock<LiquidBlock> LIQUID_RUTHENIUM = register("liquid_ruthenium", ECElementFluids.LIQUID_RUTHENIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铑流体 */
    DeferredBlock<LiquidBlock> LIQUID_RHODIUM = register("liquid_rhodium", ECElementFluids.LIQUID_RHODIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钯流体 */
    DeferredBlock<LiquidBlock> LIQUID_PALLADIUM = register("liquid_palladium", ECElementFluids.LIQUID_PALLADIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 银流体 */
    DeferredBlock<LiquidBlock> LIQUID_SILVER = register("liquid_silver", ECElementFluids.LIQUID_SILVER.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镉流体 */
    DeferredBlock<LiquidBlock> LIQUID_CADMIUM = register("liquid_cadmium", ECElementFluids.LIQUID_CADMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铟流体 */
    DeferredBlock<LiquidBlock> LIQUID_INDIUM = register("liquid_indium", ECElementFluids.LIQUID_INDIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 锡流体 */
    DeferredBlock<LiquidBlock> LIQUID_TIN = register("liquid_tin", ECElementFluids.LIQUID_TIN.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 锑流体 */
    DeferredBlock<LiquidBlock> LIQUID_ANTIMONY = register("liquid_antimony", ECElementFluids.LIQUID_ANTIMONY.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 碲流体 */
    DeferredBlock<LiquidBlock> LIQUID_TELLURIUM = register("liquid_tellurium", ECElementFluids.LIQUID_TELLURIUM.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_GRAY);
    /** 碘流体 */
    DeferredBlock<LiquidBlock> LIQUID_IODINE = register("liquid_iodine", ECElementFluids.LIQUID_IODINE.source, 100.0F, 0.80F, 0.75F, 0.80F, MapColor.COLOR_PURPLE);
    /** 氙流体 */
    DeferredBlock<LiquidBlock> LIQUID_XENON = register("liquid_xenon", ECElementFluids.LIQUID_XENON.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 铯流体 */
    DeferredBlock<LiquidBlock> LIQUID_CESIUM = register("liquid_cesium", ECElementFluids.LIQUID_CESIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 钡流体 */
    DeferredBlock<LiquidBlock> LIQUID_BARIUM = register("liquid_barium", ECElementFluids.LIQUID_BARIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 镧流体 */
    DeferredBlock<LiquidBlock> LIQUID_LANTHANUM = register("liquid_lanthanum", ECElementFluids.LIQUID_LANTHANUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铈流体 */
    DeferredBlock<LiquidBlock> LIQUID_CERIUM = register("liquid_cerium", ECElementFluids.LIQUID_CERIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镨流体 */
    DeferredBlock<LiquidBlock> LIQUID_PRASEODYMIUM = register("liquid_praseodymium", ECElementFluids.LIQUID_PRASEODYMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钕流体 */
    DeferredBlock<LiquidBlock> LIQUID_NEODYMIUM = register("liquid_neodymium", ECElementFluids.LIQUID_NEODYMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钷流体 */
    DeferredBlock<LiquidBlock> LIQUID_PROMETHIUM = register("liquid_promethium", ECElementFluids.LIQUID_PROMETHIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钐流体 */
    DeferredBlock<LiquidBlock> LIQUID_SAMARIUM = register("liquid_samarium", ECElementFluids.LIQUID_SAMARIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铕流体 */
    DeferredBlock<LiquidBlock> LIQUID_EUROPIUM = register("liquid_europium", ECElementFluids.LIQUID_EUROPIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钆流体 */
    DeferredBlock<LiquidBlock> LIQUID_GADOLINIUM = register("liquid_gadolinium", ECElementFluids.LIQUID_GADOLINIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铽流体 */
    DeferredBlock<LiquidBlock> LIQUID_TERBIUM = register("liquid_terbium", ECElementFluids.LIQUID_TERBIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镝流体 */
    DeferredBlock<LiquidBlock> LIQUID_DYSPROSIUM = register("liquid_dysprosium", ECElementFluids.LIQUID_DYSPROSIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钬流体 */
    DeferredBlock<LiquidBlock> LIQUID_HOLMIUM = register("liquid_holmium", ECElementFluids.LIQUID_HOLMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铒流体 */
    DeferredBlock<LiquidBlock> LIQUID_ERBIUM = register("liquid_erbium", ECElementFluids.LIQUID_ERBIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铥流体 */
    DeferredBlock<LiquidBlock> LIQUID_THULIUM = register("liquid_thulium", ECElementFluids.LIQUID_THULIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镱流体 */
    DeferredBlock<LiquidBlock> LIQUID_YTTERBIUM = register("liquid_ytterbium", ECElementFluids.LIQUID_YTTERBIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镥流体 */
    DeferredBlock<LiquidBlock> LIQUID_LUTETIUM = register("liquid_lutetium", ECElementFluids.LIQUID_LUTETIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铪流体 */
    DeferredBlock<LiquidBlock> LIQUID_HAFNIUM = register("liquid_hafnium", ECElementFluids.LIQUID_HAFNIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钽流体 */
    DeferredBlock<LiquidBlock> LIQUID_TANTALUM = register("liquid_tantalum", ECElementFluids.LIQUID_TANTALUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钨流体 */
    DeferredBlock<LiquidBlock> LIQUID_TUNGSTEN = register("liquid_tungsten", ECElementFluids.LIQUID_TUNGSTEN.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铼流体 */
    DeferredBlock<LiquidBlock> LIQUID_RHENIUM = register("liquid_rhenium", ECElementFluids.LIQUID_RHENIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锇流体 */
    DeferredBlock<LiquidBlock> LIQUID_OSMIUM = register("liquid_osmium", ECElementFluids.LIQUID_OSMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铱流体 */
    DeferredBlock<LiquidBlock> LIQUID_IRIDIUM = register("liquid_iridium", ECElementFluids.LIQUID_IRIDIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铂流体 */
    DeferredBlock<LiquidBlock> LIQUID_PLATINUM = register("liquid_platinum", ECElementFluids.LIQUID_PLATINUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 金流体 */
    DeferredBlock<LiquidBlock> LIQUID_GOLD = register("liquid_gold", ECElementFluids.LIQUID_GOLD.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.GOLD);
    /** 汞流体 */
    DeferredBlock<LiquidBlock> MERCURY = register("mercury", ECElementFluids.MERCURY.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 铊流体 */
    DeferredBlock<LiquidBlock> LIQUID_THALLIUM = register("liquid_thallium", ECElementFluids.LIQUID_THALLIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铅流体 */
    DeferredBlock<LiquidBlock> LIQUID_LEAD = register("liquid_lead", ECElementFluids.LIQUID_LEAD.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.COLOR_LIGHT_GRAY);
    /** 铋流体 */
    DeferredBlock<LiquidBlock> LIQUID_BISMUTH = register("liquid_bismuth", ECElementFluids.LIQUID_BISMUTH.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钋流体 */
    DeferredBlock<LiquidBlock> LIQUID_POLONIUM = register("liquid_polonium", ECElementFluids.LIQUID_POLONIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 砹流体 */
    DeferredBlock<LiquidBlock> LIQUID_ASTATINE = register("liquid_astatine", ECElementFluids.LIQUID_ASTATINE.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_BLACK);
    /** 氡流体 */
    DeferredBlock<LiquidBlock> LIQUID_RADON = register("liquid_radon", ECElementFluids.LIQUID_RADON.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 钫流体 */
    DeferredBlock<LiquidBlock> LIQUID_FRANCIUM = register("liquid_francium", ECElementFluids.LIQUID_FRANCIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 镭流体 */
    DeferredBlock<LiquidBlock> LIQUID_RADIUM = register("liquid_radium", ECElementFluids.LIQUID_RADIUM.source, 100.0F, 0.85F, 0.80F, 0.85F, MapColor.METAL);
    /** 锕流体 */
    DeferredBlock<LiquidBlock> LIQUID_ACTINIUM = register("liquid_actinium", ECElementFluids.LIQUID_ACTINIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钍流体 */
    DeferredBlock<LiquidBlock> LIQUID_THORIUM = register("liquid_thorium", ECElementFluids.LIQUID_THORIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镤流体 */
    DeferredBlock<LiquidBlock> LIQUID_PROTACTINIUM = register("liquid_protactinium", ECElementFluids.LIQUID_PROTACTINIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铀流体 */
    DeferredBlock<LiquidBlock> LIQUID_URANIUM = register("liquid_uranium", ECElementFluids.LIQUID_URANIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镎流体 */
    DeferredBlock<LiquidBlock> LIQUID_NEPTUNIUM = register("liquid_neptunium", ECElementFluids.LIQUID_NEPTUNIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钚流体 */
    DeferredBlock<LiquidBlock> LIQUID_PLUTONIUM = register("liquid_plutonium", ECElementFluids.LIQUID_PLUTONIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镅流体 */
    DeferredBlock<LiquidBlock> LIQUID_AMERICIUM = register("liquid_americium", ECElementFluids.LIQUID_AMERICIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锔流体 */
    DeferredBlock<LiquidBlock> LIQUID_CURIUM = register("liquid_curium", ECElementFluids.LIQUID_CURIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锫流体 */
    DeferredBlock<LiquidBlock> LIQUID_BERKELIUM = register("liquid_berkelium", ECElementFluids.LIQUID_BERKELIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锎流体 */
    DeferredBlock<LiquidBlock> LIQUID_CALIFORNIUM = register("liquid_californium", ECElementFluids.LIQUID_CALIFORNIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锿流体 */
    DeferredBlock<LiquidBlock> LIQUID_EINSTEINIUM = register("liquid_einsteinium", ECElementFluids.LIQUID_EINSTEINIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镄流体 */
    DeferredBlock<LiquidBlock> LIQUID_FERMIUM = register("liquid_fermium", ECElementFluids.LIQUID_FERMIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钔流体 */
    DeferredBlock<LiquidBlock> LIQUID_MENDELEVIUM = register("liquid_mendelevium", ECElementFluids.LIQUID_MENDELEVIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 锘流体 */
    DeferredBlock<LiquidBlock> LIQUID_NOBELIUM = register("liquid_nobelium", ECElementFluids.LIQUID_NOBELIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 铹流体 */
    DeferredBlock<LiquidBlock> LIQUID_LAWRENCIUM = register("liquid_lawrencium", ECElementFluids.LIQUID_LAWRENCIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𬬻流体 */
    DeferredBlock<LiquidBlock> LIQUID_RUTHERFORDIUM = register("liquid_rutherfordium", ECElementFluids.LIQUID_RUTHERFORDIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𬭊流体 */
    DeferredBlock<LiquidBlock> LIQUID_DUBNIUM = register("liquid_dubnium", ECElementFluids.LIQUID_DUBNIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𬭳流体 */
    DeferredBlock<LiquidBlock> LIQUID_SEABORGIUM = register("liquid_seaborgium", ECElementFluids.LIQUID_SEABORGIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𬭛流体 */
    DeferredBlock<LiquidBlock> LIQUID_BOHRIUM = register("liquid_bohrium", ECElementFluids.LIQUID_BOHRIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𬭶流体 */
    DeferredBlock<LiquidBlock> LIQUID_HASSIUM = register("liquid_hassium", ECElementFluids.LIQUID_HASSIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 鿏流体 */
    DeferredBlock<LiquidBlock> LIQUID_MEITNERIUM = register("liquid_meitnerium", ECElementFluids.LIQUID_MEITNERIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𫟼流体 */
    DeferredBlock<LiquidBlock> LIQUID_DARMSTADTIUM = register("liquid_darmstadtium", ECElementFluids.LIQUID_DARMSTADTIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 𬬭流体 */
    DeferredBlock<LiquidBlock> LIQUID_ROENTGENIUM = register("liquid_roentgenium", ECElementFluids.LIQUID_ROENTGENIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 鿔流体 */
    DeferredBlock<LiquidBlock> LIQUID_COPERNICIUM = register("liquid_copernicium", ECElementFluids.LIQUID_COPERNICIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 鉨流体 */
    DeferredBlock<LiquidBlock> LIQUID_NIHONIUM = register("liquid_nihonium", ECElementFluids.LIQUID_NIHONIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 鉨流体 */
    DeferredBlock<LiquidBlock> LIQUID_FLEROVIUM = register("liquid_flerovium", ECElementFluids.LIQUID_FLEROVIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钅莫流体 */
    DeferredBlock<LiquidBlock> LIQUID_MOSCOVIUM = register("liquid_moscovium", ECElementFluids.LIQUID_MOSCOVIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 钅立流体 */
    DeferredBlock<LiquidBlock> LIQUID_LIVERMORIUM = register("liquid_livermorium", ECElementFluids.LIQUID_LIVERMORIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 鿬流体 */
    DeferredBlock<LiquidBlock> LIQUID_TENNESSINE = register("liquid_tennessine", ECElementFluids.LIQUID_TENNESSINE.source, 100.0F, 0.65F, 0.45F, 0.55F, MapColor.COLOR_BLACK);
    /** 鿫流体 */
    DeferredBlock<LiquidBlock> LIQUID_OGANESSON = register("liquid_oganesson", ECElementFluids.LIQUID_OGANESSON.source, 100.0F, 0.95F, 0.95F, 0.95F, MapColor.SNOW);
    /** 鑨流体 */
    DeferredBlock<LiquidBlock> LIQUID_LONGIUM = register("liquid_longium", ECElementFluids.LIQUID_LONGIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.METAL);
    /** 镾流体 */
    DeferredBlock<LiquidBlock> LIQUID_MYSTERIUM = register("liquid_mysterium", ECElementFluids.LIQUID_MYSTERIUM.source, 100.0F, 0.80F, 0.55F, 0.65F, MapColor.COLOR_PURPLE);

    // ==================== 同位素 ====================
    /** 液态锂-7 */
    DeferredBlock<LiquidBlock> LIQUID_LITHIUM_7 = register("liquid_lithium-7", ECIsotopeFluids.LIQUID_LITHIUM_7.source, 100.0F, 0.80F, 0.80F, 0.78F, MapColor.METAL);
    /** 溴-79 */
    DeferredBlock<LiquidBlock> BROMINE_79 = register("bromine-79", ECIsotopeFluids.BROMINE_79.source, 100.0F, 0.65F, 0.16F, 0.16F, MapColor.COLOR_BROWN);
    /** 液态锶-88 */
    DeferredBlock<LiquidBlock> STRONTIUM_88 = register("liquid_strontium-88", ECIsotopeFluids.LIQUID_STRONTIUM_88.source, 100.0F, 0.78F, 0.78F, 0.76F, MapColor.METAL);
    /** 液态钼-98 */
    DeferredBlock<LiquidBlock> LIQUID_MOLYBDENUM_98 = register("liquid_molybdenum-98", ECIsotopeFluids.LIQUID_MOLYBDENUM_98.source, 100.0F, 0.72F, 0.74F, 0.77F, MapColor.METAL);
    /** 液态钼-99 */
    DeferredBlock<LiquidBlock> LIQUID_MOLYBDENUM_99 = register("liquid_molybdenum-99", ECIsotopeFluids.LIQUID_MOLYBDENUM_99.source, 100.0F, 0.72F, 0.74F, 0.77F, MapColor.METAL);
    /** 液态碲-129 */
    DeferredBlock<LiquidBlock> LIQUID_TELLURIUM_129 = register("liquid_tellurium-129", ECIsotopeFluids.LIQUID_TELLURIUM_129.source, 100.0F, 0.23F, 0.20F, 0.17F, MapColor.COLOR_BLACK);
    /** 铯-137 溶液方块 */
    DeferredBlock<LiquidBlock> CESIUM_137_SOLUTION = register("cesium-137_solution", ECIsotopeFluids.CESIUM_137_SOLUTION.source, 100.0F, 0.50F, 0.75F, 0.88F, MapColor.COLOR_LIGHT_BLUE);
    /** 液态金-197 */
    DeferredBlock<LiquidBlock> LIQUID_GOLD_197 = register("liquid_gold-197", ECIsotopeFluids.LIQUID_GOLD_197.source, 100.0F, 0.88F, 0.66F, 0.18F, MapColor.COLOR_YELLOW);
    /** 汞-196 */
    DeferredBlock<LiquidBlock> HYDRARGYRUM_196 = register("hydrargyrum-196", ECIsotopeFluids.HYDRARGYRUM_196.source, 100.0F, 0.79F, 0.80F, 0.82F, MapColor.METAL);
    /** 汞-197 */
    DeferredBlock<LiquidBlock> HYDRARGYRUM_197 = register("hydrargyrum-197", ECIsotopeFluids.HYDRARGYRUM_197.source, 100.0F, 0.79F, 0.80F, 0.82F, MapColor.METAL);
    /** 汞-198 */
    DeferredBlock<LiquidBlock> HYDRARGYRUM_198 = register("hydrargyrum-198", ECIsotopeFluids.HYDRARGYRUM_198.source, 100.0F, 0.79F, 0.80F, 0.82F, MapColor.METAL);
    /** 液态铅-208 */
    DeferredBlock<LiquidBlock> LIQUID_LEAD_208 = register("liquid_lead-208", ECIsotopeFluids.LIQUID_LEAD_208.source, 100.0F, 0.60F, 0.63F, 0.66F, MapColor.COLOR_GRAY);
    /** 液态铋-209 */
    DeferredBlock<LiquidBlock> LIQUID_BISMUTH_209 = register("liquid_bismuth-209", ECIsotopeFluids.LIQUID_BISMUTH_209.source, 100.0F, 0.76F, 0.74F, 0.78F, MapColor.METAL);
    /** 液态镭-226 */
    DeferredBlock<LiquidBlock> LIQUID_RADIUM_226 = register("liquid_radium-226", ECIsotopeFluids.LIQUID_RADIUM_226.source, 100.0F, 0.56F, 0.83F, 0.85F, MapColor.METAL);
    /** 液态钍-230 */
    DeferredBlock<LiquidBlock> LIQUID_THORIUM_230 = register("liquid_thorium-230", ECIsotopeFluids.LIQUID_THORIUM_230.source, 100.0F, 0.77F, 0.77F, 0.75F, MapColor.METAL);
    /** 液态铀-235 */
    DeferredBlock<LiquidBlock> LIQUID_URANIUM_235 = register("liquid_uranium-235", ECIsotopeFluids.LIQUID_URANIUM_235.source, 100.0F, 0.75F, 0.74F, 0.69F, MapColor.METAL);
    /** 液态铀-238 */
    DeferredBlock<LiquidBlock> LIQUID_URANIUM_238 = register("liquid_uranium-238", ECIsotopeFluids.LIQUID_URANIUM_238.source, 100.0F, 0.75F, 0.74F, 0.69F, MapColor.METAL);
    /** 液态钚-239 */
    DeferredBlock<LiquidBlock> LIQUID_PLUTONIUM_239 = register("liquid_plutonium-239", ECIsotopeFluids.LIQUID_PLUTONIUM_239.source, 100.0F, 0.74F, 0.72F, 0.67F, MapColor.METAL);
    /** 液态钚-244 */
    DeferredBlock<LiquidBlock> LIQUID_PLUTONIUM_244 = register("liquid_plutonium-244", ECIsotopeFluids.LIQUID_PLUTONIUM_244.source, 100.0F, 0.74F, 0.72F, 0.67F, MapColor.METAL);
    /** 液态镅-243 */
    DeferredBlock<LiquidBlock> LIQUID_AMERICIUM_243 = register("liquid_americium-243", ECIsotopeFluids.LIQUID_AMERICIUM_243.source, 100.0F, 0.76F, 0.74F, 0.80F, MapColor.METAL);
    /** 液态锔-244 */
    DeferredBlock<LiquidBlock> LIQUID_CURIUM_244 = register("liquid_curium-244", ECIsotopeFluids.LIQUID_CURIUM_244.source, 100.0F, 0.77F, 0.72F, 0.83F, MapColor.METAL);
    /** 液态锔-248 */
    DeferredBlock<LiquidBlock> LIQUID_CURIUM_248 = register("liquid_curium-248", ECIsotopeFluids.LIQUID_CURIUM_248.source, 100.0F, 0.77F, 0.72F, 0.83F, MapColor.METAL);
    /** 液态锫-249 */
    DeferredBlock<LiquidBlock> LIQUID_BERKELIUM_249 = register("liquid_berkelium-249", ECIsotopeFluids.LIQUID_BERKELIUM_249.source, 100.0F, 0.77F, 0.71F, 0.85F, MapColor.METAL);
    /** 液态锎-249 */
    DeferredBlock<LiquidBlock> LIQUID_CALIFORNIUM_249 = register("liquid_californium-249", ECIsotopeFluids.LIQUID_CALIFORNIUM_249.source, 100.0F, 0.76F, 0.71F, 0.85F, MapColor.METAL);
    /** 液态锎-252 */
    DeferredBlock<LiquidBlock> LIQUID_CALIFORNIUM_252 = register("liquid_californium-252", ECIsotopeFluids.LIQUID_CALIFORNIUM_252.source, 100.0F, 0.75F, 0.69F, 0.88F, MapColor.METAL);
    /** 液态锿-253 */
    DeferredBlock<LiquidBlock> LIQUID_EINSTEINIUM_253 = register("liquid_einsteinium-253", ECIsotopeFluids.LIQUID_EINSTEINIUM_253.source, 100.0F, 0.75F, 0.68F, 0.87F, MapColor.METAL);
    /** 液态锿-254 */
    DeferredBlock<LiquidBlock> LIQUID_EINSTEINIUM_254 = register("liquid_einsteinium-254", ECIsotopeFluids.LIQUID_EINSTEINIUM_254.source, 100.0F, 0.75F, 0.68F, 0.87F, MapColor.METAL);


    // ==================== 化合物 ====================

    /** 盐酸 */
    DeferredBlock<LiquidBlock> HYDROCHLORIC_ACID = register("hydrochloric_acid", ECCompoundFluids.HYDROCHLORIC_ACID.source, 100.0F, 0.90F, 0.92F, 0.92F, MapColor.SNOW);
    /** 稀盐酸 */
    DeferredBlock<LiquidBlock> DILUTE_HYDROCHLORIC_ACID = register("dilute_hydrochloric_acid", ECCompoundFluids.DILUTE_HYDROCHLORIC_ACID.source, 100.0F, 0.91F, 0.94F, 0.94F, MapColor.SNOW);
    /** 浓盐酸 */
    DeferredBlock<LiquidBlock> CONCENTRATED_HYDROCHLORIC_ACID = register("concentrated_hydrochloric_acid", ECCompoundFluids.CONCENTRATED_HYDROCHLORIC_ACID.source, 100.0F, 0.88F, 0.87F, 0.82F, MapColor.SAND);
    /** 过氧化氢 */
    DeferredBlock<LiquidBlock> HYDROGEN_PEROXIDE = register("hydrogen_peroxide", ECCompoundFluids.HYDROGEN_PEROXIDE.source, 100.0F, 0.91F, 0.94F, 0.95F, MapColor.SNOW);
    /** 氰化氢 */
    DeferredBlock<LiquidBlock> HYDROGEN_CYANIDE = register("hydrogen_cyanide", ECCompoundFluids.HYDROGEN_CYANIDE.source, 100.0F, 0.90F, 0.92F, 0.94F, MapColor.SNOW);
    /** 硫酸锂溶液 */
    DeferredBlock<LiquidBlock> LITHIUM_SULFATE_SOLUTION = register("lithium_sulfate_solution", ECCompoundFluids.LITHIUM_SULFATE_SOLUTION.source, 100.0F, 0.89F, 0.91F, 0.93F, MapColor.SNOW);
    /** 碳酸锂溶液 */
    DeferredBlock<LiquidBlock> LITHIUM_CARBONATE_SOLUTION = register("lithium_carbonate_solution", ECCompoundFluids.LITHIUM_CARBONATE_SOLUTION.source, 100.0F, 0.90F, 0.92F, 0.93F, MapColor.SNOW);
    /** 氯化锂溶液 */
    DeferredBlock<LiquidBlock> LITHIUM_CHLORIDE_SOLUTION = register("lithium_chloride_solution", ECCompoundFluids.LITHIUM_CHLORIDE_SOLUTION.source, 100.0F, 0.89F, 0.91F, 0.93F, MapColor.SNOW);
    /** 硼酸溶液 */
    DeferredBlock<LiquidBlock> BORIC_ACID_SOLUTION = register("boric_acid_solution", ECCompoundFluids.BORIC_ACID_SOLUTION.source, 100.0F, 0.92F, 0.94F, 0.95F, MapColor.SNOW);
    /** 氢氟酸 */
    DeferredBlock<LiquidBlock> HYDROFLUORIC_ACID = register("hydrofluoric_acid", ECCompoundFluids.HYDROFLUORIC_ACID.source, 100.0F, 0.91F, 0.93F, 0.93F, MapColor.SNOW);
    /** 碳酸钠溶液 */
    DeferredBlock<LiquidBlock> SODIUM_CARBONATE_SOLUTION = register("sodium_carbonate_solution", ECCompoundFluids.SODIUM_CARBONATE_SOLUTION.source, 100.0F, 0.89F, 0.91F, 0.91F, MapColor.SNOW);
    /** 氢氧化钠溶液 */
    DeferredBlock<LiquidBlock> SODIUM_HYDROXIDE_SOLUTION = register("sodium_hydroxide_solution", ECCompoundFluids.SODIUM_HYDROXIDE_SOLUTION.source, 100.0F, 0.88F, 0.90F, 0.89F, MapColor.SNOW);
    /** 饱和氯化钠溶液 */
    DeferredBlock<LiquidBlock> SATURATED_SODIUM_CHLORIDE_SOLUTION = register("saturated_sodium_chloride_solution", ECCompoundFluids.SATURATED_SODIUM_CHLORIDE_SOLUTION.source, 100.0F, 0.87F, 0.90F, 0.91F, MapColor.SNOW);
    /** 过氧化钠-氢氧化钠混合液 */
    DeferredBlock<LiquidBlock> SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION = register("sodium_peroxide-sodium_hydroxide_mixed_solution", ECCompoundFluids.SODIUM_PEROXIDE_SODIUM_HYDROXIDE_MIXED_SOLUTION.source, 100.0F, 0.86F, 0.89F, 0.90F, MapColor.SNOW);
    /** 氯化镁溶液 */
    DeferredBlock<LiquidBlock> MAGNESIUM_CHLORIDE_SOLUTION = register("magnesium_chloride_solution", ECCompoundFluids.MAGNESIUM_CHLORIDE_SOLUTION.source, 100.0F, 0.88F, 0.91F, 0.92F, MapColor.SNOW);
    /** 液态白磷 */
    DeferredBlock<LiquidBlock> LIQUID_WHITE_PHOSPHORUS = register("liquid_white_phosphorus", ECCompoundFluids.LIQUID_WHITE_PHOSPHORUS.source, 100.0F, 0.91F, 0.88F, 0.63F, MapColor.SAND);
    /** 硫酸 */
    DeferredBlock<LiquidBlock> SULFURIC_ACID = register("sulfuric_acid", ECCompoundFluids.SULFURIC_ACID.source, 100.0F, 0.91F, 0.90F, 0.85F, MapColor.SNOW);
    /** 稀硫酸 */
    DeferredBlock<LiquidBlock> DILUTE_SULFURIC_ACID = register("dilute_sulfuric_acid", ECCompoundFluids.DILUTE_SULFURIC_ACID.source, 100.0F, 0.91F, 0.93F, 0.90F, MapColor.SNOW);
    /** 浓硫酸 */
    DeferredBlock<LiquidBlock> CONCENTRATED_SULFURIC_ACID = register("concentrated_sulfuric_acid", ECCompoundFluids.CONCENTRATED_SULFURIC_ACID.source, 100.0F, 0.89F, 0.86F, 0.77F, MapColor.SAND);
    /** 三氯氢硅 */
    DeferredBlock<LiquidBlock> TRICHLOROSILANE = register("trichlorosilane", ECCompoundFluids.TRICHLOROSILANE.source, 100.0F, 0.91F, 0.90F, 0.85F, MapColor.SNOW);
    /** 磷酸 */
    DeferredBlock<LiquidBlock> PHOSPHORIC_ACID = register("phosphoric_acid", ECCompoundFluids.PHOSPHORIC_ACID.source, 100.0F, 0.89F, 0.86F, 0.77F, MapColor.SAND);
    /** 液态二氧化硫 */
    DeferredBlock<LiquidBlock> SULFUR_DIOXIDE = register("sulfur_dioxide", ECCompoundFluids.SULFUR_DIOXIDE.source, 100.0F, 0.85F, 0.86F, 0.88F, MapColor.SNOW);
    /** 液态三氧化硫 */
    DeferredBlock<LiquidBlock> SULFUR_TRIOXIDE = register("sulfur_trioxide", ECCompoundFluids.SULFUR_TRIOXIDE.source, 100.0F, 0.89F, 0.90F, 0.92F, MapColor.SNOW);
    /** 氯化钾溶液 */
    DeferredBlock<LiquidBlock> POTASSIUM_CHLORIDE_SOLUTION = register("potassium_chloride_solution", ECCompoundFluids.POTASSIUM_CHLORIDE_SOLUTION.source, 100.0F, 0.89F, 0.91F, 0.92F, MapColor.SNOW);
    /** 四氯化钛溶液 */
    DeferredBlock<LiquidBlock> TITANIUM_TETRACHLORIDE_SOLUTION = register("titanium_tetrachloride_solution", ECCompoundFluids.TITANIUM_TETRACHLORIDE_SOLUTION.source, 100.0F, 0.91F, 0.90F, 0.84F, MapColor.SNOW);
    /** 铬酸钠溶液 */
    DeferredBlock<LiquidBlock> SODIUM_CHROMATE_SOLUTION = register("sodium_chromate_solution", ECCompoundFluids.SODIUM_CHROMATE_SOLUTION.source, 100.0F, 0.91F, 0.77F, 0.23F, MapColor.COLOR_YELLOW);
    /** 硫酸锰溶液 */
    DeferredBlock<LiquidBlock> MANGANESE_SULFATE_SOLUTION = register("manganese_sulfate_solution", ECCompoundFluids.MANGANESE_SULFATE_SOLUTION.source, 100.0F, 0.85F, 0.63F, 0.66F, MapColor.COLOR_PINK);
    /** 硫酸钴溶液 */
    DeferredBlock<LiquidBlock> COBALTOUS_SULFATE_SOLUTION = register("cobaltous_sulfate_solution", ECCompoundFluids.COBALTOUS_SULFATE_SOLUTION.source, 100.0F, 0.75F, 0.31F, 0.43F, MapColor.DIRT);
    /** 氢氧化镓溶液 */
    DeferredBlock<LiquidBlock> GALLIUM_HYDROXIDE_SOLUTION = register("gallium_hydroxide_solution", ECCompoundFluids.GALLIUM_HYDROXIDE_SOLUTION.source, 100.0F, 0.89F, 0.92F, 0.93F, MapColor.SNOW);
    /** 四氯化锗 */
    DeferredBlock<LiquidBlock> GERMANIUM_TETRACHLORIDE = register("germanium_tetrachloride", ECCompoundFluids.GERMANIUM_TETRACHLORIDE.source, 100.0F, 0.90F, 0.91F, 0.92F, MapColor.SNOW);
    /** 亚硒酸溶液 */
    DeferredBlock<LiquidBlock> SELENIOUS_ACID_SOLUTION = register("selenious_acid_solution", ECCompoundFluids.SELENIOUS_ACID_SOLUTION.source, 100.0F, 0.91F, 0.93F, 0.86F, MapColor.SNOW);
    /** 氢溴酸 */
    DeferredBlock<LiquidBlock> HYDROBROMIC_ACID = register("hydrobromic_acid", ECCompoundFluids.HYDROBROMIC_ACID.source, 100.0F, 0.88F, 0.86F, 0.78F, MapColor.SAND);
    /** 溴苯 */
    DeferredBlock<LiquidBlock> BROMOBENZENE = register("bromobenzene", ECCompoundFluids.BROMOBENZENE.source, 100.0F, 0.85F, 0.82F, 0.69F, MapColor.SAND);
    /** 四氯化锆 */
    DeferredBlock<LiquidBlock> ZIRCONIUM_TETRACHLORIDE = register("zirconium_tetrachloride", ECCompoundFluids.ZIRCONIUM_TETRACHLORIDE.source, 100.0F, 0.92F, 0.92F, 0.92F, MapColor.SNOW);
    /** 氟氧铌酸 */
    DeferredBlock<LiquidBlock> FLUORONIOBIC_ACID = register("fluoroniobic_acid", ECCompoundFluids.FLUORONIOBIC_ACID.source, 100.0F, 0.90F, 0.91F, 0.93F, MapColor.SNOW);
    /** 含铌溶液 */
    DeferredBlock<LiquidBlock> NIOBIUM_CONTAINING_SOLUTION = register("niobium-containing_solution", ECCompoundFluids.NIOBIUM_CONTAINING_SOLUTION.source, 100.0F, 0.89F, 0.90F, 0.92F, MapColor.SNOW);
    /** 氯钯酸 */
    DeferredBlock<LiquidBlock> CHLOROPALLADIC_ACID = register("chloropalladic_acid", ECCompoundFluids.CHLOROPALLADIC_ACID.source, 100.0F, 0.54F, 0.29F, 0.16F, MapColor.COLOR_RED);
    /** 富镧有机相 */
    DeferredBlock<LiquidBlock> LANTHANUM_RICH_ORGANIC_PHASE = register("lanthanum-rich_organic_phase", ECCompoundFluids.LANTHANUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.91F, 0.89F, 0.75F, MapColor.SAND);
    /** 富铈有机相 */
    DeferredBlock<LiquidBlock> CERIUM_RICH_ORGANIC_PHASE = register("cerium-rich_organic_phase", ECCompoundFluids.CERIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.92F, 0.86F, 0.66F, MapColor.SAND);
    /** 富镨有机相 */
    DeferredBlock<LiquidBlock> PRASEODYMIUM_RICH_ORGANIC_PHASE = register("praseodymium-rich_organic_phase", ECCompoundFluids.PRASEODYMIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.90F, 0.86F, 0.63F, MapColor.SAND);
    /** 富钕有机相 */
    DeferredBlock<LiquidBlock> NEODYMIUM_RICH_ORGANIC_PHASE = register("neodymium-rich_organic_phase", ECCompoundFluids.NEODYMIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.89F, 0.85F, 0.60F, MapColor.SAND);
    /** 富钐有机相 */
    DeferredBlock<LiquidBlock> SAMARIUM_RICH_ORGANIC_PHASE = register("samarium-rich_organic_phase", ECCompoundFluids.SAMARIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.88F, 0.83F, 0.56F, MapColor.SAND);
    /** 富铕有机相 */
    DeferredBlock<LiquidBlock> EUROPIUM_RICH_ORGANIC_PHASE = register("europium-rich_organic_phase", ECCompoundFluids.EUROPIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.91F, 0.83F, 0.63F, MapColor.SAND);
    /** 富钆有机相 */
    DeferredBlock<LiquidBlock> GADOLINIUM_RICH_ORGANIC_PHASE = register("gadolinium-rich_organic_phase", ECCompoundFluids.GADOLINIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.89F, 0.82F, 0.66F, MapColor.SAND);
    /** 富铽有机相 */
    DeferredBlock<LiquidBlock> TERBIUM_RICH_ORGANIC_PHASE = register("terbium-rich_organic_phase", ECCompoundFluids.TERBIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.88F, 0.80F, 0.66F, MapColor.SAND);
    /** 富镝有机相 */
    DeferredBlock<LiquidBlock> DYSPROSIUM_RICH_ORGANIC_PHASE = register("dysprosium-rich_organic_phase", ECCompoundFluids.DYSPROSIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.87F, 0.79F, 0.63F, MapColor.SAND);
    /** 富钬有机相 */
    DeferredBlock<LiquidBlock> HOLMIUM_RICH_ORGANIC_PHASE = register("holmium-rich_organic_phase", ECCompoundFluids.HOLMIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.86F, 0.78F, 0.60F, MapColor.SAND);
    /** 富铒有机相 */
    DeferredBlock<LiquidBlock> ERBIUM_RICH_ORGANIC_PHASE = register("erbium-rich_organic_phase", ECCompoundFluids.ERBIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.85F, 0.77F, 0.60F, MapColor.SAND);
    /** 富铥有机相 */
    DeferredBlock<LiquidBlock> THULIUM_RICH_ORGANIC_PHASE = register("thulium-rich_organic_phase", ECCompoundFluids.THULIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.85F, 0.75F, 0.60F, MapColor.SAND);
    /** 富镱有机相 */
    DeferredBlock<LiquidBlock> YTTERBIUM_RICH_ORGANIC_PHASE = register("ytterbium-rich_organic_phase", ECCompoundFluids.YTTERBIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.84F, 0.74F, 0.59F, MapColor.SAND);
    /** 富镥有机相 */
    DeferredBlock<LiquidBlock> LUTETIUM_RICH_ORGANIC_PHASE = register("lutetium-rich_organic_phase", ECCompoundFluids.LUTETIUM_RICH_ORGANIC_PHASE.source, 100.0F, 0.83F, 0.72F, 0.58F, MapColor.SAND);
    /** 四氯化铪 */
    DeferredBlock<LiquidBlock> HAFNIUM_TETRACHLORIDE = register("hafnium_tetrachloride", ECCompoundFluids.HAFNIUM_TETRACHLORIDE.source, 100.0F, 0.92F, 0.92F, 0.93F, MapColor.SNOW);
    /** 氟氧钽酸 */
    DeferredBlock<LiquidBlock> FLUOROTANTALIC_ACID = register("fluorotantalic_acid", ECCompoundFluids.FLUOROTANTALIC_ACID.source, 100.0F, 0.90F, 0.92F, 0.93F, MapColor.SNOW);
    /** 含钽溶液 */
    DeferredBlock<LiquidBlock> TANTALUM_CONTAINING_SOLUTION = register("tantalum-containing_solution", ECCompoundFluids.TANTALUM_CONTAINING_SOLUTION.source, 100.0F, 0.89F, 0.91F, 0.93F, MapColor.SNOW);
    /** 钨酸铵溶液 */
    DeferredBlock<LiquidBlock> AMMONIUM_TUNGSTATE_SOLUTION = register("ammonium_tungstate_solution", ECMaterialFluids.AMMONIUM_TUNGSTATE_SOLUTION.source, 100.0F, 0.92F, 0.91F, 0.88F, MapColor.SNOW);
    /** 氯铂酸 */
    DeferredBlock<LiquidBlock> CHLOROPLATINIC_ACID = register("chloroplatinic_acid", ECCompoundFluids.CHLOROPLATINIC_ACID.source, 100.0F, 0.85F, 0.54F, 0.16F, MapColor.COLOR_ORANGE);
    /** 液态汞 */
    DeferredBlock<LiquidBlock> LIQUID_MERCURY = register("liquid_mercury", ECCompoundFluids.LIQUID_MERCURY.source, 100.0F, 0.78F, 0.80F, 0.82F, MapColor.METAL);
    /** 硫酸铊溶液 */
    DeferredBlock<LiquidBlock> THALLIUM_SULFATE_SOLUTION = register("thallium_sulfate_solution", ECCompoundFluids.THALLIUM_SULFATE_SOLUTION.source, 100.0F, 0.89F, 0.91F, 0.90F, MapColor.SNOW);
    /** 砹化银溶液 */
    DeferredBlock<LiquidBlock> SILVER_ASTATIDE_SOLUTION = register("silver_astatide_solution", ECCompoundFluids.SILVER_ASTATIDE_SOLUTION.source, 100.0F, 0.86F, 0.86F, 0.88F, MapColor.SNOW);
    /** 溴化镭溶液 */
    DeferredBlock<LiquidBlock> RADIUM_BROMIDE_SOLUTION = register("radium_bromide_solution", ECCompoundFluids.RADIUM_BROMIDE_SOLUTION.source, 100.0F, 0.89F, 0.89F, 0.85F, MapColor.SNOW);
    /** 铀滤液 */
    DeferredBlock<LiquidBlock> URANIUM_FILTRATE = register("uranium_filtrate", ECCompoundFluids.URANIUM_FILTRATE.source, 100.0F, 0.85F, 0.86F, 0.60F, MapColor.SAND);
    /** 铀-238溶液 */
    DeferredBlock<LiquidBlock> URANIUM_238_SOLUTION = register("uranium-238_solution", ECCompoundFluids.URANIUM_238_SOLUTION.source, 100.0F, 0.83F, 0.86F, 0.56F, MapColor.SAND);
    /** 硝酸锔 */
    DeferredBlock<LiquidBlock> CURIUM_NITRATE = register("curium_nitrate", ECCompoundFluids.CURIUM_NITRATE.source, 100.0F, 0.90F, 0.86F, 0.75F, MapColor.SAND);
    /** 硝酸锫 */
    DeferredBlock<LiquidBlock> BERKELIUM_NITRATE = register("berkelium_nitrate", ECCompoundFluids.BERKELIUM_NITRATE.source, 100.0F, 0.89F, 0.85F, 0.73F, MapColor.SAND);
    /** 硝酸锎 */
    DeferredBlock<LiquidBlock> CALIFORNIUM_NITRATE = register("californium_nitrate", ECCompoundFluids.CALIFORNIUM_NITRATE.source, 100.0F, 0.89F, 0.83F, 0.71F, MapColor.SAND);
    /** 硝酸锿 */
    DeferredBlock<LiquidBlock> EINSTEINIUM_NITRATE = register("einsteinium_nitrate", ECCompoundFluids.EINSTEINIUM_NITRATE.source, 100.0F, 0.88F, 0.82F, 0.68F, MapColor.SAND);
    /** 硝酸镄 */
    DeferredBlock<LiquidBlock> FERMIUM_NITRATE = register("fermium_nitrate", ECCompoundFluids.FERMIUM_NITRATE.source, 100.0F, 0.87F, 0.80F, 0.66F, MapColor.SAND);
    /** 硝酸钔 */
    DeferredBlock<LiquidBlock> MENDELEVIUM_NITRATE = register("mendelevium_nitrate", ECCompoundFluids.MENDELEVIUM_NITRATE.source, 100.0F, 0.86F, 0.78F, 0.64F, MapColor.SAND);
    /** 硝酸锘 */
    DeferredBlock<LiquidBlock> NOBELIUM_NITRATE = register("nobelium_nitrate", ECCompoundFluids.NOBELIUM_NITRATE.source, 100.0F, 0.85F, 0.77F, 0.61F, MapColor.SAND);
    /** 硝酸铹 */
    DeferredBlock<LiquidBlock> LAWRENCIUM_NITRATE = register("lawrencium_nitrate", ECCompoundFluids.LAWRENCIUM_NITRATE.source, 100.0F, 0.85F, 0.75F, 0.59F, MapColor.SAND);
    /** 硝酸𬬻 */
    DeferredBlock<LiquidBlock> RUTHERFORDIUM_NITRATE = register("rutherfordium_nitrate", ECCompoundFluids.RUTHERFORDIUM_NITRATE.source, 100.0F, 0.84F, 0.74F, 0.56F, MapColor.SAND);
    /** 硝酸𬭊 */
    DeferredBlock<LiquidBlock> DUBNIUM_NITRATE = register("dubnium_nitrate", ECCompoundFluids.DUBNIUM_NITRATE.source, 100.0F, 0.83F, 0.72F, 0.54F, MapColor.SAND);
    /** 硝酸𬭳 */
    DeferredBlock<LiquidBlock> SEABORGIUM_NITRATE = register("seaborgium_nitrate", ECCompoundFluids.SEABORGIUM_NITRATE.source, 100.0F, 0.82F, 0.71F, 0.52F, MapColor.SAND);
    /** 硝酸𬭛 */
    DeferredBlock<LiquidBlock> BOHRIUM_NITRATE = register("bohrium_nitrate", ECCompoundFluids.BOHRIUM_NITRATE.source, 100.0F, 0.82F, 0.69F, 0.49F, MapColor.SAND);
    /** 硝酸𬭶 */
    DeferredBlock<LiquidBlock> HASSIUM_NITRATE = register("hassium_nitrate", ECCompoundFluids.HASSIUM_NITRATE.source, 100.0F, 0.81F, 0.67F, 0.47F, MapColor.SAND);
    /** 硝酸鿏 */
    DeferredBlock<LiquidBlock> MEITNERIUM_NITRATE = register("meitnerium_nitrate", ECCompoundFluids.MEITNERIUM_NITRATE.source, 100.0F, 0.80F, 0.66F, 0.45F, MapColor.SAND);
    /** 硝酸𫟼 */
    DeferredBlock<LiquidBlock> DARMSTADTIUM_NITRATE = register("darmstadtium_nitrate", ECCompoundFluids.DARMSTADTIUM_NITRATE.source, 100.0F, 0.79F, 0.64F, 0.42F, MapColor.COLOR_ORANGE);
    /** 硝酸𬬭 */
    DeferredBlock<LiquidBlock> ROENTGENIUM_NITRATE = register("roentgenium_nitrate", ECCompoundFluids.ROENTGENIUM_NITRATE.source, 100.0F, 0.78F, 0.63F, 0.40F, MapColor.COLOR_ORANGE);
    /** 硝酸鿔 */
    DeferredBlock<LiquidBlock> COPERNICIUM_NITRATE = register("copernicium_nitrate", ECCompoundFluids.COPERNICIUM_NITRATE.source, 100.0F, 0.78F, 0.61F, 0.38F, MapColor.COLOR_ORANGE);
    /** 硝酸鿭 */
    DeferredBlock<LiquidBlock> NIHONIUM_NITRATE = register("nihonium_nitrate", ECCompoundFluids.NIHONIUM_NITRATE.source, 100.0F, 0.77F, 0.60F, 0.35F, MapColor.COLOR_ORANGE);
    /** 硝酸𫓧 */
    DeferredBlock<LiquidBlock> FLEROVIUM_NITRATE = register("flerovium_nitrate", ECCompoundFluids.FLEROVIUM_NITRATE.source, 100.0F, 0.76F, 0.58F, 0.33F, MapColor.COLOR_ORANGE);
    /** 硝酸镆 */
    DeferredBlock<LiquidBlock> MOSCOVIUM_NITRATE = register("moscovium_nitrate", ECCompoundFluids.MOSCOVIUM_NITRATE.source, 100.0F, 0.75F, 0.56F, 0.31F, MapColor.COLOR_ORANGE);
    /** 硝酸𫟷 */
    DeferredBlock<LiquidBlock> LIVERMORIUM_NITRATE = register("livermorium_nitrate", ECCompoundFluids.LIVERMORIUM_NITRATE.source, 100.0F, 0.75F, 0.55F, 0.28F, MapColor.COLOR_ORANGE);
    /** 硝酸鿬 */
    DeferredBlock<LiquidBlock> TENNESSINE_NITRATE = register("tennessine_nitrate", ECCompoundFluids.TENNESSINE_NITRATE.source, 100.0F, 0.74F, 0.53F, 0.26F, MapColor.COLOR_ORANGE);
    /** 硝酸鿫 */
    DeferredBlock<LiquidBlock> OGANESSON_NITRATE = register("oganesson_nitrate", ECCompoundFluids.OGANESSON_NITRATE.source, 100.0F, 0.73F, 0.52F, 0.24F, MapColor.COLOR_ORANGE);
    /** 硝酸鑨 */
    DeferredBlock<LiquidBlock> LONGIUM_NITRATE = register("longium_nitrate", ECCompoundFluids.LONGIUM_NITRATE.source, 100.0F, 0.72F, 0.50F, 0.21F, MapColor.COLOR_ORANGE);
    /** 硝酸镾 */
    DeferredBlock<LiquidBlock> MYSTERIUM_NITRATE = register("mysterium_nitrate", ECCompoundFluids.MYSTERIUM_NITRATE.source, 100.0F, 0.71F, 0.49F, 0.19F, MapColor.COLOR_ORANGE);
    /** 液氨 */
    DeferredBlock<LiquidBlock> LIQUEFIED_AMMONIA = register("liquefied_ammonia", ECMaterialFluids.LIQUEFIED_AMMONIA.source, 100.0F, 0.78F, 0.88F, 0.91F, MapColor.SNOW);
    DeferredBlock<LiquidBlock> AMMONIA_WATER = register("ammonia_water", ECMaterialFluids.AMMONIA_WATER.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 硝酸 */
    DeferredBlock<LiquidBlock> NITRIC_ACID = register("nitric_acid", ECMaterialFluids.NITRIC_ACID.source, 100.0F, 0.91F, 0.92F, 0.72F, MapColor.SAND);
    /** 稀硝酸 */
    DeferredBlock<LiquidBlock> DILUTE_NITRIC_ACID = register("dilute_nitric_acid", ECMaterialFluids.DILUTE_NITRIC_ACID.source, 100.0F, 0.93F, 0.94F, 0.85F, MapColor.SNOW);
    /** 浓硝酸 */
    DeferredBlock<LiquidBlock> CONCENTRATED_NITRIC_ACID = register("concentrated_nitric_acid", ECMaterialFluids.CONCENTRATED_NITRIC_ACID.source, 100.0F, 0.89F, 0.89F, 0.63F, MapColor.SAND);
    /** 王水 */
    DeferredBlock<LiquidBlock> AQUA_REGIA = register("aqua_regia", ECMaterialFluids.AQUA_REGIA.source, 100.0F, 0.85F, 0.64F, 0.16F, MapColor.COLOR_ORANGE);
    /** 乙二醇 */
    DeferredBlock<LiquidBlock> ETHYLENE_GLYCOL = register("ethylene_glycol", ECCompoundFluids.ETHYLENE_GLYCOL.source, 100.0F, 0.90F, 0.92F, 0.93F, MapColor.SNOW);
    /** 酒精(100%) */
    DeferredBlock<LiquidBlock> ALCOHOL = register("alcohol", ECCompoundFluids.ALCOHOL.source, 100.0F, 0.88F, 0.90F, 0.92F, MapColor.SNOW);
    /** 酒精(95%) */
    DeferredBlock<LiquidBlock> ALCOHOL_95 = register("alcohol_95", ECCompoundFluids.ALCOHOL_95.source, 100.0F, 0.88F, 0.90F, 0.92F, MapColor.SNOW);
    /** 酒精(75%) */
    DeferredBlock<LiquidBlock> ALCOHOL_75 = register("alcohol_75", ECCompoundFluids.ALCOHOL_75.source, 100.0F, 0.88F, 0.90F, 0.92F, MapColor.SNOW);
    /** 甲苯 */
    DeferredBlock<LiquidBlock> METHYLBENZENE = register("methylbenzene", ECCompoundFluids.METHYLBENZENE.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 二甲苯 */
    DeferredBlock<LiquidBlock> XYLENES = register("xylenes", ECCompoundFluids.XYLENES.source, 100.0F, 0.86F, 0.89F, 0.92F, MapColor.SNOW);
    /** 苯 */
    DeferredBlock<LiquidBlock> BENZENE = register("benzene", ECCompoundFluids.BENZENE.source, 100.0F, 0.87F, 0.90F, 0.92F, MapColor.SNOW);
    /** 苯乙烯 */
    DeferredBlock<LiquidBlock> STYRENE = register("styrene", ECCompoundFluids.STYRENE.source, 100.0F, 0.88F, 0.90F, 0.91F, MapColor.SNOW);
    /** 汽油 */
    DeferredBlock<LiquidBlock> GASOLINE = register("gasoline", ECCompoundFluids.GASOLINE.source, 100.0F, 0.91F, 0.89F, 0.75F, MapColor.SAND);
    /** 石脑油 */
    DeferredBlock<LiquidBlock> NAPHTHA = register("naphtha", ECCompoundFluids.NAPHTHA.source, 100.0F, 0.92F, 0.89F, 0.78F, MapColor.SAND);
    /** 煤油 */
    DeferredBlock<LiquidBlock> KEROSENE = register("kerosene", ECCompoundFluids.KEROSENE.source, 100.0F, 0.89F, 0.85F, 0.60F, MapColor.SAND);
    /** 柴油 */
    DeferredBlock<LiquidBlock> DIESEL_OIL = register("diesel_oil", ECCompoundFluids.DIESEL_OIL.source, 100.0F, 0.85F, 0.71F, 0.29F, MapColor.COLOR_YELLOW);
    /** 重油 */
    DeferredBlock<LiquidBlock> HEAVY_FUEL_OIL = register("heavy_fuel_oil", ECCompoundFluids.HEAVY_FUEL_OIL.source, 100.0F, 0.29F, 0.23F, 0.16F, MapColor.COLOR_BROWN);
    /** 润滑油 */
    DeferredBlock<LiquidBlock> LUBRICATING_OIL = register("lubricating_oil", ECCompoundFluids.LUBRICATING_OIL.source, 100.0F, 0.78F, 0.64F, 0.29F, MapColor.COLOR_ORANGE);
    /** 液化天然气 */
    DeferredBlock<LiquidBlock> LIQUEFIED_NATURAL_GAS = register("liquefied_natural_gas", ECCompoundFluids.LIQUEFIED_NATURAL_GAS.source, 100.0F, 0.75F, 0.86F, 0.91F, MapColor.SNOW);
    /** 萃取剂(t-BAMBP) */
    DeferredBlock<LiquidBlock> T_BAMBP = register("t_bambp", ECCompoundFluids.T_BAMBP.source, 100.0F, 0.89F, 0.86F, 0.72F, MapColor.SAND);
    /** 蒸馏水 */
    DeferredBlock<LiquidBlock> DISTILLED_WATER = register("distilled_water", ECCompoundFluids.DISTILLED_WATER.source, 100.0F, 0.86F, 0.91F, 0.94F, MapColor.SNOW);
    /** 液态络合剂 */
    DeferredBlock<LiquidBlock> LIQUID_CHELATING_AGENT = register("liquid_chelating_agent", ECCompoundFluids.LIQUID_CHELATING_AGENT.source, 100.0F, 0.89F, 0.91F, 0.89F, MapColor.SNOW);
    /** 冷却液 */
    DeferredBlock<LiquidBlock> COOLANT = register("coolant", ECCompoundFluids.COOLANT.source, 100.0F, 0.60F, 0.82F, 0.75F, MapColor.COLOR_CYAN);
    /** 苯甲醚 */
    DeferredBlock<LiquidBlock> ANISOLE = register("anisole", ECCompoundFluids.ANISOLE.source, 100.0F, 0.90F, 0.91F, 0.86F, MapColor.SNOW);
    /** 去离子水 */
    DeferredBlock<LiquidBlock> DEIONIZED_WATER = register("deionized_water", ECCompoundFluids.DEIONIZED_WATER.source, 100.0F, 0.85F, 0.90F, 0.94F, MapColor.SNOW);
    /** 甲基异丁基酮 */
    DeferredBlock<LiquidBlock> METHYL_ISOBUTYL_KETONE = register("methyl_isobutyl_ketone", ECCompoundFluids.METHYL_ISOBUTYL_KETONE.source, 100.0F, 0.88F, 0.91F, 0.92F, MapColor.SNOW);
    /** 丙酮 */
    DeferredBlock<LiquidBlock> ACETONE = register("acetone", ECCompoundFluids.ACETONE.source, 100.0F, 0.89F, 0.92F, 0.93F, MapColor.SNOW);
    /** 磷酸三丁酯 */
    DeferredBlock<LiquidBlock> TRIBUTYL_PHOSPHATE = register("tributyl_phosphate", ECCompoundFluids.TRIBUTYL_PHOSPHATE.source, 100.0F, 0.91F, 0.90F, 0.82F, MapColor.SNOW);
    /** 乙基己基磷酸单-2-乙基己酯 */
    DeferredBlock<LiquidBlock> P507 = register("p507", ECCompoundFluids.P507.source, 100.0F, 0.90F, 0.88F, 0.74F, MapColor.SAND);
    /** 高放废液 */
    DeferredBlock<LiquidBlock> HIGH_LEVEL_LIQUID_WASTE = register("high-level_liquid_waste", ECCompoundFluids.HIGH_LEVEL_LIQUID_WASTE.source, 100.0F, 0.78F, 0.77F, 0.23F, MapColor.COLOR_YELLOW);


    /**
     * @param name         方块的注册名称
     * @param fluid        源流体的 Supplier，延迟获取 Source 实例
     * @param hardness     方块硬度（挖掘难度）
     * @param friction     方块摩擦力（影响实体在其上的滑行）
     * @param speedFactor  速度因子（影响实体在该方块中的移动速度）
     * @param jumpFactor   跳跃因子（影响实体在该方块上的跳跃高度）
     * @param mapColor     地图颜色（用于地图上显示的颜色）
     * @return             返回延迟注册的 LiquidBlock 方块对象
     */
    private static DeferredBlock<LiquidBlock> register(String name, Supplier<BaseFlowingFluid.Source> fluid, float hardness, float friction, float speedFactor, float jumpFactor, MapColor mapColor) {
        return ECElementBlocks.BLOCKS.registerBlock(name,
                props -> new CoreLiquidBlock(fluid.get(), props),
                () -> BlockBehaviour.Properties.of()
                        .noLootTable().liquid().replaceable().noCollision().strength(hardness).friction(friction)
                        .speedFactor(speedFactor).jumpFactor(jumpFactor).mapColor(mapColor).sound(SoundType.EMPTY));
    }

    // ==================== 材料液体 ====================
    /** 重氧水 */
    DeferredBlock<LiquidBlock> HEAVY_OXYGEN_WATER = register("heavy_oxygen_water", ECMaterialFluids.HEAVY_OXYGEN_WATER.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 海水 */
    DeferredBlock<LiquidBlock> SEAWATER = register("seawater", ECMaterialFluids.SEAWATER.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 盐水 */
    DeferredBlock<LiquidBlock> BRINE = register("brine", ECMaterialFluids.BRINE.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 液化空气 */
    DeferredBlock<LiquidBlock> LIQUID_AIR = register("liquid_air", ECMaterialFluids.LIQUID_AIR.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 核废料 */
    DeferredBlock<LiquidBlock> NUCLEAR_WASTE = register("nuclear_waste", ECMaterialFluids.NUCLEAR_WASTE.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 石油 */
    DeferredBlock<LiquidBlock> PETROLEUM = register("petroleum", ECMaterialFluids.PETROLEUM.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 液化石油气 */
    DeferredBlock<LiquidBlock> LIQUEFIED_PETROLEUM_GAS = register("liquefied_petroleum_gas", ECMaterialFluids.LIQUEFIED_PETROLEUM_GAS.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 沥青 */
    DeferredBlock<LiquidBlock> ASPHALT = register("asphalt", ECMaterialFluids.ASPHALT.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 液态乙烯 */
    DeferredBlock<LiquidBlock> LIQUID_ETHYLENE = register("liquid_ethylene", ECMaterialFluids.LIQUID_ETHYLENE.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 二氯乙烷 */
    DeferredBlock<LiquidBlock> DICHLOROETHANE = register("dichloroethane", ECMaterialFluids.DICHLOROETHANE.source, 100.0F, 0.86F, 0.89F, 0.91F, MapColor.SNOW);
    /** 液态尘垢杂质 */
    DeferredBlock<LiquidBlock> LIQUID_GRIME_IMPURITIES = register("liquid_grime_impurities", ECMaterialFluids.LIQUID_GRIME_IMPURITIES.source, 100.0F, 0.75F, 0.7F, 0.6F, MapColor.COLOR_GRAY);
}
