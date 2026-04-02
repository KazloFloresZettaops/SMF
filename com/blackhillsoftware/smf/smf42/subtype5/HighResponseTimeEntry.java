/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;
import java.time.ZonedDateTime;

public final class HighResponseTimeEntry
extends SmfData {
    private HighResponseTimeEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String s42vsxjn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public Duration s42vsxrt() {
        return Util.Binary4US(this.data, 8);
    }

    public double s42vsxrtSeconds() {
        return Util.ToSeconds(this.s42vsxrt());
    }

    public long s42vsxrtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42vsxst() {
        return Util.Binary4US(this.data, 12);
    }

    public double s42vsxstSeconds() {
        return Util.ToSeconds(this.s42vsxst());
    }

    public long s42vsxstRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42vsxid() {
        return Util.Binary4US(this.data, 16);
    }

    public double s42vsxidSeconds() {
        return Util.ToSeconds(this.s42vsxid());
    }

    public long s42vsxidRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public int s42vsxdv() {
        return Util.ConvertUnsignedBinary1(this.data, 20);
    }

    public int s42vsxop() {
        return Util.ConvertUnsignedBinary1(this.data, 21);
    }

    public ZonedDateTime s42vsxtm() {
        return Util.Binary8xStckTime(this.data, 24);
    }

    public BigInteger s42vsxtmRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public static HighResponseTimeEntry create(byte[] Data2, int offset, int length) {
        return new HighResponseTimeEntry(Data2, offset, length);
    }

    static enum Field {
        s42vsxjn(0, 8),
        s42vsxrt(8, 4),
        s42vsxst(12, 4),
        s42vsxid(16, 4),
        s42vsxdv(20, 1),
        s42vsxop(21, 1),
        s42vsxtm(24, 8);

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

