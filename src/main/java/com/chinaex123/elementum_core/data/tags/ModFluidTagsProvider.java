package com.chinaex123.elementum_core.data.tags;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECCompoundGases;
import com.chinaex123.elementum_core.init.ECElementFluids;
import com.chinaex123.elementum_core.init.ECElementGases;
import com.chinaex123.elementum_core.init.ECIsotopeGases;
import com.chinaex123.elementum_core.init.tags.ECFluidTags;
import com.chinaex123.elementum_core.util.FluidTagGroups;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.CompletableFuture;

public class ModFluidTagsProvider extends FluidTagsProvider {

    public ModFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ElementumCore.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        Map<String, List<Fluid>> liquids = new TreeMap<>();
        Map<String, List<Fluid>> gases = new TreeMap<>();
        List<Fluid> allLiquids = new ArrayList<>();
        List<Fluid> allGases = new ArrayList<>();

        collectLiquids(ECElementFluids.FLUIDS, liquids, allLiquids);
        collectGases(ECElementGases.GASID, gases, allGases);
        collectGases(ECIsotopeGases.GASID, gases, allGases);
        collectGases(ECCompoundGases.GASID, gases, allGases);

        addAll(ECFluidTags.FLUIDS, allLiquids);
        addAll(ECFluidTags.GASES, allGases);

        liquids.forEach((group, fluids) -> addAll(ECFluidTags.fluidGroup(group), fluids));
        gases.forEach((group, fluids) -> addAll(ECFluidTags.gasGroup(group), fluids));

        Set<String> groups = new TreeSet<>(liquids.keySet());
        groups.addAll(gases.keySet());
        for (String group : groups) {
            List<Fluid> combined = new ArrayList<>();
            combined.addAll(liquids.getOrDefault(group, List.of()));
            combined.addAll(gases.getOrDefault(group, List.of()));
            addAll(ECFluidTags.direct(group), combined);
        }
    }

    private void collectLiquids(DeferredRegister<Fluid> registry,
                                Map<String, List<Fluid>> groups,
                                List<Fluid> all) {
        for (DeferredHolder<Fluid, ? extends Fluid> holder : registry.getEntries()) {
            String id = holder.getId().getPath();
            if (id.startsWith("flowing_")) {
                continue;
            }
            register(groups, all, FluidTagGroups.liquid(id), holder.get());
        }
    }

    private void collectGases(DeferredRegister<Fluid> registry,
                              Map<String, List<Fluid>> groups,
                              List<Fluid> all) {
        for (DeferredHolder<Fluid, ? extends Fluid> holder : registry.getEntries()) {
            String id = holder.getId().getPath();
            register(groups, all, FluidTagGroups.gas(id), holder.get());
        }
    }

    private void register(Map<String, List<Fluid>> groups,
                          List<Fluid> all,
                          String group,
                          Fluid fluid) {
        groups.computeIfAbsent(group, key -> new ArrayList<>()).add(fluid);
        all.add(fluid);
    }

    private void addAll(TagKey<Fluid> tagKey, Collection<Fluid> fluids) {
        if (fluids.isEmpty()) {
            return;
        }
        List<Fluid> sorted = new ArrayList<>(fluids);
        sorted.sort(Comparator.comparing(ModFluidTagsProvider::idOf));
        var appender = this.tag(tagKey);
        for (Fluid fluid : sorted) {
            appender.add(fluid);
        }
    }

    private static String idOf(Fluid fluid) {
        return BuiltInRegistries.FLUID.getKey(fluid).toString();
    }
}
