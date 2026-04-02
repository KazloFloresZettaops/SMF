/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum IirRqmodelType {
    EJB(1),
    CORBA(2),
    GENERIC(3),
    NOT_DEFINED(-16);

    private static Map<Integer, IirRqmodelType> valueMap;
    private final int iirrqmodeltype;

    private IirRqmodelType(int iirrqmodeltype) {
        this.iirrqmodeltype = iirrqmodeltype;
    }

    public static IirRqmodelType from(int value) {
        IirRqmodelType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int iirrqmodeltype() {
        return this.iirrqmodeltype;
    }

    static {
        valueMap = new HashMap<Integer, IirRqmodelType>();
        for (IirRqmodelType x : IirRqmodelType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.iirrqmodeltype, x);
        }
    }
}

