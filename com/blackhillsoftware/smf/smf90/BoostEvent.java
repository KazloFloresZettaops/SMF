/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum BoostEvent {
    IPL_BOOSTS_START(1),
    IPL_BOOSTS_END(2),
    SHUTDOWN_BOOSTS_START(3),
    SHUTDOWN_BOOSTS_END(4),
    RP_BOOSTS_START(5),
    RP_BOOSTS_END(6),
    RP_BOOSTS_ENABLE_DISABLE(7),
    RP_BOOSTS_INFO(8),
    NOT_DEFINED(-16);

    private static Map<Integer, BoostEvent> valueMap;
    private final int boostevent;

    private BoostEvent(int boostevent) {
        this.boostevent = boostevent;
    }

    public static BoostEvent from(int value) {
        BoostEvent result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int boostevent() {
        return this.boostevent;
    }

    static {
        valueMap = new HashMap<Integer, BoostEvent>();
        for (BoostEvent x : BoostEvent.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.boostevent, x);
        }
    }
}

