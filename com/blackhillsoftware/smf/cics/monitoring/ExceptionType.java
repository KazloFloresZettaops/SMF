/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring;

import java.util.HashMap;
import java.util.Map;

public enum ExceptionType {
    EXCMNWT(1),
    EXCMNBWT(2),
    EXCMNSWT(3),
    EXCMNPOL(4),
    NOT_DEFINED(-16);

    private static Map<Integer, ExceptionType> valueMap;
    private final transient int exceptiontype;

    private ExceptionType(int exceptiontype) {
        this.exceptiontype = exceptiontype;
    }

    public static ExceptionType from(int value) {
        ExceptionType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int exceptiontype() {
        return this.exceptiontype;
    }

    static {
        valueMap = new HashMap<Integer, ExceptionType>();
        for (ExceptionType x : ExceptionType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.exceptiontype, x);
        }
    }
}

