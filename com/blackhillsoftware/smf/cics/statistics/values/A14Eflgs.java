/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum A14Eflgs {
    APPC(1),
    LU61(2),
    EXCI(3),
    NOT_DEFINED(-16);

    private static Map<Integer, A14Eflgs> valueMap;
    private final int a14eflgs;

    private A14Eflgs(int a14eflgs) {
        this.a14eflgs = a14eflgs;
    }

    public static A14Eflgs from(int value) {
        A14Eflgs result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int a14eflgs() {
        return this.a14eflgs;
    }

    static {
        valueMap = new HashMap<Integer, A14Eflgs>();
        for (A14Eflgs x : A14Eflgs.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.a14eflgs, x);
        }
    }
}

