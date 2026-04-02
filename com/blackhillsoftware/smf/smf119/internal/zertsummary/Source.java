/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum Source {
    OBSERVATION(1),
    PROVIDER(2),
    NOT_DEFINED(-16);

    private static Map<Integer, Source> valueMap;
    private final int source;

    private Source(int source) {
        this.source = source;
    }

    public static Source from(int value) {
        Source result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int source() {
        return this.source;
    }

    static {
        valueMap = new HashMap<Integer, Source>();
        for (Source x : Source.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.source, x);
        }
    }
}

