package com.chinaex123.elementum_core.mixin.client;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ItemStackRenderState.class)
public interface ItemStackRenderStateInvoker {

    @Invoker("firstLayer")
    ItemStackRenderState.LayerRenderState elementum$firstLayer();
}
