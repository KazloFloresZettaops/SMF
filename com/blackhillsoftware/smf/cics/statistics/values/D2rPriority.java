/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum D2rPriority {
    NA(0),
    HIGH(1),
    EQUAL(2),
    LOW(3),
    NOT_DEFINED(-16);

    private static Map<Integer, D2rPriority> valueMap;
    private final int d2rpriority;

    private D2rPriority(int d2rpriority) {
        this.d2rpriority = d2rpriority;
    }

    public static D2rPriority from(int value) {
        D2rPriority result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int d2rpriority() {
        return this.d2rpriority;
    }

    static {
        valueMap = new HashMap<Integer, D2rPriority>();
        for (D2rPriority x : D2rPriority.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.d2rpriority, x);
        }
    }
}

