package com.chinaex123.elementum_core.mixin.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class HudRadiationHealthMixin {

    private static final Identifier ICONS = ElementumCore.id("textures/gui/radiation_icons.png");

    @Unique
    private static final int ICON_SIZE = 9;
    @Unique
    private static final int ICON_STEP = 8;
    @Unique
    private static final int MAX_HEARTS = 10;
    @Unique
    private static final int ROW_WIDTH = 91;

    @Inject(method = "extractHealthLevel", at = @At("HEAD"), cancellable = true)
    private void EC$replaceHealth(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        MobEffectInstance radiation = player.getEffect(ECEffects.RADIATION);
        if (radiation == null) {
            return;
        }

        ci.cancel();

        int health = Mth.ceil(player.getHealth());
        int maxHealth = Mth.ceil(player.getMaxHealth());
        int hearts = Math.clamp(maxHealth / 2, 1, MAX_HEARTS);

        int baseX = graphics.guiWidth() / 2 - ROW_WIDTH;
        int y = graphics.guiHeight() - 39;

        for (int i = 0; i < hearts; i++) {
            int remaining = health - i * 2;
            float u = remaining > 0 ? 0.0F : ICON_SIZE;
            graphics.blit(RenderPipelines.GUI_TEXTURED, ICONS,
                    baseX + i * ICON_STEP, y, u, 0.0F,
                    ICON_SIZE, ICON_SIZE, ICON_SIZE * 2, ICON_SIZE);
        }
    }
}
