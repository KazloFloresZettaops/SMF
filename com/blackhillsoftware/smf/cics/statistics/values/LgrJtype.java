/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum LgrJtype {
    MVS(1),
    SMF(2),
    DUMMY(3),
    NOT_DEFINED(-16);

    private static Map<Integer, LgrJtype> valueMap;
    private final int lgrjtype;

    private LgrJtype(int lgrjtype) {
        this.lgrjtype = lgrjtype;
    }

    public static LgrJtype from(int value) {
        LgrJtype result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int lgrjtype() {
        return this.lgrjtype;
    }

    static {
        valueMap = new HashMap<Integer, LgrJtype>();
        for (LgrJtype x : LgrJtype.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.lgrjtype, x);
        }
    }
}

