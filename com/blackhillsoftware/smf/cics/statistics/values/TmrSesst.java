/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum TmrSesst {
    NA(0),
    IRC(1),
    IRCXM(2),
    IRCXCF(3),
    LU61(4),
    LU62SINGLE(5),
    LU62PARALLEL(6),
    NOT_DEFINED(-16);

    private static Map<Integer, TmrSesst> valueMap;
    private final int tmrsesst;

    private TmrSesst(int tmrsesst) {
        this.tmrsesst = tmrsesst;
    }

    public static TmrSesst from(int value) {
        TmrSesst result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tmrsesst() {
        return this.tmrsesst;
    }

    static {
        valueMap = new HashMap<Integer, TmrSesst>();
        for (TmrSesst x : TmrSesst.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tmrsesst, x);
        }
    }
}

