/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum D2gResyncMember {
    RESYNC(0),
    NORESYNC(1),
    NOT_DEFINED(-16);

    private static Map<Integer, D2gResyncMember> valueMap;
    private final int d2gresyncmember;

    private D2gResyncMember(int d2gresyncmember) {
        this.d2gresyncmember = d2gresyncmember;
    }

    public static D2gResyncMember from(int value) {
        D2gResyncMember result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int d2gresyncmember() {
        return this.d2gresyncmember;
    }

    static {
        valueMap = new HashMap<Integer, D2gResyncMember>();
        for (D2gResyncMember x : D2gResyncMember.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.d2gresyncmember, x);
        }
    }
}

