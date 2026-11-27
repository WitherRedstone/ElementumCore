package com.chinaex123.elementum_core.util;

import java.util.regex.Pattern;

public final class FluidTagGroups {

    private static final Pattern ISOTOPE_BASE = Pattern.compile("[a-z]+-\\d+");

    private FluidTagGroups() {
    }

    public static String liquid(String id) {
        String name = id.startsWith("liquid_") ? id.substring("liquid_".length()) : id;
        return normalize(stripMass(name));
    }

    public static String gas(String id) {
        String name = id;
        if (name.endsWith("_gas")) {
            name = name.substring(0, name.length() - "_gas".length());
        } else if (name.endsWith("_vapor")) {
            name = name.substring(0, name.length() - "_vapor".length());
        }
        return normalize(stripMass(name));
    }

    private static String stripMass(String name) {
        if (ISOTOPE_BASE.matcher(name).matches()) {
            return name.substring(0, name.lastIndexOf('-'));
        }
        return name;
    }

    private static String normalize(String name) {
        return name.replace('-', '_');
    }
}
