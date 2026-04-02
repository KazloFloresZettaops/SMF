/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.db2.section.Qmdaastr;
import com.blackhillsoftware.smf.db2.section.QmdaastrD;
import com.blackhillsoftware.smf.internal.Util;

public final class QmdaRest
extends Qmdaastr {
    private QmdaastrD m_extension;

    private QmdaRest(byte[] Data2, int offset, int length, QmdaastrD extension) {
        super(Data2, offset, length, extension);
        this.m_extension = extension;
    }

    public String qmdafunc() {
        return Util.ConvertEbcdic(this.data, 0, 5);
    }

    public String qmdasvcn() {
        return Util.ConvertEbcdic(this.data, 5, 242);
    }

    public static QmdaRest create(byte[] Data2, int offset, int length, QmdaastrD extension) {
        return new QmdaRest(Data2, offset, length, extension);
    }

    static enum Field {
        qmdafunc(0, 5),
        qmdasvcn(5, 242);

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

