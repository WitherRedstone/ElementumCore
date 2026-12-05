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

/**
 * 流体容器物品。
 * <p>
 * 一种可容纳单一流体的容器，容量由构造参数指定。流体内容存储于数据组件中，
 * 支持从世界中的流体源或方块流体处理器灌装、在容器之间转移流体，
 * 并通过内部处理器实现标准物品流体能力。
 */
public class FluidContainerItem extends Item {

    /** 一个流体源方块能提供的流体量 */
    private static final int SOURCE_VOLUME = 1000;

    /** 容量（ml） */
    private final int capacity;

    /**
     * 构造流体容器物品。
     *
     * @param capacity   容量（ml）
     * @param properties 物品属性
     */
    public FluidContainerItem(int capacity, Properties properties) {
        super(properties);
        this.capacity = capacity;
    }

    /**
     * 获取容器容量。
     *
     * @return 容量
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * 获取物品堆叠内的流体。
     *
     * @param stack 物品堆叠
     * @return 流体堆叠，无内容时为空
     */
    public static @NotNull FluidStack getFluid(ItemStack stack) {
        SimpleFluidContent content = stack.get(ECContainers.FLUID_CONTENT.get());
        return content == null ? FluidStack.EMPTY : content.copy();
    }

    /**
     * 设置物品堆叠内的流体。
     * <p>
     * 流体为空时移除数据组件，否则写入流体内容副本。
     *
     * @param stack 物品堆叠
     * @param fluid 流体堆叠
     */
    public static void setFluid(ItemStack stack, FluidStack fluid) {
        if (fluid.isEmpty()) {
            stack.remove(ECContainers.FLUID_CONTENT.get());
        } else {
            stack.set(ECContainers.FLUID_CONTENT.get(), SimpleFluidContent.copyOf(fluid));
        }
    }

    /**
     * 获取物品堆叠对应容器的容量。
     *
     * @param stack 物品堆叠
     * @return 容量，非流体容器时为 0
     */
    public static int capacityOf(ItemStack stack) {
        return stack.getItem() instanceof FluidContainerItem container ? container.getCapacity() : 0;
    }

    /**
     * 获取物品堆叠剩余的容纳空间。
     *
     * @param stack 物品堆叠
     * @return 剩余空间
     */
    public static int spaceOf(ItemStack stack) {
        int capacity = capacityOf(stack);
        return capacity <= 0 ? 0 : capacity - getFluid(stack).getAmount();
    }

    /**
     * 判断能否从源容器向目标容器转移流体。
     * <p>
     * 两者都需为流体容器，源有流体，目标为空或与源为同种流体，且目标有剩余空间。
     *
     * @param from 源容器
     * @param to   目标容器
     * @return 可转移返回 true
     */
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

    /**
     * 在容器之间转移流体。
     * <p>
     * 转移量取目标剩余空间与源流体量的较小值；
     * 成功时更新目标流体并从源扣除，返回实际转移量。
     *
     * @param from 源容器
     * @param to   目标容器
     * @return 实际转移量
     */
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

    /**
     * 使用物品灌装容器。
     * <p>
     * 潜行或容器已满时不处理；优先尝试从视线命中的流体源灌装，
     * 其次尝试从命中方块面的流体处理器灌装；成功时播放装桶音效。
     *
     * @param level  世界
     * @param player 玩家
     * @param hand   交互手
     * @return 交互结果
     */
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

    /**
     * 从方块流体处理器向容器灌装。
     * <p>
     * 先模拟抽取以获取可用流体，校验与现有流体同种及空间足够后，
     * 按需真实抽取并写入容器；execute 为 false 时仅返回可灌装量。
     *
     * @param stack   容器物品堆叠
     * @param handler 方块流体处理器
     * @param execute 是否实际执行
     * @return 灌装量
     */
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

    /**
     * 向容器灌装指定流体。
     * <p>
     * 校验空间、流体非空以及与现有流体同种后写入，返回灌装量。
     *
     * @param stack    容器物品堆叠
     * @param resource 待灌装流体
     * @return 灌装量
     */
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

    /**
     * 追加物品提示文本。
     * <p>
     * 空容器显示容量提示（灰色），有内容时显示流体名称、数量与容量（青色）。
     *
     * @param stack   物品堆叠
     * @param context 提示上下文
     * @param tooltip 提示组件列表
     * @param flag    提示标志
     */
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

    /**
     * 流体容器物品处理器。
     * <p>
     * 以物品堆叠的流体数据实现单槽物品流体能力：
     * 灌装时校验同种流体与剩余空间，抽取时按量扣减，空后清除内容。
     */
    public static class Handler implements IFluidHandlerItem {

        /** 被处理的物品堆叠。 */
        private final ItemStack container;

        /**
         * 构造处理器。
         *
         * @param container 物品堆叠
         */
        public Handler(ItemStack container) {
            this.container = container;
        }

        /**
         * 获取被处理的物品堆叠。
         *
         * @return 物品堆叠
         */
        @Override
        public @NotNull ItemStack getContainer() {
            return this.container;
        }

        /**
         * 获取槽位数量。
         *
         * @return 恒为 1
         */
        @Override
        public int getTanks() {
            return 1;
        }

        /**
         * 获取指定槽位的流体。
         *
         * @param tank 槽位索引
         * @return 流体堆叠
         */
        @Override
        public @NotNull FluidStack getFluidInTank(int tank) {
            return getFluid(this.container);
        }

        /**
         * 获取指定槽位的容量。
         *
         * @param tank 槽位索引
         * @return 容量
         */
        @Override
        public int getTankCapacity(int tank) {
            return capacityOf(this.container);
        }

        /**
         * 判断流体能否灌入指定槽位。
         *
         * @param tank  槽位索引
         * @param stack 流体堆叠
         * @return 有剩余空间返回 true
         */
        @Override
        public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
            return spaceOf(this.container) > 0;
        }

        /**
         * 灌装流体。
         * <p>
         * 校验流体非空、有空间且与现有流体同种后灌入，
         * execute 时写入容器，返回灌装量。
         *
         * @param resource 待灌装流体
         * @param action   执行动作
         * @return 灌装量
         */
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

        /**
         * 抽取指定流体。
         * <p>
         * 校验与容器内流体同种后按量抽取。
         *
         * @param resource 待抽取流体
         * @param action   执行动作
         * @return 抽取到的流体
         */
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

        /**
         * 按量抽取流体。
         * <p>
         * execute 时从容器扣减，扣空后清除内容，返回抽取到的流体。
         *
         * @param maxDrain 最大抽取量
         * @param action   执行动作
         * @return 抽取到的流体
         */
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
