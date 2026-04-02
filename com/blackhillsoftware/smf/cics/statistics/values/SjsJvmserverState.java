/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SjsJvmserverState {
    DISABLED(1),
    ENABLED(2),
    DISCARDING(3),
    DISABLING(4),
    ENABLING(5),
    NOT_DEFINED(-16);

    private static Map<Integer, SjsJvmserverState> valueMap;
    private final int sjsjvmserverstate;

    private SjsJvmserverState(int sjsjvmserverstate) {
        this.sjsjvmserverstate = sjsjvmserverstate;
    }

    public static SjsJvmserverState from(int value) {
        SjsJvmserverState result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sjsjvmserverstate() {
        return this.sjsjvmserverstate;
    }

    static {
        valueMap = new HashMap<Integer, SjsJvmserverState>();
        for (SjsJvmserverState x : SjsJvmserverState.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sjsjvmserverstate, x);
        }
    }
}

