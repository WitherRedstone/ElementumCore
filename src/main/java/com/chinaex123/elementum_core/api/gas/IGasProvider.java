package com.chinaex123.elementum_core.api.gas;

public interface IGasProvider {

    int getTanks();

    GasStack getGasInTank(int tank);

    long getTankCapacity(int tank);

    boolean isGasValid(int tank, GasStack stack);

    int insertGas(int tank, GasStack stack, Action action);

    GasStack extractGas(int tank, long amount, Action action);

    enum Action {
        SIMULATE,
        EXECUTE
    }
}
