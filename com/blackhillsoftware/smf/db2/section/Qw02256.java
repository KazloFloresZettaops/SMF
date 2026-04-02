/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qw02256
extends SmfData {
    private Qw02256(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qw0225iAbCsa() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger qw0225iAbCsaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long qw0225iAbCsh() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger qw0225iAbCshAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long qw0225iBbPvt() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger qw0225iBbPvtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qw0225iBbPvh() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qw0225iBbPvhAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qw0225iAbPvt() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qw0225iAbPvtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qw0225iAbPvh() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qw0225iAbPvhAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qw0225iBbEcsa() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qw0225iBbEcsaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qw0225iBbEcsah() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qw0225iBbEcsahAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qw0225iBpMax() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qw0225iBpMaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qw0225iApMax() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qw0225iApMaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public static Qw02256 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw02256(Data2, offset, length, parent);
    }

    static enum Field {
        qw0225iAbCsa(0, 8),
        qw0225iAbCsh(8, 8),
        qw0225iBbPvt(16, 8),
        qw0225iBbPvh(24, 8),
        qw0225iAbPvt(32, 8),
        qw0225iAbPvh(40, 8),
        qw0225iBbEcsa(48, 8),
        qw0225iBbEcsah(56, 8),
        qw0225iBpMax(64, 8),
        qw0225iApMax(72, 8);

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

