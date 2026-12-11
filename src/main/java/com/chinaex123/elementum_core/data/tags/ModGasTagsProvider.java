package com.chinaex123.elementum_core.data.tags;

import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.init.ECGas;
import com.chinaex123.elementum_core.init.tags.ECGasTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;

public class ModGasTagsProvider extends TagsProvider<Gas> {
    private static final Set<String> FUEL_GASES = Set.of(
            "hydrogen_gas", "methane", "ethane", "propane", "butane", "ethylene", "ethylene_oxide",
            "carbon_monoxide", "hydrogen_sulfide", "acetylene", "natural_gas", "petroleum_gas",
            "ammonia", "ethanol");

    private static final Set<String> NUCLEAR_FUEL_GASES = Set.of(
            "d-t_fuel", "uranium_vapor", "plutonium_vapor", "thorium_vapor");

    private static final Set<String> RADIOACTIVE_ELEMENTS = Set.of(
            "radon", "radium", "actinium", "thorium", "protactinium", "uranium", "plutonium",
            "americium", "curium", "berkelium", "californium", "einsteinium", "fermium",
            "mendelevium", "nobelium", "lawrencium");

    private static final Pattern RADIOACTIVE_PATTERN = Pattern.compile(
            "(?:^|[_-])(?:" + String.join("|", RADIOACTIVE_ELEMENTS) + ")(?:$|[_-])");

    public ModGasTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, ECGas.GAS_REGISTRY_KEY, lookupProvider, modId);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        TagAppender<Gas> all = this.tag(ECGasTags.GASES);
        TagAppender<Gas> fuel = this.tag(ECGasTags.GASEOUS_FUEL);
        TagAppender<Gas> nuclear = this.tag(ECGasTags.GASEOUS_NUCLEAR_FUEL);
        TagAppender<Gas> radioactive = this.tag(ECGasTags.GASEOUS_RADIOACTIVE);

        for (DeferredHolder<Gas, ? extends Gas> holder : ECGas.GASES.getEntries()) {
            String path = holder.getId().getPath();
            ResourceKey<Gas> key = ResourceKey.create(ECGas.GAS_REGISTRY_KEY, holder.getId());
            all.add(key);
            this.tag(ECGasTags.singleGasTag(path)).add(key);
            if (FUEL_GASES.contains(path)) {
                fuel.add(key);
            }
            if (NUCLEAR_FUEL_GASES.contains(path)) {
                nuclear.add(key);
            }
            if (RADIOACTIVE_PATTERN.matcher(path).find() || path.equals("d-t_fuel")) {
                radioactive.add(key);
            }
        }
    }
}
