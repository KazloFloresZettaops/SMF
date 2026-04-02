/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum IirRqmodelInterfaceType {
    NA(0),
    HOME(1),
    REMOTE(2),
    BOTH(3),
    NOT_DEFINED(-16);

    private static Map<Integer, IirRqmodelInterfaceType> valueMap;
    private final int iirrqmodelinterfacetype;

    private IirRqmodelInterfaceType(int iirrqmodelinterfacetype) {
        this.iirrqmodelinterfacetype = iirrqmodelinterfacetype;
    }

    public static IirRqmodelInterfaceType from(int value) {
        IirRqmodelInterfaceType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int iirrqmodelinterfacetype() {
        return this.iirrqmodelinterfacetype;
    }

    static {
        valueMap = new HashMap<Integer, IirRqmodelInterfaceType>();
        for (IirRqmodelInterfaceType x : IirRqmodelInterfaceType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.iirrqmodelinterfacetype, x);
        }
    }
}

