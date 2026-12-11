package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.init.ECGas;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class GasIngredientHelper implements IIngredientHelper<GasStack> {

    @Override
    public IIngredientType<GasStack> getIngredientType() {
        return GasJeiTypes.GAS_TYPE;
    }

    @Override
    public String getDisplayName(GasStack ingredient) {
        return Component.translatable(ingredient.gas().getTranslationKey()).getString();
    }

    @Override
    public Object getUid(GasStack ingredient, UidContext context) {
        return idOf(ingredient.gas());
    }

    @Override
    public Identifier getIdentifier(GasStack ingredient) {
        return idOf(ingredient.gas());
    }

    @Override
    public GasStack copyIngredient(GasStack ingredient) {
        return new GasStack(ingredient.gas(), ingredient.amount());
    }

    @Override
    public String getErrorInfo(GasStack ingredient) {
        return ingredient == null ? "null gas" : ingredient.toString();
    }

    @Override
    public Iterable<Integer> getColors(GasStack ingredient) {
        return List.of(0xFF000000 | (ingredient.gas().getTint() & 0xFFFFFF));
    }

    @Override
    public ItemStack getCheatItemStack(GasStack ingredient) {
        return ItemStack.EMPTY;
    }

    private static Identifier idOf(Gas gas) {
        for (var holder : ECGas.GASES.getEntries()) {
            if (holder.get() == gas) {
                return holder.getId();
            }
        }
        return ElementumCore.id("gas");
    }
}
