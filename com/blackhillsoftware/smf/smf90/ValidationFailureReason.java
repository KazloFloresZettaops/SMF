/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import java.util.HashMap;
import java.util.Map;

public enum ValidationFailureReason {
    NULL(0),
    NOT_SIGNED(1),
    DE_NOT_FOUND(2),
    DE_NOT_MATCH(3),
    SIG_NOT_FOUND(4),
    BAD_HASH_ALG(5),
    BAD_SIG_ALG(6),
    BAD_HASH_VAL(7),
    NO_MATCHING_KEY_ID(8),
    SIG_VER_FAILED(9),
    OVERLAY_MODULE(10),
    BAD_SIG_REC_VERSION(11),
    MACH_LOADER_ERROR(12),
    NOT_DEFINED(-16);

    private static Map<Integer, ValidationFailureReason> valueMap;
    private final int validationfailurereason;

    private ValidationFailureReason(int validationfailurereason) {
        this.validationfailurereason = validationfailurereason;
    }

    public static ValidationFailureReason from(int value) {
        ValidationFailureReason result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int validationfailurereason() {
        return this.validationfailurereason;
    }

    static {
        valueMap = new HashMap<Integer, ValidationFailureReason>();
        for (ValidationFailureReason x : ValidationFailureReason.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.validationfailurereason, x);
        }
    }
}

