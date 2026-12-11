package com.chinaex123.elementum_core.api.gas;

public record GasStack(Gas gas, int amount) {

    public static final GasStack EMPTY = new GasStack(null, 0);

    public GasStack {
        if (gas == null) {
            amount = 0;
        } else if (amount < 0) {
            throw new IllegalArgumentException("Gas amount must not be negative: " + amount);
        }
    }

    public static GasStack of(Gas gas, int amount) {
        return new GasStack(gas, amount);
    }

    public boolean isEmpty() {
        return this.gas == null || this.amount <= 0;
    }

    public GasStack copyWithAmount(int newAmount) {
        return new GasStack(this.gas, newAmount);
    }

    public GasStack grow(int by) {
        return this.isEmpty() ? EMPTY : new GasStack(this.gas, this.amount + by);
    }

    public GasStack shrink(int by) {
        if (this.isEmpty() || by <= 0) {
            return this;
        }
        return by >= this.amount ? EMPTY : new GasStack(this.gas, this.amount - by);
    }

    public boolean is(Gas other) {
        return this.gas == other;
    }

    public boolean is(GasStack other) {
        return this.gas == other.gas;
    }

    public String getTranslationKey() {
        return this.gas == null ? "" : this.gas.getTranslationKey();
    }
}
