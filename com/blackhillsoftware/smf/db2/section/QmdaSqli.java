/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.db2.section.Qmdaastr;
import com.blackhillsoftware.smf.db2.section.QmdaastrD;
import com.blackhillsoftware.smf.internal.Util;

public final class QmdaSqli
extends Qmdaastr {
    private QmdaastrD m_extension;
    public static final int QMDASUFM = 200;

    private QmdaSqli(byte[] Data2, int offset, int length, QmdaastrD extension) {
        super(Data2, offset, length, extension);
        this.m_extension = extension;
    }

    public String qmdaplat() {
        return Util.ConvertEbcdic(this.data, 0, 18);
    }

    public String qmdaappl() {
        return Util.ConvertEbcdic(this.data, 18, 20);
    }

    public String qmdaatid() {
        return Util.ConvertEbcdic(this.data, 38, 8);
    }

    public int qmdasfln() {
        return Util.ConvertUnsignedBinary1(this.data, 46);
    }

    public String qmdasufx() {
        if (this.data.length >= 47 + this.qmdasfln()) {
            String result = Util.ConvertEbcdic(this.data, 47, this.qmdasfln());
            if (this.m_extension != null) {
                result = result + Util.ConvertEbcdic(this.m_extension.qmdaastrVar(), 0, this.m_extension.qmdaastrLen());
            }
            return result;
        }
        return null;
    }

    public static QmdaSqli create(byte[] Data2, int offset, int length, QmdaastrD extension) {
        return new QmdaSqli(Data2, offset, length, extension);
    }

    static enum Field {
        qmdaplat(0, 18),
        qmdaappl(18, 20),
        qmdaatid(38, 8),
        qmdasfln(46, 1),
        qmdasufx(47, 0);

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

