/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum SummaryEvent {
    Summary(1),
    Enabled(2),
    Disabled(3),
    NOT_DEFINED(-16);

    private static Map<Integer, SummaryEvent> valueMap;
    private final int summaryevent;

    private SummaryEvent(int summaryevent) {
        this.summaryevent = summaryevent;
    }

    public static SummaryEvent from(int value) {
        SummaryEvent result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int summaryevent() {
        return this.summaryevent;
    }

    static {
        valueMap = new HashMap<Integer, SummaryEvent>();
        for (SummaryEvent x : SummaryEvent.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.summaryevent, x);
        }
    }
}

