package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.api.gas.attribute.GasFuel;
import com.chinaex123.elementum_core.api.gas.attribute.GasRadioactivity;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.Nullable;

public final class ECGasAttributes {

    public static @Nullable GasFuel fuel(RegistryAccess access, Gas gas) {
        Registry<Gas> registry = access.lookupOrThrow(ECGas.GAS_REGISTRY_KEY);
        ResourceKey<Gas> key = registry.getResourceKey(gas).orElse(null);
        if (key == null) {
            return null;
        }
        return registry.getDataMap(ECGasDataMaps.FUEL).get(key);
    }

    public static @Nullable GasRadioactivity radioactivity(RegistryAccess access, Gas gas) {
        Registry<Gas> registry = access.lookupOrThrow(ECGas.GAS_REGISTRY_KEY);
        ResourceKey<Gas> key = registry.getResourceKey(gas).orElse(null);
        if (key == null) {
            return null;
        }
        return registry.getDataMap(ECGasDataMaps.RADIOACTIVITY).get(key);
    }
}

