/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum A17Dsrls {
    RLS(217),
    NONRLS(64),
    NOT_DEFINED(-16);

    private static Map<Integer, A17Dsrls> valueMap;
    private final int a17dsrls;

    private A17Dsrls(int a17dsrls) {
        this.a17dsrls = a17dsrls;
    }

    public static A17Dsrls from(int value) {
        A17Dsrls result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int a17dsrls() {
        return this.a17dsrls;
    }

    static {
        valueMap = new HashMap<Integer, A17Dsrls>();
        for (A17Dsrls x : A17Dsrls.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.a17dsrls, x);
        }
    }
}

