/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgeProgramRuntimeEnv {
    NA(0),
    JVM(1),
    LE(2),
    NON_LE(3),
    XPLINK(4),
    NOT_DEFINED(-16);

    private static Map<Integer, PgeProgramRuntimeEnv> valueMap;
    private final int pgeprogramruntimeenv;

    private PgeProgramRuntimeEnv(int pgeprogramruntimeenv) {
        this.pgeprogramruntimeenv = pgeprogramruntimeenv;
    }

    public static PgeProgramRuntimeEnv from(int value) {
        PgeProgramRuntimeEnv result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgeprogramruntimeenv() {
        return this.pgeprogramruntimeenv;
    }

    static {
        valueMap = new HashMap<Integer, PgeProgramRuntimeEnv>();
        for (PgeProgramRuntimeEnv x : PgeProgramRuntimeEnv.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgeprogramruntimeenv, x);
        }
    }
}

