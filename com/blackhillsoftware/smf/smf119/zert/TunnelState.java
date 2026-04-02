/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum TunnelState {
    ACTIVE(1),
    INACTIVE(2),
    NOT_DEFINED(-16);

    private static Map<Integer, TunnelState> valueMap;
    private final int tunnelstate;

    private TunnelState(int tunnelstate) {
        this.tunnelstate = tunnelstate;
    }

    public static TunnelState from(int value) {
        TunnelState result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tunnelstate() {
        return this.tunnelstate;
    }

    static {
        valueMap = new HashMap<Integer, TunnelState>();
        for (TunnelState x : TunnelState.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tunnelstate, x);
        }
    }
}

