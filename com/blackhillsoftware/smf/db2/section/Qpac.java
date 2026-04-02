/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.QpacaanmD;
import com.blackhillsoftware.smf.db2.section.QpacaschD;
import com.blackhillsoftware.smf.db2.section.QpaccolnD;
import com.blackhillsoftware.smf.db2.section.QpaclocnD;
import com.blackhillsoftware.smf.db2.section.QpacpkidD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;
import java.time.ZonedDateTime;

public final class Qpac
extends SmfData {
    private boolean utf8;
    private QpacaanmD m_QpacaanmD = null;
    private QpacaschD m_QpacaschD = null;
    private QpaccolnD m_QpaccolnD = null;
    private QpaclocnD m_QpaclocnD = null;
    private QpacpkidD m_QpacpkidD = null;
    public static final int QPACROLL = 1;
    public static final int QPACRUSM = 2;
    public static final int QPACCLS8 = 4;
    public static final int QPACCRNT = 8;
    public static final int QPACINSP = 16;
    public static final int QPACCLS7 = 32;
    public static final int QPACPAC = 64;
    public static final int QPACINCOMPAT = 128;

    private Qpac(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.utf8 = parent.qwhs().qwhsUnicode();
        if (this.data.length >= Field.qpacaanmOff.offset + Field.qpacaanmOff.length && this.qpacaanmOff() != 0) {
            this.m_QpacaanmD = QpacaanmD.create(Data2, offset + this.qpacaanmOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qpacaanmOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qpacaschOff.offset + Field.qpacaschOff.length && this.qpacaschOff() != 0) {
            this.m_QpacaschD = QpacaschD.create(Data2, offset + this.qpacaschOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qpacaschOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qpaccolnOff.offset + Field.qpaccolnOff.length && this.qpaccolnOff() != 0) {
            this.m_QpaccolnD = QpaccolnD.create(Data2, offset + this.qpaccolnOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qpaccolnOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qpaclocnOff.offset + Field.qpaclocnOff.length && this.qpaclocnOff() != 0) {
            this.m_QpaclocnD = QpaclocnD.create(Data2, offset + this.qpaclocnOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qpaclocnOff()) + 2, this.utf8);
        }
        if (this.data.length >= Field.qpacpkidOff.offset + Field.qpacpkidOff.length && this.qpacpkidOff() != 0) {
            this.m_QpacpkidD = QpacpkidD.create(Data2, offset + this.qpacpkidOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qpacpkidOff()) + 2, this.utf8);
        }
    }

    public int qpacrecn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qpacflgs() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public boolean qpacroll() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 1, Field.qpacflgs.length, 1);
    }

    public boolean qpacrusm() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 2, Field.qpacflgs.length, 1);
    }

    public boolean qpaccls8() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 4, Field.qpacflgs.length, 1);
    }

    public boolean qpaccrnt() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 8, Field.qpacflgs.length, 1);
    }

    public boolean qpacinsp() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 16, Field.qpacflgs.length, 1);
    }

    public boolean qpaccls7() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 32, Field.qpacflgs.length, 1);
    }

    public boolean qpacpac() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 64, Field.qpacflgs.length, 1);
    }

    public boolean qpacincompat() {
        return Util.ConvertFlag(this.data, this.qpacflgs(), 128, Field.qpacflgs.length, 1);
    }

    public String qpaclocn() {
        if (this.m_QpaclocnD != null) {
            return this.m_QpaclocnD.qpaclocnVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 4, 16, this.utf8);
    }

    public String qpaccoln() {
        if (this.m_QpaccolnD != null) {
            return this.m_QpaccolnD.qpaccolnVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 20, 18, this.utf8);
    }

    public String qpacpkid() {
        if (this.m_QpacpkidD != null) {
            return this.m_QpacpkidD.qpacpkidVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 38, 18, this.utf8);
    }

    public BigInteger qpaccont() {
        return Util.ConvertBigInteger(this.data, 56, 8);
    }

    public long qpacsqlc() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public ZonedDateTime qpacscb() {
        return Util.Binary8xStckTime(this.data, 68);
    }

    public BigInteger qpacscbRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 68);
    }

    public ZonedDateTime qpacsce() {
        return Util.Binary8xStckTime(this.data, 76);
    }

    public BigInteger qpacsceRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 76);
    }

    public Duration qpacsct() {
        return Util.Binary8StckInterval(this.data, 84);
    }

    public double qpacsctSeconds() {
        return Util.ToSeconds(this.qpacsct());
    }

    public long qpacsctRawValue() {
        return Util.ConvertSignedBinary8(this.data, 84);
    }

    public Duration qpacbjst() {
        return Util.Binary8StckInterval(this.data, 92);
    }

    public double qpacbjstSeconds() {
        return Util.ToSeconds(this.qpacbjst());
    }

    public long qpacbjstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 92);
    }

    public Duration qpacejst() {
        return Util.Binary8StckInterval(this.data, 100);
    }

    public double qpacejstSeconds() {
        return Util.ToSeconds(this.qpacejst());
    }

    public long qpacejstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 100);
    }

    public Duration qpactjst() {
        return Util.Binary8StckInterval(this.data, 108);
    }

    public double qpactjstSeconds() {
        return Util.ToSeconds(this.qpactjst());
    }

    public long qpactjstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 108);
    }

    public long qpacarna() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qpacarne() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public Duration qpacawti() {
        return Util.Binary8StckInterval(this.data, 124);
    }

    public double qpacawtiSeconds() {
        return Util.ToSeconds(this.qpacawti());
    }

    public long qpacawtiRawValue() {
        return Util.ConvertSignedBinary8(this.data, 124);
    }

    public Duration qpacawtl() {
        return Util.Binary8StckInterval(this.data, 132);
    }

    public double qpacawtlSeconds() {
        return Util.ToSeconds(this.qpacawtl());
    }

    public long qpacawtlRawValue() {
        return Util.ConvertSignedBinary8(this.data, 132);
    }

    public Duration qpacawtr() {
        return Util.Binary8StckInterval(this.data, 140);
    }

    public double qpacawtrSeconds() {
        return Util.ToSeconds(this.qpacawtr());
    }

    public long qpacawtrRawValue() {
        return Util.ConvertSignedBinary8(this.data, 140);
    }

    public Duration qpacawtw() {
        return Util.Binary8StckInterval(this.data, 148);
    }

    public double qpacawtwSeconds() {
        return Util.ToSeconds(this.qpacawtw());
    }

    public long qpacawtwRawValue() {
        return Util.ConvertSignedBinary8(this.data, 148);
    }

    public Duration qpacawte() {
        return Util.Binary8StckInterval(this.data, 156);
    }

    public double qpacawteSeconds() {
        return Util.ToSeconds(this.qpacawte());
    }

    public long qpacawteRawValue() {
        return Util.ConvertSignedBinary8(this.data, 156);
    }

    public Duration qpacalog() {
        return Util.Binary8StckInterval(this.data, 164);
    }

    public double qpacalogSeconds() {
        return Util.ToSeconds(this.qpacalog());
    }

    public long qpacalogRawValue() {
        return Util.ConvertSignedBinary8(this.data, 164);
    }

    public long qpacarnl() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long qpacarnr() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long qpacarnw() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long qpacarns() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long qpacalct() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long qpacarnd() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public Duration qpacawdr() {
        return Util.Binary8StckInterval(this.data, 196);
    }

    public double qpacawdrSeconds() {
        return Util.ToSeconds(this.qpacawdr());
    }

    public long qpacawdrRawValue() {
        return Util.ConvertSignedBinary8(this.data, 196);
    }

    public Duration qpacawcl() {
        return Util.Binary8StckInterval(this.data, 204);
    }

    public double qpacawclSeconds() {
        return Util.ToSeconds(this.qpacawcl());
    }

    public long qpacawclRawValue() {
        return Util.ConvertSignedBinary8(this.data, 204);
    }

    public long qpacarnc() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public Duration qpacawar() {
        return Util.Binary8StckInterval(this.data, 216);
    }

    public double qpacawarSeconds() {
        return Util.ToSeconds(this.qpacawar());
    }

    public long qpacawarRawValue() {
        return Util.ConvertSignedBinary8(this.data, 216);
    }

    public long qpacanar() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public Duration qpacawtp() {
        return Util.Binary8StckInterval(this.data, 228);
    }

    public double qpacawtpSeconds() {
        return Util.ToSeconds(this.qpacawtp());
    }

    public long qpacawtpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 228);
    }

    public long qpacarnh() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public Duration qpacawtg() {
        return Util.Binary8StckInterval(this.data, 240);
    }

    public double qpacawtgSeconds() {
        return Util.ToSeconds(this.qpacawtg());
    }

    public long qpacawtgRawValue() {
        return Util.ConvertSignedBinary8(this.data, 240);
    }

    public Duration qpacawtj() {
        return Util.Binary8StckInterval(this.data, 248);
    }

    public double qpacawtjSeconds() {
        return Util.ToSeconds(this.qpacawtj());
    }

    public long qpacawtjRawValue() {
        return Util.ConvertSignedBinary8(this.data, 248);
    }

    public long qpacarng() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long qpacarnj() {
        return Util.ConvertUnsignedBinary4(this.data, 260);
    }

    public long qpacspns() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long qpacudnu() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public String qpacasch() {
        if (this.m_QpacaschD != null) {
            return this.m_QpacaschD.qpacaschVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 292, 8, this.utf8);
    }

    public String qpacaanm() {
        if (this.m_QpacaanmD != null) {
            return this.m_QpacaanmD.qpacaanmVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 300, 18, this.utf8);
    }

    public String qpacaafg() {
        return Util.ConvertEbcdic(this.data, 318, 2);
    }

    public Duration qpacawtk() {
        return Util.Binary8StckInterval(this.data, 320);
    }

    public double qpacawtkSeconds() {
        return Util.ToSeconds(this.qpacawtk());
    }

    public long qpacawtkRawValue() {
        return Util.ConvertSignedBinary8(this.data, 320);
    }

    public Duration qpacawtm() {
        return Util.Binary8StckInterval(this.data, 328);
    }

    public double qpacawtmSeconds() {
        return Util.ToSeconds(this.qpacawtm());
    }

    public long qpacawtmRawValue() {
        return Util.ConvertSignedBinary8(this.data, 328);
    }

    public Duration qpacawtn() {
        return Util.Binary8StckInterval(this.data, 336);
    }

    public double qpacawtnSeconds() {
        return Util.ToSeconds(this.qpacawtn());
    }

    public long qpacawtnRawValue() {
        return Util.ConvertSignedBinary8(this.data, 336);
    }

    public Duration qpacawto() {
        return Util.Binary8StckInterval(this.data, 344);
    }

    public double qpacawtoSeconds() {
        return Util.ToSeconds(this.qpacawto());
    }

    public long qpacawtoRawValue() {
        return Util.ConvertSignedBinary8(this.data, 344);
    }

    public Duration qpacawtq() {
        return Util.Binary8StckInterval(this.data, 352);
    }

    public double qpacawtqSeconds() {
        return Util.ToSeconds(this.qpacawtq());
    }

    public long qpacawtqRawValue() {
        return Util.ConvertSignedBinary8(this.data, 352);
    }

    public long qpacarnk() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long qpacarnm() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public long qpacarnn() {
        return Util.ConvertUnsignedBinary4(this.data, 368);
    }

    public long qpacarno() {
        return Util.ConvertUnsignedBinary4(this.data, 372);
    }

    public long qpacarnq() {
        return Util.ConvertUnsignedBinary4(this.data, 376);
    }

    public int qpaclocnOff() {
        return Util.ConvertUnsignedBinary2(this.data, 380);
    }

    public int qpaccolnOff() {
        return Util.ConvertUnsignedBinary2(this.data, 382);
    }

    public int qpacpkidOff() {
        return Util.ConvertUnsignedBinary2(this.data, 384);
    }

    public int qpacaschOff() {
        return Util.ConvertUnsignedBinary2(this.data, 386);
    }

    public int qpacaanmOff() {
        return Util.ConvertUnsignedBinary2(this.data, 388);
    }

    public int qpacswitch() {
        return Util.ConvertUnsignedBinary2(this.data, 390);
    }

    public Duration qpaccls7Ziip() {
        return Util.Binary8StckInterval(this.data, 392);
    }

    public double qpaccls7ZiipSeconds() {
        return Util.ToSeconds(this.qpaccls7Ziip());
    }

    public long qpaccls7ZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 392);
    }

    public long qpacalbc() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public Duration qpacalbw() {
        return Util.Binary8StckInterval(this.data, 404);
    }

    public double qpacalbwSeconds() {
        return Util.ToSeconds(this.qpacalbw());
    }

    public long qpacalbwRawValue() {
        return Util.ConvertSignedBinary8(this.data, 404);
    }

    public Duration qpacawlh() {
        return Util.Binary8StckInterval(this.data, 412);
    }

    public double qpacawlhSeconds() {
        return Util.ToSeconds(this.qpacawlh());
    }

    public long qpacawlhRawValue() {
        return Util.ConvertSignedBinary8(this.data, 412);
    }

    public long qpacanlh() {
        return Util.ConvertUnsignedBinary4(this.data, 420);
    }

    public long qpacrlnu() {
        return Util.ConvertUnsignedBinary4(this.data, 424);
    }

    public long qpacaacc() {
        return Util.ConvertUnsignedBinary4(this.data, 428);
    }

    public Duration qpacaacw() {
        return Util.Binary8StckInterval(this.data, 432);
    }

    public double qpacaacwSeconds() {
        return Util.ToSeconds(this.qpacaacw());
    }

    public long qpacaacwRawValue() {
        return Util.ConvertSignedBinary8(this.data, 432);
    }

    public Duration qpacPqsWait() {
        return Util.Binary8StckInterval(this.data, 440);
    }

    public double qpacPqsWaitSeconds() {
        return Util.ToSeconds(this.qpacPqsWait());
    }

    public long qpacPqsWaitRawValue() {
        return Util.ConvertSignedBinary8(this.data, 440);
    }

    public long qpacPqsCount() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public Duration qpacPipeWait() {
        return Util.Binary8StckInterval(this.data, 452);
    }

    public double qpacPipeWaitSeconds() {
        return Util.ToSeconds(this.qpacPipeWait());
    }

    public long qpacPipeWaitRawValue() {
        return Util.ConvertSignedBinary8(this.data, 452);
    }

    public long qpacPipewaitCount() {
        return Util.ConvertUnsignedBinary4(this.data, 460);
    }

    public long qpacCopyid() {
        return Util.ConvertUnsignedBinary4(this.data, 464);
    }

    public static Qpac create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qpac(Data2, offset, length, parent);
    }

    static enum Field {
        qpacrecn(0, 2),
        qpacflgs(2, 2),
        qpaclocn(4, 16),
        qpaccoln(20, 18),
        qpacpkid(38, 18),
        qpaccont(56, 8),
        qpacsqlc(64, 4),
        qpacscb(68, 8),
        qpacsce(76, 8),
        qpacsct(84, 8),
        qpacbjst(92, 8),
        qpacejst(100, 8),
        qpactjst(108, 8),
        qpacarna(116, 4),
        qpacarne(120, 4),
        qpacawti(124, 8),
        qpacawtl(132, 8),
        qpacawtr(140, 8),
        qpacawtw(148, 8),
        qpacawte(156, 8),
        qpacalog(164, 8),
        qpacarnl(172, 4),
        qpacarnr(176, 4),
        qpacarnw(180, 4),
        qpacarns(184, 4),
        qpacalct(188, 4),
        qpacarnd(192, 4),
        qpacawdr(196, 8),
        qpacawcl(204, 8),
        qpacarnc(212, 4),
        qpacawar(216, 8),
        qpacanar(224, 4),
        qpacawtp(228, 8),
        qpacarnh(236, 4),
        qpacawtg(240, 8),
        qpacawtj(248, 8),
        qpacarng(256, 4),
        qpacarnj(260, 4),
        qpacspns(276, 4),
        qpacudnu(288, 4),
        qpacasch(292, 8),
        qpacaanm(300, 18),
        qpacaafg(318, 2),
        qpacawtk(320, 8),
        qpacawtm(328, 8),
        qpacawtn(336, 8),
        qpacawto(344, 8),
        qpacawtq(352, 8),
        qpacarnk(360, 4),
        qpacarnm(364, 4),
        qpacarnn(368, 4),
        qpacarno(372, 4),
        qpacarnq(376, 4),
        qpaclocnOff(380, 2),
        qpaccolnOff(382, 2),
        qpacpkidOff(384, 2),
        qpacaschOff(386, 2),
        qpacaanmOff(388, 2),
        qpacswitch(390, 2),
        qpaccls7Ziip(392, 8),
        qpacalbc(400, 4),
        qpacalbw(404, 8),
        qpacawlh(412, 8),
        qpacanlh(420, 4),
        qpacrlnu(424, 4),
        qpacaacc(428, 4),
        qpacaacw(432, 8),
        qpacPqsWait(440, 8),
        qpacPqsCount(448, 4),
        qpacPipeWait(452, 8),
        qpacPipewaitCount(460, 4),
        qpacCopyid(464, 4);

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

