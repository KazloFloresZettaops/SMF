/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum MngWlmGt {
    NA(0),
    VELOCITY(1),
    DISCRETIONARY(2),
    SYSTEM(3),
    NOT_DEFINED(-16);

    private static Map<Integer, MngWlmGt> valueMap;
    private final int mngwlmgt;

    private MngWlmGt(int mngwlmgt) {
        this.mngwlmgt = mngwlmgt;
    }

    public static MngWlmGt from(int value) {
        MngWlmGt result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int mngwlmgt() {
        return this.mngwlmgt;
    }

    static {
        valueMap = new HashMap<Integer, MngWlmGt>();
        for (MngWlmGt x : MngWlmGt.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.mngwlmgt, x);
        }
    }
}

