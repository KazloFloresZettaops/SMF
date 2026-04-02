/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qxpk
extends SmfData {
    private Qxpk(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qpselect() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qpinsrt() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qpupdte() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qpdelet() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qpdesc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qpprep() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qpopen() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qpclose() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qpfetch() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qplock() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qpcall() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public static Qxpk create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qxpk(Data2, offset, length, parent);
    }

    static enum Field {
        qpselect(0, 4),
        qpinsrt(4, 4),
        qpupdte(8, 4),
        qpdelet(12, 4),
        qpdesc(16, 4),
        qpprep(20, 4),
        qpopen(24, 4),
        qpclose(28, 4),
        qpfetch(32, 4),
        qplock(36, 4),
        qpcall(40, 4);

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

