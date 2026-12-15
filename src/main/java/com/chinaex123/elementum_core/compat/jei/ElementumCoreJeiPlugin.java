package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.init.ECGas;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import mezz.jei.api.registration.IModIngredientRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class ElementumCoreJeiPlugin implements IModPlugin {

    private static final Identifier UID = ElementumCore.id("jei_plugin");

    @Override
    public Identifier getPluginUid() {
        return UID;
    }

    @Override
    public void registerIngredients(IModIngredientRegistration registration) {
        List<GasStack> gases = ECGas.GASES.getEntries().stream()
                .map(holder -> new GasStack(holder.get(), 1000))
                .toList();
        registration.register(GasJeiTypes.GAS_TYPE, gases, new GasIngredientHelper(),
                new GasIngredientRenderer(), GasJeiTypes.GAS_CODEC);
    }

    @Override
    public void registerIngredientAliases(IIngredientAliasRegistration registration) {
        for (var holder : ECGas.GASES.getEntries()) {
            Identifier id = holder.getId();
            String path = id.getPath();
            GasStack stack = new GasStack(holder.get(), 1000);
            List<String> aliases = new ArrayList<>();
            aliases.add(path);
            aliases.add(id.toString());
            aliases.add(path.replace('_', ' ').replace('-', ' '));
            aliases.add("gas.elementum_core." + path);
            registration.addAliases(GasJeiTypes.GAS_TYPE, stack, aliases);
        }
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new GasRecipeCategory(registration.getJeiHelpers()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<GasRecipe> recipes = ECGas.GASES.getEntries().stream()
                .map(holder -> new GasRecipe(new GasStack(holder.get(), 1000)))
                .toList();
        registration.addRecipes(GasRecipeCategory.TYPE, recipes);
    }
}
