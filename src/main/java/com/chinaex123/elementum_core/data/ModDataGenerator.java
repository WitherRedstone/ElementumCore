package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.data.lang.ModEnUsLangProvider;
import com.chinaex123.elementum_core.data.lang.ModZhCnLangProvider;
import com.chinaex123.elementum_core.data.tags.ModBlockTagsProvider;
import com.chinaex123.elementum_core.data.tags.ModFluidTagsProvider;
import com.chinaex123.elementum_core.data.tags.ModGasTagsProvider;
import com.chinaex123.elementum_core.data.tags.ModItemTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ElementumCore.MODID)
public class ModDataGenerator {

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.ADVANCEMENT, new ECAdvancementsProvider());
        event.add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTablesProvider::new, LootContextParamSets.BLOCK))));
        event.add(RecipeProvider.asBootstrap(ModRecipesProvider::new));
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getReloadableLookupProvider();

        event.addProvider(new ModModelProvider(packOutput));
        event.addProvider(new ModItemTagsProvider(packOutput, lookupProvider, ElementumCore.MODID));
        event.addProvider(new ModBlockTagsProvider(packOutput, lookupProvider, ElementumCore.MODID));
        event.addProvider(new ModFluidTagsProvider(packOutput, lookupProvider, ElementumCore.MODID));
        event.addProvider(new ModGasTagsProvider(packOutput, lookupProvider, ElementumCore.MODID));
        event.addProvider(new ModGasDataMapProvider(packOutput, lookupProvider));
        event.addProvider(new ModZhCnLangProvider(packOutput));
        event.addProvider(new ModEnUsLangProvider(packOutput));
    }
}
