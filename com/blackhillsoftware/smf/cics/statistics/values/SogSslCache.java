/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SogSslCache {
    CICS(1),
    SYSPLEX(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SogSslCache> valueMap;
    private final int sogsslcache;

    private SogSslCache(int sogsslcache) {
        this.sogsslcache = sogsslcache;
    }

    public static SogSslCache from(int value) {
        SogSslCache result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sogsslcache() {
        return this.sogsslcache;
    }

    static {
        valueMap = new HashMap<Integer, SogSslCache>();
        for (SogSslCache x : SogSslCache.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sogsslcache, x);
        }
    }
}

