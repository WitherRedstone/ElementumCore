package com.chinaex123.elementum_core.item;

import com.chinaex123.elementum_core.init.ECContainers;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FluidContainerItem extends Item {

    private static final int SOURCE_VOLUME = 1000;

    private final int capacity;

    public FluidContainerItem(int capacity, Properties properties) {
        super(properties);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public static @NotNull FluidStack getFluid(ItemStack stack) {
        SimpleFluidContent content = stack.get(ECContainers.FLUID_CONTENT.get());
        return content == null ? FluidStack.EMPTY : content.copy();
    }

    public static void setFluid(ItemStack stack, FluidStack fluid) {
        if (fluid.isEmpty()) {
            stack.remove(ECContainers.FLUID_CONTENT.get());
        } else {
            stack.set(ECContainers.FLUID_CONTENT.get(), SimpleFluidContent.copyOf(fluid));
        }
    }

    public static int capacityOf(ItemStack stack) {
        return stack.getItem() instanceof FluidContainerItem container ? container.getCapacity() : 0;
    }

    public static int spaceOf(ItemStack stack) {
        int capacity = capacityOf(stack);
        return capacity <= 0 ? 0 : capacity - getFluid(stack).getAmount();
    }

    public static boolean canTransfer(ItemStack from, ItemStack to) {
        if (!(from.getItem() instanceof FluidContainerItem) || !(to.getItem() instanceof FluidContainerItem)) {
            return false;
        }
        FluidStack source = getFluid(from);
        if (source.isEmpty()) {
            return false;
        }
        FluidStack target = getFluid(to);
        if (!target.isEmpty() && !FluidStack.isSameFluidSameComponents(target, source)) {
            return false;
        }
        return spaceOf(to) > 0;
    }

    public static int transfer(ItemStack from, ItemStack to) {
        if (!canTransfer(from, to)) {
            return 0;
        }
        FluidStack source = getFluid(from);
        FluidStack target = getFluid(to);
        int moved = Math.min(spaceOf(to), source.getAmount());
        if (moved <= 0) {
            return 0;
        }
        setFluid(to, source.copyWithAmount(target.getAmount() + moved));
        int left = source.getAmount() - moved;
        setFluid(from, left <= 0 ? FluidStack.EMPTY : source.copyWithAmount(left));
        return moved;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown() || spaceOf(stack) <= 0) {
            return InteractionResultHolder.pass(stack);
        }

        BlockHitResult sourceHit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (sourceHit.getType() == HitResult.Type.BLOCK) {
            BlockPos sourcePos = sourceHit.getBlockPos();
            FluidState fluidState = level.getFluidState(sourcePos);
            if (!fluidState.isEmpty() && level.mayInteract(player, sourcePos)) {
                FluidStack inWorld = new FluidStack(fluidState.getType(), Math.min(SOURCE_VOLUME, spaceOf(stack)));
                if (fillContainer(stack, inWorld) > 0) {
                    if (!level.isClientSide) {
                        level.playSound(null, sourcePos, SoundEvents.BUCKET_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                    return InteractionResultHolder.success(stack);
                }
            }
        }

        BlockHitResult blockHit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
        if (blockHit.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = blockHit.getBlockPos();
            if (level.mayInteract(player, pos)) {
                IFluidHandler handler = level.getCapability(
                        Capabilities.FluidHandler.BLOCK, pos, blockHit.getDirection());
                if (handler != null) {
                    int filled = fillFromHandler(stack, handler, !level.isClientSide);
                    if (filled > 0) {
                        if (!level.isClientSide) {
                            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);
                        }
                        return InteractionResultHolder.success(stack);
                    }
                }
            }
        }

        return InteractionResultHolder.pass(stack);
    }

    public static int fillFromHandler(ItemStack stack, IFluidHandler handler, boolean execute) {
        FluidStack available = handler.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.SIMULATE);
        if (available.isEmpty()) {
            return 0;
        }
        FluidStack current = getFluid(stack);
        if (!current.isEmpty() && !FluidStack.isSameFluidSameComponents(current, available)) {
            return 0;
        }
        int want = Math.min(spaceOf(stack), available.getAmount());
        if (want <= 0) {
            return 0;
        }
        if (!execute) {
            return want;
        }
        FluidStack drained = handler.drain(available.copyWithAmount(want), IFluidHandler.FluidAction.EXECUTE);
        if (drained.isEmpty()) {
            return 0;
        }
        setFluid(stack, current.isEmpty()
                ? drained
                : current.copyWithAmount(current.getAmount() + drained.getAmount()));
        return drained.getAmount();
    }

    private static int fillContainer(ItemStack stack, FluidStack resource) {
        FluidStack current = getFluid(stack);
        int space = spaceOf(stack);
        if (space <= 0 || resource.isEmpty()) {
            return 0;
        }
        if (!current.isEmpty() && !FluidStack.isSameFluidSameComponents(current, resource)) {
            return 0;
        }
        int filled = Math.min(space, resource.getAmount());
        setFluid(stack, current.isEmpty()
                ? resource.copyWithAmount(filled)
                : current.copyWithAmount(current.getAmount() + filled));
        return filled;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context,
                                @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        FluidStack fluid = getFluid(stack);
        if (fluid.isEmpty()) {
            tooltip.add(Component.translatable("tooltip.elementum_core.container.empty", this.capacity)
                    .withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.add(Component.translatable("tooltip.elementum_core.container.content",
                            fluid.getHoverName(), fluid.getAmount(), this.capacity)
                    .withStyle(ChatFormatting.AQUA));
        }
    }

    public static class Handler implements IFluidHandlerItem {

        private final ItemStack container;

        public Handler(ItemStack container) {
            this.container = container;
        }

        @Override
        public @NotNull ItemStack getContainer() {
            return this.container;
        }

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public @NotNull FluidStack getFluidInTank(int tank) {
            return getFluid(this.container);
        }

        @Override
        public int getTankCapacity(int tank) {
            return capacityOf(this.container);
        }

        @Override
        public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
            return spaceOf(this.container) > 0;
        }

        @Override
        public int fill(FluidStack resource, @NotNull FluidAction action) {
            if (resource.isEmpty() || !isFluidValid(0, resource)) {
                return 0;
            }
            FluidStack current = getFluid(this.container);
            if (!current.isEmpty() && !FluidStack.isSameFluidSameComponents(current, resource)) {
                return 0;
            }
            int filled = Math.min(spaceOf(this.container), resource.getAmount());
            if (filled <= 0) {
                return 0;
            }
            if (action.execute()) {
                setFluid(this.container, current.isEmpty()
                        ? resource.copyWithAmount(filled)
                        : current.copyWithAmount(current.getAmount() + filled));
            }
            return filled;
        }

        @Override
        public @NotNull FluidStack drain(FluidStack resource, @NotNull FluidAction action) {
            if (resource.isEmpty()) {
                return FluidStack.EMPTY;
            }
            FluidStack current = getFluid(this.container);
            if (current.isEmpty() || !FluidStack.isSameFluidSameComponents(current, resource)) {
                return FluidStack.EMPTY;
            }
            return drain(Math.min(resource.getAmount(), current.getAmount()), action);
        }

        @Override
        public @NotNull FluidStack drain(int maxDrain, @NotNull FluidAction action) {
            if (maxDrain <= 0) {
                return FluidStack.EMPTY;
            }
            FluidStack current = getFluid(this.container);
            if (current.isEmpty()) {
                return FluidStack.EMPTY;
            }
            int drained = Math.min(maxDrain, current.getAmount());
            if (drained <= 0) {
                return FluidStack.EMPTY;
            }
            if (action.execute()) {
                int left = current.getAmount() - drained;
                setFluid(this.container, left <= 0 ? FluidStack.EMPTY : current.copyWithAmount(left));
            }
            return current.copyWithAmount(drained);
        }
    }
}
