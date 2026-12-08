package com.chinaex123.elementum_core.data.tags;

import com.chinaex123.elementum_core.init.*;
import com.chinaex123.elementum_core.init.tags.ECItemTags;
import com.chinaex123.elementum_core.util.ContentRefs;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, lookupProvider, modId);
    }

    private static final Set<String> RADIOACTIVE_ELEMENTS = Set.of(
            "radon", "radium", "actinium", "thorium", "protactinium", "uranium", "plutonium",
            "americium", "curium", "berkelium", "californium", "einsteinium", "fermium",
            "mendelevium", "nobelium", "lawrencium");

    private static final Pattern RADIOACTIVE_PATTERN = Pattern.compile(
            "(?:^|[_-])(?:" + String.join("|", RADIOACTIVE_ELEMENTS) + ")(?:$|[_-])");

    private static boolean isRadioactive(String path) {
        return RADIOACTIVE_PATTERN.matcher(path).find();
    }
    private static ResourceKey<Item> itemTagKey(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
    }

    @SuppressWarnings({"unchecked", "varargs"})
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
        var oresTag = this.tag(Tags.BlockItems.ORES.item());
        var storageBlocksTag = this.tag(Tags.BlockItems.STORAGE_BLOCKS.item());

        for (ECElementItems.OreItems oreItem : ECElementItems.OreItems.ALL_ORE_ITEMS) {
            String elementName = oreItem.INGOT.getId().getPath().replace("_ingot", "");

            if (!ContentRefs.isVanilla(oreItem.INGOT)) {
                ingotsTag.add(itemTagKey(oreItem.INGOT.get()));
                this.tag(ECItemTags.ingotTag(elementName)).add(itemTagKey(oreItem.INGOT.get()));
            }

            if (!ContentRefs.isVanilla(oreItem.NUGGET)) {
                nuggetsTag.add(itemTagKey(oreItem.NUGGET.get()));
                this.tag(ECItemTags.nuggetTag(elementName)).add(itemTagKey(oreItem.NUGGET.get()));
            }

            gearsTag.add(itemTagKey(oreItem.GEAR.get()));
            this.tag(ECItemTags.gearTag(elementName)).add(itemTagKey(oreItem.GEAR.get()));

            dustsTag.add(itemTagKey(oreItem.DUST.get()));
            this.tag(ECItemTags.dustTag(elementName)).add(itemTagKey(oreItem.DUST.get()));

            platesTag.add(itemTagKey(oreItem.PLATE.get()));
            this.tag(ECItemTags.plateTag(elementName)).add(itemTagKey(oreItem.PLATE.get()));

            rodsTag.add(itemTagKey(oreItem.ROD.get()));
            this.tag(ECItemTags.rodTag(elementName)).add(itemTagKey(oreItem.ROD.get()));

            wiresTag.add(itemTagKey(oreItem.WIRE.get()));
            this.tag(ECItemTags.wireTag(elementName)).add(itemTagKey(oreItem.WIRE.get()));

            if (!ContentRefs.isVanilla(oreItem.RAW)) {
                rawsTag.add(itemTagKey(oreItem.RAW.get()));
                this.tag(ECItemTags.rawTag(elementName)).add(itemTagKey(oreItem.RAW.get()));
            }

            crushedRawsTag.add(itemTagKey(oreItem.CRUSHED_RAW.get()));
            this.tag(ECItemTags.crushedRawTag(elementName)).add(itemTagKey(oreItem.CRUSHED_RAW.get()));
        }

        for (ECElementBlocks.OreBlocks oreBlock : ECElementBlocks.OreBlocks.ALL_ORE_BLOCKS) {
            String elementName = oreBlock.BLOCK.getId().getPath().replace("_block", "");

            if (!ContentRefs.isVanilla(oreBlock.BLOCK)) {
                storageBlocksTag.add(itemTagKey(oreBlock.BLOCK.get().asItem()));
                this.tag(ECItemTags.storageBlockTag(elementName)).add(itemTagKey(oreBlock.BLOCK.get().asItem()));
            }

            if (!ContentRefs.isVanilla(oreBlock.RAW_BLOCK)) {
                storageBlocksTag.add(itemTagKey(oreBlock.RAW_BLOCK.get().asItem()));
                this.tag(ECItemTags.rawStorageBlockTag(elementName)).add(itemTagKey(oreBlock.RAW_BLOCK.get().asItem()));
            }

            if (!ContentRefs.isVanilla(oreBlock.ORE)) {
                oresTag.add(itemTagKey(oreBlock.ORE.get().asItem()));
                this.tag(ECItemTags.oreTag(elementName)).add(itemTagKey(oreBlock.ORE.get().asItem()));
                this.tag(ECItemTags.stoneOreTag()).add(itemTagKey(oreBlock.ORE.get().asItem()));
            }

            if (!ContentRefs.isVanilla(oreBlock.DEEPSLATE_ORE)) {
                oresTag.add(itemTagKey(oreBlock.DEEPSLATE_ORE.get().asItem()));
                this.tag(ECItemTags.oreTag(elementName)).add(itemTagKey(oreBlock.DEEPSLATE_ORE.get().asItem()));
                this.tag(ECItemTags.deepslateOreTag()).add(itemTagKey(oreBlock.DEEPSLATE_ORE.get().asItem()));
            }

            if (!ContentRefs.isVanilla(oreBlock.NETHER_ORE)) {
                oresTag.add(itemTagKey(oreBlock.NETHER_ORE.get().asItem()));
                this.tag(ECItemTags.oreTag(elementName)).add(itemTagKey(oreBlock.NETHER_ORE.get().asItem()));
                this.tag(ECItemTags.netherOreTag()).add(itemTagKey(oreBlock.NETHER_ORE.get().asItem()));
            }

            if (!ContentRefs.isVanilla(oreBlock.END_ORE)) {
                oresTag.add(itemTagKey(oreBlock.END_ORE.get().asItem()));
                this.tag(ECItemTags.oreTag(elementName)).add(itemTagKey(oreBlock.END_ORE.get().asItem()));
                this.tag(ECItemTags.endOreTag()).add(itemTagKey(oreBlock.END_ORE.get().asItem()));
            }
        }

        for (ECMaterialBlocks.SpecialOreBlocks specialOre : ECMaterialBlocks.SpecialOreBlocks.ALL_SPECIAL_ORE_BLOCKS) {
            String oreName = specialOre.ORE.getId().getPath();

            oresTag.add(itemTagKey(specialOre.ORE.get().asItem()), itemTagKey(specialOre.DEEPSLATE_ORE.get().asItem()), itemTagKey(specialOre.NETHER_ORE.get().asItem()), itemTagKey(specialOre.END_ORE.get().asItem()));

            this.tag(ECItemTags.oreTag(oreName))
                    .add(itemTagKey(specialOre.ORE.get().asItem()), itemTagKey(specialOre.DEEPSLATE_ORE.get().asItem()), itemTagKey(specialOre.NETHER_ORE.get().asItem()), itemTagKey(specialOre.END_ORE.get().asItem()));

            this.tag(ECItemTags.stoneOreTag()).add(itemTagKey(specialOre.ORE.get().asItem()));
            this.tag(ECItemTags.deepslateOreTag()).add(itemTagKey(specialOre.DEEPSLATE_ORE.get().asItem()));
            this.tag(ECItemTags.netherOreTag()).add(itemTagKey(specialOre.NETHER_ORE.get().asItem()));
            this.tag(ECItemTags.endOreTag()).add(itemTagKey(specialOre.END_ORE.get().asItem()));
        }

        for (ECAlloys.Alloy alloy : ECAlloys.ALL) {
            String alloyName = alloy.name;

            if (alloy.INGOT != null) {
                ingotsTag.add(itemTagKey(alloy.INGOT.get()));
                this.tag(ECItemTags.ingotTag(alloyName)).add(itemTagKey(alloy.INGOT.get()));
            }

            nuggetsTag.add(itemTagKey(alloy.NUGGET.get()));
            this.tag(ECItemTags.nuggetTag(alloyName)).add(itemTagKey(alloy.NUGGET.get()));

            if (alloy.GEAR != null) {
                gearsTag.add(itemTagKey(alloy.GEAR.get()));
                this.tag(ECItemTags.gearTag(alloyName)).add(itemTagKey(alloy.GEAR.get()));
            }

            if (alloy.DUST != null) {
                dustsTag.add(itemTagKey(alloy.DUST.get()));
                this.tag(ECItemTags.dustTag(alloyName)).add(itemTagKey(alloy.DUST.get()));
            }

            if (alloy.PLATE != null) {
                platesTag.add(itemTagKey(alloy.PLATE.get()));
                this.tag(ECItemTags.plateTag(alloyName)).add(itemTagKey(alloy.PLATE.get()));
            }

            if (alloy.ROD != null) {
                rodsTag.add(itemTagKey(alloy.ROD.get()));
                this.tag(ECItemTags.rodTag(alloyName)).add(itemTagKey(alloy.ROD.get()));
            }

            if (alloy.WIRE != null) {
                wiresTag.add(itemTagKey(alloy.WIRE.get()));
                this.tag(ECItemTags.wireTag(alloyName)).add(itemTagKey(alloy.WIRE.get()));
            }

            storageBlocksTag.add(itemTagKey(alloy.BLOCK.get().asItem()));
            this.tag(ECItemTags.storageBlockTag(alloyName)).add(itemTagKey(alloy.BLOCK.get().asItem()));
        }

        this.tag(ECItemTags.RADIOACTIVE)
                .addTag(ECItemTags.RADIATION_ITEMS)
                .addTag(ECItemTags.NUCLEAR_FUEL)
                .add(itemTagKey(ECMaterialItems.NUCLEAR_WASTE_BUCKET.get()));
        this.tag(ECItemTags.C_RADIOACTIVE).addTag(ECItemTags.RADIOACTIVE);

        this.tag(ECItemTags.NUCLEAR_FUEL)
                .add(itemTagKey(ECMaterialItems.NUCLEAR_FUEL_ROD.get()))
                .add(itemTagKey(ECMaterialItems.NUCLEAR_FUEL_ROD_U_PU_NP.get()))
                .add(itemTagKey(ECMaterialItems.DEUTERON.get()))
                .add(itemTagKey(ECMaterialItems.TRITIUM_NUCLEUS.get()))
                .add(itemTagKey(ECCompoundItems.URANIUM_HEXAFLUORIDE.get()))
                .add(itemTagKey(ECElementItems.URANIUM.DUST.get()))
                .add(itemTagKey(ECElementItems.URANIUM.INGOT.get()))
                .add(itemTagKey(ECElementItems.PLUTONIUM.DUST.get()))
                .add(itemTagKey(ECElementItems.PLUTONIUM.INGOT.get()))
                .add(itemTagKey(ECElementItems.THORIUM.DUST.get()))
                .add(itemTagKey(ECElementItems.THORIUM.INGOT.get()));
        this.tag(ECItemTags.C_NUCLEAR_FUEL).addTag(ECItemTags.NUCLEAR_FUEL);

        this.tag(ECItemTags.FROZEN)
                .addTag(Tags.Items.TOOLS)
                .addTag(Tags.Items.ARMORS);

        this.tag(ECItemTags.FROZEN_INJURED_ITEMS)
                .add(itemTagKey(ECElementItems.LIQUID_HELIUM_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_HYDROGEN_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_NEON_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_FLUORINE_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_OXYGEN_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_NITROGEN_BUCKET.get()))
                .add(itemTagKey(ECMaterialItems.LIQUID_AIR_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_ARGON_BUCKET.get()))
                .add(itemTagKey(ECCompoundItems.LIQUEFIED_NATURAL_GAS_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_KRYPTON_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_XENON_BUCKET.get()))
                .add(itemTagKey(ECMaterialItems.LIQUID_ETHYLENE_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_CHLORINE_BUCKET.get()))
                .add(itemTagKey(ECElementItems.LIQUID_FLEROVIUM_BUCKET.get()));
        this.tag(ECItemTags.FROZEN_INJURED_ITEMS).add(itemTagKey(ECMaterialItems.DRY_ICE.get()));

        for (ECElementItems.OreItems ore : ECElementItems.OreItems.ALL_ORE_ITEMS) {
            if (!isRadioactive(ore.INGOT.getId().getPath())) {
                continue;
            }
            this.tag(ECItemTags.RADIATION_ITEMS).add(itemTagKey(ore.INGOT.get()), itemTagKey(ore.NUGGET.get()), itemTagKey(ore.GEAR.get()), itemTagKey(ore.DUST.get()), itemTagKey(ore.PLATE.get()), itemTagKey(ore.ROD.get()), itemTagKey(ore.WIRE.get()), itemTagKey(ore.CRUSHED_RAW.get()), itemTagKey(ore.RAW.get()));
        }
        for (ECElementBlocks.OreBlocks ore : ECElementBlocks.OreBlocks.ALL_ORE_BLOCKS) {
            if (!isRadioactive(ore.BLOCK.getId().getPath())) {
                continue;
            }
            this.tag(ECItemTags.RADIATION_ITEMS).add(itemTagKey(ore.BLOCK.get().asItem()), itemTagKey(ore.RAW_BLOCK.get().asItem()), itemTagKey(ore.ORE.get().asItem()), itemTagKey(ore.DEEPSLATE_ORE.get().asItem()), itemTagKey(ore.NETHER_ORE.get().asItem()), itemTagKey(ore.END_ORE.get().asItem()));
        }
        ECIsotopeItems.ITEMS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                this.tag(ECItemTags.RADIATION_ITEMS).add(itemTagKey(holder.get()));
            }
        });
        ECMaterialItems.ITEMS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                this.tag(ECItemTags.RADIATION_ITEMS).add(itemTagKey(holder.get()));
            }
        });
        ECCompoundItems.ITEMS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                this.tag(ECItemTags.RADIATION_ITEMS).add(itemTagKey(holder.get()));
            }
        });

        this.tag(ECItemTags.WATER_DISSOLVES)
                .add(itemTagKey(ECCompoundItems.CALCIUM_OXIDE_LIME.get()))
                .add(itemTagKey(ECCompoundItems.MAGNESIUM_OXIDE.get()))
                .add(itemTagKey(ECCompoundItems.BARIUM_OXIDE.get()))
                .add(itemTagKey(ECCompoundItems.STRONTIUM_OXIDE.get()))
                .add(itemTagKey(ECCompoundItems.SODIUM_PEROXIDE.get()))
                .add(itemTagKey(ECCompoundItems.ALUMINUM_CHLORIDE.get()))
                .add(itemTagKey(ECCompoundItems.HAFNIUM_OXYCHLORIDE.get()))
                .add(itemTagKey(ECCompoundItems.ZIRCONYL_CHLORIDE.get()))
                .add(itemTagKey(ECCompoundItems.PHOSPHORUS_PENTOXIDE.get()))
                .add(itemTagKey(ECCompoundItems.SODIUM_SILICATE.get()))
                .add(itemTagKey(ECCompoundItems.CALCIUM_SILICATE.get()))
                .add(itemTagKey(ECCompoundItems.TRISODIUM_PHOSPHATE.get()))
                .add(itemTagKey(ECCompoundItems.AMMONIUM_HYDRIDE.get()))
                .add(itemTagKey(ECCompoundItems.LITHIUM_CHLORIDE.get()))
                .add(itemTagKey(ECCompoundItems.CALCIUM_CHLORIDE.get()))
                .add(itemTagKey(ECCompoundItems.MAGNESIUM_CHLORIDE.get()))
                .add(itemTagKey(ECCompoundItems.POTASSIUM_HYDROXIDE.get()))
                .add(itemTagKey(ECCompoundItems.SODIUM_HYDROXIDE.get()))
                .add(itemTagKey(ECCompoundItems.POTASSIUM_CYANIDE.get()))
                .add(itemTagKey(ECCompoundItems.SODIUM_CYANIDE.get()));

        for (ECElementItems.OreItems ore : ECElementItems.OreItems.ALL_ORE_ITEMS) {
            String path = ore.INGOT.getId().getPath();
            if (path.startsWith("lithium_") || path.startsWith("sodium_")
                    || path.startsWith("potassium_") || path.startsWith("rubidium_")
                    || path.startsWith("cesium_")) {
                this.tag(ECItemTags.WATER_EXPLODES)
                        .add(itemTagKey(ore.INGOT.get()), itemTagKey(ore.NUGGET.get()), itemTagKey(ore.DUST.get()), itemTagKey(ore.CRUSHED_RAW.get()));
            }
        }

    }
}
