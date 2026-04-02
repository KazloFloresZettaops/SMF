/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgdProgramRuntimeEnv {
    NA(0),
    JVM(1),
    LE(2),
    NON_LE(3),
    XPLINK(4),
    NOT_DEFINED(-16);

    private static Map<Integer, PgdProgramRuntimeEnv> valueMap;
    private final int pgdprogramruntimeenv;

    private PgdProgramRuntimeEnv(int pgdprogramruntimeenv) {
        this.pgdprogramruntimeenv = pgdprogramruntimeenv;
    }

    public static PgdProgramRuntimeEnv from(int value) {
        PgdProgramRuntimeEnv result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgdprogramruntimeenv() {
        return this.pgdprogramruntimeenv;
    }

    static {
        valueMap = new HashMap<Integer, PgdProgramRuntimeEnv>();
        for (PgdProgramRuntimeEnv x : PgdProgramRuntimeEnv.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgdprogramruntimeenv, x);
        }
    }
}

