/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum EprAdapterType {
    CUSTOM(1),
    WMQ(2),
    TRANSTART(3),
    TSQUEUE(4),
    HTTP(5),
    TDQUEUE(6),
    NOT_DEFINED(-16);

    private static Map<Integer, EprAdapterType> valueMap;
    private final int epradaptertype;

    private EprAdapterType(int epradaptertype) {
        this.epradaptertype = epradaptertype;
    }

    public static EprAdapterType from(int value) {
        EprAdapterType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int epradaptertype() {
        return this.epradaptertype;
    }

    static {
        valueMap = new HashMap<Integer, EprAdapterType>();
        for (EprAdapterType x : EprAdapterType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.epradaptertype, x);
        }
    }
}

