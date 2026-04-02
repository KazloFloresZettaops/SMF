/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TttlsSessionReuse {
    OFF(0),
    ON(1),
    NOT_DEFINED(-16);

    private static Map<Integer, TttlsSessionReuse> valueMap;
    private final int tttlssessionreuse;

    private TttlsSessionReuse(int tttlssessionreuse) {
        this.tttlssessionreuse = tttlssessionreuse;
    }

    public static TttlsSessionReuse from(int value) {
        TttlsSessionReuse result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tttlssessionreuse() {
        return this.tttlssessionreuse;
    }

    static {
        valueMap = new HashMap<Integer, TttlsSessionReuse>();
        for (TttlsSessionReuse x : TttlsSessionReuse.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tttlssessionreuse, x);
        }
    }
}

