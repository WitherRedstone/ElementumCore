package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.init.ECGas;
import com.mojang.serialization.Codec;
import mezz.jei.api.ingredients.IIngredientType;

public final class GasJeiTypes {

    public static final IIngredientType<GasStack> GAS_TYPE = () -> GasStack.class;

    public static final Codec<GasStack> GAS_CODEC = Codec.STRING.xmap(
            value -> new GasStack(ECGas.ACETYLENE.get(), 1000),
            stack -> stack.gas() == null ? "" : "gas");

    private GasJeiTypes() {
    }
}
