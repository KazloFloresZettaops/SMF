/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TLSConnectionStatus {
    NotSecure(1),
    HandshakeInProgress(2),
    Secure(3),
    NOT_DEFINED(-16);

    private static Map<Integer, TLSConnectionStatus> valueMap;
    private final int tlsconnectionstatus;

    private TLSConnectionStatus(int tlsconnectionstatus) {
        this.tlsconnectionstatus = tlsconnectionstatus;
    }

    public static TLSConnectionStatus from(int value) {
        TLSConnectionStatus result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tlsconnectionstatus() {
        return this.tlsconnectionstatus;
    }

    static {
        valueMap = new HashMap<Integer, TLSConnectionStatus>();
        for (TLSConnectionStatus x : TLSConnectionStatus.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tlsconnectionstatus, x);
        }
    }
}

