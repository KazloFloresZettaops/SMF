/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgdProgramExecutionSet {
    NA(0),
    DPLSUBSET(1),
    FULLAPI(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PgdProgramExecutionSet> valueMap;
    private final int pgdprogramexecutionset;

    private PgdProgramExecutionSet(int pgdprogramexecutionset) {
        this.pgdprogramexecutionset = pgdprogramexecutionset;
    }

    public static PgdProgramExecutionSet from(int value) {
        PgdProgramExecutionSet result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgdprogramexecutionset() {
        return this.pgdprogramexecutionset;
    }

    static {
        valueMap = new HashMap<Integer, PgdProgramExecutionSet>();
        for (PgdProgramExecutionSet x : PgdProgramExecutionSet.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgdprogramexecutionset, x);
        }
    }
}

