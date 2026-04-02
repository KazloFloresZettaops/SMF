/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.QlstlocnD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qlst
extends SmfData {
    private boolean utf8;
    private QlstlocnD m_QlstlocnD = null;

    private Qlst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.utf8 = parent.qwhs().qwhsUnicode();
        if (this.data.length >= Field.qlstlocnOff.offset + Field.qlstlocnOff.length && this.qlstlocnOff() != 0) {
            this.m_QlstlocnD = QlstlocnD.create(Data2, offset + this.qlstlocnOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.qlstlocnOff()) + 2, this.utf8);
        }
    }

    public int qlstlocnOff() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public long qlstvrsn() {
        return Util.ConvertUnsignedBinary6(this.data, 2);
    }

    public String qlstlocn() {
        if (this.m_QlstlocnD != null) {
            return this.m_QlstlocnD.qlstlocnVar();
        }
        return Util.ConvertEbcdicOrUtf8(this.data, 8, 16, this.utf8);
    }

    public String qlstprid() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public long qlstcnvs() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qlstcnvsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qlstcnvt() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qlstcnvtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qlstcnvr() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qlstcnvrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qlstmsgs() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qlstmsgsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qlstmsgr() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qlstmsgrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qlstsqls() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qlstsqlsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qlstsqlr() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qlstsqlrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qlstbyts() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qlstbytsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qlstbytr() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qlstbytrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qlstrows() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qlstrowsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qlstrowr() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qlstrowrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qlstbtbf() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qlstbtbfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qlstbrbf() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qlstbrbfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qlstcoms() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qlstcomsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qlstcomr() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qlstcomrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qlstabrs() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qlstabrsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qlstabrr() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qlstabrrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qlstindt() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qlstindtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qlstcnvq() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qlstcnvqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public String qlstprlv() {
        return Util.ConvertEbcdic(this.data, 184, 16);
    }

    public long qlstnrest() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qlstnrestAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qlstnssr() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qlstnssrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qlstnsgv() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qlstnsgvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qlstnwlb() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qlstnwlbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qlstntls() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qlstntlsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qlstntrs() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger qlstntrsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long qlstnaes() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger qlstnaesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public long qlstnxa() {
        return Util.ConvertUnsignedBinary8(this.data, 256);
    }

    public BigInteger qlstnxaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public long qlstnenc() {
        return Util.ConvertUnsignedBinary8(this.data, 264);
    }

    public BigInteger qlstnencAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 264);
    }

    public long qlstnpwd() {
        return Util.ConvertUnsignedBinary8(this.data, 272);
    }

    public BigInteger qlstnpwdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public long qlstnker() {
        return Util.ConvertUnsignedBinary8(this.data, 280);
    }

    public BigInteger qlstnkerAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 280);
    }

    public long qlstnmfa() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger qlstnmfaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long qlstncca() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger qlstnccaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long qlstfsec() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger qlstfsecAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public long qlsthcrsr() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    public BigInteger qlsthcrsrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    public long qlstdgtt() {
        return Util.ConvertUnsignedBinary8(this.data, 320);
    }

    public BigInteger qlstdgttAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 320);
    }

    public long qlstkpdyn() {
        return Util.ConvertUnsignedBinary8(this.data, 328);
    }

    public BigInteger qlstkpdynAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 328);
    }

    public long qlsthiprf() {
        return Util.ConvertUnsignedBinary8(this.data, 336);
    }

    public BigInteger qlsthiprfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 336);
    }

    public long qlsthlobloc() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger qlsthloblocAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long qlstspcmt() {
        return Util.ConvertUnsignedBinary8(this.data, 352);
    }

    public BigInteger qlstspcmtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public long qlstcnvtc() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger qlstcnvtcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public long qlstcnvtp() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger qlstcnvtpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public long qlstcnvtqn() {
        return Util.ConvertUnsignedBinary8(this.data, 376);
    }

    public BigInteger qlstcnvtqnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 376);
    }

    public long qlstcnvtqw() {
        return Util.ConvertUnsignedBinary8(this.data, 384);
    }

    public BigInteger qlstcnvtqwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 384);
    }

    public long qlstnthdpq() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger qlstnthdpqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long qlstnthdpt() {
        return Util.ConvertUnsignedBinary8(this.data, 400);
    }

    public BigInteger qlstnthdptAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public long qlstnthda() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger qlstnthdaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public long qlstnthdc() {
        return Util.ConvertUnsignedBinary8(this.data, 416);
    }

    public BigInteger qlstnthdcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 416);
    }

    public long qlstncnv() {
        return Util.ConvertUnsignedBinary4(this.data, 424);
    }

    public long qlsthcnv() {
        return Util.ConvertUnsignedBinary4(this.data, 428);
    }

    public long qlstnthd() {
        return Util.ConvertUnsignedBinary4(this.data, 432);
    }

    public long qlsththd() {
        return Util.ConvertUnsignedBinary4(this.data, 436);
    }

    public long qlstntplh() {
        return Util.ConvertUnsignedBinary8(this.data, 440);
    }

    public BigInteger qlstntplhAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 440);
    }

    public long qlstntils() {
        return Util.ConvertUnsignedBinary8(this.data, 448);
    }

    public BigInteger qlstntilsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 448);
    }

    public long qlstnatk() {
        return Util.ConvertUnsignedBinary8(this.data, 456);
    }

    public BigInteger qlstnatkAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 456);
    }

    public static Qlst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qlst(Data2, offset, length, parent);
    }

    static enum Field {
        qlstlocnOff(0, 2),
        qlstvrsn(2, 6),
        qlstlocn(8, 16),
        qlstprid(24, 8),
        qlstcnvs(32, 8),
        qlstcnvt(40, 8),
        qlstcnvr(48, 8),
        qlstmsgs(56, 8),
        qlstmsgr(64, 8),
        qlstsqls(72, 8),
        qlstsqlr(80, 8),
        qlstbyts(88, 8),
        qlstbytr(96, 8),
        qlstrows(104, 8),
        qlstrowr(112, 8),
        qlstbtbf(120, 8),
        qlstbrbf(128, 8),
        qlstcoms(136, 8),
        qlstcomr(144, 8),
        qlstabrs(152, 8),
        qlstabrr(160, 8),
        qlstindt(168, 8),
        qlstcnvq(176, 8),
        qlstprlv(184, 16),
        qlstnrest(200, 8),
        qlstnssr(208, 8),
        qlstnsgv(216, 8),
        qlstnwlb(224, 8),
        qlstntls(232, 8),
        qlstntrs(240, 8),
        qlstnaes(248, 8),
        qlstnxa(256, 8),
        qlstnenc(264, 8),
        qlstnpwd(272, 8),
        qlstnker(280, 8),
        qlstnmfa(288, 8),
        qlstncca(296, 8),
        qlstfsec(304, 8),
        qlsthcrsr(312, 8),
        qlstdgtt(320, 8),
        qlstkpdyn(328, 8),
        qlsthiprf(336, 8),
        qlsthlobloc(344, 8),
        qlstspcmt(352, 8),
        qlstcnvtc(360, 8),
        qlstcnvtp(368, 8),
        qlstcnvtqn(376, 8),
        qlstcnvtqw(384, 8),
        qlstnthdpq(392, 8),
        qlstnthdpt(400, 8),
        qlstnthda(408, 8),
        qlstnthdc(416, 8),
        qlstncnv(424, 4),
        qlsthcnv(428, 4),
        qlstnthd(432, 4),
        qlsththd(436, 4),
        qlstntplh(440, 8),
        qlstntils(448, 8),
        qlstnatk(456, 8);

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

