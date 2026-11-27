package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/** 合金材料 */
public final class ECAlloys {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ElementumCore.MODID);

    /** 所有合金。 */
    public static final List<Alloy> ALL = new ArrayList<>();
    /** 所有由本类注册的物品（用于物品模型生成等批量处理）。 */
    public static final List<DeferredItem<?>> ALL_ITEMS = new ArrayList<>();
    /** 所有由本类注册的方块（用于方块状态 / 战利品表等批量处理）。 */
    public static final List<DeferredBlock<Block>> ALL_BLOCKS = new ArrayList<>();

    // ==================== 钢 ====================
    /** 碳钢 */
    public static final Alloy CARBON_STEEL = new Alloy("carbon_steel");
    /** 304不锈钢 */
    public static final Alloy STAINLESS_STEEL_304 = new Alloy("stainless_steel_304");
    /** 430铁素体不锈钢 */
    public static final Alloy FERRITIC_STAINLESS_STEEL_430 = new Alloy("ferritic_stainless_steel_430");
    /** 哈德菲尔德锰钢 */
    public static final Alloy HADFIELD_MANGANESE_STEEL = new Alloy("hadfield_manganese_steel");
    /** 硅钢（电工钢） */
    public static final Alloy ELECTRICAL_STEEL = new Alloy("electrical_steel");
    /** 高速钢 M2 */
    public static final Alloy HIGH_SPEED_STEEL_M2 = new Alloy("high_speed_steel_m2");
    /** 模具钢 */
    public static final Alloy DIE_STEEL = new Alloy("die_steel");
    /** 生铁 */
    public static final Alloy PIG_IRON = new Alloy("pig_iron");

    // ==================== 铜合金 ====================
    /** 黄铜（弹壳黄铜） */
    public static final Alloy CARTRIDGE_BRASS = new Alloy("cartridge_brass");
    /** 锡青铜 */
    public static final Alloy TIN_BRONZE = new Alloy("tin_bronze");
    /** 白铜 */
    public static final Alloy CUPRONICKEL = new Alloy("cupronickel");
    /** 铍铜 */
    public static final Alloy BERYLLIUM_COPPER = new Alloy("beryllium_copper");
    /** 钨铜 */
    public static final Alloy TUNGSTEN_COPPER = new Alloy("tungsten_copper");
    /** 康铜 */
    public static final Alloy CONSTANTAN = new Alloy("constantan");

    // ==================== 轻合金 ====================
    /** 超硬铝 7075 */
    public static final Alloy ALUMINUM_7075 = new Alloy("aluminum_7075");
    /** 钛合金 TC4（Grade 5） */
    public static final Alloy TITANIUM_GRADE_5 = new Alloy("titanium_grade_5");

    // ==================== 镍基 / 锆基 ====================
    /** 蒙乃尔 400 */
    public static final Alloy MONEL_400 = new Alloy("monel_400");
    /** 因康镍 600 */
    public static final Alloy INCONEL_600 = new Alloy("inconel_600");
    /** 锆合金（Zircaloy） */
    public static final Alloy ZIRCALOY = new Alloy("zircaloy");

    // ==================== 贵金属 / 磁性 ====================
    /** 因瓦合金（殷钢） */
    public static final Alloy INVAR = new Alloy("invar");
    /** 玫瑰金 */
    public static final Alloy ROSE_GOLD = new Alloy("rose_gold");
    /** 钕磁铁 */
    public static final Alloy NEODYMIUM_MAGNET = new Alloy("neodymium_magnet");

    // ==================== 只有粒 + 块 ====================
    /** 磁铁（仅磁铁粒与磁铁块） */
    public static final Alloy MAGNET = new Alloy("magnet", false);

    private ECAlloys() {
    }

    /**
     * 一种合金材料。
     */
    public static final class Alloy {
        /** 注册名（不含后缀）。 */
        public final String name;
        /** 是否为完整八件套。 */
        public final boolean full;

        public final @Nullable DeferredItem<Item> INGOT;
        public final DeferredItem<Item> NUGGET;
        public final @Nullable DeferredItem<Item> GEAR;
        public final @Nullable DeferredItem<Item> DUST;
        public final @Nullable DeferredItem<Item> PLATE;
        public final @Nullable DeferredItem<Item> ROD;
        public final @Nullable DeferredItem<Item> WIRE;

        public final DeferredBlock<Block> BLOCK;
        public final DeferredItem<BlockItem> BLOCK_ITEM;

        private Alloy(String name) {
            this(name, true);
        }

        private Alloy(String name, boolean full) {
            this.name = name;
            this.full = full;

            INGOT = full ? registerItem(name + "_ingot") : null;
            NUGGET = registerItem(name + "_nugget");
            GEAR = full ? registerItem(name + "_gear") : null;
            DUST = full ? registerItem(name + "_dust") : null;
            PLATE = full ? registerItem(name + "_plate") : null;
            ROD = full ? registerItem(name + "_rod") : null;
            WIRE = full ? registerItem(name + "_wire") : null;

            String blockName = name + "_block";
            BLOCK = BLOCKS.register(blockName, () -> new Block(Block.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()));
            BLOCK_ITEM = ITEMS.register(blockName, () -> new BlockItem(BLOCK.get(), new Item.Properties().rarity(Rarity.COMMON)));
            ALL_BLOCKS.add(BLOCK);
            ALL_ITEMS.add(BLOCK_ITEM);

            ALL.add(this);
        }

        private static DeferredItem<Item> registerItem(String id) {
            DeferredItem<Item> item = ITEMS.register(id, () -> new Item(new Item.Properties().rarity(Rarity.COMMON)));
            ALL_ITEMS.add(item);
            return item;
        }

        /** 该合金参与「锭 ↔ 粒」与「锭 ↔ 块」两条链；磁铁用「粒 ↔ 块」。 */
        public boolean hasIngot() {
            return INGOT != null;
        }

        /** 按 锭/粒/齿轮/粉/板/棍/线/块 的顺序放进创造页。 */
        public void addToCreativeTab(java.util.function.Consumer<ItemStack> output) {
            if (INGOT != null) {
                output.accept(new ItemStack(INGOT.get()));
            }
            output.accept(new ItemStack(NUGGET.get()));
            if (GEAR != null) {
                output.accept(new ItemStack(GEAR.get()));
            }
            if (DUST != null) {
                output.accept(new ItemStack(DUST.get()));
            }
            if (PLATE != null) {
                output.accept(new ItemStack(PLATE.get()));
            }
            if (ROD != null) {
                output.accept(new ItemStack(ROD.get()));
            }
            if (WIRE != null) {
                output.accept(new ItemStack(WIRE.get()));
            }
            output.accept(new ItemStack(BLOCK_ITEM.get()));
        }
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        BLOCKS.register(eventBus);
    }
}
