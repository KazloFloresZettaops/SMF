/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum DynamicLpaAction {
    ADD(0),
    DELETE(1),
    NOT_DEFINED(-16);

    private static Map<Integer, DynamicLpaAction> valueMap;
    private final int dynamiclpaaction;

    private DynamicLpaAction(int dynamiclpaaction) {
        this.dynamiclpaaction = dynamiclpaaction;
    }

    public static DynamicLpaAction from(int value) {
        DynamicLpaAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dynamiclpaaction() {
        return this.dynamiclpaaction;
    }

    static {
        valueMap = new HashMap<Integer, DynamicLpaAction>();
        for (DynamicLpaAction x : DynamicLpaAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dynamiclpaaction, x);
        }
    }
}

