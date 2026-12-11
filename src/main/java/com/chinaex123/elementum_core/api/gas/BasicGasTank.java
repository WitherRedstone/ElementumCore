package com.chinaex123.elementum_core.api.gas;

import java.util.function.Predicate;

public class BasicGasTank implements IGasTank {

    private GasStack gas = GasStack.EMPTY;
    private final long capacity;
    private final Predicate<Gas> validator;

    public BasicGasTank(long capacity) {
        this(capacity, gas -> true);
    }

    public BasicGasTank(long capacity, Predicate<Gas> validator) {
        this.capacity = capacity;
        this.validator = validator;
    }

    @Override
    public GasStack getGas() {
        return this.gas;
    }

    @Override
    public void setGas(GasStack stack) {
        if (stack == null || stack.isEmpty()) {
            this.gas = GasStack.EMPTY;
        } else {
            this.gas = stack.copyWithAmount((int) Math.min(stack.amount(), this.capacity));
        }
    }

    @Override
    public long getTankCapacity() {
        return this.capacity;
    }

    @Override
    public boolean isGasValid(int tank, GasStack stack) {
        return stack != null && !stack.isEmpty() && this.validator.test(stack.gas());
    }

    @Override
    public int insertGas(int tank, GasStack stack, Action action) {
        if (!this.isGasValid(tank, stack)) {
            return 0;
        }
        if (!this.gas.isEmpty() && this.gas.gas() != stack.gas()) {
            return 0;
        }
        long current = this.gas.isEmpty() ? 0 : this.gas.amount();
        int accepted = (int) Math.min(this.capacity - current, stack.amount());
        if (accepted <= 0) {
            return 0;
        }
        if (action == Action.EXECUTE) {
            this.gas = this.gas.isEmpty()
                    ? stack.copyWithAmount(accepted)
                    : this.gas.grow(accepted);
        }
        return accepted;
    }

    @Override
    public GasStack extractGas(int tank, long amount, Action action) {
        if (this.gas.isEmpty() || amount <= 0) {
            return GasStack.EMPTY;
        }
        int extracted = (int) Math.min(this.gas.amount(), amount);
        if (extracted <= 0) {
            return GasStack.EMPTY;
        }
        GasStack result = this.gas.copyWithAmount(extracted);
        if (action == Action.EXECUTE) {
            this.gas = this.gas.shrink(extracted);
        }
        return result;
    }
}
