/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class CfStorageDataSection
extends SmfData {
    private CfStorageDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long r744gcsd() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long r744gcsf() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r744gtsd() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long r744gtsf() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r744gdsa() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r744gdsf() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r744gdsr() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long r744gtsc() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger r744gtscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long r744gfsc() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r744gfscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public int r744gisc() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public static CfStorageDataSection create(byte[] Data2, int offset, int length) {
        return new CfStorageDataSection(Data2, offset, length);
    }

    static enum Field {
        r744gcsd(0, 4),
        r744gcsf(4, 4),
        r744gtsd(8, 4),
        r744gtsf(12, 4),
        r744gdsa(16, 4),
        r744gdsf(20, 4),
        r744gdsr(24, 4),
        r744gtsc(32, 8),
        r744gfsc(40, 8),
        r744gisc(48, 2);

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

