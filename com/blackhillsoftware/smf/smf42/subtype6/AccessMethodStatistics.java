/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class AccessMethodStatistics
extends SmfData {
    public static final int S42DSAM_LEN = 88;

    private AccessMethodStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long s42amsrb() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration s42amsrr() {
        return Util.Binary4x128US(this.data, 4);
    }

    public double s42amsrrSeconds() {
        return Util.ToSeconds(this.s42amsrr());
    }

    public long s42amsrrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long s42amswb() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42amswr() {
        return Util.Binary4x128US(this.data, 12);
    }

    public double s42amswrSeconds() {
        return Util.ToSeconds(this.s42amswr());
    }

    public long s42amswrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long s42amdrb() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public Duration s42amdrr() {
        return Util.Binary4x128US(this.data, 20);
    }

    public double s42amdrrSeconds() {
        return Util.ToSeconds(this.s42amdrr());
    }

    public long s42amdrrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42amdwb() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public Duration s42amdwr() {
        return Util.Binary4x128US(this.data, 28);
    }

    public double s42amdwrSeconds() {
        return Util.ToSeconds(this.s42amdwr());
    }

    public long s42amdwrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42amzrb() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public Duration s42amzrr() {
        return Util.Binary4x128US(this.data, 36);
    }

    public double s42amzrrSeconds() {
        return Util.ToSeconds(this.s42amzrr());
    }

    public long s42amzrrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42amzwb() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public Duration s42amzwr() {
        return Util.Binary4x128US(this.data, 44);
    }

    public double s42amzwrSeconds() {
        return Util.ToSeconds(this.s42amzwr());
    }

    public long s42amzwrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42amrib() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger s42amribAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long s42amwib() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger s42amwibAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long s42amrbd() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger s42amrbdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long s42amwbe() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger s42amwbeAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long s42amrci() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s42amwci() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public static AccessMethodStatistics create(byte[] Data2, int offset, int length) {
        return new AccessMethodStatistics(Data2, offset, length);
    }

    static enum Field {
        s42amsrb(0, 4),
        s42amsrr(4, 4),
        s42amswb(8, 4),
        s42amswr(12, 4),
        s42amdrb(16, 4),
        s42amdrr(20, 4),
        s42amdwb(24, 4),
        s42amdwr(28, 4),
        s42amzrb(32, 4),
        s42amzrr(36, 4),
        s42amzwb(40, 4),
        s42amzwr(44, 4),
        s42amrib(48, 8),
        s42amwib(56, 8),
        s42amrbd(64, 8),
        s42amwbe(72, 8),
        s42amrci(80, 4),
        s42amwci(84, 4);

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

