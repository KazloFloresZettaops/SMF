/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf121;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class ThreadSection
extends SmfData {
    private ThreadSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf121tsFdflags() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int smf121tsFf1() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf121tsFf2() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public int smf121tsFf3() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int smf121tsFf4() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public long smf121tsId() {
        return Util.ConvertUnsignedBinary8(this.data, 4);
    }

    public BigInteger smf121tsIdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 4);
    }

    public String smf121tsName() {
        return Util.ConvertEbcdic(this.data, 12, 24);
    }

    public String smf121tsCat() {
        return Util.ConvertEbcdic(this.data, 36, 8);
    }

    public Duration smf121tsCpu() {
        if (Util.ConvertSignedBinary8(this.data, 44) == -1L) {
            return null;
        }
        return Util.Binary8NanoSeconds(this.data, 44);
    }

    public double smf121tsCpuSeconds() {
        return Util.ToSeconds(this.smf121tsCpu());
    }

    public long smf121tsCpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 44);
    }

    public BigInteger smf121tsNativeid() {
        return Util.ConvertBigInteger(this.data, 52, 8);
    }

    public static ThreadSection create(byte[] Data2, int offset, int length) {
        return new ThreadSection(Data2, offset, length);
    }

    static enum Field {
        smf121tsFdflags(0, 4),
        smf121tsFf1(0, 1),
        smf121tsFf2(1, 1),
        smf121tsFf3(2, 1),
        smf121tsFf4(3, 1),
        smf121tsId(4, 8),
        smf121tsName(12, 24),
        smf121tsCat(36, 8),
        smf121tsCpu(44, 8),
        smf121tsNativeid(52, 8);

        private final int offset;
        private final int length;

        private Field(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        private Field() {
            this.offset = 0;
            this.length = 0;
        }

        int offset() {
            return this.offset;
        }

        int length() {
            return this.length;
        }
    }
}

