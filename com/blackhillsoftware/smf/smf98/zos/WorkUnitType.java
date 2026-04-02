/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import java.util.HashMap;
import java.util.Map;

public enum WorkUnitType {
    ALL_TASKS_AND_SRB(1),
    NON_ENCLAVE(2),
    ENCLAVE_AND_SRB(3),
    NON_ENCLAVE_PREEMPTIBLE_SRB(4),
    NON_PREEMPTIBLE_SRB(5),
    IBM_RESERVED(6),
    UNKNOWN(-1);

    private static Map<Integer, WorkUnitType> valueMap;
    private final transient int workUnitId;

    private WorkUnitType(int id) {
        this.workUnitId = id;
    }

    public static WorkUnitType forWorkUnitId(int id) {
        WorkUnitType result = valueMap.get(id);
        if (result == null) {
            return UNKNOWN;
        }
        return result;
    }

    public int workUnitId() {
        return this.workUnitId;
    }

    static {
        valueMap = new HashMap<Integer, WorkUnitType>();
        for (WorkUnitType x : WorkUnitType.values()) {
            if (x.workUnitId() == -1) continue;
            valueMap.put(x.workUnitId, x);
        }
    }
}

