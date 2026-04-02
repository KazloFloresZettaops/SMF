/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.dcollect.values;

import java.util.HashMap;
import java.util.Map;

public enum Recorg {
    NULL(0),
    KSDS(1),
    ESDS(2),
    RRDS(3),
    LDS(4),
    NOT_DEFINED(-16);

    private static Map<Integer, Recorg> valueMap;
    private final transient int dcrecorg;

    private Recorg(int dcrecorg) {
        this.dcrecorg = dcrecorg;
    }

    public static Recorg from(int value) {
        Recorg result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dcrecorg() {
        return this.dcrecorg;
    }

    static {
        valueMap = new HashMap<Integer, Recorg>();
        for (Recorg x : Recorg.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dcrecorg, x);
        }
    }
}

