/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum IPFilterInAction {
    Permit(1),
    IPSec(2),
    Deny(3),
    NOT_DEFINED(-16);

    private static Map<Integer, IPFilterInAction> valueMap;
    private final int ipfilterinaction;

    private IPFilterInAction(int ipfilterinaction) {
        this.ipfilterinaction = ipfilterinaction;
    }

    public static IPFilterInAction from(int value) {
        IPFilterInAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipfilterinaction() {
        return this.ipfilterinaction;
    }

    static {
        valueMap = new HashMap<Integer, IPFilterInAction>();
        for (IPFilterInAction x : IPFilterInAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipfilterinaction, x);
        }
    }
}

