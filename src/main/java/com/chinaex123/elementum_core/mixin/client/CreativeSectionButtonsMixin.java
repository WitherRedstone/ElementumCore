package com.chinaex123.elementum_core.mixin.client;

import com.chinaex123.elementum_core.client.creative.CreativeTabSectionButton;
import com.chinaex123.elementum_core.init.ECCreativeSections;
import com.chinaex123.elementum_core.init.ECCreativeTabs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeSectionButtonsMixin extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> {

    @Shadow
    private static CreativeModeTab selectedTab;

    @Shadow
    @Final
    private boolean displayOperatorCreativeTab;

    private final List<CreativeTabSectionButton> elementumcore$sectionButtons = new ArrayList<>();

    protected CreativeSectionButtonsMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Inject(method = "selectTab", at = @At("HEAD"))
    private void elementumcore$buildSectionButtons(CreativeModeTab tab, CallbackInfo ci) {
        for (CreativeTabSectionButton button : this.elementumcore$sectionButtons) {
            this.removeWidget(button);
        }
        this.elementumcore$sectionButtons.clear();

        String tabId = ECCreativeTabs.tabIdOf(tab);
        if (tabId == null) {
            return;
        }

        List<ECCreativeSections.Section> sections = ECCreativeSections.sections(tabId);
        for (int i = 0; i < sections.size(); i++) {
            final int index = i;
            CreativeTabSectionButton button = new CreativeTabSectionButton(
                    this.leftPos - 27 - (i / 4) * 28,
                    this.topPos + 10 + (i % 4) * 28,
                    tabId, index, sections.get(i),
                    b -> this.elementumcore$onSectionPressed(tabId, index));
            this.elementumcore$sectionButtons.add(button);
            this.addRenderableWidget(button);
        }
    }

    private void elementumcore$onSectionPressed(String tabId, int index) {
        if (Screen.hasShiftDown()) {
            ECCreativeSections.toggleSection(tabId, index);
        } else {
            ECCreativeSections.selectSection(tabId, index);
        }

        Minecraft minecraft = this.minecraft;
        if (minecraft == null || minecraft.player == null) {
            return;
        }
        CreativeModeTab.ItemDisplayParameters parameters = new CreativeModeTab.ItemDisplayParameters(
                minecraft.player.connection.enabledFeatures(),
                minecraft.player.canUseGameMasterBlocks() && this.displayOperatorCreativeTab,
                minecraft.player.level().registryAccess());
        selectedTab.buildContents(parameters);
        ((CreativeModeInventoryScreenInvoker) this).elementumcore$refreshCurrentTabContents(selectedTab.getDisplayItems());
    }
}
