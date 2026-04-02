/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum ExecKey {
    NA(0),
    CICS(1),
    USER(2),
    NOT_DEFINED(-16);

    private static Map<Integer, ExecKey> valueMap;
    private final int pgeprogramexeckey;

    private ExecKey(int pgeprogramexeckey) {
        this.pgeprogramexeckey = pgeprogramexeckey;
    }

    public static ExecKey from(int value) {
        ExecKey result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgeprogramexeckey() {
        return this.pgeprogramexeckey;
    }

    static {
        valueMap = new HashMap<Integer, ExecKey>();
        for (ExecKey x : ExecKey.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgeprogramexeckey, x);
        }
    }
}

