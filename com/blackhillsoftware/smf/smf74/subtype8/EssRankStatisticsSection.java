/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype8;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class EssRankStatisticsSection
extends SmfData {
    public static final int R748RTCR = 128;
    public static final int R748RAIV = 1;

    private EssRankStatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r748rrid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r748rpnm() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int r748rcnt() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int r748raix() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public double r748rbyr() {
        return Util.ConvertLongFPHex(this.data, 8);
    }

    public double r748rbyw() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r748rrop() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public double r748rwop() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public Duration r748rkrt() {
        return Util.LongFpHex_16MS(this.data, 40);
    }

    public double r748rkrtSeconds() {
        return Util.ToSeconds(this.r748rkrt());
    }

    public double r748rkrtRawValue() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public Duration r748rkwt() {
        return Util.LongFpHex_16MS(this.data, 48);
    }

    public double r748rkwtSeconds() {
        return Util.ToSeconds(this.r748rkwt());
    }

    public double r748rkwtRawValue() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public int r748rtq() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public boolean r748rtcr() {
        return Util.ConvertFlag(this.data, this.r748rtq(), 128);
    }

    public boolean r748raiv() {
        return Util.ConvertFlag(this.data, this.r748rtq(), 1);
    }

    public int r748rai() {
        return Util.ConvertUnsignedBinary2(this.data, 58);
    }

    public static EssRankStatisticsSection create(byte[] Data2, int offset, int length) {
        return new EssRankStatisticsSection(Data2, offset, length);
    }

    static enum Field {
        r748rrid(0, 2),
        r748rpnm(2, 2),
        r748rcnt(4, 2),
        r748raix(6, 2),
        r748rbyr(8, 8),
        r748rbyw(16, 8),
        r748rrop(24, 8),
        r748rwop(32, 8),
        r748rkrt(40, 8),
        r748rkwt(48, 8),
        r748rtq(56, 1),
        r748rai(58, 2);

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

