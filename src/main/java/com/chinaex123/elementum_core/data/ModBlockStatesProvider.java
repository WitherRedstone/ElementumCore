package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECAlloys;
import com.chinaex123.elementum_core.init.ECElementBlocks;
import com.chinaex123.elementum_core.init.ECMaterialBlocks;
import com.chinaex123.elementum_core.util.MaterialName;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStatesProvider extends BlockStateProvider {
    public ModBlockStatesProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ElementumCore.MODID, exFileHelper);
    }

    protected void registerStatesAndModels() {
        ECElementBlocks.OreBlocks.ALL_BLOCKS.forEach(this::simpleBlock);

        for (ECMaterialBlocks.SpecialOreBlocks ore : ECMaterialBlocks.SpecialOreBlocks.ALL_SPECIAL_ORE_BLOCKS) {
            specialBlock(ore.ORE);
            specialBlock(ore.DEEPSLATE_ORE);
            specialBlock(ore.NETHER_ORE);
            specialBlock(ore.END_ORE);
        }

        ECAlloys.ALL.forEach(alloy -> alloyBlock(alloy.BLOCK));

        basicElementBlock(ECMaterialBlocks.HYDROGEN_ELEMENT);
        basicElementBlock(ECMaterialBlocks.HELIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LITHIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BERYLLIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BORON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CARBON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NITROGEN_ELEMENT);
        basicElementBlock(ECMaterialBlocks.OXYGEN_ELEMENT);
        basicElementBlock(ECMaterialBlocks.FLUORINE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NEON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SODIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MAGNESIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ALUMINUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SILICON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PHOSPHORUS_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SULFUR_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CHLORINE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ARGON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.POTASSIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CALCIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SCANDIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TITANIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.VANADIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CHROMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MANGANESE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.IRON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.COBALT_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NICKEL_ELEMENT);
        basicElementBlock(ECMaterialBlocks.COPPER_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ZINC_ELEMENT);
        basicElementBlock(ECMaterialBlocks.GALLIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.GERMANIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ARSENIC_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SELENIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BROMINE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.KRYPTON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RUBIDIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.STRONTIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.YTTRIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ZIRCONIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NIOBIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MOLYBDENUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TECHNETIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RUTHENIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RHODIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PALLADIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SILVER_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CADMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.INDIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TIN_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ANTIMONY_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TELLURIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.IODINE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.XENON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CESIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BARIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LANTHANUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CERIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PRASEODYMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NEODYMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PROMETHIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SAMARIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.EUROPIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.GADOLINIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TERBIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.DYSPROSIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.HOLMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ERBIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.THULIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.YTTERBIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LUTETIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.HAFNIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TANTALUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TUNGSTEN_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RHENIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.OSMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.IRIDIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PLATINUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.GOLD_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MERCURY_ELEMENT);
        basicElementBlock(ECMaterialBlocks.THALLIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LEAD_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BISMUTH_ELEMENT);
        basicElementBlock(ECMaterialBlocks.POLONIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ASTATINE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RADON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.FRANCIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RADIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ACTINIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.THORIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PROTACTINIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.URANIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NEPTUNIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.PLUTONIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.AMERICIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CURIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BERKELIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.CALIFORNIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.EINSTEINIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.FERMIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MENDELEVIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NOBELIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LAWRENCIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.RUTHERFORDIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.DUBNIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.SEABORGIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.BOHRIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.HASSIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MEITNERIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.DARMSTADTIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.ROENTGENIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.COPERNICIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.NIHONIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.FLEROVIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MOSCOVIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LIVERMORIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.TENNESSINE_ELEMENT);
        basicElementBlock(ECMaterialBlocks.OGANESSON_ELEMENT);
        basicElementBlock(ECMaterialBlocks.LONGIUM_ELEMENT);
        basicElementBlock(ECMaterialBlocks.MYSTERIUM_ELEMENT);

        // ==================== 材料方块 ====================
        // 贴图路径：textures/block/<方块>.png
        materialBlock(ECMaterialBlocks.COMBUSTIBLE_ICE, true); // 可燃冰：和冰一样透明
        materialBlock(ECMaterialBlocks.DRY_ICE, false);
        // 尘垢杂质方块：方块名带 _block，贴图是 block/grime_impurities.png
        materialBlock(ECMaterialBlocks.GRIME_IMPURITIES_BLOCK, "grime_impurities");

    }

    /** 材料方块：贴图放默认位置 textures/block/&lt;方块名&gt;.png */
    private void materialBlock(DeferredBlock<? extends Block> block, boolean translucent) {
        String blockName = block.getId().getPath();

        BlockModelBuilder model = models()
                .withExistingParent(blockName, ResourceLocation.withDefaultNamespace("block/cube_all"))
                .texture("all", ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "block/" + blockName));

        if (translucent) {
            model.renderType("minecraft:translucent");
        }

        simpleBlockWithItem(block.get(), model);
    }

    private void materialBlock(DeferredBlock<? extends Block> block, String textureName) {
        String blockName = block.getId().getPath();

        BlockModelBuilder model = models()
                .withExistingParent(blockName, ResourceLocation.withDefaultNamespace("block/cube_all"))
                .texture("all", ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "block/" + textureName));

        simpleBlockWithItem(block.get(), model);
    }

    private void simpleBlock(DeferredBlock<?> block) {
        String blockName = block.getId().getPath();
        String materialName = MaterialName.extractBlockMaterialName(blockName);

        ModelFile model = models().cubeAll(blockName,
                ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "block/elements/" + materialName + "/" + blockName));

        simpleBlock(block.get(), model);
    }

    private void specialBlock(DeferredBlock<?> block) {
        String blockName = block.getId().getPath();
        String materialName = MaterialName.extractBlockMaterialName(blockName);

        ModelFile model = models().cubeAll(blockName,
                ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "block/special/" + materialName + "/" + blockName));

        simpleBlock(block.get(), model);
    }

    private void alloyBlock(DeferredBlock<?> block) {
        String blockName = block.getId().getPath();
        String materialName = MaterialName.extractBlockMaterialName(blockName);

        ModelFile model = models().cubeAll(blockName,
                ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "block/alloy/" + materialName + "/" + blockName));

        simpleBlock(block.get(), model);
    }

    private void basicElementBlock(DeferredBlock<? extends Block> block) {
        String blockName = block.getId().getPath();
        String materialName = MaterialName.extractBlockMaterialName(blockName);

        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                ElementumCore.MODID, "block/elements/" + materialName + "/" + blockName);

        ModelFile model = models()
                .withExistingParent(blockName, ResourceLocation.withDefaultNamespace("block/cube_all"))
                .texture("all", texture);

        simpleBlockWithItem(block.get(), model);
    }
}
