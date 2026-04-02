/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum MqgResyncMember {
    RESYNC(0),
    NORESYNC(1),
    GROUPRESYNC(2),
    NOT_DEFINED(-16);

    private static Map<Integer, MqgResyncMember> valueMap;
    private final int mqgresyncmember;

    private MqgResyncMember(int mqgresyncmember) {
        this.mqgresyncmember = mqgresyncmember;
    }

    public static MqgResyncMember from(int value) {
        MqgResyncMember result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int mqgresyncmember() {
        return this.mqgresyncmember;
    }

    static {
        valueMap = new HashMap<Integer, MqgResyncMember>();
        for (MqgResyncMember x : MqgResyncMember.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.mqgresyncmember, x);
        }
    }
}

