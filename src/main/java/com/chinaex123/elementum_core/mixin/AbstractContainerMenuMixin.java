package com.chinaex123.elementum_core.mixin;

import com.chinaex123.elementum_core.item.FluidContainerItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin {

    @Inject(method = "clicked", at = @At("HEAD"), cancellable = true)
    private void EC$transferFluidBetweenContainers(int slotId, int button, ContainerInput clickType, Player player, CallbackInfo ci) {
        if (button != 1 || clickType != ContainerInput.PICKUP) {
            return;
        }
        AbstractContainerMenu menu = (AbstractContainerMenu) (Object) this;
        ItemStack carried = menu.getCarried();
        if (!(carried.getItem() instanceof FluidContainerItem)) {
            return;
        }
        if (slotId < 0 || slotId >= menu.slots.size()) {
            return;
        }
        Slot slot = menu.slots.get(slotId);
        if (!slot.hasItem() || !slot.isActive() || !slot.mayPickup(player)) {
            return;
        }
        ItemStack target = slot.getItem();
        if (!(target.getItem() instanceof FluidContainerItem)) {
            return;
        }

        int moved = FluidContainerItem.transfer(carried, target);
        if (moved <= 0) {
            moved = FluidContainerItem.transfer(target, carried);
        }
        if (moved <= 0) {
            return;
        }

        menu.setCarried(carried);
        slot.setChanged();
        menu.broadcastChanges();
        ci.cancel();
    }
}
