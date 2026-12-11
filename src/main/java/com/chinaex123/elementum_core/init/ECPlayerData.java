package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.mojang.serialization.Codec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ECPlayerData {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, ElementumCore.MODID);

    /** 玩家曾经获得过的元素物品 */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Set<String>>> COLLECTED_ELEMENTS =
            ATTACHMENTS.register("collected_elements", () -> AttachmentType
                    .<Set<String>>builder(() -> new HashSet<>())
                    .serialize(Codec.STRING.listOf().xmap(
                            (List<String> list) -> (Set<String>) new HashSet<>(list),
                            ArrayList::new).fieldOf("collected"))
                    .copyOnDeath()
                    .build());

    /** 玩家当前累积的辐射剂量 */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Float>> RADIATION =
            ATTACHMENTS.register("radiation", () -> AttachmentType
                    .<Float>builder(() -> 0.0F)
                    .serialize(Codec.FLOAT.fieldOf("value"))
                    .build());

    public static void register(IEventBus bus) {
        ATTACHMENTS.register(bus);
    }
}
