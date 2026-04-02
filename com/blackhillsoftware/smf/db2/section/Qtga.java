/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qtga
extends SmfData {
    public static final int QTGAEND = 48;

    private Qtga(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qtgalplk() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qtgacplk() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qtgauplk() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qtgalslm() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qtgacslm() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qtgauslm() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qtgaiglo() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qtgasglo() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qtgaflse() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qtgadrta() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qtgantfy() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qtgafcnt() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public static Qtga create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qtga(Data2, offset, length, parent);
    }

    static enum Field {
        qtgalplk(0, 4),
        qtgacplk(4, 4),
        qtgauplk(8, 4),
        qtgalslm(12, 4),
        qtgacslm(16, 4),
        qtgauslm(20, 4),
        qtgaiglo(24, 4),
        qtgasglo(28, 4),
        qtgaflse(32, 4),
        qtgadrta(36, 4),
        qtgantfy(40, 4),
        qtgafcnt(44, 4);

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

