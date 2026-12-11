package com.chinaex123.elementum_core.api.gas;

import com.chinaex123.elementum_core.api.gas.IGasProvider.Action;

public interface IGasHandler {

    int getTanks();

    GasStack getGasInTank(int tank);

    long getTankCapacity(int tank);

    boolean isGasValid(int tank, GasStack stack);

    int insertGas(GasStack stack, Action action);

    GasStack extractGas(long amount, Action action);

    GasStack extractGas(GasStack stack, Action action);
}
