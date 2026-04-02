/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum IsrMirrorlife {
    REQUEST(1),
    TASK(2),
    UOW(3),
    NOT_DEFINED(-16);

    private static Map<Integer, IsrMirrorlife> valueMap;
    private final int isrmirrorlife;

    private IsrMirrorlife(int isrmirrorlife) {
        this.isrmirrorlife = isrmirrorlife;
    }

    public static IsrMirrorlife from(int value) {
        IsrMirrorlife result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int isrmirrorlife() {
        return this.isrmirrorlife;
    }

    static {
        valueMap = new HashMap<Integer, IsrMirrorlife>();
        for (IsrMirrorlife x : IsrMirrorlife.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.isrmirrorlife, x);
        }
    }
}

