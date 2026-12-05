package com.chinaex123.elementum_core.client.creative;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECCreativeSections;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class CreativeTabSectionButton extends Button {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "textures/gui/creative_inventory/section_button.png");
    private static final ResourceLocation TEXTURE_SELECTED = ResourceLocation.fromNamespaceAndPath(ElementumCore.MODID, "textures/gui/creative_inventory/section_button_selected.png");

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
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        ResourceLocation texture = ECCreativeSections.isActive(this.tabId, this.index) ? TEXTURE_SELECTED : TEXTURE;
        graphics.blit(texture, this.getX(), this.getY(), 0, 0.0F, 0.0F, SIZE, SIZE, SIZE, SIZE);
        graphics.renderItem(this.section.icon().get(), this.getX() + 4, this.getY() + 4);
    }
}
