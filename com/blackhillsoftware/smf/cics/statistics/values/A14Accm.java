/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum A14Accm {
    VTAM(1),
    IRC(2),
    XM(3),
    XCF(4),
    NOT_DEFINED(-16);

    private static Map<Integer, A14Accm> valueMap;
    private final int a14accm;

    private A14Accm(int a14accm) {
        this.a14accm = a14accm;
    }

    public static A14Accm from(int value) {
        A14Accm result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int a14accm() {
        return this.a14accm;
    }

    static {
        valueMap = new HashMap<Integer, A14Accm>();
        for (A14Accm x : A14Accm.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.a14accm, x);
        }
    }
}

