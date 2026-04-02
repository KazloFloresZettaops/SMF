/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgdProgramType {
    PROGRAM(1),
    MAPSET(2),
    PARTITIONSET(3),
    NOT_DEFINED(-16);

    private static Map<Integer, PgdProgramType> valueMap;
    private final int pgdprogramtype;

    private PgdProgramType(int pgdprogramtype) {
        this.pgdprogramtype = pgdprogramtype;
    }

    public static PgdProgramType from(int value) {
        PgdProgramType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgdprogramtype() {
        return this.pgdprogramtype;
    }

    static {
        valueMap = new HashMap<Integer, PgdProgramType>();
        for (PgdProgramType x : PgdProgramType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgdprogramtype, x);
        }
    }
}

