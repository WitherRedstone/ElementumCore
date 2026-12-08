package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;

public final class ECTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, ElementumCore.MODID);

    public static final DeferredHolder<CriterionTrigger<?>, RadiationDeathTrigger> RADIATION_DEATH = TRIGGERS.register("radiation_death", RadiationDeathTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, ElementCollectedTrigger> ELEMENT_COLLECTED = TRIGGERS.register("element_collected", ElementCollectedTrigger::new);

    public static void register(IEventBus bus) {
        TRIGGERS.register(bus);
    }

    public static final class RadiationDeathTrigger extends SimpleCriterionTrigger<RadiationDeathTrigger.Instance> {

        @Override
        public Codec<Instance> codec() {
            return Instance.CODEC;
        }

        public void trigger(ServerPlayer player) {
            this.trigger(player, instance -> true);
        }

        public record Instance() implements SimpleInstance {
            public static final Codec<Instance> CODEC = com.mojang.serialization.MapCodec.unit(new Instance()).codec();

            @Override
            public Optional<Holder<LootItemCondition>> player() {
                return Optional.empty();
            }
        }
    }

    public static final class ElementCollectedTrigger extends SimpleCriterionTrigger<ElementCollectedTrigger.Instance> {

        @Override
        public Codec<Instance> codec() {
            return Instance.CODEC;
        }

        public void award(ServerPlayer player, String kind, int collected) {
            this.trigger(player, instance -> instance.kind().equals(kind) && collected >= instance.required());
        }

        public record Instance(String kind, int required) implements SimpleInstance {
            public static final Codec<Instance> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                    Codec.STRING.fieldOf("kind").forGetter(Instance::kind),
                    Codec.intRange(1, 4096).fieldOf("required").forGetter(Instance::required)
            ).apply(builder, Instance::new));

            @Override
            public Optional<Holder<LootItemCondition>> player() {
                return Optional.empty();
            }
        }
    }
}
