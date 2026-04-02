/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum TqrQtype {
    EXTRAPARTITION(1),
    INTRAPARTITION(2),
    INDIRECT(3),
    REMOTE(4),
    NOT_DEFINED(-16);

    private static Map<Integer, TqrQtype> valueMap;
    private final int tqrqtype;

    private TqrQtype(int tqrqtype) {
        this.tqrqtype = tqrqtype;
    }

    public static TqrQtype from(int value) {
        TqrQtype result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tqrqtype() {
        return this.tqrqtype;
    }

    static {
        valueMap = new HashMap<Integer, TqrQtype>();
        for (TqrQtype x : TqrQtype.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tqrqtype, x);
        }
    }
}

