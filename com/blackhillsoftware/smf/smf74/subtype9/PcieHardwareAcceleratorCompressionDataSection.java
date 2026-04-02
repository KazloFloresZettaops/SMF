/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype9;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class PcieHardwareAcceleratorCompressionDataSection
extends SmfData {
    private PcieHardwareAcceleratorCompressionDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long r7491dib() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger r7491dibAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public BigInteger r7491dis() {
        return Util.ConvertBigInteger(this.data, 8, 16);
    }

    public long r7491dob() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger r7491dobAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public BigInteger r7491dos() {
        return Util.ConvertBigInteger(this.data, 32, 16);
    }

    public long r7491dct() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r7491iib() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger r7491iibAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public BigInteger r7491iis() {
        return Util.ConvertBigInteger(this.data, 64, 16);
    }

    public long r7491iob() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger r7491iobAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public BigInteger r7491ios() {
        return Util.ConvertBigInteger(this.data, 88, 16);
    }

    public long r7491ict() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long r7491bps() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long r7491bpc() {
        return Util.ConvertUnsignedBinary8(this.data, 116);
    }

    public BigInteger r7491bpcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 116);
    }

    public static PcieHardwareAcceleratorCompressionDataSection create(byte[] Data2, int offset, int length) {
        return new PcieHardwareAcceleratorCompressionDataSection(Data2, offset, length);
    }

    static enum Field {
        r7491dib(0, 8),
        r7491dis(8, 16),
        r7491dob(24, 8),
        r7491dos(32, 16),
        r7491dct(48, 4),
        r7491iib(56, 8),
        r7491iis(64, 16),
        r7491iob(80, 8),
        r7491ios(88, 16),
        r7491ict(104, 4),
        r7491bps(112, 4),
        r7491bpc(116, 8);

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

