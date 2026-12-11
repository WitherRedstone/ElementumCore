package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.init.ECGas;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public class GasRecipeCategory implements IRecipeCategory<GasRecipe> {

    public static final IRecipeType<GasRecipe> TYPE = IRecipeType.create(ElementumCore.id("gas_list"), GasRecipe.class);

    private final IDrawable icon;

    public GasRecipeCategory(IJeiHelpers helpers) {
        this.icon = helpers.getGuiHelper().createDrawableIngredient(GasJeiTypes.GAS_TYPE,
                new GasStack(ECGas.ACETYLENE.get(), 1000));
    }

    @Override
    public IRecipeType<GasRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.elementum_core.gas");
    }

    @Override
    public int getWidth() {
        return 64;
    }

    @Override
    public int getHeight() {
        return 40;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, GasRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.OUTPUT, 24, 8)
                .add(GasJeiTypes.GAS_TYPE, recipe.gas());
    }

    @Override
    public void draw(GasRecipe recipe, IRecipeSlotsView slotsView, GuiGraphicsExtractor graphics,
                     double mouseX, double mouseY) {
        String name = Component.translatable(recipe.gas().gas().getTranslationKey()).getString();
        int textWidth = Minecraft.getInstance().font.width(name);
        graphics.text(Minecraft.getInstance().font, name, (this.getWidth() - textWidth) / 2, 30, 0xFF404040);
    }
}
