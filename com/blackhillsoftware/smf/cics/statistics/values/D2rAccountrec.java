/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum D2rAccountrec {
    NONE(1),
    TXID(2),
    TASK(3),
    UOW(4),
    NOT_DEFINED(-16);

    private static Map<Integer, D2rAccountrec> valueMap;
    private final int d2raccountrec;

    private D2rAccountrec(int d2raccountrec) {
        this.d2raccountrec = d2raccountrec;
    }

    public static D2rAccountrec from(int value) {
        D2rAccountrec result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int d2raccountrec() {
        return this.d2raccountrec;
    }

    static {
        valueMap = new HashMap<Integer, D2rAccountrec>();
        for (D2rAccountrec x : D2rAccountrec.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.d2raccountrec, x);
        }
    }
}

