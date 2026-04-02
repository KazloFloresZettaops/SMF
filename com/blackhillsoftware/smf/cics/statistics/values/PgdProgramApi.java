/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PgdProgramApi {
    OPENAPI(1),
    CICSAPI(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PgdProgramApi> valueMap;
    private final int pgdprogramapi;

    private PgdProgramApi(int pgdprogramapi) {
        this.pgdprogramapi = pgdprogramapi;
    }

    public static PgdProgramApi from(int value) {
        PgdProgramApi result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pgdprogramapi() {
        return this.pgdprogramapi;
    }

    static {
        valueMap = new HashMap<Integer, PgdProgramApi>();
        for (PgdProgramApi x : PgdProgramApi.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pgdprogramapi, x);
        }
    }
}

