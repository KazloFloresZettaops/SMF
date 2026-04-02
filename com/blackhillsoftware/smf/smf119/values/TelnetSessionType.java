/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TelnetSessionType {
    Unknown(0),
    TN3270(1),
    TN3270E(2),
    Line(3),
    DBCS(4),
    Binary(5),
    NOT_DEFINED(-16);

    private static Map<Integer, TelnetSessionType> valueMap;
    private final int telnetsessiontype;

    private TelnetSessionType(int telnetsessiontype) {
        this.telnetsessiontype = telnetsessiontype;
    }

    public static TelnetSessionType from(int value) {
        TelnetSessionType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int telnetsessiontype() {
        return this.telnetsessiontype;
    }

    static {
        valueMap = new HashMap<Integer, TelnetSessionType>();
        for (TelnetSessionType x : TelnetSessionType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.telnetsessiontype, x);
        }
    }
}

