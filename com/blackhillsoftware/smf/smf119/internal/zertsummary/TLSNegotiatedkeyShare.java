/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum TLSNegotiatedkeyShare {
    UNKNOWN(0),
    NONE(1),
    SECP_256R1(2),
    SECP_384R1(3),
    SECP_521R1(4),
    X25519(5),
    X448(6),
    FFDHE_2048(7),
    FFDHE_3072(8),
    FFDHE_4096(9),
    FFDHE_6144(10),
    FFDHE_8192(11),
    NOT_DEFINED(-16);

    private static Map<Integer, TLSNegotiatedkeyShare> valueMap;
    private final int tlsnegotiatedkeyshare;

    private TLSNegotiatedkeyShare(int tlsnegotiatedkeyshare) {
        this.tlsnegotiatedkeyshare = tlsnegotiatedkeyshare;
    }

    public static TLSNegotiatedkeyShare from(int value) {
        TLSNegotiatedkeyShare result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tlsnegotiatedkeyshare() {
        return this.tlsnegotiatedkeyshare;
    }

    static {
        valueMap = new HashMap<Integer, TLSNegotiatedkeyShare>();
        for (TLSNegotiatedkeyShare x : TLSNegotiatedkeyShare.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tlsnegotiatedkeyshare, x);
        }
    }
}

