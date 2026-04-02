/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum DynamicApfSource {
    SETPROG(128),
    SET_PROG(64),
    CSVAPF(32),
    NOT_DEFINED(-16);

    private static Map<Integer, DynamicApfSource> valueMap;
    private final int dynamicapfsource;

    private DynamicApfSource(int dynamicapfsource) {
        this.dynamicapfsource = dynamicapfsource;
    }

    public static DynamicApfSource from(int value) {
        DynamicApfSource result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dynamicapfsource() {
        return this.dynamicapfsource;
    }

    static {
        valueMap = new HashMap<Integer, DynamicApfSource>();
        for (DynamicApfSource x : DynamicApfSource.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dynamicapfsource, x);
        }
    }
}

