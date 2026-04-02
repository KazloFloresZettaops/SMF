/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwha
extends SmfData {
    public static final int QWHAEND = 20;

    private Qwha(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qwhalen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qwhatyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public String qwhamemn() {
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public String qwhadsgn() {
        return Util.ConvertEbcdic(this.data, 12, 8);
    }

    public static Qwha create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwha(Data2, offset, length, parent);
    }

    static enum Field {
        qwhalen(0, 2),
        qwhatyp(2, 1),
        qwhamemn(4, 8),
        qwhadsgn(12, 8);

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

