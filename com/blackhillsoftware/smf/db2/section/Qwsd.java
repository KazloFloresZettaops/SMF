/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qwsd
extends SmfData {
    private int qwhsrn;

    private Qwsd(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.qwhsrn = parent.qwhs().qwhsrn();
    }

    public long qwsdckpt() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qwsdrinv() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public BigInteger qwsdlr() {
        if (this.qwhsrn > 161) {
            return this.qwsdlrg();
        }
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long qwsdsca() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qwsdscu() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qwsdscco() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qwsdscra() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qwsdscrs() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qwsdscwr() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qwsdcdlc() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qwsdcdlr() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qwsdcdrr() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qwsdcddr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qwsdcddd() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qwsdcdmb() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qwsdcdtb() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qwsdarth() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qwsdarsg() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qwsdarst() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qwsdarir() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public BigInteger qwsdlrg() {
        return Util.ConvertBigInteger(this.data, 84, 10);
    }

    public String qwsdvtb() {
        return Util.ConvertEbcdic(this.data, 94, 24);
    }

    public static Qwsd create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwsd(Data2, offset, length, parent);
    }

    static enum Field {
        qwsdckpt(0, 4),
        qwsdrinv(4, 4),
        qwsdlr(8, 8),
        qwsdsca(16, 4),
        qwsdscu(20, 4),
        qwsdscco(24, 4),
        qwsdscra(28, 4),
        qwsdscrs(32, 4),
        qwsdscwr(36, 4),
        qwsdcdlc(40, 4),
        qwsdcdlr(44, 4),
        qwsdcdrr(48, 4),
        qwsdcddr(52, 4),
        qwsdcddd(56, 4),
        qwsdcdmb(60, 4),
        qwsdcdtb(64, 4),
        qwsdarth(68, 4),
        qwsdarsg(72, 4),
        qwsdarst(76, 4),
        qwsdarir(80, 4),
        qwsdlrg(84, 10),
        qwsdvtb(94, 24);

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

