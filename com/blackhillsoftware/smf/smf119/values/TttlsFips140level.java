/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TttlsFips140level {
    OFF(0),
    ON(1),
    LEVEL1(2),
    LEVEL2(3),
    LEVEL3(4),
    NOT_DEFINED(-16);

    private static Map<Integer, TttlsFips140level> valueMap;
    private final int tttlsfips140level;

    private TttlsFips140level(int tttlsfips140level) {
        this.tttlsfips140level = tttlsfips140level;
    }

    public static TttlsFips140level from(int value) {
        TttlsFips140level result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int tttlsfips140level() {
        return this.tttlsfips140level;
    }

    static {
        valueMap = new HashMap<Integer, TttlsFips140level>();
        for (TttlsFips140level x : TttlsFips140level.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.tttlsfips140level, x);
        }
    }
}

