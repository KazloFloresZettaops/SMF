/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum DsgTcbPool {
    NA(0),
    OPEN(1),
    XPLINK(2),
    SSL(3),
    THREADED(4),
    NOT_DEFINED(-16);

    private static Map<Integer, DsgTcbPool> valueMap;
    private final int dsgtcbpool;

    private DsgTcbPool(int dsgtcbpool) {
        this.dsgtcbpool = dsgtcbpool;
    }

    public static DsgTcbPool from(int value) {
        DsgTcbPool result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dsgtcbpool() {
        return this.dsgtcbpool;
    }

    static {
        valueMap = new HashMap<Integer, DsgTcbPool>();
        for (DsgTcbPool x : DsgTcbPool.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dsgtcbpool, x);
        }
    }
}

