package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.block.GlassBarBlock;
import com.chinaex123.elementum_core.block.GlassBarBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ECLabwareBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ElementumCore.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ElementumCore.MODID);

    /** 玻璃罐。 */
    public static final DeferredBlock<GlassBarBlock> GLASS_BAR = BLOCKS.registerBlock("glass_bar",
            props -> new GlassBarBlock(1000,
                    Shapes.box(4.0D / 16.0D, 0.0D, 4.0D / 16.0D, 12.0D / 16.0D, 8.0D / 16.0D, 12.0D / 16.0D),
                    new AABB(5.0D / 16.0D, 1.0D / 16.0D, 5.0D / 16.0D, 11.0D / 16.0D, 7.0D / 16.0D, 11.0D / 16.0D),
                    ECMaterialItems.GLASS_BAR,
                    props),
            ECLabwareBlocks::glassProperties);

    /** 大型玻璃罐。 */
    public static final DeferredBlock<GlassBarBlock> LARGE_GLASS_BAR = BLOCKS.registerBlock("large_glass_bar",
            props -> new GlassBarBlock(2000,
                    Shapes.box(2.0D / 16.0D, 0.0D, 2.0D / 16.0D, 14.0D / 16.0D, 12.0D / 16.0D, 14.0D / 16.0D),
                    new AABB(3.0D / 16.0D, 1.0D / 16.0D, 3.0D / 16.0D, 13.0D / 16.0D, 11.0D / 16.0D, 13.0D / 16.0D),
                    ECMaterialItems.LARGE_GLASS_BAR,
                    props),
            ECLabwareBlocks::glassProperties);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlassBarBlockEntity>> GLASS_BAR_ENTITY =
            BLOCK_ENTITIES.register("glass_bar", () -> new BlockEntityType<>(
                    GlassBarBlockEntity::new, GLASS_BAR.get(), LARGE_GLASS_BAR.get()));

    private static BlockBehaviour.Properties glassProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.NONE)
                .sound(SoundType.GLASS)
                .strength(0.3F)
                .noOcclusion()
                .isViewBlocking((state, level, pos, aabb) -> false)
                .isSuffocating((state, level, pos) -> false);
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        BLOCK_ENTITIES.register(eventBus);
    }
}
