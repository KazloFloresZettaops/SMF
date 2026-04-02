/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SmtDsaIndexes {
    CDSA(1),
    UDSA(2),
    PCDSA(3),
    PUDSA(4),
    ECDSA(9),
    EUDSA(10),
    EPCDSA(11),
    EPUDSA(12),
    GCDSA(17),
    GUDSA(18),
    NOT_DEFINED(-16);

    private static Map<Integer, SmtDsaIndexes> valueMap;
    private final int smtdsaindexes;

    private SmtDsaIndexes(int smtdsaindexes) {
        this.smtdsaindexes = smtdsaindexes;
    }

    public static SmtDsaIndexes from(int value) {
        SmtDsaIndexes result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smtdsaindexes() {
        return this.smtdsaindexes;
    }

    static {
        valueMap = new HashMap<Integer, SmtDsaIndexes>();
        for (SmtDsaIndexes x : SmtDsaIndexes.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smtdsaindexes, x);
        }
    }
}

