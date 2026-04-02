/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum EjrOutPrivacy {
    NOTSUPPORTED(0),
    SUPPORTED(1),
    REQUIRED(2),
    NOT_DEFINED(-16);

    private static Map<Integer, EjrOutPrivacy> valueMap;
    private final int ejroutprivacy;

    private EjrOutPrivacy(int ejroutprivacy) {
        this.ejroutprivacy = ejroutprivacy;
    }

    public static EjrOutPrivacy from(int value) {
        EjrOutPrivacy result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ejroutprivacy() {
        return this.ejroutprivacy;
    }

    static {
        valueMap = new HashMap<Integer, EjrOutPrivacy>();
        for (EjrOutPrivacy x : EjrOutPrivacy.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ejroutprivacy, x);
        }
    }
}

