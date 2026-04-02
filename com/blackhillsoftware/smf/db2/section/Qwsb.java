/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwsb
extends SmfData {
    public static final int QWSBEND = 28;

    private Qwsb(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public String qwsbnm() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public long qwsbwseq() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qwsbsrsw() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qwsbsrnw() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int qwsbsbuf() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public int qwsbsact() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public int qwsbsrna() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qwsbswf() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public long qwsboth() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public int qwsboth1() {
        return Util.ConvertUnsignedBinary1(this.data, 24);
    }

    public int qwsboth2() {
        return Util.ConvertUnsignedBinary1(this.data, 25);
    }

    public int qwsboth3() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public int qwsboth4() {
        return Util.ConvertUnsignedBinary1(this.data, 27);
    }

    public static Qwsb create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwsb(Data2, offset, length, parent);
    }

    static enum Field {
        qwsbnm(0, 4),
        qwsbwseq(4, 4),
        qwsbsrsw(8, 4),
        qwsbsrnw(12, 4),
        qwsbsbuf(16, 2),
        qwsbsact(18, 2),
        qwsbsrna(20, 2),
        qwsbswf(22, 2),
        qwsboth(24, 4),
        qwsboth1(24, 1),
        qwsboth2(25, 1),
        qwsboth3(26, 1),
        qwsboth4(27, 1);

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

