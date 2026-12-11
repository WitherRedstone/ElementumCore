package com.chinaex123.elementum_core.init.tags;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.api.gas.Gas;
import com.chinaex123.elementum_core.init.ECGas;
import net.minecraft.tags.TagKey;

public interface ECGasTags {

    // ==================== 模组本体 ====================
    /** 全部气体。 */
    TagKey<Gas> GASES = gasTag("gases");
    /** 可燃气体燃料。 */
    TagKey<Gas> GASEOUS_FUEL = gasTag("gaseous_fuel");
    /** 气态核燃料。 */
    TagKey<Gas> GASEOUS_NUCLEAR_FUEL = gasTag("gaseous_nuclear_fuel");
    /** 放射性气体。 */
    TagKey<Gas> GASEOUS_RADIOACTIVE = gasTag("gaseous_radioactive");

    static TagKey<Gas> gasTag(String name) {
        return TagKey.create(ECGas.GAS_REGISTRY_KEY, ElementumCore.id(name));
    }

    static TagKey<Gas> singleGasTag(String path) {
        return TagKey.create(ECGas.GAS_REGISTRY_KEY, ElementumCore.id("gases/" + path));
    }
}
