/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum DhdTemplateType {
    EXITPROGRAM(1),
    FILE(2),
    PDSMEMBER(3),
    PROGRAM(4),
    TDQUEUE(5),
    TSQUEUE(6),
    HFSFILE(7),
    NOT_DEFINED(-16);

    private static Map<Integer, DhdTemplateType> valueMap;
    private final int dhdtemplatetype;

    private DhdTemplateType(int dhdtemplatetype) {
        this.dhdtemplatetype = dhdtemplatetype;
    }

    public static DhdTemplateType from(int value) {
        DhdTemplateType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dhdtemplatetype() {
        return this.dhdtemplatetype;
    }

    static {
        valueMap = new HashMap<Integer, DhdTemplateType>();
        for (DhdTemplateType x : DhdTemplateType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dhdtemplatetype, x);
        }
    }
}

