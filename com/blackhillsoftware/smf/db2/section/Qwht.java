/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwht
extends SmfData {
    public static final int QWHTALFG = 32;
    public static final int QWHTEND = 52;

    private Qwht(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qwhtlen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qwhttyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int qwhtflg0() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean qwhtalfg() {
        return Util.ConvertFlag(this.data, this.qwhtflg0(), 32);
    }

    public int qwhttid() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qwhttag() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public int qwhtfunc() {
        return Util.ConvertUnsignedBinary1(this.data, 7);
    }

    public long qwhteb() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int qwhtpasi() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qwhtr14a() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public long qwhtr14() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qwhtr15() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qwhtr0() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qwhtr1() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qwhtexu() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public int qwhtdim() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int qwhthasi() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public int qwhtfuncg() {
        return Util.ConvertUnsignedBinary2(this.data, 40);
    }

    public long qwhtdata() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public int qwhtflag() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public int qwhtdatl() {
        return Util.ConvertUnsignedBinary2(this.data, 50);
    }

    public long qwhtalet() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public static Qwht create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwht(Data2, offset, length, parent);
    }

    static enum Field {
        qwhtlen(0, 2),
        qwhttyp(2, 1),
        qwhtflg0(3, 1),
        qwhttid(4, 2),
        qwhttag(6, 1),
        qwhtfunc(7, 1),
        qwhteb(8, 4),
        qwhtpasi(12, 2),
        qwhtr14a(14, 2),
        qwhtr14(16, 4),
        qwhtr15(20, 4),
        qwhtr0(24, 4),
        qwhtr1(28, 4),
        qwhtexu(32, 4),
        qwhtdim(36, 2),
        qwhthasi(38, 2),
        qwhtfuncg(40, 2),
        qwhtdata(44, 4),
        qwhtflag(48, 2),
        qwhtdatl(50, 2),
        qwhtalet(52, 4);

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

