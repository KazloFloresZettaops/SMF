/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum SystemRecoveryBoostRequestor {
    NOT_IDENTIFIED(0),
    SYSPLEX_PARTITIONING(1),
    CF_STRUCTURE_RECOVERY(2),
    CF_DATASHARING_MEMBER_RECOVERY(3),
    HYPERSWAP(4),
    SVC_DUMP(5),
    MIDDLEWARE_REGION_STARTUP(6),
    HYPERSWAP_CONFIG_LOAD(7),
    NOT_DEFINED(-16);

    private static Map<Integer, SystemRecoveryBoostRequestor> valueMap;
    private final int value;

    private SystemRecoveryBoostRequestor(int value) {
        this.value = value;
    }

    public static SystemRecoveryBoostRequestor from(int value) {
        SystemRecoveryBoostRequestor result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int value() {
        return this.value;
    }

    static {
        valueMap = new HashMap<Integer, SystemRecoveryBoostRequestor>();
        for (SystemRecoveryBoostRequestor x : SystemRecoveryBoostRequestor.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.value, x);
        }
    }
}

