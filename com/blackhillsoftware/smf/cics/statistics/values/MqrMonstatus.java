/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum MqrMonstatus {
    STARTED(1),
    STARTING(2),
    STOPPED(3),
    STOPPING(4),
    NOT_DEFINED(-16);

    private static Map<Integer, MqrMonstatus> valueMap;
    private final int mqrmonstatus;

    private MqrMonstatus(int mqrmonstatus) {
        this.mqrmonstatus = mqrmonstatus;
    }

    public static MqrMonstatus from(int value) {
        MqrMonstatus result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int mqrmonstatus() {
        return this.mqrmonstatus;
    }

    static {
        valueMap = new HashMap<Integer, MqrMonstatus>();
        for (MqrMonstatus x : MqrMonstatus.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.mqrmonstatus, x);
        }
    }
}

