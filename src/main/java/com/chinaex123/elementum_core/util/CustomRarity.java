package com.chinaex123.elementum_core.util;

import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Rarity;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.UnaryOperator;

public interface CustomRarity {

    /** 垃圾稀有度 */
    EnumProxy<Rarity> TRASH = new EnumProxy<>(Rarity.class, 500, "elementum_core:trash", (UnaryOperator<Style>) style -> style.withColor(0x708090));
    /** 传奇稀有度 */
    EnumProxy<Rarity> LEGENDARY = new EnumProxy<>(Rarity.class, 501, "elementum_core:legendary", (UnaryOperator<Style>) style -> style.withColor(0xFFAA00));
    /** 远古稀有度 */
    EnumProxy<Rarity> ANCIENT = new EnumProxy<>(Rarity.class, 502, "elementum_core:ancient",(UnaryOperator<Style>) style -> style.withColor(0xFF0000));
    /** 神话稀有度 */
    EnumProxy<Rarity> MYTHIC = new EnumProxy<>(Rarity.class, 503, "elementum_core:mythic", (UnaryOperator<Style>) style -> style.withColor(0xFF00BB));

}
