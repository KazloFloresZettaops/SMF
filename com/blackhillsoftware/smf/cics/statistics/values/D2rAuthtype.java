/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum D2rAuthtype {
    NA(0),
    USERID(1),
    OPID(2),
    GROUP(3),
    SIGNID(4),
    TERM(5),
    TXID(6),
    NOT_DEFINED(-16);

    private static Map<Integer, D2rAuthtype> valueMap;
    private final int d2rauthtype;

    private D2rAuthtype(int d2rauthtype) {
        this.d2rauthtype = d2rauthtype;
    }

    public static D2rAuthtype from(int value) {
        D2rAuthtype result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int d2rauthtype() {
        return this.d2rauthtype;
    }

    static {
        valueMap = new HashMap<Integer, D2rAuthtype>();
        for (D2rAuthtype x : D2rAuthtype.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.d2rauthtype, x);
        }
    }
}

