/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum TqrWaitAction {
    NA(0),
    REJECT(1),
    QUEUE(2),
    NOT_DEFINED(-16);

    private static Map<Integer, TqrWaitAction> valueMap;
    private final int tqrwaitaction;

    private TqrWaitAction(int tqrwaitaction) {
        this.tqrwaitaction = tqrwaitaction;
    }

    public static TqrWaitAction from(int value) {
        TqrWaitAction result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tqrwaitaction() {
        return this.tqrwaitaction;
    }

    static {
        valueMap = new HashMap<Integer, TqrWaitAction>();
        for (TqrWaitAction x : TqrWaitAction.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tqrwaitaction, x);
        }
    }
}

