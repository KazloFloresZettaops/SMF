/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class ZEdcUsageStatisticsSection
extends SmfData {
    private ZEdcUsageStatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf30UsComprReq() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger smf30UsComprReqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf30UsComprReqProb() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger smf30UsComprReqProbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public Duration smf30UsQueueTime() {
        return Util.Binary8USSeconds(this.data, 16);
    }

    public double smf30UsQueueTimeSeconds() {
        return Util.ToSeconds(this.smf30UsQueueTime());
    }

    public BigInteger smf30UsQueueTimeRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public Duration smf30UsExecTime() {
        return Util.Binary8USSeconds(this.data, 24);
    }

    public double smf30UsExecTimeSeconds() {
        return Util.ToSeconds(this.smf30UsExecTime());
    }

    public BigInteger smf30UsExecTimeRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long smf30UsDefUncomprIn() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger smf30UsDefUncomprInAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long smf30UsDefComprOut() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger smf30UsDefComprOutAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long smf30UsInfComprIn() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger smf30UsInfComprInAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf30UsInfDecomprOut() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger smf30UsInfDecomprOutAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public static ZEdcUsageStatisticsSection create(byte[] Data2, int offset, int length) {
        return new ZEdcUsageStatisticsSection(Data2, offset, length);
    }

    static enum Field {
        smf30UsComprReq(0, 8),
        smf30UsComprReqProb(8, 8),
        smf30UsQueueTime(16, 8),
        smf30UsExecTime(24, 8),
        smf30UsDefUncomprIn(32, 8),
        smf30UsDefComprOut(40, 8),
        smf30UsInfComprIn(48, 8),
        smf30UsInfDecomprOut(56, 8);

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

