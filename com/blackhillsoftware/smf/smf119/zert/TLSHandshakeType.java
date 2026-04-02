/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.zert;

import java.util.HashMap;
import java.util.Map;

public enum TLSHandshakeType {
    FULL(1),
    ABBREVIATED(2),
    NOT_DEFINED(-16);

    private static Map<Integer, TLSHandshakeType> valueMap;
    private final int tlshandshaketype;

    private TLSHandshakeType(int tlshandshaketype) {
        this.tlshandshaketype = tlshandshaketype;
    }

    public static TLSHandshakeType from(int value) {
        TLSHandshakeType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tlshandshaketype() {
        return this.tlshandshaketype;
    }

    static {
        valueMap = new HashMap<Integer, TLSHandshakeType>();
        for (TLSHandshakeType x : TLSHandshakeType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tlshandshaketype, x);
        }
    }
}

