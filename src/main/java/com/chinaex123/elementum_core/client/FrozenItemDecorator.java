package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.init.ECDataComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.IItemDecorator;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class FrozenItemDecorator implements IItemDecorator {

    public static final FrozenItemDecorator INSTANCE = new FrozenItemDecorator();
    private static final Map<Item, TextureAtlasSprite> ICONS = new ConcurrentHashMap<>();

    private FrozenItemDecorator() {
    }

    public static void rememberIcon(Item item, @Nullable TextureAtlasSprite sprite) {
        if (sprite == null) {
            ICONS.remove(item);
        } else {
            ICONS.put(item, sprite);
        }
    }

    @Override
    public boolean render(GuiGraphicsExtractor graphics, Font font, ItemStack stack, int x, int y) {
        if (!ECDataComponents.isFrozen(stack)) {
            return false;
        }
        TextureAtlasSprite icon = ICONS.get(stack.getItem());
        if (icon == null) {
            return false;
        }
        TextureAtlasSprite ice = FrozenItemTextures.iceSprite();
        if (ice == null) {
            return false;
        }
        var iconImage = icon.contents().getOriginalImage();
        var iceImage = ice.contents().getOriginalImage();
        if (iconImage == null || iceImage == null || iconImage.getWidth() != 16 || iconImage.getHeight() != 16) {
            return false;
        }
        for (int px = 0; px < 16; px++) {
            for (int py = 0; py < 16; py++) {
                int iconPixel = iconImage.getPixel(px, py);
                if ((iconPixel >>> 24) == 0) {
                    continue;
                }
                int icePixel = iceImage.getPixel(px & (iceImage.getWidth() - 1), py & (iceImage.getHeight() - 1));
                graphics.fill(x + px, y + py, x + px + 1, y + py + 1, 0xFF000000 | (icePixel & 0x00FFFFFF));
            }
        }
        return true;
    }

    public static int rememberedCount() {
        return ICONS.size();
    }

    static {
        ICONS.size();
        Minecraft.getInstance();
    }
}
