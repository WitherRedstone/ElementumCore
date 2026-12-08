package com.chinaex123.elementum_core.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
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
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;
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
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                         Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof GlassBarBlockEntity glassBar)) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }
        boolean moved;
        try (Transaction tx = Transaction.openRoot()) {
            moved = FluidUtil.interactWithFluidHandler(player, hand, pos, glassBar.getTank(), tx);
            if (moved) {
                tx.commit();
            }
        }
        if (!moved) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }
        glassBar.setChanged();
        return InteractionResult.SUCCESS;
    }

    @Override
    public void playerDestroy(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state,
                              @Nullable BlockEntity blockEntity, ItemStack tool) {
        if (player.isCreative()) {
            return;
        }
        ItemStack drop = new ItemStack(this.dropItem.get());
        if (blockEntity instanceof GlassBarBlockEntity glassBar && !glassBar.getFluid().isEmpty()) {
            com.chinaex123.elementum_core.item.FluidContainerItem.setFluid(drop, glassBar.getFluid());
        }
        popResource(level, pos, drop);
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(this.dropItem.get());
    }
}
