/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.QwhdrqnmD;
import com.blackhillsoftware.smf.db2.section.QwhdsvnmD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Qwhd
extends SmfData {
    private boolean utf8;
    private QwhdrqnmD m_QwhdrqnmD = null;
    private QwhdsvnmD m_QwhdsvnmD = null;
    public static final int QWHDEND = 56;

    private Qwhd(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.utf8 = parent.qwhs().qwhsUnicode();
        if (this.data.length >= Field.qwhdrqnmOff.offset + Field.qwhdrqnmOff.length && this.qwhdrqnmOff() != 0) {
            this.m_QwhdrqnmD = QwhdrqnmD.create(Data2, offset + this.qwhdrqnmOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhdrqnmOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhdsvnmOff.offset + Field.qwhdsvnmOff.length && this.qwhdsvnmOff() != 0) {
            this.m_QwhdsvnmD = QwhdsvnmD.create(Data2, offset + this.qwhdsvnmOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhdsvnmOff()) + 2, this.utf8);
        }
    }

    public int qwhdlen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qwhdtyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public String qwhdrqnm() {
        if (this.m_QwhdrqnmD != null) {
            return this.m_QwhdrqnmD.qwhdrqnmVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 4, 16, this.utf8);
    }

    public ZonedDateTime qwhdtstp() {
        return Util.Binary8xStckTime(this.data, 20);
    }

    public BigInteger qwhdtstpRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 20);
    }

    public String qwhdsvnm() {
        if (this.m_QwhdsvnmD != null) {
            return this.m_QwhdsvnmD.qwhdsvnmVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 28, 16, this.utf8);
    }

    public String qwhdprid() {
        return Util.ConvertEbcdic(this.data, 44, 8);
    }

    public int qwhdrqnmOff() {
        return Util.ConvertUnsignedBinary2(this.data, 52);
    }

    public int qwhdsvnmOff() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public static Qwhd create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwhd(Data2, offset, length, parent);
    }

    static enum Field {
        qwhdlen(0, 2),
        qwhdtyp(2, 1),
        qwhdrqnm(4, 16),
        qwhdtstp(20, 8),
        qwhdsvnm(28, 16),
        qwhdprid(44, 8),
        qwhdrqnmOff(52, 2),
        qwhdsvnmOff(54, 2);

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

