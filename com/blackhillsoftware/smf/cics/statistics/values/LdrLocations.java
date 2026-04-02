/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum LdrLocations {
    LDRNOCO(0),
    LDRCDCO(1),
    LDRLPACO(3),
    LDRECDCO(4),
    LDRERDCO(6),
    LDRELPCO(7),
    LDRSDCO(8),
    LDRESDCO(9),
    LDRRDCO(10),
    LDRPCDCO(11),
    LDRPUDCO(12),
    LDREPCDCO(13),
    LDREPUDCO(14),
    NOT_DEFINED(-16);

    private static Map<Integer, LdrLocations> valueMap;
    private final int ldrlocations;

    private LdrLocations(int ldrlocations) {
        this.ldrlocations = ldrlocations;
    }

    public static LdrLocations from(int value) {
        LdrLocations result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ldrlocations() {
        return this.ldrlocations;
    }

    static {
        valueMap = new HashMap<Integer, LdrLocations>();
        for (LdrLocations x : LdrLocations.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ldrlocations, x);
        }
    }
}

