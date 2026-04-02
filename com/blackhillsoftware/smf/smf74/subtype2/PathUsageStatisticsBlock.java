/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class PathUsageStatisticsBlock
extends SmfData {
    private PathUsageStatisticsBlock(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration r742pusgTimeSum() {
        return Util.Binary8USSeconds(this.data, 0);
    }

    public double r742pusgTimeSumSeconds() {
        return Util.ToSeconds(this.r742pusgTimeSum());
    }

    public BigInteger r742pusgTimeSumRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long r742pusgTimeSsq() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger r742pusgTimeSsqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long r742pusgTimeNum() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r742pusgSigCnt() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r742pusgPercent() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static PathUsageStatisticsBlock create(byte[] Data2, int offset, int length) {
        return new PathUsageStatisticsBlock(Data2, offset, length);
    }

    static enum Field {
        r742pusgTimeSum(0, 8),
        r742pusgTimeSsq(8, 8),
        r742pusgTimeNum(16, 4),
        r742pusgSigCnt(20, 4),
        r742pusgPercent(24, 4);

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

