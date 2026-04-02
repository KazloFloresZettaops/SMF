/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum DetailEvent {
    Init(1),
    Change(2),
    Termination(3),
    Short_Termination(4),
    Enabled(5),
    Disabled(6),
    Enforcement(7),
    NOT_DEFINED(-16);

    private static Map<Integer, DetailEvent> valueMap;
    private final int detailevent;

    private DetailEvent(int detailevent) {
        this.detailevent = detailevent;
    }

    public static DetailEvent from(int value) {
        DetailEvent result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int detailevent() {
        return this.detailevent;
    }

    static {
        valueMap = new HashMap<Integer, DetailEvent>();
        for (DetailEvent x : DetailEvent.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.detailevent, x);
        }
    }
}

