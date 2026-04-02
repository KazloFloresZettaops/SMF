/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum TimeType {
    UTC(1),
    GT(2),
    NOT_DEFINED(-16);

    private static Map<Integer, TimeType> valueMap;
    private final int timetype;

    private TimeType(int timetype) {
        this.timetype = timetype;
    }

    public static TimeType from(int value) {
        TimeType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int timetype() {
        return this.timetype;
    }

    static {
        valueMap = new HashMap<Integer, TimeType>();
        for (TimeType x : TimeType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.timetype, x);
        }
    }
}

