/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.dataset;

import java.util.HashMap;
import java.util.Map;

public enum Disp {
    NULL(0),
    NEW(192),
    MOD(128),
    OLD(64),
    NOT_DEFINED(-16);

    private static Map<Integer, Disp> valueMap;
    private final transient int disp;

    private Disp(int disp) {
        this.disp = disp;
    }

    public static Disp from(int value) {
        Disp result = valueMap.get(value & 0xC0);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    static {
        valueMap = new HashMap<Integer, Disp>();
        for (Disp x : Disp.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.disp, x);
        }
    }
}

