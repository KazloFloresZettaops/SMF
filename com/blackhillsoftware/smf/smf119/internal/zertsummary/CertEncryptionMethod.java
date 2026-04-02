/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum CertEncryptionMethod {
    UNKNOWN(0),
    NONE(1),
    RSA(2),
    DSA(3),
    ECDSA(4),
    NOT_DEFINED(-16);

    private static Map<Integer, CertEncryptionMethod> valueMap;
    private final int certencryptionmethod;

    private CertEncryptionMethod(int certencryptionmethod) {
        this.certencryptionmethod = certencryptionmethod;
    }

    public static CertEncryptionMethod from(int value) {
        CertEncryptionMethod result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int certencryptionmethod() {
        return this.certencryptionmethod;
    }

    static {
        valueMap = new HashMap<Integer, CertEncryptionMethod>();
        for (CertEncryptionMethod x : CertEncryptionMethod.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.certencryptionmethod, x);
        }
    }
}

