/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TttlsSslSecurityType {
    NA(0),
    CLIENT(1),
    SERVER(2),
    SCP(3),
    SCF(4),
    SCR(5),
    SCS(6),
    NOT_DEFINED(-16);

    private static Map<Integer, TttlsSslSecurityType> valueMap;
    private final int tttlssslsecuritytype;

    private TttlsSslSecurityType(int tttlssslsecuritytype) {
        this.tttlssslsecuritytype = tttlssslsecuritytype;
    }

    public static TttlsSslSecurityType from(int value) {
        TttlsSslSecurityType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tttlssslsecuritytype() {
        return this.tttlssslsecuritytype;
    }

    static {
        valueMap = new HashMap<Integer, TttlsSslSecurityType>();
        for (TttlsSslSecurityType x : TttlsSslSecurityType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tttlssslsecuritytype, x);
        }
    }
}

