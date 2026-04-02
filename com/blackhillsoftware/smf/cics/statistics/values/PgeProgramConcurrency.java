/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgeProgramConcurrency {
    NA(0),
    QUASIREENTRANT(1),
    THREADSAFE(2),
    REQUIRED(3),
    NOT_DEFINED(-16);

    private static Map<Integer, PgeProgramConcurrency> valueMap;
    private final int pgeprogramconcurrency;

    private PgeProgramConcurrency(int pgeprogramconcurrency) {
        this.pgeprogramconcurrency = pgeprogramconcurrency;
    }

    public static PgeProgramConcurrency from(int value) {
        PgeProgramConcurrency result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgeprogramconcurrency() {
        return this.pgeprogramconcurrency;
    }

    static {
        valueMap = new HashMap<Integer, PgeProgramConcurrency>();
        for (PgeProgramConcurrency x : PgeProgramConcurrency.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgeprogramconcurrency, x);
        }
    }
}

