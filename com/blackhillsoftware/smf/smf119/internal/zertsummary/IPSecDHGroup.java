/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum IPSecDHGroup {
    UNKNOWN(0),
    GROUP_1(1),
    GROUP_2(2),
    GROUP_5(5),
    GROUP_14(14),
    GROUP_19(19),
    GROUP_20(20),
    GROUP_21(21),
    GROUP_24(24),
    NONE(255),
    NOT_DEFINED(-16);

    private static Map<Integer, IPSecDHGroup> valueMap;
    private final int ipsecdhgroup;

    private IPSecDHGroup(int ipsecdhgroup) {
        this.ipsecdhgroup = ipsecdhgroup;
    }

    public static IPSecDHGroup from(int value) {
        IPSecDHGroup result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipsecdhgroup() {
        return this.ipsecdhgroup;
    }

    static {
        valueMap = new HashMap<Integer, IPSecDHGroup>();
        for (IPSecDHGroup x : IPSecDHGroup.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipsecdhgroup, x);
        }
    }
}

