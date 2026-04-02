/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgeProgramExecutionSet {
    NA(0),
    DPLSUBSET(1),
    FULLAPI(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PgeProgramExecutionSet> valueMap;
    private final int pgeprogramexecutionset;

    private PgeProgramExecutionSet(int pgeprogramexecutionset) {
        this.pgeprogramexecutionset = pgeprogramexecutionset;
    }

    public static PgeProgramExecutionSet from(int value) {
        PgeProgramExecutionSet result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgeprogramexecutionset() {
        return this.pgeprogramexecutionset;
    }

    static {
        valueMap = new HashMap<Integer, PgeProgramExecutionSet>();
        for (PgeProgramExecutionSet x : PgeProgramExecutionSet.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgeprogramexecutionset, x);
        }
    }
}

