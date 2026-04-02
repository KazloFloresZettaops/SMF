/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TLSPolicyStatus {
    NotKnown(0),
    Off(1),
    NoPolicy(2),
    NotEnabled(3),
    Enabled(4),
    ApplicationControlled(5),
    NOT_DEFINED(-16);

    private static Map<Integer, TLSPolicyStatus> valueMap;
    private final int tlspolicystatus;

    private TLSPolicyStatus(int tlspolicystatus) {
        this.tlspolicystatus = tlspolicystatus;
    }

    public static TLSPolicyStatus from(int value) {
        TLSPolicyStatus result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tlspolicystatus() {
        return this.tlspolicystatus;
    }

    static {
        valueMap = new HashMap<Integer, TLSPolicyStatus>();
        for (TLSPolicyStatus x : TLSPolicyStatus.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tlspolicystatus, x);
        }
    }
}

