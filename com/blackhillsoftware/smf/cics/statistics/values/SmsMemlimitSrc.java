/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum SmsMemlimitSrc {
    SMFPRMXX(1),
    JCL(2),
    REGION(3),
    IEFUSI(4),
    AUTHCODE(9),
    IEFUSIREGION(10),
    NOT_DEFINED(-16);

    private static Map<Integer, SmsMemlimitSrc> valueMap;
    private final int smsmemlimitsrc;

    private SmsMemlimitSrc(int smsmemlimitsrc) {
        this.smsmemlimitsrc = smsmemlimitsrc;
    }

    public static SmsMemlimitSrc from(int value) {
        SmsMemlimitSrc result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smsmemlimitsrc() {
        return this.smsmemlimitsrc;
    }

    static {
        valueMap = new HashMap<Integer, SmsMemlimitSrc>();
        for (SmsMemlimitSrc x : SmsMemlimitSrc.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smsmemlimitsrc, x);
        }
    }
}

