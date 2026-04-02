/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum IsrLinkauth {
    CERTUSER(1),
    SECUSER(2),
    NOT_DEFINED(-16);

    private static Map<Integer, IsrLinkauth> valueMap;
    private final int isrlinkauth;

    private IsrLinkauth(int isrlinkauth) {
        this.isrlinkauth = isrlinkauth;
    }

    public static IsrLinkauth from(int value) {
        IsrLinkauth result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int isrlinkauth() {
        return this.isrlinkauth;
    }

    static {
        valueMap = new HashMap<Integer, IsrLinkauth>();
        for (IsrLinkauth x : IsrLinkauth.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.isrlinkauth, x);
        }
    }
}

