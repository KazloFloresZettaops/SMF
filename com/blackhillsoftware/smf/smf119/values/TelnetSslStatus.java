/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TelnetSslStatus {
    None(0),
    Server(1),
    NoSAF(2),
    SAF(3),
    Full(4),
    PThru(5),
    NOT_DEFINED(-16);

    private static Map<Integer, TelnetSslStatus> valueMap;
    private final int telnetsslstatus;

    private TelnetSslStatus(int telnetsslstatus) {
        this.telnetsslstatus = telnetsslstatus;
    }

    public static TelnetSslStatus from(int value) {
        TelnetSslStatus result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int telnetsslstatus() {
        return this.telnetsslstatus;
    }

    static {
        valueMap = new HashMap<Integer, TelnetSslStatus>();
        for (TelnetSslStatus x : TelnetSslStatus.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.telnetsslstatus, x);
        }
    }
}

