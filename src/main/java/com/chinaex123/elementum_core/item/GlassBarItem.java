package com.chinaex123.elementum_core.item;

import com.chinaex123.elementum_core.block.GlassBarBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class GlassBarItem extends FluidContainerItem {

    private final Supplier<? extends Block> block;

    public GlassBarItem(Supplier<? extends Block> block, int capacity, Properties properties) {
        super(capacity, properties);
        this.block = block;
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null || !player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        BlockPlaceContext placeContext = new BlockPlaceContext(context);
        if (!placeContext.canPlace()) {
            return InteractionResult.PASS;
        }
        BlockPos pos = placeContext.getClickedPos();
        BlockState state = this.block.get().defaultBlockState();
        if (!level.setBlock(pos, state, Block.UPDATE_ALL)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof GlassBarBlockEntity glassBar) {
                glassBar.setFluid(getFluid(stack));
            }
            level.gameEvent(player, GameEvent.BLOCK_PLACE, pos);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
        return level.isClientSide() ? InteractionResult.SUCCESS : InteractionResult.SUCCESS_SERVER;
    }
}
