/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum W2rAtomservRestype {
    FILE(1),
    PROGRAM(2),
    TSQUEUE(3),
    NA(4),
    NOT_DEFINED(-16);

    private static Map<Integer, W2rAtomservRestype> valueMap;
    private final int w2ratomservrestype;

    private W2rAtomservRestype(int w2ratomservrestype) {
        this.w2ratomservrestype = w2ratomservrestype;
    }

    public static W2rAtomservRestype from(int value) {
        W2rAtomservRestype result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int w2ratomservrestype() {
        return this.w2ratomservrestype;
    }

    static {
        valueMap = new HashMap<Integer, W2rAtomservRestype>();
        for (W2rAtomservRestype x : W2rAtomservRestype.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.w2ratomservrestype, x);
        }
    }
}

