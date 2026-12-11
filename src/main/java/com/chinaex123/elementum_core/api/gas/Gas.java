package com.chinaex123.elementum_core.api.gas;

public final class Gas {

    private final int tint;
    private final String translationKey;

    public Gas(int tint, String translationKey) {
        this.tint = tint & 0xFFFFFF;
        this.translationKey = translationKey;
    }

    public int getTint() {
        return this.tint;
    }

    public String getTranslationKey() {
        return this.translationKey;
    }
}
