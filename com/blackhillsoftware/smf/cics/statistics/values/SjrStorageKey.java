/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SjrStorageKey {
    CICS(1),
    USER(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SjrStorageKey> valueMap;
    private final int sjrstoragekey;

    private SjrStorageKey(int sjrstoragekey) {
        this.sjrstoragekey = sjrstoragekey;
    }

    public static SjrStorageKey from(int value) {
        SjrStorageKey result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sjrstoragekey() {
        return this.sjrstoragekey;
    }

    static {
        valueMap = new HashMap<Integer, SjrStorageKey>();
        for (SjrStorageKey x : SjrStorageKey.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sjrstoragekey, x);
        }
    }
}

