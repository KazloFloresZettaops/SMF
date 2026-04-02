/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.LuwId;
import com.blackhillsoftware.smf.db2.section.QwhslocnD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Qwhs
extends SmfData {
    private QwhslocnD m_QwhslocnD = null;
    public static final int QWHSHS01 = 1;
    public static final int QWHSHC02 = 2;
    public static final int QWHSHT04 = 4;
    public static final int QWHSHU08 = 8;
    public static final int QWHSHD16 = 16;
    public static final int QWHSHA32 = 32;
    public static final int QWHS_Unicode = 128;
    public static final int QWHS_REC_Validity = 64;
    public static final int QWHSEND = 116;

    private Qwhs(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
        if (this.data.length >= Field.qwhslocnOff.offset + Field.qwhslocnOff.length && this.qwhslocnOff() != 0) {
            this.m_QwhslocnD = QwhslocnD.create(Data2, offset + this.qwhslocnOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qwhslocnOff()) + 2, this.qwhsUnicode());
        }
    }

    public int qwhslen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qwhstyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int qwhsrmid() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public int qwhsiid() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qwhsnsda() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public int qwhsrn() {
        return Util.ConvertUnsignedBinary1(this.data, 7);
    }

    public long qwhsace() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public String qwhsssid() {
        return Util.ConvertEbcdic(this.data, 12, 4);
    }

    public ZonedDateTime qwhsstck() {
        return Util.Binary8xStckTime(this.data, 16);
    }

    public BigInteger qwhsstckRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qwhsiseq() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qwhswseq() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qwhsmtn() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public String qwhslocn() {
        if (this.m_QwhslocnD != null) {
            return this.m_QwhslocnD.qwhslocnVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 36, 16, this.qwhsUnicode());
    }

    public LuwId qwhslwid() {
        if (this.data.length >= 76) {
            LuwId result = LuwId.create(this.data, 52, 24);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(52) + " Data length: " + Integer.toString(24));
    }

    public String qwhsnid() {
        return Util.ConvertEbcdic(this.data, 52, 8);
    }

    public String qwhslunm() {
        return Util.ConvertEbcdic(this.data, 60, 8);
    }

    public long qwhsluuv() {
        return Util.ConvertUnsignedBinary6(this.data, 68);
    }

    public int qwhslucc() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public int qwhsflag() {
        return Util.ConvertUnsignedBinary1(this.data, 76);
    }

    public boolean qwhsUnicode() {
        return Util.ConvertFlag(this.data, this.qwhsflag(), 128);
    }

    public boolean qwhsRecValidity() {
        return Util.ConvertFlag(this.data, this.qwhsflag(), 64);
    }

    public int qwhslocnOff() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int qwhssubv() {
        return Util.ConvertUnsignedBinary2(this.data, 80);
    }

    public String qwhssid() {
        return Util.ConvertEbcdic(this.data, 82, 4);
    }

    public String qwhsModLvl() {
        return Util.ConvertEbcdic(this.data, 86, 10);
    }

    public int qwhsRecIncompat() {
        return Util.ConvertUnsignedBinary2(this.data, 96);
    }

    public int qwhsRecCompat() {
        return Util.ConvertUnsignedBinary2(this.data, 98);
    }

    public static Qwhs create(byte[] Data2, int offset, int length) {
        return new Qwhs(Data2, offset, length);
    }

    public static enum Field {
        qwhslen(0, 2),
        qwhstyp(2, 1),
        qwhsrmid(3, 1),
        qwhsiid(4, 2),
        qwhsnsda(6, 1),
        qwhsrn(7, 1),
        qwhsace(8, 4),
        qwhsssid(12, 4),
        qwhsstck(16, 8),
        qwhsiseq(24, 4),
        qwhswseq(28, 4),
        qwhsmtn(32, 4),
        qwhslocn(36, 16),
        qwhslwid(52, 24),
        qwhsnid(52, 8),
        qwhslunm(60, 8),
        qwhsluuv(68, 6),
        qwhslucc(74, 2),
        qwhsflag(76, 1),
        qwhslocnOff(78, 2),
        qwhssubv(80, 2),
        qwhssid(82, 4),
        qwhsModLvl(86, 10),
        qwhsRecIncompat(96, 2),
        qwhsRecCompat(98, 2);

        public final transient int offset;
        public final transient int length;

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

