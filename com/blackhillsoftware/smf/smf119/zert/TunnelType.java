/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum TunnelType {
    MANUAL(1),
    DYNAMIC(2),
    SHADOW(3),
    NOT_DEFINED(-16);

    private static Map<Integer, TunnelType> valueMap;
    private final int tunneltype;

    private TunnelType(int tunneltype) {
        this.tunneltype = tunneltype;
    }

    public static TunnelType from(int value) {
        TunnelType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tunneltype() {
        return this.tunneltype;
    }

    static {
        valueMap = new HashMap<Integer, TunnelType>();
        for (TunnelType x : TunnelType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tunneltype, x);
        }
    }
}

