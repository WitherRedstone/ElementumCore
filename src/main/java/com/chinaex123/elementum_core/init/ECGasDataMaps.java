package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.api.gas.attribute.GasFuel;
import com.chinaex123.elementum_core.api.gas.attribute.GasRadioactivity;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

public final class ECGasDataMaps {

    public static final DataMapType<Gas, GasFuel> FUEL = DataMapType.builder(
            ElementumCore.id("fuel"),
            ECGas.GAS_REGISTRY_KEY,
            GasFuel.CODEC
    ).synced(GasFuel.CODEC, false).build();

    public static final DataMapType<Gas, GasRadioactivity> RADIOACTIVITY = DataMapType.builder(
            ElementumCore.id("radioactivity"),
            ECGas.GAS_REGISTRY_KEY,
            GasRadioactivity.CODEC
    ).synced(GasRadioactivity.CODEC, false).build();

    public static void register(RegisterDataMapTypesEvent event) {
        event.register(FUEL);
        event.register(RADIOACTIVITY);
    }
}

