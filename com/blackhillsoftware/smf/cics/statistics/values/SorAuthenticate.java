/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SorAuthenticate {
    NONE(0),
    BASIC(1),
    CERT(2),
    AUTOREGISTER(3),
    AUTOMATIC(4),
    ASSERTED(5),
    NOT_DEFINED(-16);

    private static Map<Integer, SorAuthenticate> valueMap;
    private final int sorauthenticate;

    private SorAuthenticate(int sorauthenticate) {
        this.sorauthenticate = sorauthenticate;
    }

    public static SorAuthenticate from(int value) {
        SorAuthenticate result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sorauthenticate() {
        return this.sorauthenticate;
    }

    static {
        valueMap = new HashMap<Integer, SorAuthenticate>();
        for (SorAuthenticate x : SorAuthenticate.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sorauthenticate, x);
        }
    }
}

