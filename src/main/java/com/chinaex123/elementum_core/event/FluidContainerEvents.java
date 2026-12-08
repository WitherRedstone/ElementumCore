package com.chinaex123.elementum_core.event;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.item.FluidContainerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class FluidContainerEvents {

    private FluidContainerEvents() {
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof FluidContainerItem)) {
            return;
        }
        Player player = event.getEntity();
        if (player.isShiftKeyDown()) {
            return;
        }
        if (FluidContainerItem.spaceOf(stack) <= 0) {
            return;
        }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (event.getFace() != null && !player.mayUseItemAt(pos, event.getFace(), stack)) {
            return;
        }
        ResourceHandler<FluidResource> handler = level.getCapability(Capabilities.Fluid.BLOCK, pos, event.getFace());
        if (handler == null) {
            return;
        }
        int filled = FluidContainerItem.fillFromHandler(stack, handler, !level.isClientSide());
        if (filled <= 0) {
            return;
        }
        if (!level.isClientSide()) {
            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
}
