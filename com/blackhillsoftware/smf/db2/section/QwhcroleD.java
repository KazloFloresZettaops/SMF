/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class QwhcroleD
extends SmfData {
    boolean utf8;

    private QwhcroleD(byte[] Data2, int offset, int length, boolean isUtf8) {
        super(Data2, offset, length);
        this.utf8 = isUtf8;
    }

    public int qwhcroleLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String qwhcroleVar() {
        if (this.data.length >= 2 + this.qwhcroleLen()) {
            return Util.ConvertEbcdicOrUtf8Variable(this.data, 2, this.qwhcroleLen(), this.utf8);
        }
        return null;
    }

    public static QwhcroleD create(byte[] Data2, int offset, int length, boolean isUtf8) {
        return new QwhcroleD(Data2, offset, length, isUtf8);
    }

    static enum Field {
        qwhcroleLen(0, 2),
        qwhcroleVar(2, 0);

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

