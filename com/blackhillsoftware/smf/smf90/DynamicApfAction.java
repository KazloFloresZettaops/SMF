/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum DynamicApfAction {
    ADD(1),
    DELETE(2),
    FORMAT_DYNAMIC(4),
    FORMAT_STATIC(6),
    NOT_DEFINED(-16);

    private static Map<Integer, DynamicApfAction> valueMap;
    private final int dynamicapfaction;

    private DynamicApfAction(int dynamicapfaction) {
        this.dynamicapfaction = dynamicapfaction;
    }

    public static DynamicApfAction from(int value) {
        DynamicApfAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dynamicapfaction() {
        return this.dynamicapfaction;
    }

    static {
        valueMap = new HashMap<Integer, DynamicApfAction>();
        for (DynamicApfAction x : DynamicApfAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dynamicapfaction, x);
        }
    }
}

