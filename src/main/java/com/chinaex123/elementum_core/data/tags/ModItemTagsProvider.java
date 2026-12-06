package com.chinaex123.elementum_core.data.tags;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.*;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import com.chinaex123.elementum_core.util.ContentRefs;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;

public class ModItemTagsProvider extends ItemTagsProvider {

    private static final Set<String> RADIOACTIVE_ELEMENTS = Set.of(
            "radon", "radium", "actinium", "thorium", "protactinium", "uranium", "plutonium",
            "americium", "curium", "berkelium", "californium", "einsteinium", "fermium",
            "mendelevium", "nobelium", "lawrencium");

    private static final Pattern RADIOACTIVE_PATTERN = Pattern.compile(
            "(?:^|[_-])(?:" + String.join("|", RADIOACTIVE_ELEMENTS) + ")(?:$|[_-])");

    private static boolean isRadioactive(String path) {
        return RADIOACTIVE_PATTERN.matcher(path).find();
    }
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, ElementumCore.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        var ingotsTag = this.tag(ECItemTags.INGOTS);
        var nuggetsTag = this.tag(ECItemTags.NUGGETS);
        var gearsTag = this.tag(ECItemTags.GEARS);
        var dustsTag = this.tag(ECItemTags.DUSTS);
        var platesTag = this.tag(ECItemTags.PLATES);
        var rodsTag = this.tag(ECItemTags.RODS);
        var wiresTag = this.tag(ECItemTags.WIRES);
        var crushedRawsTag = this.tag(ECItemTags.CRUSHED_RAW);
        var rawsTag = this.tag(ECItemTags.RAW_MATERIALS);
        var oresTag = this.tag(Tags.Items.ORES);
        var storageBlocksTag = this.tag(Tags.Items.STORAGE_BLOCKS);

        for (ECElementItems.OreItems oreItem : ECElementItems.OreItems.ALL_ORE_ITEMS) {
            String elementName = oreItem.INGOT.getId().getPath().replace("_ingot", "");

            if (!ContentRefs.isVanilla(oreItem.INGOT)) {
                ingotsTag.add(oreItem.INGOT.get());
                this.tag(ECItemTags.ingotTag(elementName)).add(oreItem.INGOT.get());
            }

            if (!ContentRefs.isVanilla(oreItem.NUGGET)) {
                nuggetsTag.add(oreItem.NUGGET.get());
                this.tag(ECItemTags.nuggetTag(elementName)).add(oreItem.NUGGET.get());
            }

            gearsTag.add(oreItem.GEAR.get());
            this.tag(ECItemTags.gearTag(elementName)).add(oreItem.GEAR.get());

            dustsTag.add(oreItem.DUST.get());
            this.tag(ECItemTags.dustTag(elementName)).add(oreItem.DUST.get());

            platesTag.add(oreItem.PLATE.get());
            this.tag(ECItemTags.plateTag(elementName)).add(oreItem.PLATE.get());

            rodsTag.add(oreItem.ROD.get());
            this.tag(ECItemTags.rodTag(elementName)).add(oreItem.ROD.get());

            wiresTag.add(oreItem.WIRE.get());
            this.tag(ECItemTags.wireTag(elementName)).add(oreItem.WIRE.get());

            if (!ContentRefs.isVanilla(oreItem.RAW)) {
                rawsTag.add(oreItem.RAW.get());
                this.tag(ECItemTags.rawTag(elementName)).add(oreItem.RAW.get());
            }

            crushedRawsTag.add(oreItem.CRUSHED_RAW.get());
            this.tag(ECItemTags.crushedRawTag(elementName)).add(oreItem.CRUSHED_RAW.get());
        }

        for (ECElementBlocks.OreBlocks oreBlock : ECElementBlocks.OreBlocks.ALL_ORE_BLOCKS) {
            String elementName = oreBlock.BLOCK.getId().getPath().replace("_block", "");

            if (!ContentRefs.isVanilla(oreBlock.BLOCK)) {
                storageBlocksTag.add(oreBlock.BLOCK.get().asItem());
                this.tag(ECItemTags.storageBlockTag(elementName)).add(oreBlock.BLOCK.get().asItem());
            }

            if (!ContentRefs.isVanilla(oreBlock.RAW_BLOCK)) {
                storageBlocksTag.add(oreBlock.RAW_BLOCK.get().asItem());
                this.tag(ECItemTags.rawStorageBlockTag(elementName)).add(oreBlock.RAW_BLOCK.get().asItem());
            }

            if (!ContentRefs.isVanilla(oreBlock.ORE)) {
                oresTag.add(oreBlock.ORE.get().asItem());
                this.tag(ECItemTags.oreTag(elementName)).add(oreBlock.ORE.get().asItem());
                this.tag(ECItemTags.stoneOreTag()).add(oreBlock.ORE.get().asItem());
            }

            if (!ContentRefs.isVanilla(oreBlock.DEEPSLATE_ORE)) {
                oresTag.add(oreBlock.DEEPSLATE_ORE.get().asItem());
                this.tag(ECItemTags.oreTag(elementName)).add(oreBlock.DEEPSLATE_ORE.get().asItem());
                this.tag(ECItemTags.deepslateOreTag()).add(oreBlock.DEEPSLATE_ORE.get().asItem());
            }

            if (!ContentRefs.isVanilla(oreBlock.NETHER_ORE)) {
                oresTag.add(oreBlock.NETHER_ORE.get().asItem());
                this.tag(ECItemTags.oreTag(elementName)).add(oreBlock.NETHER_ORE.get().asItem());
                this.tag(ECItemTags.netherOreTag()).add(oreBlock.NETHER_ORE.get().asItem());
            }

            if (!ContentRefs.isVanilla(oreBlock.END_ORE)) {
                oresTag.add(oreBlock.END_ORE.get().asItem());
                this.tag(ECItemTags.oreTag(elementName)).add(oreBlock.END_ORE.get().asItem());
                this.tag(ECItemTags.endOreTag()).add(oreBlock.END_ORE.get().asItem());
            }
        }

        for (ECMaterialBlocks.SpecialOreBlocks specialOre : ECMaterialBlocks.SpecialOreBlocks.ALL_SPECIAL_ORE_BLOCKS) {
            String oreName = specialOre.ORE.getId().getPath();

            oresTag.add(specialOre.ORE.get().asItem(), specialOre.DEEPSLATE_ORE.get().asItem(),
                    specialOre.NETHER_ORE.get().asItem(), specialOre.END_ORE.get().asItem());

            this.tag(ECItemTags.oreTag(oreName))
                    .add(specialOre.ORE.get().asItem(), specialOre.DEEPSLATE_ORE.get().asItem(),
                            specialOre.NETHER_ORE.get().asItem(), specialOre.END_ORE.get().asItem());

            this.tag(ECItemTags.stoneOreTag()).add(specialOre.ORE.get().asItem());
            this.tag(ECItemTags.deepslateOreTag()).add(specialOre.DEEPSLATE_ORE.get().asItem());
            this.tag(ECItemTags.netherOreTag()).add(specialOre.NETHER_ORE.get().asItem());
            this.tag(ECItemTags.endOreTag()).add(specialOre.END_ORE.get().asItem());
        }

        for (ECAlloys.Alloy alloy : ECAlloys.ALL) {
            String alloyName = alloy.name;

            if (alloy.INGOT != null) {
                ingotsTag.add(alloy.INGOT.get());
                this.tag(ECItemTags.ingotTag(alloyName)).add(alloy.INGOT.get());
            }

            nuggetsTag.add(alloy.NUGGET.get());
            this.tag(ECItemTags.nuggetTag(alloyName)).add(alloy.NUGGET.get());

            if (alloy.GEAR != null) {
                gearsTag.add(alloy.GEAR.get());
                this.tag(ECItemTags.gearTag(alloyName)).add(alloy.GEAR.get());
            }

            if (alloy.DUST != null) {
                dustsTag.add(alloy.DUST.get());
                this.tag(ECItemTags.dustTag(alloyName)).add(alloy.DUST.get());
            }

            if (alloy.PLATE != null) {
                platesTag.add(alloy.PLATE.get());
                this.tag(ECItemTags.plateTag(alloyName)).add(alloy.PLATE.get());
            }

            if (alloy.ROD != null) {
                rodsTag.add(alloy.ROD.get());
                this.tag(ECItemTags.rodTag(alloyName)).add(alloy.ROD.get());
            }

            if (alloy.WIRE != null) {
                wiresTag.add(alloy.WIRE.get());
                this.tag(ECItemTags.wireTag(alloyName)).add(alloy.WIRE.get());
            }

            storageBlocksTag.add(alloy.BLOCK.get().asItem());
            this.tag(ECItemTags.storageBlockTag(alloyName)).add(alloy.BLOCK.get().asItem());
        }

        this.tag(ECItemTags.FROZEN)
                .addTag(Tags.Items.TOOLS)
                .addTag(Tags.Items.ARMORS);

        this.tag(ECItemTags.FROZEN_INJURED_ITEMS)
                .add(ECElementItems.LIQUID_HELIUM_BUCKET.get())
                .add(ECElementItems.LIQUID_HYDROGEN_BUCKET.get())
                .add(ECElementItems.LIQUID_NEON_BUCKET.get())
                .add(ECElementItems.LIQUID_FLUORINE_BUCKET.get())
                .add(ECElementItems.LIQUID_OXYGEN_BUCKET.get())
                .add(ECElementItems.LIQUID_NITROGEN_BUCKET.get())
                .add(ECMaterialItems.LIQUID_AIR_BUCKET.get())
                .add(ECElementItems.LIQUID_ARGON_BUCKET.get())
                .add(ECCompoundItems.LIQUEFIED_NATURAL_GAS_BUCKET.get())
                .add(ECElementItems.LIQUID_KRYPTON_BUCKET.get())
                .add(ECElementItems.LIQUID_XENON_BUCKET.get())
                .add(ECMaterialItems.LIQUID_ETHYLENE_BUCKET.get())
                .add(ECElementItems.LIQUID_CHLORINE_BUCKET.get())
                .add(ECElementItems.LIQUID_FLEROVIUM_BUCKET.get());
        this.tag(ECItemTags.FROZEN_INJURED_ITEMS).add(ECMaterialItems.DRY_ICE.get());

        for (ECElementItems.OreItems ore : ECElementItems.OreItems.ALL_ORE_ITEMS) {
            if (!isRadioactive(ore.INGOT.getId().getPath())) {
                continue;
            }
            this.tag(ECItemTags.RADIATION_ITEMS).add(
                    ore.INGOT.get(), ore.NUGGET.get(), ore.GEAR.get(), ore.DUST.get(),
                    ore.PLATE.get(), ore.ROD.get(), ore.WIRE.get(),
                    ore.CRUSHED_RAW.get(), ore.RAW.get());
        }
        for (ECElementBlocks.OreBlocks ore : ECElementBlocks.OreBlocks.ALL_ORE_BLOCKS) {
            if (!isRadioactive(ore.BLOCK.getId().getPath())) {
                continue;
            }
            this.tag(ECItemTags.RADIATION_ITEMS).add(
                    ore.BLOCK.get().asItem(), ore.RAW_BLOCK.get().asItem(),
                    ore.ORE.get().asItem(), ore.DEEPSLATE_ORE.get().asItem(),
                    ore.NETHER_ORE.get().asItem(), ore.END_ORE.get().asItem());
        }
        ECIsotopeItems.ITEMS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                this.tag(ECItemTags.RADIATION_ITEMS).add(holder.get());
            }
        });
        ECMaterialItems.ITEMS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                this.tag(ECItemTags.RADIATION_ITEMS).add(holder.get());
            }
        });
        ECCompoundItems.ITEMS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                this.tag(ECItemTags.RADIATION_ITEMS).add(holder.get());
            }
        });

        this.tag(ECItemTags.WATER_DISSOLVES)
                .add(ECCompoundItems.CALCIUM_OXIDE_LIME.get())
                .add(ECCompoundItems.MAGNESIUM_OXIDE.get())
                .add(ECCompoundItems.BARIUM_OXIDE.get())
                .add(ECCompoundItems.STRONTIUM_OXIDE.get())
                .add(ECCompoundItems.SODIUM_PEROXIDE.get())
                .add(ECCompoundItems.ALUMINUM_CHLORIDE.get())
                .add(ECCompoundItems.HAFNIUM_OXYCHLORIDE.get())
                .add(ECCompoundItems.ZIRCONYL_CHLORIDE.get())
                .add(ECCompoundItems.PHOSPHORUS_PENTOXIDE.get())
                .add(ECCompoundItems.SODIUM_SILICATE.get())
                .add(ECCompoundItems.CALCIUM_SILICATE.get())
                .add(ECCompoundItems.TRISODIUM_PHOSPHATE.get())
                .add(ECCompoundItems.AMMONIUM_HYDRIDE.get())
                .add(ECCompoundItems.LITHIUM_CHLORIDE.get())
                .add(ECCompoundItems.CALCIUM_CHLORIDE.get())
                .add(ECCompoundItems.MAGNESIUM_CHLORIDE.get())
                .add(ECCompoundItems.POTASSIUM_HYDROXIDE.get())
                .add(ECCompoundItems.SODIUM_HYDROXIDE.get())
                .add(ECCompoundItems.POTASSIUM_CYANIDE.get())
                .add(ECCompoundItems.SODIUM_CYANIDE.get());

        for (ECElementItems.OreItems ore : ECElementItems.OreItems.ALL_ORE_ITEMS) {
            String path = ore.INGOT.getId().getPath();
            if (path.startsWith("lithium_") || path.startsWith("sodium_")
                    || path.startsWith("potassium_") || path.startsWith("rubidium_")
                    || path.startsWith("cesium_")) {
                this.tag(ECItemTags.WATER_EXPLODES)
                        .add(ore.INGOT.get(), ore.NUGGET.get(), ore.DUST.get(), ore.CRUSHED_RAW.get());
            }
        }

    }
}
