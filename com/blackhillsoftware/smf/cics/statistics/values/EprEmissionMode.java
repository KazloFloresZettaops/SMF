/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum EprEmissionMode {
    SYNC(1),
    ASYNC(2),
    NOT_DEFINED(-16);

    private static Map<Integer, EprEmissionMode> valueMap;
    private final int epremissionmode;

    private EprEmissionMode(int epremissionmode) {
        this.epremissionmode = epremissionmode;
    }

    public static EprEmissionMode from(int value) {
        EprEmissionMode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int epremissionmode() {
        return this.epremissionmode;
    }

    static {
        valueMap = new HashMap<Integer, EprEmissionMode>();
        for (EprEmissionMode x : EprEmissionMode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.epremissionmode, x);
        }
    }
}

