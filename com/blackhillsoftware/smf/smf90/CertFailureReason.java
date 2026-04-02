/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum CertFailureReason {
    NULL(0),
    NOT_STARTED(1),
    EXPIRED(2),
    BAD_KEY(3),
    BAD_KEY_TYPE(4),
    BAD_KEY_ID_LEN(5),
    BAD_HASH_TYPE(6),
    BAD_HASH_LEN(7),
    NOT_DEFINED(-16);

    private static Map<Integer, CertFailureReason> valueMap;
    private final int certfailurereason;

    private CertFailureReason(int certfailurereason) {
        this.certfailurereason = certfailurereason;
    }

    public static CertFailureReason from(int value) {
        CertFailureReason result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int certfailurereason() {
        return this.certfailurereason;
    }

    static {
        valueMap = new HashMap<Integer, CertFailureReason>();
        for (CertFailureReason x : CertFailureReason.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.certfailurereason, x);
        }
    }
}

