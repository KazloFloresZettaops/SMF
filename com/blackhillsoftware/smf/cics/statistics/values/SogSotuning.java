/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SogSotuning {
    YES(1),
    V520(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SogSotuning> valueMap;
    private final int sogsotuning;

    private SogSotuning(int sogsotuning) {
        this.sogsotuning = sogsotuning;
    }

    public static SogSotuning from(int value) {
        SogSotuning result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sogsotuning() {
        return this.sogsotuning;
    }

    static {
        valueMap = new HashMap<Integer, SogSotuning>();
        for (SogSotuning x : SogSotuning.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sogsotuning, x);
        }
    }
}

