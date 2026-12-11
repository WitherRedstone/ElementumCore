package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.api.gas.attribute.GasFuel;
import com.chinaex123.elementum_core.api.gas.attribute.GasRadioactivity;
import com.chinaex123.elementum_core.init.ECGasDataMaps;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;

import java.util.concurrent.CompletableFuture;

public class ModGasDataMapProvider extends DataMapProvider {
    protected ModGasDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        DataMapProvider.Builder<GasFuel, Gas> fuel = this.builder(ECGasDataMaps.FUEL);
        // 氢
        fuel.add(ElementumCore.id("hydrogen_gas"), new GasFuel(1, 80), false);
        // 甲烷
        fuel.add(ElementumCore.id("methane"), new GasFuel(1, 160), false);
        // 乙烷
        fuel.add(ElementumCore.id("ethane"), new GasFuel(1, 150), false);
        // 丙烷
        fuel.add(ElementumCore.id("propane"), new GasFuel(1, 160), false);
        // 丁烷
        fuel.add(ElementumCore.id("butane"), new GasFuel(1, 170), false);
        // 乙烯
        fuel.add(ElementumCore.id("ethylene"), new GasFuel(1, 160), false);
        // 环氧乙烷
        fuel.add(ElementumCore.id("ethylene_oxide"), new GasFuel(1, 150), false);
        // 乙炔
        fuel.add(ElementumCore.id("acetylene"), new GasFuel(1, 170), false);
        // 天然气
        fuel.add(ElementumCore.id("natural_gas"), new GasFuel(1, 150), false);
        // 石油气
        fuel.add(ElementumCore.id("petroleum_gas"), new GasFuel(1, 140), false);
        // 氨气
        fuel.add(ElementumCore.id("ammonia"), new GasFuel(1, 60), false);
        // 硫化氢
        fuel.add(ElementumCore.id("hydrogen_sulfide"), new GasFuel(1, 50), false);
        // 一氧化碳
        fuel.add(ElementumCore.id("carbon_monoxide"), new GasFuel(1, 50), false);
        // 乙醇
        fuel.add(ElementumCore.id("ethanol"), new GasFuel(1, 80), false);

        DataMapProvider.Builder<GasRadioactivity, Gas> radioactivity = this.builder(ECGasDataMaps.RADIOACTIVITY);
        // 铀蒸气
        radioactivity.add(ElementumCore.id("uranium_vapor"), new GasRadioactivity(0.01), false);
        // 钚蒸气
        radioactivity.add(ElementumCore.id("plutonium_vapor"), new GasRadioactivity(0.02), false);
        // 钍蒸气
        radioactivity.add(ElementumCore.id("thorium_vapor"), new GasRadioactivity(0.005), false);
        // 镎蒸气
        radioactivity.add(ElementumCore.id("neptunium_vapor"), new GasRadioactivity(0.01), false);
        // 镅蒸气
        radioactivity.add(ElementumCore.id("americium_vapor"), new GasRadioactivity(0.01), false);
        // 锔蒸气
        radioactivity.add(ElementumCore.id("curium_vapor"), new GasRadioactivity(0.01), false);
        // 锎蒸气
        radioactivity.add(ElementumCore.id("californium_vapor"), new GasRadioactivity(0.01), false);
        // 氡气
        radioactivity.add(ElementumCore.id("radon_gas"), new GasRadioactivity(0.01), false);
        // 氡-222气
        radioactivity.add(ElementumCore.id("radon-222_gas"), new GasRadioactivity(0.02), false);
        // 氘氚燃料
        radioactivity.add(ElementumCore.id("d-t_fuel"), new GasRadioactivity(0.02), false);
    }
}
