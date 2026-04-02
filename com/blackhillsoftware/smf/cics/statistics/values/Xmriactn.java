/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum Xmriactn {
    COMMIT(195),
    BACKOUT(194),
    NOT_DEFINED(-16);

    private static Map<Integer, Xmriactn> valueMap;
    private final int xmriactn;

    private Xmriactn(int xmriactn) {
        this.xmriactn = xmriactn;
    }

    public static Xmriactn from(int value) {
        Xmriactn result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int xmriactn() {
        return this.xmriactn;
    }

    static {
        valueMap = new HashMap<Integer, Xmriactn>();
        for (Xmriactn x : Xmriactn.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.xmriactn, x);
        }
    }
}

