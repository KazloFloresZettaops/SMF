/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum ValidatedBootMode {
    ENFORCE(128),
    AUDIT(64),
    NOT_DEFINED(-16);

    private static Map<Integer, ValidatedBootMode> valueMap;
    private final int validatedbootmode;

    private ValidatedBootMode(int validatedbootmode) {
        this.validatedbootmode = validatedbootmode;
    }

    public static ValidatedBootMode from(int value) {
        ValidatedBootMode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int validatedbootmode() {
        return this.validatedbootmode;
    }

    static {
        valueMap = new HashMap<Integer, ValidatedBootMode>();
        for (ValidatedBootMode x : ValidatedBootMode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.validatedbootmode, x);
        }
    }
}

