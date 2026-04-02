/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class MMap
extends SmfData {
    private MMap(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf92mto() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf92mtoRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf92msz() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf92mtk() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf92min() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf92mmdn() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf92mlsz() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger smf92mlszAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public static MMap create(byte[] Data2, int offset, int length) {
        return new MMap(Data2, offset, length);
    }

    static enum Field {
        smf92mto(0, 8),
        smf92msz(8, 4),
        smf92mtk(12, 4),
        smf92min(16, 4),
        smf92mmdn(20, 4),
        smf92mlsz(24, 8);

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

