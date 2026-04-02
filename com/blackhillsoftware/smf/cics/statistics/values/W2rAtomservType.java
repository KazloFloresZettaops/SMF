/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum W2rAtomservType {
    CATEGORY(1),
    COLLECTION(2),
    FEED(3),
    SERVICE(4),
    NOT_DEFINED(-16);

    private static Map<Integer, W2rAtomservType> valueMap;
    private final int w2ratomservtype;

    private W2rAtomservType(int w2ratomservtype) {
        this.w2ratomservtype = w2ratomservtype;
    }

    public static W2rAtomservType from(int value) {
        W2rAtomservType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int w2ratomservtype() {
        return this.w2ratomservtype;
    }

    static {
        valueMap = new HashMap<Integer, W2rAtomservType>();
        for (W2rAtomservType x : W2rAtomservType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.w2ratomservtype, x);
        }
    }
}

