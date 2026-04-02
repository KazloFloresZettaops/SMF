/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.db2.section.Qmdaastr;
import com.blackhillsoftware.smf.db2.section.QmdaastrD;
import com.blackhillsoftware.smf.internal.Util;

public final class QmdaCics
extends Qmdaastr {
    private QmdaastrD m_extension;
    public static final int QMDAOMAX = 228;

    private QmdaCics(byte[] Data2, int offset, int length, QmdaastrD extension) {
        super(Data2, offset, length, extension);
        this.m_extension = extension;
    }

    public String qmdaaeye() {
        return Util.ConvertEbcdic(this.data, 0, 36);
    }

    public byte[] qmdaadt1() {
        if (this.data.length >= 100) {
            byte[] result = new byte[64];
            System.arraycopy(this.data, 36, result, 0, 64);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(36) + " Data length: " + Integer.toString(64));
    }

    public byte[] qmdaadt2() {
        if (this.data.length >= 164) {
            byte[] result = new byte[64];
            System.arraycopy(this.data, 100, result, 0, 64);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(100) + " Data length: " + Integer.toString(64));
    }

    public byte[] qmdaadt3() {
        if (this.data.length >= 228) {
            byte[] result = new byte[64];
            System.arraycopy(this.data, 164, result, 0, 64);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(164) + " Data length: " + Integer.toString(64));
    }

    public static QmdaCics create(byte[] Data2, int offset, int length, QmdaastrD extension) {
        return new QmdaCics(Data2, offset, length, extension);
    }

    static enum Field {
        qmdaaeye(0, 36),
        qmdaadt1(36, 64),
        qmdaadt2(100, 64),
        qmdaadt3(164, 64);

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

