package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.item.FluidContainerItem;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;

public final class FluidLevelItemModelProperty implements RangeSelectItemModelProperty {

    public static final FluidLevelItemModelProperty INSTANCE = new FluidLevelItemModelProperty();
    public static final MapCodec<FluidLevelItemModelProperty> MAP_CODEC = MapCodec.unit(INSTANCE);

    @Override
    public float get(ItemStack stack, ClientLevel level, ItemOwner owner, int seed) {
        int capacity = FluidContainerItem.capacityOf(stack);
        if (capacity <= 0) {
            return 0.0F;
        }
        int amount = FluidUtil.getFirstStackContained(stack).getAmount();
        return Math.min(1.0F, (float) amount / (float) capacity);
    }

    @Override
    public MapCodec<? extends RangeSelectItemModelProperty> type() {
        return MAP_CODEC;
    }
}
