/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class QmdaastrD
extends SmfData {
    private QmdaastrD(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qmdaastrLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public byte[] qmdaastrVar() {
        if (this.data.length >= 2 + this.qmdaastrLen()) {
            byte[] result = new byte[this.qmdaastrLen()];
            System.arraycopy(this.data, 2, result, 0, this.qmdaastrLen());
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(2) + " Data length: " + Integer.toString(this.qmdaastrLen()));
    }

    public static QmdaastrD create(byte[] Data2, int offset, int length) {
        return new QmdaastrD(Data2, offset, length);
    }

    static enum Field {
        qmdaastrLen(0, 2),
        qmdaastrVar(2, 0);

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

