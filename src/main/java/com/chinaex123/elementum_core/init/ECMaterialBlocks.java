package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.block.DryIceBlock;
import com.chinaex123.elementum_core.util.CustomRarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static com.chinaex123.elementum_core.init.ECElementBlocks.*;

/** 材料方块 */
public class ECMaterialBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ElementumCore.MODID);

    // ==================== 29个特殊矿石，对应矿石/深层矿石/下界矿石/末地矿石 ====================
    /** 锂云母 */
    public static final SpecialOreBlocks LEPIDOLITE = new SpecialOreBlocks("lepidolite", 2.4F, 6.0F, Rarity.EPIC);
    /** 绿柱石 */
    public static final SpecialOreBlocks BERYL = new SpecialOreBlocks("beryl", 2.4F, 6.0F, Rarity.EPIC);
    /** 硼砂 */
    public static final SpecialOreBlocks BORAX = new SpecialOreBlocks("borax", 2.4F, 6.0F, Rarity.EPIC);
    /** 菱镁矿 */
    public static final SpecialOreBlocks MAGNESITE = new SpecialOreBlocks("magnesite", 2.4F, 6.0F, Rarity.EPIC);
    /** 硝石 */
    public static final SpecialOreBlocks NITRE = new SpecialOreBlocks("nitre", 2.4F, 6.0F, Rarity.EPIC);
    /** 磷灰石 */
    public static final SpecialOreBlocks APATITE = new SpecialOreBlocks("apatite", 2.4F, 6.0F, Rarity.EPIC);
    /** 独居石 */
    public static final SpecialOreBlocks MONAZITE = new SpecialOreBlocks("monazite", 2.4F, 6.0F, Rarity.EPIC);
    /** 朱砂 */
    public static final SpecialOreBlocks CINNABAR = new SpecialOreBlocks("cinnabar", 2.4F, 6.0F, Rarity.EPIC);
    /** 钾石盐 */
    public static final SpecialOreBlocks SYLVITE = new SpecialOreBlocks("sylvite", 2.4F, 6.0F, Rarity.EPIC);
    /** 钪钇石 */
    public static final SpecialOreBlocks THORTVEITITE = new SpecialOreBlocks("thortveitite", 2.4F, 6.0F, Rarity.EPIC);
    /** 钛铁矿 */
    public static final SpecialOreBlocks ILMENITE = new SpecialOreBlocks("ilmenite", 2.4F, 6.0F, Rarity.EPIC);
    /** 绿硫钒矿 */
    public static final SpecialOreBlocks PATRONITE = new SpecialOreBlocks("patronite", 2.4F, 6.0F, Rarity.EPIC);
    /** 铬铁矿 */
    public static final SpecialOreBlocks CHROMITE = new SpecialOreBlocks("chromite", 2.4F, 6.0F, Rarity.EPIC);
    /** 软锰矿 */
    public static final SpecialOreBlocks PYROLUSITE = new SpecialOreBlocks("pyrolusite", 2.4F, 6.0F, Rarity.EPIC);
    /** 硫锗矿 */
    public static final SpecialOreBlocks ARGYRODITE = new SpecialOreBlocks("argyrodite", 2.4F, 6.0F, Rarity.EPIC);
    /** 毒砂 */
    public static final SpecialOreBlocks ARSENOPYRITE = new SpecialOreBlocks("arsenopyrite", 2.4F, 6.0F, Rarity.EPIC);
    /** 辉铋矿 */
    public static final SpecialOreBlocks BISMUTHINITE = new SpecialOreBlocks("bismuthinite", 2.4F, 6.0F, Rarity.EPIC);
    /** 白钨矿 */
    public static final SpecialOreBlocks SCHEELITE = new SpecialOreBlocks("scheelite", 2.4F, 6.0F, Rarity.EPIC);
    /** 硒铅矿 */
    public static final SpecialOreBlocks CLAUSTHALITE = new SpecialOreBlocks("clausthalite", 2.4F, 6.0F, Rarity.EPIC);
    /** 天青石 */
    public static final SpecialOreBlocks CELESTINE = new SpecialOreBlocks("celestine", 2.4F, 6.0F, Rarity.EPIC);
    /** 辉钴矿 */
    public static final SpecialOreBlocks COBALTITE = new SpecialOreBlocks("cobaltite", 2.4F, 6.0F, Rarity.EPIC);
    /** 锆英砂 */
    public static final SpecialOreBlocks ZIRCON = new SpecialOreBlocks("zircon", 2.4F, 6.0F, Rarity.EPIC);
    /** 铌铁矿 */
    public static final SpecialOreBlocks NIOBITE = new SpecialOreBlocks("niobite", 2.4F, 6.0F, Rarity.EPIC);
    /** 辉钼矿 */
    public static final SpecialOreBlocks MOLYBDENITE = new SpecialOreBlocks("molybdenite", 2.4F, 6.0F, Rarity.EPIC);
    /** 辉锑矿 */
    public static final SpecialOreBlocks STIBNITE = new SpecialOreBlocks("stibnite", 2.4F, 6.0F, Rarity.EPIC);
    /** 铯沸石 */
    public static final SpecialOreBlocks POLLUCITE = new SpecialOreBlocks("pollucite", 2.4F, 6.0F, Rarity.EPIC);
    /** 重晶石 */
    public static final SpecialOreBlocks BARITE = new SpecialOreBlocks("barite", 2.4F, 6.0F, Rarity.EPIC);
    /** 黄铁矿 */
    public static final SpecialOreBlocks PYRITE = new SpecialOreBlocks("pyrite", 2.4F, 6.0F, Rarity.EPIC);


    // ==================== 批量注册 特殊矿石锭/粒/齿轮/板/粉/棍/线/粉碎矿/粗矿 ====================
    public static class SpecialOreBlocks {
        public static final List<DeferredItem<?>> ALL_ITEMS = new ArrayList<>();
        public static final List<DeferredBlock<?>> ALL_BLOCKS = new ArrayList<>();
        public static final List<SpecialOreBlocks> ALL_SPECIAL_ORE_BLOCKS = new ArrayList<>();

        public final DeferredBlock<Block> ORE;
        public final DeferredBlock<Block> DEEPSLATE_ORE;
        public final DeferredBlock<Block> NETHER_ORE;
        public final DeferredBlock<Block> END_ORE;

        public SpecialOreBlocks(String oreName, float hardness, float resistance, Rarity rarity) {
            java.util.function.Supplier<Block.Properties> props = () -> Block.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(hardness, resistance)
                    .requiresCorrectToolForDrops();

            ORE = registerBlocks(oreName, id -> new Block(withId(props.get(), id)), rarity);
            DEEPSLATE_ORE = registerBlocks("deepslate_" + oreName, id -> new Block(withId(props.get(), id)), rarity);
            NETHER_ORE = registerBlocks("nether_" + oreName, id -> new Block(withId(props.get(), id)), rarity);
            END_ORE = registerBlocks("end_" + oreName, id -> new Block(withId(props.get(), id)), rarity);
            ALL_SPECIAL_ORE_BLOCKS.add(this);
        }

        public void addToCreativeTab(Consumer<ItemStack> output) {
            output.accept(new ItemStack(ORE.get()));
            output.accept(new ItemStack(DEEPSLATE_ORE.get()));
            output.accept(new ItemStack(NETHER_ORE.get()));
            output.accept(new ItemStack(END_ORE.get()));
        }
    }

    /** 氢元素块 */
    public static final DeferredBlock<Block> HYDROGEN_ELEMENT = registerElementBlocks("hydrogen_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氦元素块 */
    public static final DeferredBlock<Block> HELIUM_ELEMENT = registerElementBlocks("helium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锂元素块 */
    public static final DeferredBlock<Block> LITHIUM_ELEMENT = registerElementBlocks("lithium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铍元素块 */
    public static final DeferredBlock<Block> BERYLLIUM_ELEMENT = registerElementBlocks("beryllium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 硼元素块 */
    public static final DeferredBlock<Block> BORON_ELEMENT = registerElementBlocks("boron_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 碳元素块 */
    public static final DeferredBlock<Block> CARBON_ELEMENT = registerElementBlocks("carbon_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氮元素块 */
    public static final DeferredBlock<Block> NITROGEN_ELEMENT = registerElementBlocks("nitrogen_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氧元素块 */
    public static final DeferredBlock<Block> OXYGEN_ELEMENT = registerElementBlocks("oxygen_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氟元素块 */
    public static final DeferredBlock<Block> FLUORINE_ELEMENT = registerElementBlocks("fluorine_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氖元素块 */
    public static final DeferredBlock<Block> NEON_ELEMENT = registerElementBlocks("neon_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钠元素块 */
    public static final DeferredBlock<Block> SODIUM_ELEMENT = registerElementBlocks("sodium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镁元素块 */
    public static final DeferredBlock<Block> MAGNESIUM_ELEMENT = registerElementBlocks("magnesium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铝元素块 */
    public static final DeferredBlock<Block> ALUMINUM_ELEMENT = registerElementBlocks("aluminum_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 硅元素块 */
    public static final DeferredBlock<Block> SILICON_ELEMENT = registerElementBlocks("silicon_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 磷元素块 */
    public static final DeferredBlock<Block> PHOSPHORUS_ELEMENT = registerElementBlocks("phosphorus_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 硫元素块 */
    public static final DeferredBlock<Block> SULFUR_ELEMENT = registerElementBlocks("sulfur_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氯元素块 */
    public static final DeferredBlock<Block> CHLORINE_ELEMENT = registerElementBlocks("chlorine_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氩元素块 */
    public static final DeferredBlock<Block> ARGON_ELEMENT = registerElementBlocks("argon_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钾元素块 */
    public static final DeferredBlock<Block> POTASSIUM_ELEMENT = registerElementBlocks("potassium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钙元素块 */
    public static final DeferredBlock<Block> CALCIUM_ELEMENT = registerElementBlocks("calcium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钪元素块 */
    public static final DeferredBlock<Block> SCANDIUM_ELEMENT = registerElementBlocks("scandium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钛元素块 */
    public static final DeferredBlock<Block> TITANIUM_ELEMENT = registerElementBlocks("titanium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钒元素块 */
    public static final DeferredBlock<Block> VANADIUM_ELEMENT = registerElementBlocks("vanadium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铬元素块 */
    public static final DeferredBlock<Block> CHROMIUM_ELEMENT = registerElementBlocks("chromium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锰元素块 */
    public static final DeferredBlock<Block> MANGANESE_ELEMENT = registerElementBlocks("manganese_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铁元素块 */
    public static final DeferredBlock<Block> IRON_ELEMENT = registerElementBlocks("iron_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钴元素块 */
    public static final DeferredBlock<Block> COBALT_ELEMENT = registerElementBlocks("cobalt_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镍元素块 */
    public static final DeferredBlock<Block> NICKEL_ELEMENT = registerElementBlocks("nickel_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铜元素块 */
    public static final DeferredBlock<Block> COPPER_ELEMENT = registerElementBlocks("copper_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锌元素块 */
    public static final DeferredBlock<Block> ZINC_ELEMENT = registerElementBlocks("zinc_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镓元素块 */
    public static final DeferredBlock<Block> GALLIUM_ELEMENT = registerElementBlocks("gallium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锗元素块 */
    public static final DeferredBlock<Block> GERMANIUM_ELEMENT = registerElementBlocks("germanium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 砷元素块 */
    public static final DeferredBlock<Block> ARSENIC_ELEMENT = registerElementBlocks("arsenic_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 硒元素块 */
    public static final DeferredBlock<Block> SELENIUM_ELEMENT = registerElementBlocks("selenium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 溴元素块 */
    public static final DeferredBlock<Block> BROMINE_ELEMENT = registerElementBlocks("bromine_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氪元素块 */
    public static final DeferredBlock<Block> KRYPTON_ELEMENT = registerElementBlocks("krypton_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铷元素块 */
    public static final DeferredBlock<Block> RUBIDIUM_ELEMENT = registerElementBlocks("rubidium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锶元素块 */
    public static final DeferredBlock<Block> STRONTIUM_ELEMENT = registerElementBlocks("strontium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钇元素块 */
    public static final DeferredBlock<Block> YTTRIUM_ELEMENT = registerElementBlocks("yttrium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锆元素块 */
    public static final DeferredBlock<Block> ZIRCONIUM_ELEMENT = registerElementBlocks("zirconium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铌元素块 */
    public static final DeferredBlock<Block> NIOBIUM_ELEMENT = registerElementBlocks("niobium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钼元素块 */
    public static final DeferredBlock<Block> MOLYBDENUM_ELEMENT = registerElementBlocks("molybdenum_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锝元素块 */
    public static final DeferredBlock<Block> TECHNETIUM_ELEMENT = registerElementBlocks("technetium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钌元素块 */
    public static final DeferredBlock<Block> RUTHENIUM_ELEMENT = registerElementBlocks("ruthenium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铑元素块 */
    public static final DeferredBlock<Block> RHODIUM_ELEMENT = registerElementBlocks("rhodium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钯元素块 */
    public static final DeferredBlock<Block> PALLADIUM_ELEMENT = registerElementBlocks("palladium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 银元素块 */
    public static final DeferredBlock<Block> SILVER_ELEMENT = registerElementBlocks("silver_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镉元素块 */
    public static final DeferredBlock<Block> CADMIUM_ELEMENT = registerElementBlocks("cadmium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铟元素块 */
    public static final DeferredBlock<Block> INDIUM_ELEMENT = registerElementBlocks("indium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锡元素块 */
    public static final DeferredBlock<Block> TIN_ELEMENT = registerElementBlocks("tin_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锑元素块 */
    public static final DeferredBlock<Block> ANTIMONY_ELEMENT = registerElementBlocks("antimony_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 碲元素块 */
    public static final DeferredBlock<Block> TELLURIUM_ELEMENT = registerElementBlocks("tellurium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 碘元素块 */
    public static final DeferredBlock<Block> IODINE_ELEMENT = registerElementBlocks("iodine_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氙元素块 */
    public static final DeferredBlock<Block> XENON_ELEMENT = registerElementBlocks("xenon_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铯元素块 */
    public static final DeferredBlock<Block> CESIUM_ELEMENT = registerElementBlocks("cesium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钡元素块 */
    public static final DeferredBlock<Block> BARIUM_ELEMENT = registerElementBlocks("barium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镧元素块 */
    public static final DeferredBlock<Block> LANTHANUM_ELEMENT = registerElementBlocks("lanthanum_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铈元素块 */
    public static final DeferredBlock<Block> CERIUM_ELEMENT = registerElementBlocks("cerium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镨元素块 */
    public static final DeferredBlock<Block> PRASEODYMIUM_ELEMENT = registerElementBlocks("praseodymium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钕元素块 */
    public static final DeferredBlock<Block> NEODYMIUM_ELEMENT = registerElementBlocks("neodymium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钷元素块 */
    public static final DeferredBlock<Block> PROMETHIUM_ELEMENT = registerElementBlocks("promethium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钐元素块 */
    public static final DeferredBlock<Block> SAMARIUM_ELEMENT = registerElementBlocks("samarium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铕元素块 */
    public static final DeferredBlock<Block> EUROPIUM_ELEMENT = registerElementBlocks("europium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钆元素块 */
    public static final DeferredBlock<Block> GADOLINIUM_ELEMENT = registerElementBlocks("gadolinium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铽元素块 */
    public static final DeferredBlock<Block> TERBIUM_ELEMENT = registerElementBlocks("terbium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镝元素块 */
    public static final DeferredBlock<Block> DYSPROSIUM_ELEMENT = registerElementBlocks("dysprosium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钬元素块 */
    public static final DeferredBlock<Block> HOLMIUM_ELEMENT = registerElementBlocks("holmium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铒元素块 */
    public static final DeferredBlock<Block> ERBIUM_ELEMENT = registerElementBlocks("erbium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铥元素块 */
    public static final DeferredBlock<Block> THULIUM_ELEMENT = registerElementBlocks("thulium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镱元素块 */
    public static final DeferredBlock<Block> YTTERBIUM_ELEMENT = registerElementBlocks("ytterbium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镥元素块 */
    public static final DeferredBlock<Block> LUTETIUM_ELEMENT = registerElementBlocks("lutetium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铪元素块 */
    public static final DeferredBlock<Block> HAFNIUM_ELEMENT = registerElementBlocks("hafnium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钽元素块 */
    public static final DeferredBlock<Block> TANTALUM_ELEMENT = registerElementBlocks("tantalum_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钨元素块 */
    public static final DeferredBlock<Block> TUNGSTEN_ELEMENT = registerElementBlocks("tungsten_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铼元素块 */
    public static final DeferredBlock<Block> RHENIUM_ELEMENT = registerElementBlocks("rhenium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锇元素块 */
    public static final DeferredBlock<Block> OSMIUM_ELEMENT = registerElementBlocks("osmium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铱元素块 */
    public static final DeferredBlock<Block> IRIDIUM_ELEMENT = registerElementBlocks("iridium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铂元素块 */
    public static final DeferredBlock<Block> PLATINUM_ELEMENT = registerElementBlocks("platinum_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 金元素块 */
    public static final DeferredBlock<Block> GOLD_ELEMENT = registerElementBlocks("gold_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 汞元素块 */
    public static final DeferredBlock<Block> MERCURY_ELEMENT = registerElementBlocks("mercury_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铊元素块 */
    public static final DeferredBlock<Block> THALLIUM_ELEMENT = registerElementBlocks("thallium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铅元素块 */
    public static final DeferredBlock<Block> LEAD_ELEMENT = registerElementBlocks("lead_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铋元素块 */
    public static final DeferredBlock<Block> BISMUTH_ELEMENT = registerElementBlocks("bismuth_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钋元素块 */
    public static final DeferredBlock<Block> POLONIUM_ELEMENT = registerElementBlocks("polonium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 砹元素块 */
    public static final DeferredBlock<Block> ASTATINE_ELEMENT = registerElementBlocks("astatine_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 氡元素块 */
    public static final DeferredBlock<Block> RADON_ELEMENT = registerElementBlocks("radon_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钫元素块 */
    public static final DeferredBlock<Block> FRANCIUM_ELEMENT = registerElementBlocks("francium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镭元素块 */
    public static final DeferredBlock<Block> RADIUM_ELEMENT = registerElementBlocks("radium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锕元素块 */
    public static final DeferredBlock<Block> ACTINIUM_ELEMENT = registerElementBlocks("actinium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钍元素块 */
    public static final DeferredBlock<Block> THORIUM_ELEMENT = registerElementBlocks("thorium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镤元素块 */
    public static final DeferredBlock<Block> PROTACTINIUM_ELEMENT = registerElementBlocks("protactinium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铀元素块 */
    public static final DeferredBlock<Block> URANIUM_ELEMENT = registerElementBlocks("uranium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镎元素块 */
    public static final DeferredBlock<Block> NEPTUNIUM_ELEMENT = registerElementBlocks("neptunium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钚元素块 */
    public static final DeferredBlock<Block> PLUTONIUM_ELEMENT = registerElementBlocks("plutonium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镅元素块 */
    public static final DeferredBlock<Block> AMERICIUM_ELEMENT = registerElementBlocks("americium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锔元素块 */
    public static final DeferredBlock<Block> CURIUM_ELEMENT = registerElementBlocks("curium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锫元素块 */
    public static final DeferredBlock<Block> BERKELIUM_ELEMENT = registerElementBlocks("berkelium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锎元素块 */
    public static final DeferredBlock<Block> CALIFORNIUM_ELEMENT = registerElementBlocks("californium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锿元素块 */
    public static final DeferredBlock<Block> EINSTEINIUM_ELEMENT = registerElementBlocks("einsteinium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镄元素块 */
    public static final DeferredBlock<Block> FERMIUM_ELEMENT = registerElementBlocks("fermium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 钔元素块 */
    public static final DeferredBlock<Block> MENDELEVIUM_ELEMENT = registerElementBlocks("mendelevium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 锘元素块 */
    public static final DeferredBlock<Block> NOBELIUM_ELEMENT = registerElementBlocks("nobelium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 铹元素块 */
    public static final DeferredBlock<Block> LAWRENCIUM_ELEMENT = registerElementBlocks("lawrencium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𬬻元素块 */
    public static final DeferredBlock<Block> RUTHERFORDIUM_ELEMENT = registerElementBlocks("rutherfordium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𬭊元素块 */
    public static final DeferredBlock<Block> DUBNIUM_ELEMENT = registerElementBlocks("dubnium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𬭳元素块 */
    public static final DeferredBlock<Block> SEABORGIUM_ELEMENT = registerElementBlocks("seaborgium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𬭛元素块 */
    public static final DeferredBlock<Block> BOHRIUM_ELEMENT = registerElementBlocks("bohrium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𬭶元素块 */
    public static final DeferredBlock<Block> HASSIUM_ELEMENT = registerElementBlocks("hassium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 鿏元素块 */
    public static final DeferredBlock<Block> MEITNERIUM_ELEMENT = registerElementBlocks("meitnerium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𫟼元素块 */
    public static final DeferredBlock<Block> DARMSTADTIUM_ELEMENT = registerElementBlocks("darmstadtium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𬬭元素块 */
    public static final DeferredBlock<Block> ROENTGENIUM_ELEMENT = registerElementBlocks("roentgenium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 鿔元素块 */
    public static final DeferredBlock<Block> COPERNICIUM_ELEMENT = registerElementBlocks("copernicium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 鿭元素块 */
    public static final DeferredBlock<Block> NIHONIUM_ELEMENT = registerElementBlocks("nihonium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𫓧元素块 */
    public static final DeferredBlock<Block> FLEROVIUM_ELEMENT = registerElementBlocks("flerovium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镆元素块 */
    public static final DeferredBlock<Block> MOSCOVIUM_ELEMENT = registerElementBlocks("moscovium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 𫟷元素块 */
    public static final DeferredBlock<Block> LIVERMORIUM_ELEMENT = registerElementBlocks("livermorium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 鿬元素块 */
    public static final DeferredBlock<Block> TENNESSINE_ELEMENT = registerElementBlocks("tennessine_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 鿫元素块 */
    public static final DeferredBlock<Block> OGANESSON_ELEMENT = registerElementBlocks("oganesson_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 鑨元素块 */
    public static final DeferredBlock<Block> LONGIUM_ELEMENT = registerElementBlocks("longium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());
    /** 镾元素块 */
    public static final DeferredBlock<Block> MYSTERIUM_ELEMENT = registerElementBlocks("mysterium_element_block",2.4F, 12.0F, CustomRarity.MYTHIC.getValue());

    // ==================== 材料方块 ====================
    /** 可燃冰 */
    public static final DeferredBlock<Block> COMBUSTIBLE_ICE = BLOCKS.registerBlock("combustible_ice",
            Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ICE));
    /** 干冰 */
    public static final DeferredBlock<DryIceBlock> DRY_ICE = BLOCKS.registerBlock("dry_ice",
            DryIceBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ICE));
    /** 尘垢杂质方块 */
    public static final DeferredBlock<Block> GRIME_IMPURITIES_BLOCK = BLOCKS.registerBlock("grime_impurities_block",
            Block::new, () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(1.5F, 6.0F)
                    .sound(SoundType.GRAVEL)
                    .requiresCorrectToolForDrops());
}
