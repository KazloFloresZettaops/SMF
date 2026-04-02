/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum WbrUrimapScheme {
    HTTP(1),
    HTTPS(2),
    JMS(4),
    IIOP(5),
    NOT_DEFINED(-16);

    private static Map<Integer, WbrUrimapScheme> valueMap;
    private final int wbrurimapscheme;

    private WbrUrimapScheme(int wbrurimapscheme) {
        this.wbrurimapscheme = wbrurimapscheme;
    }

    public static WbrUrimapScheme from(int value) {
        WbrUrimapScheme result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int wbrurimapscheme() {
        return this.wbrurimapscheme;
    }

    static {
        valueMap = new HashMap<Integer, WbrUrimapScheme>();
        for (WbrUrimapScheme x : WbrUrimapScheme.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.wbrurimapscheme, x);
        }
    }
}

