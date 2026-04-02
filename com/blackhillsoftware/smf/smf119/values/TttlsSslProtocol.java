/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TttlsSslProtocol {
    NA(0),
    SSL_V2(512),
    SSL_V3(768),
    TLSV1(769),
    TLSV1_1(770),
    TLSV1_2(771),
    TLSV1_3(772),
    NOT_DEFINED(-16);

    private static Map<Integer, TttlsSslProtocol> valueMap;
    private final int tttlssslprotocol;

    private TttlsSslProtocol(int tttlssslprotocol) {
        this.tttlssslprotocol = tttlssslprotocol;
    }

    public static TttlsSslProtocol from(int value) {
        TttlsSslProtocol result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tttlssslprotocol() {
        return this.tttlssslprotocol;
    }

    static {
        valueMap = new HashMap<Integer, TttlsSslProtocol>();
        for (TttlsSslProtocol x : TttlsSslProtocol.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tttlssslprotocol, x);
        }
    }
}

