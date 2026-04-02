/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum SmcStatus {
    Inactive(0),
    Active(1),
    NOT_DEFINED(-16);

    private static Map<Integer, SmcStatus> valueMap;
    private final int smcstatus;

    private SmcStatus(int smcstatus) {
        this.smcstatus = smcstatus;
    }

    public static SmcStatus from(int value) {
        SmcStatus result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smcstatus() {
        return this.smcstatus;
    }

    static {
        valueMap = new HashMap<Integer, SmcStatus>();
        for (SmcStatus x : SmcStatus.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smcstatus, x);
        }
    }
}

