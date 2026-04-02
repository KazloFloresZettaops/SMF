/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qisj
extends SmfData {
    public static final int QISJEND = 16;

    private Qisj(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qisjtry() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qisjfail() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qisjsize() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qisjmax() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public static Qisj create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qisj(Data2, offset, length, parent);
    }

    static enum Field {
        qisjtry(0, 4),
        qisjfail(4, 4),
        qisjsize(8, 4),
        qisjmax(12, 4);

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

