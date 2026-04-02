/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PirPipelineMode {
    UNKNOWN(0),
    PROVIDER(1),
    REQUESTER(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PirPipelineMode> valueMap;
    private final int pirpipelinemode;

    private PirPipelineMode(int pirpipelinemode) {
        this.pirpipelinemode = pirpipelinemode;
    }

    public static PirPipelineMode from(int value) {
        PirPipelineMode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pirpipelinemode() {
        return this.pirpipelinemode;
    }

    static {
        valueMap = new HashMap<Integer, PirPipelineMode>();
        for (PirPipelineMode x : PirPipelineMode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pirpipelinemode, x);
        }
    }
}

