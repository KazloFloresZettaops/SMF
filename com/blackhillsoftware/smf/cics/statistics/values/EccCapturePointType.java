/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum EccCapturePointType {
    PRECOMMAND(1),
    POSTCOMMAND(2),
    PROGRAMINIT(3),
    SYSTEM(4),
    NOT_DEFINED(-16);

    private static Map<Integer, EccCapturePointType> valueMap;
    private final int ecccapturepointtype;

    private EccCapturePointType(int ecccapturepointtype) {
        this.ecccapturepointtype = ecccapturepointtype;
    }

    public static EccCapturePointType from(int value) {
        EccCapturePointType result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ecccapturepointtype() {
        return this.ecccapturepointtype;
    }

    static {
        valueMap = new HashMap<Integer, EccCapturePointType>();
        for (EccCapturePointType x : EccCapturePointType.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ecccapturepointtype, x);
        }
    }
}

