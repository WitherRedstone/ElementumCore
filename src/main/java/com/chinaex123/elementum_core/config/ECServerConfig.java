package com.chinaex123.elementum_core.config;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public class ECServerConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> FREEZABLE_BLACKLIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> FREEZABLE_WHITELIST;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("通用配置").push("Common Config");
        FREEZABLE_BLACKLIST = builder
                .comment("冻结黑名单：名单内的生物不会被冻成冰雕。")
                .comment("Freeze Blacklist: Mobs on this list are never frozen into ice statues.")
                .defineList("freezable_blacklist", List.of(
                        "minecraft:warden", "minecraft:ender_dragon", "minecraft:wither"
                ), o -> o instanceof String);
        FREEZABLE_WHITELIST = builder
                .comment("冻结白名单：非空时只有名单内的生物能被冻成冰雕；黑名单优先，留空表示不限制")
                .comment("Freeze Whitelist: When non-empty, only mobs on this list can be",
                        "frozen into ice statues. The blacklist takes priority;",
                        "leave empty for no restriction."
                )
                .defineList("freezable_whitelist", List.of(), o -> o instanceof String);
        builder.pop();

        SPEC = builder.build();
    }

    /**
     * 判断该实体类型能否被冻成冰雕。
     */
    public static boolean canFreeze(EntityType<?> type) {
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        if (id == null) {
            return false;
        }
        String key = id.toString();
        try {
            if (FREEZABLE_BLACKLIST.get().contains(key)) {
                return false;
            }
            List<? extends String> whitelist = FREEZABLE_WHITELIST.get();
            return whitelist.isEmpty() || whitelist.contains(key);
        } catch (IllegalStateException ignored) {
            return true;
        }
    }
}
