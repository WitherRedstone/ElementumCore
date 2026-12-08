package com.chinaex123.elementum_core.data.tags;

import net.minecraft.resources.ResourceKey;

import com.chinaex123.elementum_core.init.ECAlloys;
import com.chinaex123.elementum_core.init.ECElementBlocks;
import com.chinaex123.elementum_core.init.ECMaterialBlocks;
import com.chinaex123.elementum_core.init.tags.ECBlockTags;
import com.chinaex123.elementum_core.util.ContentRefs;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, lookupProvider, modId);
    }

    private static ResourceKey<Block> blockTagKey(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }

    @SuppressWarnings({"unchecked", "varargs"})
    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        var beaconBaseTag = this.tag(BlockTags.BEACON_BASE_BLOCKS);
        var storageBlockTag = this.tag(Tags.BlockItems.STORAGE_BLOCKS.block());
        var stoneToolTag = this.tag(BlockTags.NEEDS_STONE_TOOL);
        var pickaxeTag = this.tag(BlockTags.MINEABLE_WITH_PICKAXE);
        var ironToolTag = this.tag(BlockTags.NEEDS_IRON_TOOL);
        var diamondToolTag = this.tag(BlockTags.NEEDS_DIAMOND_TOOL);
        var oresTag = this.tag(Tags.BlockItems.ORES.block());

        for (ECElementBlocks.OreBlocks oreBlock : ECElementBlocks.OreBlocks.ALL_ORE_BLOCKS) {
            String elementName = oreBlock.BLOCK.getId().getPath().replace("_block", "");

            if (!ContentRefs.isVanilla(oreBlock.BLOCK)) {
                beaconBaseTag.add(blockTagKey(oreBlock.BLOCK.get()));
                storageBlockTag.add(blockTagKey(oreBlock.BLOCK.get()));
                this.tag(ECBlockTags.storageBlockTag(elementName)).add(blockTagKey(oreBlock.BLOCK.get()));
            }

            if (!ContentRefs.isVanilla(oreBlock.RAW_BLOCK)) {
                storageBlockTag.add(blockTagKey(oreBlock.RAW_BLOCK.get()));
                this.tag(ECBlockTags.rawStorageBlockTag(elementName)).add(blockTagKey(oreBlock.RAW_BLOCK.get()));
            }

            if (!ContentRefs.isVanilla(oreBlock.ORE)) {
                oresTag.add(blockTagKey(oreBlock.ORE.get()));
                this.tag(ECBlockTags.oreTag(elementName)).add(blockTagKey(oreBlock.ORE.get()));
                this.tag(ECBlockTags.stoneOreTag()).add(blockTagKey(oreBlock.ORE.get()));
            }

            if (!ContentRefs.isVanilla(oreBlock.DEEPSLATE_ORE)) {
                oresTag.add(blockTagKey(oreBlock.DEEPSLATE_ORE.get()));
                this.tag(ECBlockTags.oreTag(elementName)).add(blockTagKey(oreBlock.DEEPSLATE_ORE.get()));
                this.tag(ECBlockTags.deepslateOreTag()).add(blockTagKey(oreBlock.DEEPSLATE_ORE.get()));
            }

            if (!ContentRefs.isVanilla(oreBlock.NETHER_ORE)) {
                oresTag.add(blockTagKey(oreBlock.NETHER_ORE.get()));
                this.tag(ECBlockTags.oreTag(elementName)).add(blockTagKey(oreBlock.NETHER_ORE.get()));
                this.tag(ECBlockTags.netherOreTag()).add(blockTagKey(oreBlock.NETHER_ORE.get()));
            }

            if (!ContentRefs.isVanilla(oreBlock.END_ORE)) {
                oresTag.add(blockTagKey(oreBlock.END_ORE.get()));
                this.tag(ECBlockTags.oreTag(elementName)).add(blockTagKey(oreBlock.END_ORE.get()));
                this.tag(ECBlockTags.endOreTag()).add(blockTagKey(oreBlock.END_ORE.get()));
            }

            boolean stoneTier = "iron".equals(elementName) || "copper".equals(elementName);
            boolean ironTier = "gold".equals(elementName) || "aluminum".equals(elementName) || "zinc".equals(elementName) ||
                    "silver".equals(elementName) || "tin".equals(elementName) || "osmium".equals(elementName) ||
                    "platinum".equals(elementName) || "lead".equals(elementName) || "uranium".equals(elementName) ||
                    "nickel".equals(elementName);

            for (DeferredHolder<Block, Block> block : List.of(oreBlock.BLOCK, oreBlock.RAW_BLOCK, oreBlock.ORE,
                    oreBlock.DEEPSLATE_ORE, oreBlock.NETHER_ORE, oreBlock.END_ORE)) {
                if (ContentRefs.isVanilla(block)) {
                    continue;
                }

                pickaxeTag.add(blockTagKey(block.get()));

                if (stoneTier) {
                    if (block == oreBlock.NETHER_ORE || block == oreBlock.END_ORE) {
                        ironToolTag.add(blockTagKey(block.get()));
                    } else {
                        stoneToolTag.add(blockTagKey(block.get()));
                    }
                } else if (ironTier) {
                    ironToolTag.add(blockTagKey(block.get()));
                } else {
                    diamondToolTag.add(blockTagKey(block.get()));
                }
            }
        }

        for (ECMaterialBlocks.SpecialOreBlocks specialOre : ECMaterialBlocks.SpecialOreBlocks.ALL_SPECIAL_ORE_BLOCKS) {
            String oreName = specialOre.ORE.getId().getPath();

            pickaxeTag.add(blockTagKey(specialOre.ORE.get()), blockTagKey(specialOre.DEEPSLATE_ORE.get()), blockTagKey(specialOre.NETHER_ORE.get()), blockTagKey(specialOre.END_ORE.get()));
            diamondToolTag.add(blockTagKey(specialOre.ORE.get()), blockTagKey(specialOre.DEEPSLATE_ORE.get()), blockTagKey(specialOre.NETHER_ORE.get()), blockTagKey(specialOre.END_ORE.get()));
            oresTag.add(blockTagKey(specialOre.ORE.get()), blockTagKey(specialOre.DEEPSLATE_ORE.get()), blockTagKey(specialOre.NETHER_ORE.get()), blockTagKey(specialOre.END_ORE.get()));

            this.tag(ECBlockTags.oreTag(oreName)).add(blockTagKey(specialOre.ORE.get()), blockTagKey(specialOre.DEEPSLATE_ORE.get()), blockTagKey(specialOre.NETHER_ORE.get()), blockTagKey(specialOre.END_ORE.get()));

            this.tag(ECBlockTags.stoneOreTag()).add(blockTagKey(specialOre.ORE.get()));
            this.tag(ECBlockTags.deepslateOreTag()).add(blockTagKey(specialOre.DEEPSLATE_ORE.get()));
            this.tag(ECBlockTags.netherOreTag()).add(blockTagKey(specialOre.NETHER_ORE.get()));
            this.tag(ECBlockTags.endOreTag()).add(blockTagKey(specialOre.END_ORE.get()));
        }

        // ==================== 合金块 ====================
        for (ECAlloys.Alloy alloy : ECAlloys.ALL) {
            pickaxeTag.add(blockTagKey(alloy.BLOCK.get()));
            ironToolTag.add(blockTagKey(alloy.BLOCK.get()));
            beaconBaseTag.add(blockTagKey(alloy.BLOCK.get()));
            storageBlockTag.add(blockTagKey(alloy.BLOCK.get()));
            this.tag(ECBlockTags.storageBlockTag(alloy.name)).add(blockTagKey(alloy.BLOCK.get()));
        }

        // ==================== 材料方块 ====================
        pickaxeTag.add(
                blockTagKey(ECMaterialBlocks.COMBUSTIBLE_ICE.get()),
                blockTagKey(ECMaterialBlocks.DRY_ICE.get()),
                blockTagKey(ECMaterialBlocks.GRIME_IMPURITIES_BLOCK.get())
        );

        // ==================== 元素块 ====================
        for (DeferredHolder<Block, ? extends Block> holder : ECMaterialBlocks.BLOCKS.getEntries()) {
            var elementBlockTag = this.tag(ECBlockTags.elementBlockTag());
            String path = holder.getId().getPath().toLowerCase(java.util.Locale.ROOT);
            if (!path.endsWith("_element_block")) {
                continue;
            }

            String elementName = path.substring(0, path.length() - "_element_block".length());
            this.tag(ECBlockTags.elementTag(elementName)).add(blockTagKey(holder.get()));
            elementBlockTag.add(blockTagKey(holder.get()));
            pickaxeTag.add(blockTagKey(holder.get()));
            diamondToolTag.add(blockTagKey(holder.get()));
        }
    }
}