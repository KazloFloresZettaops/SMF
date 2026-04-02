/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.AccountingToken;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.QwhcaidD;
import com.blackhillsoftware.smf.db2.section.QwhcctknD;
import com.blackhillsoftware.smf.db2.section.QwhceuidD;
import com.blackhillsoftware.smf.db2.section.QwhceutxD;
import com.blackhillsoftware.smf.db2.section.QwhceuwnD;
import com.blackhillsoftware.smf.db2.section.QwhcoaudD;
import com.blackhillsoftware.smf.db2.section.QwhcopidD;
import com.blackhillsoftware.smf.db2.section.QwhcroleD;
import com.blackhillsoftware.smf.db2.section.QwhctcxtD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qwhc
extends SmfData {
    private QwhcaidD m_QwhcaidD = null;
    private QwhcopidD m_QwhcopidD = null;
    private QwhceuidD m_QwhceuidD = null;
    private QwhctcxtD m_QwhctcxtD = null;
    private QwhcroleD m_QwhcroleD = null;
    private QwhcoaudD m_QwhcoaudD = null;
    private QwhcctknD m_QwhcctknD = null;
    private QwhceuwnD m_QwhceuwnD = null;
    private QwhceutxD m_QwhceutxD = null;
    private AccountingToken m_Qwhctokn = null;
    private boolean utf8;
    public static final int QWHCEND = 176;

    private Qwhc(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.utf8 = parent.qwhs().qwhsUnicode();
        if (this.data.length >= Field.qwhcaidOff.offset + Field.qwhcaidOff.length && this.qwhcaidOff() != 0) {
            this.m_QwhcaidD = QwhcaidD.create(Data2, offset + this.qwhcaidOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhcaidOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhcopidOff.offset + Field.qwhcopidOff.length && this.qwhcopidOff() != 0) {
            this.m_QwhcopidD = QwhcopidD.create(Data2, offset + this.qwhcopidOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhcopidOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhceuidOff.offset + Field.qwhceuidOff.length && this.qwhceuidOff() != 0) {
            this.m_QwhceuidD = QwhceuidD.create(Data2, offset + this.qwhceuidOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhceuidOff()) + 2);
        }
        if (this.data.length >= Field.qwhctcxtOff.offset + Field.qwhctcxtOff.length && this.qwhctcxtOff() != 0) {
            this.m_QwhctcxtD = QwhctcxtD.create(Data2, offset + this.qwhctcxtOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhctcxtOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhcroleOff.offset + Field.qwhcroleOff.length && this.qwhcroleOff() != 0) {
            this.m_QwhcroleD = QwhcroleD.create(Data2, offset + this.qwhcroleOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhcroleOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhcoaudOff.offset + Field.qwhcoaudOff.length && this.qwhcoaudOff() != 0) {
            this.m_QwhcoaudD = QwhcoaudD.create(Data2, offset + this.qwhcoaudOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhcoaudOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhcctknOff.offset + Field.qwhcctknOff.length && this.qwhcctknOff() != 0) {
            this.m_QwhcctknD = QwhcctknD.create(Data2, offset + this.qwhcctknOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhcctknOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qwhceuwnOff.offset + Field.qwhceuwnOff.length && this.qwhceuwnOff() != 0) {
            this.m_QwhceuwnD = QwhceuwnD.create(Data2, offset + this.qwhceuwnOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhceuwnOff()) + 2);
        }
        if (this.data.length >= Field.qwhceutxOff.offset + Field.qwhceutxOff.length && this.qwhceutxOff() != 0) {
            this.m_QwhceutxD = QwhceutxD.create(Data2, offset + this.qwhceutxOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhceutxOff()) + 2);
        }
    }

    public int qwhclen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qwhctyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public String qwhcaid() {
        if (this.m_QwhcaidD != null) {
            return this.m_QwhcaidD.qwhcaidVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 4, 8, this.utf8);
    }

    public String qwhccv() {
        return Util.ConvertEbcdic(this.data, 12, 12);
    }

    public String qwhccn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public String qwhcplan() {
        return Util.ConvertEbcdic(this.data, 32, 8);
    }

    public String qwhcopid() {
        if (this.m_QwhcopidD != null) {
            return this.m_QwhcopidD.qwhcopidVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 40, 8, this.utf8);
    }

    public long qwhcatyp() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public AccountingToken qwhctokn() {
        if (this.m_Qwhctokn == null) {
            this.m_Qwhctokn = AccountingToken.create(this.data, 52, 22);
        }
        return this.m_Qwhctokn;
    }

    public String qwhceuid() {
        if (this.m_QwhceuidD != null) {
            return this.m_QwhceuidD.qwhceuidVar();
        }
        return Util.ConvertEbcdic(this.data, 76, 16);
    }

    public String qwhceutx() {
        if (this.m_QwhceutxD != null) {
            return this.m_QwhceutxD.qwhceutxVar();
        }
        return Util.ConvertEbcdic(this.data, 92, 32);
    }

    public String qwhceuwn() {
        if (this.m_QwhceuwnD != null) {
            return this.m_QwhceuwnD.qwhceuwnVar();
        }
        return Util.ConvertEbcdic(this.data, 124, 18);
    }

    public int qwhcaidOff() {
        return Util.ConvertUnsignedBinary2(this.data, 142);
    }

    public int qwhcopidOff() {
        return Util.ConvertUnsignedBinary2(this.data, 144);
    }

    public int qwhceuidOff() {
        return Util.ConvertUnsignedBinary2(this.data, 146);
    }

    public int qwhctcxtOff() {
        return Util.ConvertUnsignedBinary2(this.data, 148);
    }

    public int qwhcroleOff() {
        return Util.ConvertUnsignedBinary2(this.data, 150);
    }

    public int qwhcoaudOff() {
        return Util.ConvertUnsignedBinary2(this.data, 152);
    }

    public int qwhcctknOff() {
        return Util.ConvertUnsignedBinary2(this.data, 154);
    }

    public BigInteger qwhcaace() {
        return Util.ConvertBigInteger(this.data, 156, 8);
    }

    public String qwhctcxt() {
        if (this.m_QwhctcxtD != null) {
            return this.m_QwhctcxtD.qwhctcxtVar();
        }
        return null;
    }

    public String qwhcrole() {
        if (this.m_QwhcroleD != null) {
            return this.m_QwhcroleD.qwhcroleVar();
        }
        return null;
    }

    public String qwhcoaud() {
        if (this.m_QwhcoaudD != null) {
            return this.m_QwhcoaudD.qwhcoaudVar();
        }
        return null;
    }

    public String qwhcctkn() {
        if (this.m_QwhcctknD != null) {
            return this.m_QwhcctknD.qwhcctknVar();
        }
        return null;
    }

    public int qwhceutxOff() {
        return Util.ConvertUnsignedBinary2(this.data, 164);
    }

    public int qwhceuwnOff() {
        return Util.ConvertUnsignedBinary2(this.data, 166);
    }

    public String qwhcjobstep() {
        return Util.ConvertEbcdic(this.data, 168, 8);
    }

    public static Qwhc create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwhc(Data2, offset, length, parent);
    }

    static enum Field {
        qwhclen(0, 2),
        qwhctyp(2, 1),
        qwhcaid(4, 8),
        qwhccv(12, 12),
        qwhccn(24, 8),
        qwhcplan(32, 8),
        qwhcopid(40, 8),
        qwhcatyp(48, 4),
        qwhctokn(52, 22),
        qwhceuid(76, 16),
        qwhceutx(92, 32),
        qwhceuwn(124, 18),
        qwhcaidOff(142, 2),
        qwhcopidOff(144, 2),
        qwhceuidOff(146, 2),
        qwhctcxtOff(148, 2),
        qwhcroleOff(150, 2),
        qwhcoaudOff(152, 2),
        qwhcctknOff(154, 2),
        qwhcaace(156, 8),
        qwhceutxOff(164, 2),
        qwhceuwnOff(166, 2),
        qwhcjobstep(168, 8);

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

