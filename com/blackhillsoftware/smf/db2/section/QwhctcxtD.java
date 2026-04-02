/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class QwhctcxtD
extends SmfData {
    boolean utf8;

    private QwhctcxtD(byte[] Data2, int offset, int length, boolean isUtf8) {
        super(Data2, offset, length);
        this.utf8 = isUtf8;
    }

    public int qwhctcxtLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String qwhctcxtVar() {
        if (this.data.length >= 2 + this.qwhctcxtLen()) {
            return Util.ConvertEbcdicOrUtf8Variable(this.data, 2, this.qwhctcxtLen(), this.utf8);
        }
        return null;
    }

    public static QwhctcxtD create(byte[] Data2, int offset, int length, boolean isUtf8) {
        return new QwhctcxtD(Data2, offset, length, isUtf8);
    }

    static enum Field {
        qwhctcxtLen(0, 2),
        qwhctcxtVar(2, 0);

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

