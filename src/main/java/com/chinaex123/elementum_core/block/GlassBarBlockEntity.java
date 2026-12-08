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
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import org.jetbrains.annotations.Nullable;

public class GlassBarBlockEntity extends BlockEntity {

    private final FluidStacksResourceHandler tank;

    public GlassBarBlockEntity(BlockPos pos, BlockState state) {
        super(ECLabwareBlocks.GLASS_BAR_ENTITY.get(), pos, state);
        int capacity = state.getBlock() instanceof GlassBarBlock glassBar ? glassBar.getCapacity() : 0;
        this.tank = new FluidStacksResourceHandler(1, capacity) {
            @Override
            protected void onContentsChanged(int index, FluidStack stack) {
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

    public FluidStacksResourceHandler getTank() {
        return this.tank;
    }

    public FluidStack getFluid() {
        if (this.tank.size() <= 0 || this.tank.getAmountAsLong(0) <= 0) {
            return FluidStack.EMPTY;
        }
        FluidResource resource = this.tank.getResource(0);
        if (resource.isEmpty()) {
            return FluidStack.EMPTY;
        }
        return new FluidStack(resource.value(), (int) this.tank.getAmountAsLong(0));
    }

    public void setFluid(FluidStack fluid) {
        this.tank.set(0, FluidResource.of(fluid), fluid.getAmount());
        this.setChanged();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        this.tank.serialize(output.child("Tank"));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.tank.deserialize(input.childOrEmpty("Tank"));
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
