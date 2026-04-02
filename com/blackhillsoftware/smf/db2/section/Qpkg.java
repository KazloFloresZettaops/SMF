/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qpkg
extends SmfData {
    public static final int QPKGPKEN = 6;

    private Qpkg(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qpkgpkgn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qpkgpknf() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int qpkgpknl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public static Qpkg create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qpkg(Data2, offset, length, parent);
    }

    static enum Field {
        qpkgpkgn(0, 2),
        qpkgpknf(2, 2),
        qpkgpknl(4, 2);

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

