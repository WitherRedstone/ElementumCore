package com.chinaex123.elementum_core.api.gas;

import com.chinaex123.elementum_core.ElementumCore;

public final class GasBuilder {

    private final String name;
    private int tint = 0xFFFFFF;
    private String translationKey;

    private GasBuilder(String name) {
        this.name = name;
    }

    public static GasBuilder create(String name) {
        return new GasBuilder(name);
    }

    public GasBuilder tint(int tint) {
        this.tint = tint;
        return this;
    }

    public GasBuilder translationKey(String translationKey) {
        this.translationKey = translationKey;
        return this;
    }

    public Gas build() {
        String key = this.translationKey != null
                ? this.translationKey
                : "gas." + ElementumCore.MODID + "." + this.name;
        return new Gas(this.tint, key);
    }
}
