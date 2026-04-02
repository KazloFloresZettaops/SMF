/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum WbrUrimapAuthenticate {
    NONE(0),
    BASIC(1),
    NOT_DEFINED(-16);

    private static Map<Integer, WbrUrimapAuthenticate> valueMap;
    private final int wbrurimapauthenticate;

    private WbrUrimapAuthenticate(int wbrurimapauthenticate) {
        this.wbrurimapauthenticate = wbrurimapauthenticate;
    }

    public static WbrUrimapAuthenticate from(int value) {
        WbrUrimapAuthenticate result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int wbrurimapauthenticate() {
        return this.wbrurimapauthenticate;
    }

    static {
        valueMap = new HashMap<Integer, WbrUrimapAuthenticate>();
        for (WbrUrimapAuthenticate x : WbrUrimapAuthenticate.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.wbrurimapauthenticate, x);
        }
    }
}

