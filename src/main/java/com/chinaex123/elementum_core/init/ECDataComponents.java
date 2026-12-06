package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Unit;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface ECDataComponents {
    DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, ElementumCore.MODID);

    DeferredHolder<DataComponentType<?>, DataComponentType<Unit>> FROZEN =
            DATA_COMPONENTS.registerComponentType("frozen", builder -> builder
                    .persistent(Codec.unit(Unit.INSTANCE))
                    .networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));

    static void register(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
    }

    static boolean isFrozen(ItemStack stack) {
        return !stack.isEmpty() && stack.has(FROZEN.get());
    }

    static boolean freeze(ItemStack stack) {
        if (stack.isEmpty() || isFrozen(stack)) {
            return false;
        }
        stack.set(FROZEN.get(), Unit.INSTANCE);
        return true;
    }

    static boolean thaw(ItemStack stack) {
        if (!isFrozen(stack)) {
            return false;
        }
        stack.remove(FROZEN.get());
        return true;
    }
}
