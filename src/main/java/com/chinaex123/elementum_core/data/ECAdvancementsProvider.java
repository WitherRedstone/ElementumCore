package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECElementItems;
import com.chinaex123.elementum_core.init.ECTriggers;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ECAdvancementsProvider extends AdvancementProvider {

    public ECAdvancementsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries,
                                  ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new Generator()));
    }

    private static final class Generator implements AdvancementProvider.AdvancementGenerator {

        private static final ResourceLocation BACKGROUND = ResourceLocation.withDefaultNamespace("textures/block/deepslate.png");
        private static final ResourceKey<LootTable> ELEMENT_MASTER_REWARD = ResourceKey.create(Registries.LOOT_TABLE, ElementumCore.id("advancement/element_master"));

        private static final int ELEMENT_COUNT = 120;

        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver,
                             ExistingFileHelper existingFileHelper) {
            AdvancementHolder root = Advancement.Builder.advancement()
                    .display(new ItemStack(ECElementItems.HYDROGEN.INGOT.get()),
                            Component.translatable("advancement.elementum_core.root.title"),
                            Component.translatable("advancement.elementum_core.root.desc"),
                            BACKGROUND, AdvancementType.TASK, true, true, false)
                    .addCriterion("joined", PlayerTrigger.TriggerInstance.tick())
                    .save(saver, "elementum_core:root");

            Advancement.Builder family = Advancement.Builder.advancement()
                    .parent(root)
                    .display(new ItemStack(ECElementItems.IRON.INGOT.get()),
                            Component.translatable("advancement.elementum_core.element_family.title"),
                            Component.translatable("advancement.elementum_core.element_family.desc"),
                            null, AdvancementType.GOAL, true, true, false)
                    .addCriterion("collected", new Criterion<>(
                            ECTriggers.ELEMENT_COLLECTED.get(),
                            new ECTriggers.ElementCollectedTrigger.Instance("ingot", ELEMENT_COUNT)));
            AdvancementHolder familyHolder = family
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .rewards(new AdvancementRewards.Builder().addExperience(100))
                    .save(saver, "elementum_core:element_family");

            Advancement.Builder master = Advancement.Builder.advancement()
                    .parent(familyHolder)
                    .display(new ItemStack(Items.NETHER_STAR),
                            Component.translatable("advancement.elementum_core.element_master.title"),
                            Component.translatable("advancement.elementum_core.element_master.desc"),
                            null, AdvancementType.CHALLENGE, true, true, true)
                    .addCriterion("collected", new Criterion<>(
                            ECTriggers.ELEMENT_COLLECTED.get(),
                            new ECTriggers.ElementCollectedTrigger.Instance("block", ELEMENT_COUNT)));
            master.requirements(AdvancementRequirements.Strategy.AND)
                    .rewards(AdvancementRewards.Builder.loot(ELEMENT_MASTER_REWARD))
                    .save(saver, "elementum_core:element_master");

            Advancement.Builder.advancement()
                    .parent(root)
                    .display(new ItemStack(ECElementItems.URANIUM.DUST.get()),
                            Component.translatable("advancement.elementum_core.lethal_dose.title"),
                            Component.translatable("advancement.elementum_core.lethal_dose.desc"),
                            null, AdvancementType.TASK, true, true, false)
                    .addCriterion("radiation_death", new Criterion<>(
                            ECTriggers.RADIATION_DEATH.get(),
                            new ECTriggers.RadiationDeathTrigger.Instance()))
                    .save(saver, "elementum_core:lethal_dose");
        }
    }
}
