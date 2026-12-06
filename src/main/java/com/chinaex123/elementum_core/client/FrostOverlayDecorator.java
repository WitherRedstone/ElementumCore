package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECDataComponents;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.IItemDecorator;

public final class FrostOverlayDecorator implements IItemDecorator {

    public static final ResourceLocation FROST_TEXTURE = ElementumCore.id("textures/item/frost_overlay.png");
    private static final int SIZE = 16;

    @Override
    public boolean render(GuiGraphics guiGraphics, Font font, ItemStack stack, int xOffset, int yOffset) {
        if (stack.isEmpty() || !ECDataComponents.isFrozen(stack)) {
            return false;
        }
        guiGraphics.blit(FROST_TEXTURE, xOffset, yOffset, 0.0F, 0.0F, SIZE, SIZE, SIZE, SIZE);
        return false;
    }
}
