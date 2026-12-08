package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECDataComponents;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.IItemDecorator;

public final class FrostOverlayDecorator implements IItemDecorator {

    public static final FrostOverlayDecorator INSTANCE = new FrostOverlayDecorator();

    private static final Identifier TEXTURE = ElementumCore.id("textures/item/frost_overlay.png");

    @Override
    public boolean render(GuiGraphicsExtractor graphics, Font font, ItemStack stack, int x, int y) {
        if (!ECDataComponents.isFrozen(stack)) {
            return false;
        }
        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x, y, 0.0F, 0.0F, 16, 16, 16, 16);
        return true;
    }
}
