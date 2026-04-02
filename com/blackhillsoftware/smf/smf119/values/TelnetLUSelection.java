/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TelnetLUSelection {
    Server(0),
    Client(1),
    NOT_DEFINED(-16);

    private static Map<Integer, TelnetLUSelection> valueMap;
    private final int telnetluselection;

    private TelnetLUSelection(int telnetluselection) {
        this.telnetluselection = telnetluselection;
    }

    public static TelnetLUSelection from(int value) {
        TelnetLUSelection result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int telnetluselection() {
        return this.telnetluselection;
    }

    static {
        valueMap = new HashMap<Integer, TelnetLUSelection>();
        for (TelnetLUSelection x : TelnetLUSelection.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.telnetluselection, x);
        }
    }
}

