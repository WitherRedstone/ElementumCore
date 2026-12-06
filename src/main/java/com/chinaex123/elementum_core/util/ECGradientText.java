package com.chinaex123.elementum_core.util;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.function.Function;

public class ECGradientText {

    public static MutableComponent createRedOrangeGradientText(String text, boolean leftToRight, double speed, boolean bold, boolean italic, boolean underlined, boolean strikethrough, boolean obfuscated) {
        return createGradientText(text, leftToRight, speed, bold, italic, underlined, strikethrough, obfuscated, ECGradientText::calculateRedOrangeGradientColor);
    }

    public static MutableComponent createBlueWhiteGradientText(String text, boolean leftToRight, double speed, boolean bold, boolean italic, boolean underlined, boolean strikethrough, boolean obfuscated) {
        return createGradientText(text, leftToRight, speed, bold, italic, underlined, strikethrough, obfuscated, ECGradientText::calculateBlueWhiteGradientColor);
    }

    public static MutableComponent createOrangeRedGradientText(String text, boolean leftToRight, double speed, boolean bold, boolean italic, boolean underlined, boolean strikethrough, boolean obfuscated) {
        return createGradientText(text, leftToRight, speed, bold, italic, underlined, strikethrough, obfuscated, ECGradientText::calculateOrangeRedGradientColor);
    }

    public static MutableComponent createYellowGreenGradientText(String text, boolean leftToRight, double speed, boolean bold, boolean italic, boolean underlined, boolean strikethrough, boolean obfuscated) {
        return createGradientText(text, leftToRight, speed, bold, italic, underlined, strikethrough, obfuscated, ECGradientText::calculateYellowGreenGradientColor);
    }

    private static MutableComponent createGradientText(
            String text, boolean leftToRight, double speed, boolean bold, boolean italic, boolean underlined, boolean strikethrough, boolean obfuscated,
            Function<ColorParams, Integer> colorCalculator) {
        if (text == null || text.isEmpty()) {
            return Component.empty();
        }

        long time = System.currentTimeMillis();
        MutableComponent coloredText = Component.empty();
        double preciseTime = (double) time / 100 * speed;
        int textLength = text.length();

        for (int i = 0; i < textLength; i++) {
            char c = text.charAt(i);
            int index = leftToRight ? i : (textLength - 1 - i);

            int color = colorCalculator.apply(new ColorParams(index, textLength, preciseTime));

            Style style = Style.EMPTY.withColor(color)
                    .withBold(bold)
                    .withItalic(italic)
                    .withUnderlined(underlined)
                    .withStrikethrough(strikethrough)
                    .withObfuscated(obfuscated);

            coloredText.append(Component.literal(String.valueOf(c)).withStyle(style));
        }

        return coloredText;
    }

    private static int gradient(ColorParams params, int[]... stops) {
        if (stops.length == 1) {
            return stops[0][0] << 16 | stops[0][1] << 8 | stops[0][2];
        }

        int segments = stops.length - 1;
        double raw = (double) params.index() / params.textLength() - params.preciseTime() / 10.0D;
        double progress = ((raw % segments) + segments) % segments;
        double wave = progress < segments / 2.0D ? progress : segments - progress;

        int segment = Math.min((int) Math.floor(wave / 0.5D), segments - 1);
        double frac = wave / 0.5D - segment;

        int[] from = stops[segment];
        int[] to = stops[segment + 1];
        int red = (int) (from[0] + (to[0] - from[0]) * frac);
        int green = (int) (from[1] + (to[1] - from[1]) * frac);
        int blue = (int) (from[2] + (to[2] - from[2]) * frac);
        return red << 16 | green << 8 | blue;
    }

    private static int calculateRedOrangeGradientColor(ColorParams params) {
        return gradient(params,
                new int[]{179, 0, 0},
                new int[]{255, 69, 0},
                new int[]{255, 165, 0},
                new int[]{255, 224, 102});
    }

    private static int calculateBlueWhiteGradientColor(ColorParams params) {
        return gradient(params,
                new int[]{240, 240, 244},
                new int[]{217, 222, 243},
                new int[]{161, 183, 238});
    }

    private static int calculateOrangeRedGradientColor(ColorParams params) {
        return gradient(params,
                new int[]{0xE0, 0x5A, 0x47},
                new int[]{0xF2, 0x7E, 0x5C},
                new int[]{0xFF, 0xA2, 0x70},
                new int[]{0xFF, 0xC2, 0x85},
                new int[]{0xFF, 0xDE, 0xA0});
    }

    private static int calculateYellowGreenGradientColor(ColorParams params) {
        return gradient(params,
                new int[]{0x9A, 0xCD, 0x32},
                new int[]{0xC6, 0xE8, 0x5A},
                new int[]{0xF0, 0xF5, 0xA8});
    }

    public record ColorParams(int index, int textLength, double preciseTime) { }
}
