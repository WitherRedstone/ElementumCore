package com.chinaex123.elementum_core.data.tags;

import com.chinaex123.elementum_core.init.ECCompoundFluids;
import com.chinaex123.elementum_core.init.ECElementFluids;
import com.chinaex123.elementum_core.init.ECMaterialFluids;
import com.chinaex123.elementum_core.init.tags.ECFluidTags;
import com.chinaex123.elementum_core.util.FluidTagGroups;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;

public class ModFluidTagsProvider extends FluidTagsProvider {
    public ModFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, lookupProvider, modId);
    }

    private static final Set<String> RADIOACTIVE_ELEMENTS = Set.of(
            "radon", "radium", "actinium", "thorium", "protactinium", "uranium", "plutonium",
            "americium", "curium", "berkelium", "californium", "einsteinium", "fermium",
            "mendelevium", "nobelium", "lawrencium");

    private static final Pattern RADIOACTIVE_PATTERN = Pattern.compile(
            "(?:^|[_-])(?:" + String.join("|", RADIOACTIVE_ELEMENTS) + ")(?:$|[_-])");

    private static boolean isRadioactive(String path) {
        return RADIOACTIVE_PATTERN.matcher(path).find();
    }

    private static ResourceKey<Fluid> fluidTagKey(Fluid fluid) {
        return BuiltInRegistries.FLUID.getResourceKey(fluid).orElseThrow();
    }

    @SuppressWarnings("varargs")
    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        Map<String, List<Fluid>> liquids = new TreeMap<>();
        List<Fluid> allLiquids = new ArrayList<>();

        collectLiquids(ECElementFluids.FLUIDS, liquids, allLiquids);
        collectLiquids(ECMaterialFluids.FLUIDS, liquids, allLiquids);
        this.tag(ECFluidTags.LIQUID_FUEL)
                .add(fluidTagKey(ECMaterialFluids.PETROLEUM.source.get()))
                .add(fluidTagKey(ECMaterialFluids.PETROLEUM.flowing.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUEFIED_PETROLEUM_GAS.source.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUEFIED_PETROLEUM_GAS.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.LIQUEFIED_NATURAL_GAS.source.get()))
                .add(fluidTagKey(ECCompoundFluids.LIQUEFIED_NATURAL_GAS.flowing.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUEFIED_AMMONIA.source.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUEFIED_AMMONIA.flowing.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUID_ETHYLENE.source.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUID_ETHYLENE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.HEAVY_FUEL_OIL.source.get()))
                .add(fluidTagKey(ECCompoundFluids.HEAVY_FUEL_OIL.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.GASOLINE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.GASOLINE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.DIESEL_OIL.source.get()))
                .add(fluidTagKey(ECCompoundFluids.DIESEL_OIL.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.KEROSENE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.KEROSENE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.NAPHTHA.source.get()))
                .add(fluidTagKey(ECCompoundFluids.NAPHTHA.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.ALCOHOL.source.get()))
                .add(fluidTagKey(ECCompoundFluids.ALCOHOL.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.ALCOHOL_95.source.get()))
                .add(fluidTagKey(ECCompoundFluids.ALCOHOL_95.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.ALCOHOL_75.source.get()))
                .add(fluidTagKey(ECCompoundFluids.ALCOHOL_75.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.HYDROGEN_PEROXIDE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.HYDROGEN_PEROXIDE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.BENZENE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.BENZENE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.METHYLBENZENE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.METHYLBENZENE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.XYLENES.source.get()))
                .add(fluidTagKey(ECCompoundFluids.XYLENES.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.ANISOLE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.ANISOLE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.STYRENE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.STYRENE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.ACETONE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.ACETONE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.METHYL_ISOBUTYL_KETONE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.METHYL_ISOBUTYL_KETONE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.ETHYLENE_GLYCOL.source.get()))
                .add(fluidTagKey(ECCompoundFluids.ETHYLENE_GLYCOL.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.HYDROGEN_CYANIDE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.HYDROGEN_CYANIDE.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_HYDROGEN.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_HYDROGEN.flowing.get()))
                ;
        this.tag(ECFluidTags.C_LIQUID_FUEL).addTag(ECFluidTags.LIQUID_FUEL);

        this.tag(ECFluidTags.LIQUID_NUCLEAR_FUEL)
                .add(fluidTagKey(ECElementFluids.LIQUID_URANIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_URANIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_PLUTONIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_PLUTONIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_THORIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_THORIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_NEPTUNIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_NEPTUNIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_AMERICIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_AMERICIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_CURIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_CURIUM.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.URANIUM_FILTRATE.source.get()))
                .add(fluidTagKey(ECCompoundFluids.URANIUM_FILTRATE.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.URANIUM_238_SOLUTION.source.get()))
                .add(fluidTagKey(ECCompoundFluids.URANIUM_238_SOLUTION.flowing.get()));
        this.tag(ECFluidTags.C_LIQUID_NUCLEAR_FUEL).addTag(ECFluidTags.LIQUID_NUCLEAR_FUEL);

        var liquidRadioactive = this.tag(ECFluidTags.LIQUID_RADIOACTIVE);
        liquidRadioactive.addTag(ECFluidTags.RADIATION_FLUIDS);
        ECElementFluids.FLUIDS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                liquidRadioactive.add(fluidTagKey(holder.get()));
            }
        });
        ECCompoundFluids.FLUIDS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                liquidRadioactive.add(fluidTagKey(holder.get()));
            }
        });
        ECMaterialFluids.FLUIDS.getEntries().forEach(holder -> {
            if (isRadioactive(holder.getId().getPath())) {
                liquidRadioactive.add(fluidTagKey(holder.get()));
            }
        });
        this.tag(ECFluidTags.C_LIQUID_RADIOACTIVE).addTag(ECFluidTags.LIQUID_RADIOACTIVE);

        this.tag(ECFluidTags.FROZEN_ICE_STATUE_FLUIDS)
                .add(fluidTagKey(ECElementFluids.LIQUID_HELIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_HELIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_HYDROGEN.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_HYDROGEN.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_NEON.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_NEON.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_FLUORINE.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_FLUORINE.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_OXYGEN.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_OXYGEN.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_NITROGEN.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_NITROGEN.flowing.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUID_AIR.source.get()))
                .add(fluidTagKey(ECMaterialFluids.LIQUID_AIR.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_ARGON.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_ARGON.flowing.get()))
                .add(fluidTagKey(ECCompoundFluids.LIQUEFIED_NATURAL_GAS.source.get()))
                .add(fluidTagKey(ECCompoundFluids.LIQUEFIED_NATURAL_GAS.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_KRYPTON.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_KRYPTON.flowing.get()));

        this.tag(ECFluidTags.RADIATION_FLUIDS)
                .add(fluidTagKey(ECElementFluids.LIQUID_URANIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_URANIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_PLUTONIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_PLUTONIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_RADIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_RADIUM.flowing.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_THORIUM.source.get()))
                .add(fluidTagKey(ECElementFluids.LIQUID_THORIUM.flowing.get()));

        addAll(ECFluidTags.C_FLUIDS, allLiquids);

        liquids.forEach((group, fluids) -> addAll(ECFluidTags.fluidGroup(group), fluids));

        liquids.forEach((group, fluids) -> addAll(ECFluidTags.neoforgeFluidTag(group), fluids));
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
            appender.add(fluidTagKey(fluid));
        }
    }

    private static String idOf(Fluid fluid) {
        return BuiltInRegistries.FLUID.getKey(fluid).toString();
    }
}
