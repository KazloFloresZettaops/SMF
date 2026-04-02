/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgdProgramConcurrency {
    NA(0),
    QUASIREENTRANT(1),
    THREADSAFE(2),
    REQUIRED(3),
    NOT_DEFINED(-16);

    private static Map<Integer, PgdProgramConcurrency> valueMap;
    private final int pgdprogramconcurrency;

    private PgdProgramConcurrency(int pgdprogramconcurrency) {
        this.pgdprogramconcurrency = pgdprogramconcurrency;
    }

    public static PgdProgramConcurrency from(int value) {
        PgdProgramConcurrency result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgdprogramconcurrency() {
        return this.pgdprogramconcurrency;
    }

    static {
        valueMap = new HashMap<Integer, PgdProgramConcurrency>();
        for (PgdProgramConcurrency x : PgdProgramConcurrency.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgdprogramconcurrency, x);
        }
    }
}

