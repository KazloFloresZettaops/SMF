/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum IPFilterAction {
    PERMIT_CLEAR(1),
    IPSEC(2),
    DENIED(3),
    NOT_DEFINED(-16);

    private static Map<Integer, IPFilterAction> valueMap;
    private final int ipfilteraction;

    private IPFilterAction(int ipfilteraction) {
        this.ipfilteraction = ipfilteraction;
    }

    public static IPFilterAction from(int value) {
        IPFilterAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipfilteraction() {
        return this.ipfilteraction;
    }

    static {
        valueMap = new HashMap<Integer, IPFilterAction>();
        for (IPFilterAction x : IPFilterAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipfilteraction, x);
        }
    }
}

