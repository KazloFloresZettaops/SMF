/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SorSslSupport {
    YES(1),
    NO(2),
    CLIENTAUTH(3),
    ATTLSAWARE(4),
    NOT_DEFINED(-16);

    private static Map<Integer, SorSslSupport> valueMap;
    private final int sorsslsupport;

    private SorSslSupport(int sorsslsupport) {
        this.sorsslsupport = sorsslsupport;
    }

    public static SorSslSupport from(int value) {
        SorSslSupport result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sorsslsupport() {
        return this.sorsslsupport;
    }

    static {
        valueMap = new HashMap<Integer, SorSslSupport>();
        for (SorSslSupport x : SorSslSupport.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sorsslsupport, x);
        }
    }
}

