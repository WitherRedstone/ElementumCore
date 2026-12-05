package com.chinaex123.elementum_core.block;

import com.chinaex123.elementum_core.init.ECLabwareBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

public class GlassBarBlockEntity extends BlockEntity {

    private final FluidTank tank;

    public GlassBarBlockEntity(BlockPos pos, BlockState state) {
        super(ECLabwareBlocks.GLASS_BAR_ENTITY.get(), pos, state);
        int capacity = state.getBlock() instanceof GlassBarBlock glassBar ? glassBar.getCapacity() : 0;
        this.tank = new FluidTank(capacity) {
            @Override
            protected void onContentsChanged() {
                GlassBarBlockEntity.this.setChanged();
                GlassBarBlockEntity.this.syncToClients();
            }
        };
    }

    private void syncToClients() {
        if (!(this.level instanceof ServerLevel serverLevel)) {
            return;
        }
        ClientboundBlockEntityDataPacket packet = ClientboundBlockEntityDataPacket.create(this);
        double x = this.worldPosition.getX() + 0.5D;
        double y = this.worldPosition.getY() + 0.5D;
        double z = this.worldPosition.getZ() + 0.5D;
        for (ServerPlayer player : serverLevel.players()) {
            if (player.distanceToSqr(x, y, z) <= 4096.0D) {
                player.connection.send(packet);
            }
        }
    }

    public FluidTank getTank() {
        return this.tank;
    }

    public FluidStack getFluid() {
        return this.tank.getFluid();
    }

    public void setFluid(FluidStack fluid) {
        this.tank.setFluid(fluid);
        this.setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Tank", this.tank.writeToNBT(registries, new CompoundTag()));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.tank.readFromNBT(registries, tag.getCompound("Tank"));
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveCustomOnly(registries);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
