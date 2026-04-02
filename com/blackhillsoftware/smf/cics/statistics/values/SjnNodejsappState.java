/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SjnNodejsappState {
    DISABLED(1),
    ENABLED(2),
    FAILED(3),
    DISABLING(4),
    ENABLING(5),
    CREATING(6),
    NOT_DEFINED(-16);

    private static Map<Integer, SjnNodejsappState> valueMap;
    private final int sjnnodejsappstate;

    private SjnNodejsappState(int sjnnodejsappstate) {
        this.sjnnodejsappstate = sjnnodejsappstate;
    }

    public static SjnNodejsappState from(int value) {
        SjnNodejsappState result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sjnnodejsappstate() {
        return this.sjnnodejsappstate;
    }

    static {
        valueMap = new HashMap<Integer, SjnNodejsappState>();
        for (SjnNodejsappState x : SjnNodejsappState.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sjnnodejsappstate, x);
        }
    }
}

