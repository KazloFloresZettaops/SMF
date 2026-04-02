/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwsc
extends SmfData {
    public static final int QWSCEND = 24;

    private Qwsc(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qwsciid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public long qwsciseq() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qwscsrsw() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qwscsrnw() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int qwscsrnd() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public int qwscsbna() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public int qwscscf() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qwscoth1() {
        return Util.ConvertUnsignedBinary1(this.data, 22);
    }

    public int qwscoth2() {
        return Util.ConvertUnsignedBinary1(this.data, 23);
    }

    public static Qwsc create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwsc(Data2, offset, length, parent);
    }

    static enum Field {
        qwsciid(0, 2),
        qwsciseq(4, 4),
        qwscsrsw(8, 4),
        qwscsrnw(12, 4),
        qwscsrnd(16, 2),
        qwscsbna(18, 2),
        qwscscf(20, 2),
        qwscoth1(22, 1),
        qwscoth2(23, 1);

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

