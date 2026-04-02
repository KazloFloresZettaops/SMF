/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.controlblock;

import java.util.HashMap;
import java.util.Map;

public enum CapacityChangeReason {
    NORMAL(0),
    MANUAL(1),
    MACHINE_EXCEPTION(2),
    MACHINE_NON_EXCEPTION(3),
    EXTERNAL_EXCEPTION(4),
    NOT_DEFINED(-16);

    private static Map<Integer, CapacityChangeReason> valueMap;
    private final int capacitychangereason;

    private CapacityChangeReason(int capacitychangereason) {
        this.capacitychangereason = capacitychangereason;
    }

    public static CapacityChangeReason from(int value) {
        CapacityChangeReason result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int capacitychangereason() {
        return this.capacitychangereason;
    }

    static {
        valueMap = new HashMap<Integer, CapacityChangeReason>();
        for (CapacityChangeReason x : CapacityChangeReason.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.capacitychangereason, x);
        }
    }
}

