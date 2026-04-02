/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum XmcPurgeAction {
    ABEND(1),
    DISCARD(2),
    NOT_DEFINED(-16);

    private static Map<Integer, XmcPurgeAction> valueMap;
    private final int xmcpurgeaction;

    private XmcPurgeAction(int xmcpurgeaction) {
        this.xmcpurgeaction = xmcpurgeaction;
    }

    public static XmcPurgeAction from(int value) {
        XmcPurgeAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int xmcpurgeaction() {
        return this.xmcpurgeaction;
    }

    static {
        valueMap = new HashMap<Integer, XmcPurgeAction>();
        for (XmcPurgeAction x : XmcPurgeAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.xmcpurgeaction, x);
        }
    }
}

