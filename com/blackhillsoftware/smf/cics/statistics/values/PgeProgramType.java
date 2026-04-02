/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgeProgramType {
    PROGRAM(1),
    MAPSET(2),
    PARTITIONSET(3),
    NOT_DEFINED(-16);

    private static Map<Integer, PgeProgramType> valueMap;
    private final int pgeprogramtype;

    private PgeProgramType(int pgeprogramtype) {
        this.pgeprogramtype = pgeprogramtype;
    }

    public static PgeProgramType from(int value) {
        PgeProgramType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgeprogramtype() {
        return this.pgeprogramtype;
    }

    static {
        valueMap = new HashMap<Integer, PgeProgramType>();
        for (PgeProgramType x : PgeProgramType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgeprogramtype, x);
        }
    }
}

