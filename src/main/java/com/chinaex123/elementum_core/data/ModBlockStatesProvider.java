package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECElementBlocks;
import com.chinaex123.elementum_core.init.ECMaterialBlocks;
import com.chinaex123.elementum_core.util.MaterialName;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStatesProvider extends BlockStateProvider {
    public ModBlockStatesProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ElementumCore.MODID, exFileHelper);
    }

    protected void registerStatesAndModels() {
        // 元素矿石（含原版链接的铁/金矿石会被 ALL_BLOCKS 排除）
        ECElementBlocks.OreBlocks.ALL_BLOCKS.forEach(this::simpleBlock);

        // 特殊矿物方块（锂云母、磷灰石等）：主世界 / 深层 / 下界 / 末地 四种变体
        for (ECMaterialBlocks.SpecialOreBlocks ore : ECMaterialBlocks.SpecialOreBlocks.ALL_SPECIAL_ORE_BLOCKS) {
            simpleBlock(ore.ORE);
            simpleBlock(ore.DEEPSLATE_ORE);
            simpleBlock(ore.NETHER_ORE);
            simpleBlock(ore.END_ORE);
        }
    }

    private void simpleBlock(DeferredBlock<?> block) {
        String blockName = block.getId().getPath();
        String materialName = MaterialName.extractBlockMaterialName(blockName);

        ModelFile model = models().cubeAll(blockName,
                ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "block/elements/" + materialName + "/" + blockName));

        simpleBlock(block.get(), model);
    }
}
