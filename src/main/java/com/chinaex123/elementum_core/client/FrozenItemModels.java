package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.init.ECDataComponents;
import com.chinaex123.elementum_core.mixin.client.ItemStackRenderStateInvoker;
import com.chinaex123.elementum_core.mixin.client.LayerRenderStateAccessor;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.ModelEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class FrozenItemModels {

    private FrozenItemModels() {
    }

    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        ModelBakery.BakingResult result = event.getBakingResult();
        Map<Identifier, ItemModel> models = result.itemStackModels();
        models.replaceAll((id, model) -> new FrozenItemModel(model));
    }

    private static List<BakedQuad> retexture(List<BakedQuad> quads) {
        List<BakedQuad> out = new ArrayList<>(quads.size());
        for (BakedQuad quad : quads) {
            BakedQuad.MaterialInfo origin = quad.materialInfo();
            TextureAtlasSprite from = origin.sprite();
            RenderType frozen = FrozenItemTextures.renderType(from);
            if (frozen == null) {
                out.add(quad);
                continue;
            }
            BakedQuad.MaterialInfo replaced = new BakedQuad.MaterialInfo(
                    from, origin.layer(), frozen,
                    origin.itemGlintRenderType(), origin.itemGlintSpecialRenderType(),
                    -1, origin.shadeDirectionOverride(),
                    origin.lightEmission(), origin.ambientOcclusion());
            out.add(new BakedQuad(
                    quad.position0(), quad.position1(), quad.position2(), quad.position3(),
                    normalize(quad.packedUV0(), from), normalize(quad.packedUV1(), from),
                    normalize(quad.packedUV2(), from), normalize(quad.packedUV3(), from),
                    quad.direction(), replaced));
        }
        return out;
    }

    private static List<BakedQuad> tint(List<BakedQuad> quads) {
        List<BakedQuad> out = new ArrayList<>(quads.size());
        for (BakedQuad quad : quads) {
            BakedQuad.MaterialInfo origin = quad.materialInfo();
            BakedQuad.MaterialInfo replaced = new BakedQuad.MaterialInfo(
                    origin.sprite(), origin.layer(), origin.itemRenderType(),
                    origin.itemGlintRenderType(), origin.itemGlintSpecialRenderType(),
                    0, origin.shadeDirectionOverride(), origin.lightEmission(),
                    origin.ambientOcclusion());
            out.add(new BakedQuad(
                    quad.position0(), quad.position1(), quad.position2(), quad.position3(),
                    quad.packedUV0(), quad.packedUV1(), quad.packedUV2(), quad.packedUV3(),
                    quad.direction(), replaced));
        }
        return out;
    }

    private static long normalize(long packedUv, TextureAtlasSprite sprite) {
        float width = sprite.getU1() - sprite.getU0();
        float height = sprite.getV1() - sprite.getV0();
        float u = width <= 0.0F ? 0.0F : (UVPair.unpackU(packedUv) - sprite.getU0()) / width;
        float v = height <= 0.0F ? 0.0F : (UVPair.unpackV(packedUv) - sprite.getV0()) / height;
        return UVPair.pack(u, v);
    }

    private static ItemQuads retexture(ItemQuads quads) {
        if (quads.isEmpty()) {
            return quads;
        }
        return new ItemQuads(retexture(quads.all()), retexture(quads.solid()), retexture(quads.translucent()));
    }

    private static ItemQuads tint(ItemQuads quads) {
        if (quads.isEmpty()) {
            return quads;
        }
        return new ItemQuads(tint(quads.all()), tint(quads.solid()), tint(quads.translucent()));
    }

    private record FrozenItemModel(ItemModel base) implements ItemModel {

        @Override
        public void update(ItemStackRenderState state, ItemStack stack, ItemModelResolver resolver,
                           ItemDisplayContext context, ClientLevel level, ItemOwner owner, int seed) {
            base.update(state, stack, resolver, context, level, owner, seed);
            ItemStackRenderState.LayerRenderState layer = ((ItemStackRenderStateInvoker) state).elementum$firstLayer();
            if (layer == null) {
                return;
            }
            ItemQuads existing = ((LayerRenderStateAccessor) (Object) layer).elementum$getQuads();
            if (existing == null || existing.isEmpty()) {
                return;
            }
            if (!ECDataComponents.isFrozen(stack)) {
                return;
            }
            if (context == ItemDisplayContext.GUI) {
                FrozenItemDecorator.rememberIcon(stack.getItem(), firstSprite(existing));
                return;
            }
            layer.setQuads(retexture(existing));
            layer.tintLayers().clear();
        }

        private static TextureAtlasSprite firstSprite(ItemQuads quads) {
            return quads.all().isEmpty() ? null : quads.all().get(0).materialInfo().sprite();
        }
    }
}
