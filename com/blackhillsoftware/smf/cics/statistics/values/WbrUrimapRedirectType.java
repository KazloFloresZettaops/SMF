/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum WbrUrimapRedirectType {
    NONE(1),
    TEMP(2),
    PERM(3),
    NOT_DEFINED(-16);

    private static Map<Integer, WbrUrimapRedirectType> valueMap;
    private final int wbrurimapredirecttype;

    private WbrUrimapRedirectType(int wbrurimapredirecttype) {
        this.wbrurimapredirecttype = wbrurimapredirecttype;
    }

    public static WbrUrimapRedirectType from(int value) {
        WbrUrimapRedirectType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int wbrurimapredirecttype() {
        return this.wbrurimapredirecttype;
    }

    static {
        valueMap = new HashMap<Integer, WbrUrimapRedirectType>();
        for (WbrUrimapRedirectType x : WbrUrimapRedirectType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.wbrurimapredirecttype, x);
        }
    }
}

