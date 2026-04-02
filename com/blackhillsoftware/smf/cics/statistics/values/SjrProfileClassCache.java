/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SjrProfileClassCache {
    NO(1),
    YES(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SjrProfileClassCache> valueMap;
    private final int sjrprofileclasscache;

    private SjrProfileClassCache(int sjrprofileclasscache) {
        this.sjrprofileclasscache = sjrprofileclasscache;
    }

    public static SjrProfileClassCache from(int value) {
        SjrProfileClassCache result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sjrprofileclasscache() {
        return this.sjrprofileclasscache;
    }

    static {
        valueMap = new HashMap<Integer, SjrProfileClassCache>();
        for (SjrProfileClassCache x : SjrProfileClassCache.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sjrprofileclasscache, x);
        }
    }
}

