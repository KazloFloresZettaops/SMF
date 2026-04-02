/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum WbrUrimapUsage {
    SERVER(1),
    CLIENT(2),
    PIPELINE(3),
    ATOM(4),
    JVMSERVER(5),
    NOT_DEFINED(-16);

    private static Map<Integer, WbrUrimapUsage> valueMap;
    private final int wbrurimapusage;

    private WbrUrimapUsage(int wbrurimapusage) {
        this.wbrurimapusage = wbrurimapusage;
    }

    public static WbrUrimapUsage from(int value) {
        WbrUrimapUsage result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int wbrurimapusage() {
        return this.wbrurimapusage;
    }

    static {
        valueMap = new HashMap<Integer, WbrUrimapUsage>();
        for (WbrUrimapUsage x : WbrUrimapUsage.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.wbrurimapusage, x);
        }
    }
}

