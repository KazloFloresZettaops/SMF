/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum D2gPoolAccountrec {
    NONE(1),
    TXID(2),
    TASK(3),
    UOW(4),
    NOT_DEFINED(-16);

    private static Map<Integer, D2gPoolAccountrec> valueMap;
    private final int d2gpoolaccountrec;

    private D2gPoolAccountrec(int d2gpoolaccountrec) {
        this.d2gpoolaccountrec = d2gpoolaccountrec;
    }

    public static D2gPoolAccountrec from(int value) {
        D2gPoolAccountrec result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int d2gpoolaccountrec() {
        return this.d2gpoolaccountrec;
    }

    static {
        valueMap = new HashMap<Integer, D2gPoolAccountrec>();
        for (D2gPoolAccountrec x : D2gPoolAccountrec.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.d2gpoolaccountrec, x);
        }
    }
}

