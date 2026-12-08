package com.chinaex123.elementum_core.mixin.client;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemStackRenderState.LayerRenderState.class)
public interface LayerRenderStateAccessor {

    @Accessor("quads")
    ItemQuads elementum$getQuads();

    @Accessor("quads")
    void elementum$setQuads(ItemQuads quads);
}
