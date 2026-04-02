/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum MngWlmGM {
    TRANSACTION(0),
    REGION(1),
    BOTH(2),
    NOT_DEFINED(-16);

    private static Map<Integer, MngWlmGM> valueMap;
    private final int mngwlmgm;

    private MngWlmGM(int mngwlmgm) {
        this.mngwlmgm = mngwlmgm;
    }

    public static MngWlmGM from(int value) {
        MngWlmGM result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int mngwlmgm() {
        return this.mngwlmgm;
    }

    static {
        valueMap = new HashMap<Integer, MngWlmGM>();
        for (MngWlmGM x : MngWlmGM.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.mngwlmgm, x);
        }
    }
}

