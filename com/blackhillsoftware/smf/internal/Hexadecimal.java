/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

public final class Hexadecimal {
    private static final String[] singleByteString = new String[256];
    private static final String[] byteString = new String[256];

    public static String getSingleByteString(int index) {
        return singleByteString[index];
    }

    public static String getByteString(int index) {
        return byteString[index];
    }

    public static String getSingleByteString(byte index) {
        return singleByteString[index & 0xFF];
    }

    public static String getByteString(byte index) {
        return byteString[index & 0xFF];
    }

    static {
        for (int i = 0; i < 256; ++i) {
            Hexadecimal.singleByteString[i] = String.format("0x%02X", i);
            Hexadecimal.byteString[i] = String.format("%02X", i);
        }
    }
}

