/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum IPProtocol {
    TCP(6),
    UDP(17),
    NOT_DEFINED(-16);

    private static Map<Integer, IPProtocol> valueMap;
    private final int ipprotocol;

    private IPProtocol(int ipprotocol) {
        this.ipprotocol = ipprotocol;
    }

    public static IPProtocol from(int value) {
        IPProtocol result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipprotocol() {
        return this.ipprotocol;
    }

    static {
        valueMap = new HashMap<Integer, IPProtocol>();
        for (IPProtocol x : IPProtocol.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipprotocol, x);
        }
    }
}

