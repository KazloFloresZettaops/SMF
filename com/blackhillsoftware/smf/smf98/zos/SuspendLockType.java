/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import java.util.HashMap;
import java.util.Map;

public enum SuspendLockType {
    CMSSMF(1),
    CMSEQDQ(2),
    CMSLATCH(3),
    CMS(4),
    LOCAL(5),
    CML(6),
    LOCCML(7),
    ALL(65535),
    UNKNOWN(-1);

    private static Map<Integer, SuspendLockType> valueMap;
    private final transient int lockId;

    private SuspendLockType(int id) {
        this.lockId = id;
    }

    public static SuspendLockType forLockId(int id) {
        SuspendLockType result = valueMap.get(id);
        if (result == null) {
            return UNKNOWN;
        }
        return result;
    }

    public int lockId() {
        return this.lockId;
    }

    static {
        valueMap = new HashMap<Integer, SuspendLockType>();
        for (SuspendLockType x : SuspendLockType.values()) {
            if (x.lockId() < 0) continue;
            valueMap.put(x.lockId, x);
        }
    }
}

