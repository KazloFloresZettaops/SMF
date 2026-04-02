/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SmsDsaIndexes {
    CDSA(1),
    UDSA(2),
    SDSA(3),
    RDSA(4),
    PCDSA(5),
    PUDSA(6),
    ECDSA(9),
    EUDSA(10),
    ESDSA(11),
    ERDSA(12),
    ETDSA(13),
    EPCDSA(14),
    EPUDSA(15),
    GCDSA(17),
    GUDSA(18),
    GSDSA(19),
    NOT_DEFINED(-16);

    private static Map<Integer, SmsDsaIndexes> valueMap;
    private final int smsdsaindexes;

    private SmsDsaIndexes(int smsdsaindexes) {
        this.smsdsaindexes = smsdsaindexes;
    }

    public static SmsDsaIndexes from(int value) {
        SmsDsaIndexes result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smsdsaindexes() {
        return this.smsdsaindexes;
    }

    static {
        valueMap = new HashMap<Integer, SmsDsaIndexes>();
        for (SmsDsaIndexes x : SmsDsaIndexes.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smsdsaindexes, x);
        }
    }
}

