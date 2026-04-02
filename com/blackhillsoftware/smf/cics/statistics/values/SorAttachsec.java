/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SorAttachsec {
    LOCAL(1),
    VERIFY(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SorAttachsec> valueMap;
    private final int sorattachsec;

    private SorAttachsec(int sorattachsec) {
        this.sorattachsec = sorattachsec;
    }

    public static SorAttachsec from(int value) {
        SorAttachsec result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sorattachsec() {
        return this.sorattachsec;
    }

    static {
        valueMap = new HashMap<Integer, SorAttachsec>();
        for (SorAttachsec x : SorAttachsec.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sorattachsec, x);
        }
    }
}

