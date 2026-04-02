/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SmdETypes {
    FIXED(1),
    VARIABLE(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SmdETypes> valueMap;
    private final int smdetypes;

    private SmdETypes(int smdetypes) {
        this.smdetypes = smdetypes;
    }

    public static SmdETypes from(int value) {
        SmdETypes result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smdetypes() {
        return this.smdetypes;
    }

    static {
        valueMap = new HashMap<Integer, SmdETypes>();
        for (SmdETypes x : SmdETypes.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smdetypes, x);
        }
    }
}

