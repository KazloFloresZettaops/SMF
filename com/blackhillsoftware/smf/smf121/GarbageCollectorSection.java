/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf121;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class GarbageCollectorSection
extends SmfData {
    private GarbageCollectorSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf121gcsFdflags() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int smf121gcsFf1() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf121gcsFf2() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public int smf121gcsFf3() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int smf121gcsFf4() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public String smf121gcsName() {
        return Util.ConvertEbcdic(this.data, 4, 40);
    }

    public long smf121gcsCollcnt() {
        return Util.ConvertUnsignedBinary8(this.data, 44);
    }

    public BigInteger smf121gcsCollcntAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 44);
    }

    public Duration smf121gcsColltme() {
        return Util.Binary8MSSeconds(this.data, 52);
    }

    public double smf121gcsColltmeSeconds() {
        return Util.ToSeconds(this.smf121gcsColltme());
    }

    public BigInteger smf121gcsColltmeRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 52);
    }

    public long smf121gcsTmemfreed() {
        return Util.ConvertUnsignedBinary8(this.data, 60);
    }

    public BigInteger smf121gcsTmemfreedAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 60);
    }

    public long smf121gcsTcompacts() {
        return Util.ConvertUnsignedBinary8(this.data, 68);
    }

    public BigInteger smf121gcsTcompactsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 68);
    }

    public long smf121gcsMemused() {
        return Util.ConvertUnsignedBinary8(this.data, 76);
    }

    public BigInteger smf121gcsMemusedAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 76);
    }

    public static GarbageCollectorSection create(byte[] Data2, int offset, int length) {
        return new GarbageCollectorSection(Data2, offset, length);
    }

    static enum Field {
        smf121gcsFdflags(0, 4),
        smf121gcsFf1(0, 1),
        smf121gcsFf2(1, 1),
        smf121gcsFf3(2, 1),
        smf121gcsFf4(3, 1),
        smf121gcsName(4, 40),
        smf121gcsCollcnt(44, 8),
        smf121gcsColltme(52, 8),
        smf121gcsTmemfreed(60, 8),
        smf121gcsTcompacts(68, 8),
        smf121gcsMemused(76, 8);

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

