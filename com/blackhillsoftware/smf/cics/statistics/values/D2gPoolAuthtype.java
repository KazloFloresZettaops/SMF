/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum D2gPoolAuthtype {
    NA(0),
    USERID(1),
    OPID(2),
    GROUP(3),
    SIGNID(4),
    TERM(5),
    TXID(6),
    NOT_DEFINED(-16);

    private static Map<Integer, D2gPoolAuthtype> valueMap;
    private final int d2gpoolauthtype;

    private D2gPoolAuthtype(int d2gpoolauthtype) {
        this.d2gpoolauthtype = d2gpoolauthtype;
    }

    public static D2gPoolAuthtype from(int value) {
        D2gPoolAuthtype result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int d2gpoolauthtype() {
        return this.d2gpoolauthtype;
    }

    static {
        valueMap = new HashMap<Integer, D2gPoolAuthtype>();
        for (D2gPoolAuthtype x : D2gPoolAuthtype.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.d2gpoolauthtype, x);
        }
    }
}

