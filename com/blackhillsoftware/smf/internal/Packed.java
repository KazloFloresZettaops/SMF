/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

public class Packed {
    public static boolean isValid(byte[] data, int offset, int length) {
        if (length == 0 || offset + length > data.length) {
            return false;
        }
        for (int i = 0; i < length - 2; ++i) {
            if ((data[offset + i] & 0xF0) <= 144 && (data[offset + i] & 0xF) <= 9) continue;
            return false;
        }
        if ((data[offset + length - 1] & 0xF0) > 144) {
            return false;
        }
        int sign = data[offset + length - 1] & 0xF;
        return sign == 15 || sign == 12 || sign == 10 || sign == 14 || sign == 13 || sign == 11;
    }
}

