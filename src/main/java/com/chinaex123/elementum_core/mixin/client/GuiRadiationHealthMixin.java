package com.chinaex123.elementum_core.mixin.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiRadiationHealthMixin {

    @Unique
    private static final ResourceLocation EC$ICONS = ElementumCore.id("textures/gui/radiation_icons.png");
    @Unique
    private static final int EC$ICON = 12;
    @Unique
    private static final int ICONS_COUNT = 10;

    @Inject(method = "renderPlayerHealth", at = @At("HEAD"), cancellable = true)
    private void EC$renderRadiationHealth(GuiGraphics graphics, CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null || !player.hasEffect(ECEffects.RADIATION)) {
            return;
        }
        ci.cancel();

        float maxHealth = Math.max(1.0F, player.getMaxHealth());
        float ratio = Math.clamp(player.getHealth() / maxHealth, 0.0F, 1.0F);
        int filled = Math.round(ratio * ICONS_COUNT);

        int totalWidth = EC$ICON * ICONS_COUNT;
        int left = graphics.guiWidth() / 2 - totalWidth / 2;
        int top = graphics.guiHeight() - 39;

        for (int i = 0; i < ICONS_COUNT; i++) {
            int u = i < filled ? 0 : EC$ICON;
            graphics.blit(EC$ICONS, left + i * EC$ICON, top, EC$ICON, EC$ICON, u, 0.0F, EC$ICON, EC$ICON, EC$ICON * 2, EC$ICON);
        }
    }
}
