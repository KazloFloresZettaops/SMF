/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum DsgTcbMode {
    UNKNOWN(0),
    NOTOPEN(1),
    OPEN(2),
    NOT_DEFINED(-16);

    private static Map<Integer, DsgTcbMode> valueMap;
    private final int dsgtcbmode;

    private DsgTcbMode(int dsgtcbmode) {
        this.dsgtcbmode = dsgtcbmode;
    }

    public static DsgTcbMode from(int value) {
        DsgTcbMode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dsgtcbmode() {
        return this.dsgtcbmode;
    }

    static {
        valueMap = new HashMap<Integer, DsgTcbMode>();
        for (DsgTcbMode x : DsgTcbMode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dsgtcbmode, x);
        }
    }
}

