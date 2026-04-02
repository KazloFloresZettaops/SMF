/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum IPFilterOutAction {
    Permit(1),
    IPSec(2),
    Deny(3),
    NOT_DEFINED(-16);

    private static Map<Integer, IPFilterOutAction> valueMap;
    private final int ipfilteroutaction;

    private IPFilterOutAction(int ipfilteroutaction) {
        this.ipfilteroutaction = ipfilteroutaction;
    }

    public static IPFilterOutAction from(int value) {
        IPFilterOutAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipfilteroutaction() {
        return this.ipfilteroutaction;
    }

    static {
        valueMap = new HashMap<Integer, IPFilterOutAction>();
        for (IPFilterOutAction x : IPFilterOutAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipfilteroutaction, x);
        }
    }
}

