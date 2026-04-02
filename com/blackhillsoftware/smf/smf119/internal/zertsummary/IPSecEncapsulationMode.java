/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum IPSecEncapsulationMode {
    TUNNEL(1),
    TRANSPORT(2),
    NOT_DEFINED(-16);

    private static Map<Integer, IPSecEncapsulationMode> valueMap;
    private final int ipsecencapsulationmode;

    private IPSecEncapsulationMode(int ipsecencapsulationmode) {
        this.ipsecencapsulationmode = ipsecencapsulationmode;
    }

    public static IPSecEncapsulationMode from(int value) {
        IPSecEncapsulationMode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipsecencapsulationmode() {
        return this.ipsecencapsulationmode;
    }

    static {
        valueMap = new HashMap<Integer, IPSecEncapsulationMode>();
        for (IPSecEncapsulationMode x : IPSecEncapsulationMode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipsecencapsulationmode, x);
        }
    }
}

