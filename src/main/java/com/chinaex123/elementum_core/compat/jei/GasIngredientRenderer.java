package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.util.ECColors;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.rendering.IIngredientRenderContext;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

@SuppressWarnings("removal")
public class GasIngredientRenderer implements IIngredientRenderer<GasStack> {

    @Override
    public void render(GuiGraphicsExtractor graphics, GasStack ingredient) {
        draw(graphics, ingredient, 0, 0);
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, GasStack ingredient, int posX, int posY,
                       IIngredientRenderContext context) {
        draw(graphics, ingredient, posX, posY);
    }

    @Override
    public List<Component> getTooltip(GasStack ingredient, TooltipFlag tooltipFlag) {
        return List.of(
                Component.translatable(ingredient.gas().getTranslationKey()),
                Component.literal(ingredient.amount() + " mB")
        );
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, GasStack ingredient, Item.TooltipContext tooltipContext,
                           Player player, TooltipFlag tooltipFlag) {
        tooltip.add(Component.translatable(ingredient.gas().getTranslationKey()));
        tooltip.add(Component.literal(ingredient.amount() + " mB"));
    }

    private static void draw(GuiGraphicsExtractor graphics, GasStack ingredient, int x, int y) {
        ECColors.renderGasTinted(graphics, x, y, 16, 16, ingredient.gas().getTint());
    }
}
