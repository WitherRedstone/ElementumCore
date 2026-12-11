package com.chinaex123.elementum_core.api.gas;

public interface IGasTank extends IGasProvider {

    GasStack getGas();

    void setGas(GasStack stack);

    long getTankCapacity();

    @Override
    default int getTanks() {
        return 1;
    }

    @Override
    default GasStack getGasInTank(int tank) {
        return this.getGas();
    }

    @Override
    default long getTankCapacity(int tank) {
        return this.getTankCapacity();
    }
}
