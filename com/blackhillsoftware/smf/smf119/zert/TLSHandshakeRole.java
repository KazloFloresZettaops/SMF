/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum TLSHandshakeRole {
    UNKNOWN(0),
    CLIENT(1),
    SERVER(2),
    SRV_CA(3),
    NOT_DEFINED(-16);

    private static Map<Integer, TLSHandshakeRole> valueMap;
    private final int tlshandshakerole;

    private TLSHandshakeRole(int tlshandshakerole) {
        this.tlshandshakerole = tlshandshakerole;
    }

    public static TLSHandshakeRole from(int value) {
        TLSHandshakeRole result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tlshandshakerole() {
        return this.tlshandshakerole;
    }

    static {
        valueMap = new HashMap<Integer, TLSHandshakeRole>();
        for (TLSHandshakeRole x : TLSHandshakeRole.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tlshandshakerole, x);
        }
    }
}

