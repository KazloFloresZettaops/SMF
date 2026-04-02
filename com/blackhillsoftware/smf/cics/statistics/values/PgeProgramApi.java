/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgeProgramApi {
    OPENAPI(1),
    CICSAPI(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PgeProgramApi> valueMap;
    private final int pgeprogramapi;

    private PgeProgramApi(int pgeprogramapi) {
        this.pgeprogramapi = pgeprogramapi;
    }

    public static PgeProgramApi from(int value) {
        PgeProgramApi result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgeprogramapi() {
        return this.pgeprogramapi;
    }

    static {
        valueMap = new HashMap<Integer, PgeProgramApi>();
        for (PgeProgramApi x : PgeProgramApi.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgeprogramapi, x);
        }
    }
}

