package com.chinaex123.elementum_core.client.creative;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECCreativeSections;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CreativeTabSectionButton extends Button {

    private static final Identifier TEXTURE = ElementumCore.id("textures/gui/creative_inventory/section_button.png");
    private static final Identifier TEXTURE_SELECTED = ElementumCore.id("textures/gui/creative_inventory/section_button_selected.png");

    public static final int SIZE = 24;

    private final String tabId;
    private final int index;
    private final ECCreativeSections.Section section;

    public CreativeTabSectionButton(int x, int y, String tabId, int index, ECCreativeSections.Section section, OnPress onPress) {
        super(x, y, SIZE, SIZE, Component.empty(), onPress, Button.DEFAULT_NARRATION);
        this.tabId = tabId;
        this.index = index;
        this.section = section;
        this.setTooltip(Tooltip.create(section.name().copy()
                .append("\n")
                .append(Component.translatable("creative_tab." + ElementumCore.MODID + ".shift_hint")
                        .withStyle(ChatFormatting.GRAY))));
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        Identifier texture = ECCreativeSections.isActive(this.tabId, this.index) ? TEXTURE_SELECTED : TEXTURE;
        graphics.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, texture, this.getX(), this.getY(), 0.0F, 0.0F, SIZE, SIZE, SIZE, SIZE);
        graphics.item(this.section.icon().get(), this.getX() + 4, this.getY() + 4);
    }
}
