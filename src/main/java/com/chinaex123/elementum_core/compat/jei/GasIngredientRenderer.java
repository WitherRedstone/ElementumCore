package com.chinaex123.elementum_core.compat.jei;

import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.api.gas.attribute.GasFuel;
import com.chinaex123.elementum_core.api.gas.attribute.GasRadioactivity;
import com.chinaex123.elementum_core.init.ECGasAttributes;
import com.chinaex123.elementum_core.util.ECColors;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.rendering.IIngredientRenderContext;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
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

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != null) {
            GasFuel fuel = ECGasAttributes.fuel(minecraft.level.registryAccess(), ingredient.gas());
            if (fuel != null) {
                tooltip.add(Component.translatable("tooltip.elementum_core.gas.burn_time",
                        fuel.burnTicks()).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.translatable("tooltip.elementum_core.gas.energy",
                        fuel.energyPerMb()).withStyle(ChatFormatting.GRAY));
            }
            GasRadioactivity radioactivity = ECGasAttributes.radioactivity(minecraft.level.registryAccess(),
                    ingredient.gas());
            if (radioactivity != null) {
                tooltip.add(Component.translatable("tooltip.elementum_core.gas.radioactivity",
                        radioactivity.radioactivity()).withStyle(ChatFormatting.RED));
            }
        }
    }

    private static void draw(GuiGraphicsExtractor graphics, GasStack ingredient, int x, int y) {
        ECColors.renderGasTinted(graphics, x, y, 16, 16, ingredient.gas().getTint());
    }
}
