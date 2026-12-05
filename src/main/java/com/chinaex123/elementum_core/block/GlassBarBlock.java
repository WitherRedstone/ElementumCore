package com.chinaex123.elementum_core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class GlassBarBlock extends BaseEntityBlock {

    private final int capacity;
    private final VoxelShape shape;
    private final AABB fluidBox;
    private final Supplier<? extends Item> dropItem;

    public GlassBarBlock(int capacity, VoxelShape shape, AABB fluidBox, Supplier<? extends Item> dropItem, Properties properties) {
        super(properties);
        this.capacity = capacity;
        this.shape = shape;
        this.fluidBox = fluidBox;
        this.dropItem = dropItem;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public AABB getFluidBox() {
        return this.fluidBox;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(properties -> new GlassBarBlock(this.capacity, this.shape, this.fluidBox, this.dropItem, properties));
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.shape;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GlassBarBlockEntity(pos, state);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof GlassBarBlockEntity glassBar)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        IFluidHandlerItem itemHandler = stack.getCapability(Capabilities.FluidHandler.ITEM);
        if (itemHandler == null) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        IFluidHandler tank = glassBar.getTank();
        boolean moved = false;

        FluidStack inItem = itemHandler.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.SIMULATE);
        if (!inItem.isEmpty()) {
            int accepted = tank.fill(inItem, IFluidHandler.FluidAction.SIMULATE);
            if (accepted > 0) {
                FluidStack drained = itemHandler.drain(inItem.copyWithAmount(accepted), IFluidHandler.FluidAction.EXECUTE);
                if (!drained.isEmpty()) {
                    tank.fill(drained, IFluidHandler.FluidAction.EXECUTE);
                    moved = true;
                    if (!level.isClientSide) {
                        level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                    }
                }
            }
        }

        if (!moved) {
            FluidStack inTank = tank.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.SIMULATE);
            if (!inTank.isEmpty()) {
                int accepted = itemHandler.fill(inTank, IFluidHandler.FluidAction.SIMULATE);
                if (accepted > 0) {
                    FluidStack taken = tank.drain(inTank.copyWithAmount(accepted), IFluidHandler.FluidAction.EXECUTE);
                    if (!taken.isEmpty()) {
                        itemHandler.fill(taken, IFluidHandler.FluidAction.EXECUTE);
                        moved = true;
                        if (!level.isClientSide) {
                            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
                        }
                    }
                }
            }
        }

        if (!moved) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!player.isCreative()) {
            ItemStack container = itemHandler.getContainer();
            if (!container.isEmpty()) {
                player.setItemInHand(hand, container);
            }
        }
        glassBar.setChanged();
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state,
                              @Nullable BlockEntity blockEntity, ItemStack tool) {
        if (level.isClientSide || player.isCreative()) {
            return;
        }
        ItemStack drop = new ItemStack(this.dropItem.get());
        if (blockEntity instanceof GlassBarBlockEntity glassBar && !glassBar.getFluid().isEmpty()) {
            com.chinaex123.elementum_core.item.FluidContainerItem.setFluid(drop, glassBar.getFluid());
        }
        popResource(level, pos, drop);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(this.dropItem.get());
    }
}
