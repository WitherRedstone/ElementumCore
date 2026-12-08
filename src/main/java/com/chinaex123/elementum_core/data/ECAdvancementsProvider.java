package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECElementItems;
import com.chinaex123.elementum_core.init.ECTriggers;
import net.minecraft.advancements.*;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.PlayerTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.List;

public class ECAdvancementsProvider extends AdvancementProvider {

    public ECAdvancementsProvider() {
        super(List.of(Generator::new));
    }

    public static final class Generator extends AdvancementSubProvider {

        private static final Identifier BACKGROUND = Identifier.withDefaultNamespace("textures/block/deepslate.png");
        private static final ResourceKey<LootTable> ELEMENT_MASTER_REWARD = ResourceKey.create(Registries.LOOT_TABLE, ElementumCore.id("advancement/element_master"));

        private static final int ELEMENT_COUNT = 120;

        public Generator(BootstrapContext<Advancement> output) {
            super(output);
        }

        @Override
        public void generate() {
            AdvancementHolder root = Advancement.Builder.advancement()
                    .rootDisplay(new ItemStackTemplate(ECElementItems.HYDROGEN.INGOT.get()),
                            Component.translatable("advancement.elementum_core.root.title"),
                            Component.translatable("advancement.elementum_core.root.desc"),
                            BACKGROUND, AdvancementType.TASK, true, true, false)
                    .addCriterion("joined", PlayerTrigger.TriggerInstance.tick())
                    .save(this.output, "elementum_core:root");

            AdvancementHolder family = Advancement.Builder.advancement()
                    .parent(root)
                    .display(new ItemStackTemplate(ECElementItems.IRON.INGOT.get()),
                            Component.translatable("advancement.elementum_core.element_family.title"),
                            Component.translatable("advancement.elementum_core.element_family.desc"),
                            AdvancementType.GOAL, true, true, false)
                    .addCriterion("collected", new Criterion<>(
                            ECTriggers.ELEMENT_COLLECTED.get(),
                            new ECTriggers.ElementCollectedTrigger.Instance("ingot", ELEMENT_COUNT)))
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .rewards(new AdvancementRewards.Builder().addExperience(100))
                    .save(this.output, "elementum_core:element_family");

            Advancement.Builder.advancement()
                    .parent(family)
                    .display(new ItemStackTemplate(Items.NETHER_STAR),
                            Component.translatable("advancement.elementum_core.element_master.title"),
                            Component.translatable("advancement.elementum_core.element_master.desc"),
                            AdvancementType.CHALLENGE, true, true, true)
                    .addCriterion("collected", new Criterion<>(
                            ECTriggers.ELEMENT_COLLECTED.get(),
                            new ECTriggers.ElementCollectedTrigger.Instance("block", ELEMENT_COUNT)))
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .rewards(new AdvancementRewards.Builder().addExperience(300))
                    .save(this.output, "elementum_core:element_master");

            Advancement.Builder.advancement()
                    .parent(root)
                    .display(new ItemStackTemplate(ECElementItems.URANIUM.DUST.get()),
                            Component.translatable("advancement.elementum_core.lethal_dose.title"),
                            Component.translatable("advancement.elementum_core.lethal_dose.desc"),
                            AdvancementType.TASK, true, true, false)
                    .addCriterion("radiation_death", new Criterion<>(
                            ECTriggers.RADIATION_DEATH.get(),
                            new ECTriggers.RadiationDeathTrigger.Instance()))
                    .save(this.output, "elementum_core:lethal_dose");
        }
    }
}
