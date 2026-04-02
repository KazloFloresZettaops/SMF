/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import java.math.BigInteger;

abstract class Conversions {
    Conversions() {
    }

    abstract float ConvertFloat(byte[] var1, int var2);

    abstract double ConvertDouble(byte[] var1, int var2);

    abstract int ConvertUnsignedBinary2(byte[] var1, int var2);

    abstract int ConvertUnsignedBinary3(byte[] var1, int var2);

    abstract long ConvertUnsignedBinary4(byte[] var1, int var2);

    abstract long ConvertUnsignedBinary5(byte[] var1, int var2);

    abstract long ConvertUnsignedBinary6(byte[] var1, int var2);

    abstract long ConvertUnsignedBinary7(byte[] var1, int var2);

    abstract long ConvertUnsignedBinary8(byte[] var1, int var2);

    abstract int ConvertSignedBinary2(byte[] var1, int var2);

    abstract int ConvertSignedBinary3(byte[] var1, int var2);

    abstract int ConvertSignedBinary4(byte[] var1, int var2);

    abstract long ConvertSignedBinary5(byte[] var1, int var2);

    abstract long ConvertSignedBinary6(byte[] var1, int var2);

    abstract long ConvertSignedBinary7(byte[] var1, int var2);

    abstract long ConvertSignedBinary8(byte[] var1, int var2);

    abstract int ConvertPacked1(byte[] var1, int var2);

    abstract int ConvertPacked2(byte[] var1, int var2);

    abstract int ConvertPacked3(byte[] var1, int var2);

    abstract int ConvertPacked4(byte[] var1, int var2);

    abstract long ConvertPackedLong(byte[] var1, int var2, int var3);

    abstract BigInteger ConvertPackedBigInteger(byte[] var1, int var2, int var3);

    abstract BigInteger ConvertUnsignedBinary8BigInteger(byte[] var1, int var2);

    abstract BigInteger ConvertUnsignedBinary4BigInteger(byte[] var1, int var2);

    abstract BigInteger ConvertUnsignedBinary2BigInteger(byte[] var1, int var2);

    abstract BigInteger ConvertBigInteger(byte[] var1, int var2, int var3);

    abstract BigInteger ConvertSignedBigInteger(byte[] var1, int var2, int var3);

    int ConvertUnsignedBits(byte[] data, int offset, int firstbit, int bits) {
        int bytevalue = data[offset] & 0xFF;
        bytevalue = bytevalue << firstbit & 0xFF;
        return bytevalue >>= 8 - bits;
    }

    int ConvertUnsignedBinary1(byte[] data, int offset) {
        return data[offset] & 0xFF;
    }

    int ConvertSignedBinary1(byte[] data, int offset) {
        int value = (data[offset] & 0xFF) << 24;
        return value >>= 24;
    }

    long ConvertPackedNoSign(byte[] data, int offset, int length) {
        if (length > 9) {
            throw new IllegalArgumentException("Packed field is too long" + Integer.toString(data.length) + " digits.");
        }
        long result = 0L;
        long digit = 1L;
        for (int i = length - 1; i >= 0; --i) {
            long work = data[offset + i] & 0xF;
            if (work > 9L) {
                throw new IllegalArgumentException(String.format("Invalid Packed Decimal data: %s", this.ConvertBigInteger(data, offset, length).toString(16)));
            }
            result += work * digit;
            digit *= 10L;
            work = (data[offset + i] & 0xF0) >> 4;
            if (work > 9L) {
                throw new IllegalArgumentException(String.format("Invalid Packed Decimal data: %s", this.ConvertBigInteger(data, offset, length).toString(16)));
            }
            result += work * digit;
            digit *= 10L;
        }
        return result;
    }
}

