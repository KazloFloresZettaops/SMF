/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PiwProgramInterface {
    NA(0),
    CHANNEL(1),
    COMMAREA(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PiwProgramInterface> valueMap;
    private final int piwprograminterface;

    private PiwProgramInterface(int piwprograminterface) {
        this.piwprograminterface = piwprograminterface;
    }

    public static PiwProgramInterface from(int value) {
        PiwProgramInterface result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int piwprograminterface() {
        return this.piwprograminterface;
    }

    static {
        valueMap = new HashMap<Integer, PiwProgramInterface>();
        for (PiwProgramInterface x : PiwProgramInterface.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.piwprograminterface, x);
        }
    }
}

