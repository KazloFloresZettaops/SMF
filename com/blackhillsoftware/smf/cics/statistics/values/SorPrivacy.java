/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SorPrivacy {
    NOTSUPPORTED(0),
    SUPPORTED(1),
    REQUIRED(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SorPrivacy> valueMap;
    private final int sorprivacy;

    private SorPrivacy(int sorprivacy) {
        this.sorprivacy = sorprivacy;
    }

    public static SorPrivacy from(int value) {
        SorPrivacy result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sorprivacy() {
        return this.sorprivacy;
    }

    static {
        valueMap = new HashMap<Integer, SorPrivacy>();
        for (SorPrivacy x : SorPrivacy.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sorprivacy, x);
        }
    }
}

