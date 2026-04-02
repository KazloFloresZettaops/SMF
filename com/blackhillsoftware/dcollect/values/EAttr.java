/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.dcollect.values;

import java.util.HashMap;
import java.util.Map;

public enum EAttr {
    NULL(0),
    NO(1),
    OPT(2),
    NOT_DEFINED(-16);

    private static Map<Integer, EAttr> valueMap;
    private final transient int dceattr;

    private EAttr(int dceattr) {
        this.dceattr = dceattr;
    }

    public static EAttr from(int value) {
        EAttr result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dceattr() {
        return this.dceattr;
    }

    static {
        valueMap = new HashMap<Integer, EAttr>();
        for (EAttr x : EAttr.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dceattr, x);
        }
    }
}

