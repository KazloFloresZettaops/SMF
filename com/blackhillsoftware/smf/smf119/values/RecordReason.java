/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum RecordReason {
    IntInc(192),
    Int(128),
    IEndInc(96),
    IEnd(32),
    IShtInc(80),
    ISht(16),
    EvtInc(72),
    Evt(8),
    NOT_DEFINED(-16);

    private static Map<Integer, RecordReason> valueMap;
    private final int recordreason;

    private RecordReason(int recordreason) {
        this.recordreason = recordreason;
    }

    public static RecordReason from(int value) {
        RecordReason result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int recordreason() {
        return this.recordreason;
    }

    static {
        valueMap = new HashMap<Integer, RecordReason>();
        for (RecordReason x : RecordReason.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.recordreason, x);
        }
    }
}

