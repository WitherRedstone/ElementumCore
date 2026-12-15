package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.init.ECGas;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import mezz.jei.api.ingredients.IIngredientType;
import net.minecraft.resources.Identifier;

public final class GasJeiTypes {

    public static final IIngredientType<GasStack> GAS_TYPE = () -> GasStack.class;

    public static final Codec<GasStack> GAS_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.fieldOf("gas").forGetter(stack -> idOf(stack.gas())),
            Codec.INT.optionalFieldOf("amount", 1000).forGetter(GasStack::amount)
    ).apply(instance, GasJeiTypes::fromCodec));

    private static GasStack fromCodec(Identifier id, int amount) {
        for (var holder : ECGas.GASES.getEntries()) {
            if (holder.getId().equals(id)) {
                return new GasStack(holder.get(), amount);
            }
        }
        return new GasStack(ECGas.ACETYLENE.get(), amount);
    }

    private static Identifier idOf(Gas gas) {
        for (var holder : ECGas.GASES.getEntries()) {
            if (holder.get() == gas) {
                return holder.getId();
            }
        }
        return ElementumCore.id("gas");
    }

    private GasJeiTypes() {
    }
}
