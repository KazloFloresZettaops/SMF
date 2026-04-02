/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SmdDsaIndexes {
    CDSA(1),
    SDSA(3),
    RDSA(4),
    PCDSA(5),
    PUDSA(6),
    ECDSA(9),
    ESDSA(11),
    ERDSA(12),
    ETDSA(13),
    EPCDSA(14),
    EPUDSA(15),
    GCDSA(17),
    GSDSA(19),
    NOT_DEFINED(-16);

    private static Map<Integer, SmdDsaIndexes> valueMap;
    private final int smddsaindexes;

    private SmdDsaIndexes(int smddsaindexes) {
        this.smddsaindexes = smddsaindexes;
    }

    public static SmdDsaIndexes from(int value) {
        SmdDsaIndexes result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smddsaindexes() {
        return this.smddsaindexes;
    }

    static {
        valueMap = new HashMap<Integer, SmdDsaIndexes>();
        for (SmdDsaIndexes x : SmdDsaIndexes.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smddsaindexes, x);
        }
    }
}

