/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum SocketStatus {
    PassiveOpen(0),
    ActiveOpen(1),
    NOT_DEFINED(-16);

    private static Map<Integer, SocketStatus> valueMap;
    private final int socketstatus;

    private SocketStatus(int socketstatus) {
        this.socketstatus = socketstatus;
    }

    public static SocketStatus from(int value) {
        SocketStatus result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int socketstatus() {
        return this.socketstatus;
    }

    static {
        valueMap = new HashMap<Integer, SocketStatus>();
        for (SocketStatus x : SocketStatus.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.socketstatus, x);
        }
    }
}

