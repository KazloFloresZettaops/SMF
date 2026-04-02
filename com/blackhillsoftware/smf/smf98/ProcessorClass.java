/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import java.util.HashMap;
import java.util.Map;

public enum ProcessorClass {
    CP(0),
    zCBP(2),
    zIIP(4),
    NOT_DEFINED(-1);

    private static Map<Integer, ProcessorClass> valueMap;
    private final transient int procClass;

    private ProcessorClass(int procClass) {
        this.procClass = procClass;
    }

    public static ProcessorClass from(int value) {
        ProcessorClass result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int procClass() {
        return this.procClass;
    }

    static {
        valueMap = new HashMap<Integer, ProcessorClass>();
        for (ProcessorClass x : ProcessorClass.values()) {
            if (x.procClass < 0) continue;
            valueMap.put(x.procClass, x);
        }
    }
}

