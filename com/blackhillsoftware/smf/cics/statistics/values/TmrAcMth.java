/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum TmrAcMth {
    NA(0),
    VTAM(1),
    BSAM(3),
    TCAM(4),
    BGAM(6),
    CONSOLE(7),
    NOT_DEFINED(-16);

    private static Map<Integer, TmrAcMth> valueMap;
    private final int tmracmth;

    private TmrAcMth(int tmracmth) {
        this.tmracmth = tmracmth;
    }

    public static TmrAcMth from(int value) {
        TmrAcMth result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tmracmth() {
        return this.tmracmth;
    }

    static {
        valueMap = new HashMap<Integer, TmrAcMth>();
        for (TmrAcMth x : TmrAcMth.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tmracmth, x);
        }
    }
}

