package com.chinaex123.elementum_core.api.gas.attribute;

import com.mojang.serialization.Codec;

public record GasRadioactivity(double radioactivity) {

    public static final Codec<GasRadioactivity> CODEC = Codec.DOUBLE.xmap(
            GasRadioactivity::new,
            GasRadioactivity::radioactivity
    );
}
