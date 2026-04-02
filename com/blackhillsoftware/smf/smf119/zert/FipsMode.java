/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum FipsMode {
    OFF(0),
    ON(1),
    LEVEL1(2),
    LEVEL2(3),
    LEVEL3(4),
    NOT_DEFINED(-16);

    private static Map<Integer, FipsMode> valueMap;
    private final int fipsmode;

    private FipsMode(int fipsmode) {
        this.fipsmode = fipsmode;
    }

    public static FipsMode from(int value) {
        FipsMode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int fipsmode() {
        return this.fipsmode;
    }

    static {
        valueMap = new HashMap<Integer, FipsMode>();
        for (FipsMode x : FipsMode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.fipsmode, x);
        }
    }
}

