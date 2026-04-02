/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf70.subtype2;

import com.blackhillsoftware.smf.NotAvailableException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class IcsfServicesDataSection
extends SmfData {
    private IcsfServicesDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public double r702snec() {
        return Util.ConvertLongFPHex(this.data, 0);
    }

    public double r702sneb() {
        return Util.ConvertLongFPHex(this.data, 8);
    }

    public double r702snei() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r702tnec() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public double r702tneb() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public double r702tnei() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public double r702sndc() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public double r702sndb() {
        return Util.ConvertLongFPHex(this.data, 56);
    }

    public double r702sndi() {
        return Util.ConvertLongFPHex(this.data, 64);
    }

    public double r702tndc() {
        return Util.ConvertLongFPHex(this.data, 72);
    }

    public double r702tndb() {
        return Util.ConvertLongFPHex(this.data, 80);
    }

    public double r702tndi() {
        return Util.ConvertLongFPHex(this.data, 88);
    }

    public double r702nmgc() {
        return Util.ConvertLongFPHex(this.data, 96);
    }

    public double r702nmgb() {
        return Util.ConvertLongFPHex(this.data, 104);
    }

    public double r702nmgi() {
        return Util.ConvertLongFPHex(this.data, 112);
    }

    public double r702nmvc() {
        return Util.ConvertLongFPHex(this.data, 120);
    }

    public double r702nmvb() {
        return Util.ConvertLongFPHex(this.data, 128);
    }

    public double r702nmvi() {
        return Util.ConvertLongFPHex(this.data, 136);
    }

    public double r702nhac() {
        return Util.ConvertLongFPHex(this.data, 144);
    }

    public double r702nhab() {
        return Util.ConvertLongFPHex(this.data, 152);
    }

    public double r702nhai() {
        return Util.ConvertLongFPHex(this.data, 160);
    }

    public double r702nptc() {
        return Util.ConvertLongFPHex(this.data, 168);
    }

    public double r702npvc() {
        return Util.ConvertLongFPHex(this.data, 176);
    }

    public double r702nh2c() {
        return Util.ConvertLongFPHex(this.data, 184);
    }

    public double r702nh2b() {
        return Util.ConvertLongFPHex(this.data, 192);
    }

    public double r702nh2i() {
        return Util.ConvertLongFPHex(this.data, 200);
    }

    public double r702nh5c() {
        return Util.ConvertLongFPHex(this.data, 208);
    }

    public double r702nh5b() {
        return Util.ConvertLongFPHex(this.data, 216);
    }

    public double r702nh5i() {
        return Util.ConvertLongFPHex(this.data, 224);
    }

    public long r702cdlv() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public double r702aesc() {
        if (this.r702cdlv() <= 11L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 11");
        }
        return Util.ConvertLongFPHex(this.data, 236);
    }

    public double r702aesb() {
        if (this.r702cdlv() <= 11L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 11");
        }
        return Util.ConvertLongFPHex(this.data, 244);
    }

    public double r702aesi() {
        if (this.r702cdlv() <= 11L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 11");
        }
        return Util.ConvertLongFPHex(this.data, 252);
    }

    public double r702asdc() {
        if (this.r702cdlv() <= 11L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 11");
        }
        return Util.ConvertLongFPHex(this.data, 260);
    }

    public double r702asdb() {
        if (this.r702cdlv() <= 11L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 11");
        }
        return Util.ConvertLongFPHex(this.data, 268);
    }

    public double r702asdi() {
        if (this.r702cdlv() <= 11L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 11");
        }
        return Util.ConvertLongFPHex(this.data, 276);
    }

    public double r702drgc() {
        if (this.r702cdlv() <= 13L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 13");
        }
        return Util.ConvertLongFPHex(this.data, 284);
    }

    public double r702drvc() {
        if (this.r702cdlv() <= 13L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 13");
        }
        return Util.ConvertLongFPHex(this.data, 308);
    }

    public double r702degc() {
        if (this.r702cdlv() <= 13L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 13");
        }
        return Util.ConvertLongFPHex(this.data, 332);
    }

    public double r702devc() {
        if (this.r702cdlv() <= 13L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 13");
        }
        return Util.ConvertLongFPHex(this.data, 356);
    }

    public double r702amgc() {
        if (this.r702cdlv() <= 17L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 17");
        }
        return Util.ConvertLongFPHex(this.data, 380);
    }

    public double r702amgb() {
        if (this.r702cdlv() <= 17L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 17");
        }
        return Util.ConvertLongFPHex(this.data, 388);
    }

    public double r702amgi() {
        if (this.r702cdlv() <= 17L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 17");
        }
        return Util.ConvertLongFPHex(this.data, 396);
    }

    public double r702amvc() {
        if (this.r702cdlv() <= 17L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 17");
        }
        return Util.ConvertLongFPHex(this.data, 404);
    }

    public double r702amvb() {
        if (this.r702cdlv() <= 17L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 17");
        }
        return Util.ConvertLongFPHex(this.data, 412);
    }

    public double r702amvi() {
        if (this.r702cdlv() <= 17L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 17");
        }
        return Util.ConvertLongFPHex(this.data, 420);
    }

    public double r702fpec() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 428);
    }

    public double r702fpeb() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 436);
    }

    public double r702fpei() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 444);
    }

    public double r702fpdc() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 452);
    }

    public double r702fpdb() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 460);
    }

    public double r702fpdi() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 468);
    }

    public double r702fptc() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 476);
    }

    public double r702fptb() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 484);
    }

    public double r702fpti() {
        if (this.r702cdlv() <= 19L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 19");
        }
        return Util.ConvertLongFPHex(this.data, 492);
    }

    public double r702fxec() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 500);
    }

    public double r702fxeb() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 508);
    }

    public double r702fxei() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 516);
    }

    public double r702fxdc() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 524);
    }

    public double r702fxdb() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 532);
    }

    public double r702fxdi() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 540);
    }

    public double r702fxtc() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 548);
    }

    public double r702fxtb() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 556);
    }

    public double r702fxti() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 564);
    }

    public double r702dqgc() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 572);
    }

    public double r702dqvc() {
        if (this.r702cdlv() <= 22L) {
            throw new NotAvailableException("This method is only supported when r702cdlv() > 22");
        }
        return Util.ConvertLongFPHex(this.data, 596);
    }

    public static IcsfServicesDataSection create(byte[] Data2, int offset, int length) {
        return new IcsfServicesDataSection(Data2, offset, length);
    }

    static enum Field {
        r702snec(0, 8),
        r702sneb(8, 8),
        r702snei(16, 8),
        r702tnec(24, 8),
        r702tneb(32, 8),
        r702tnei(40, 8),
        r702sndc(48, 8),
        r702sndb(56, 8),
        r702sndi(64, 8),
        r702tndc(72, 8),
        r702tndb(80, 8),
        r702tndi(88, 8),
        r702nmgc(96, 8),
        r702nmgb(104, 8),
        r702nmgi(112, 8),
        r702nmvc(120, 8),
        r702nmvb(128, 8),
        r702nmvi(136, 8),
        r702nhac(144, 8),
        r702nhab(152, 8),
        r702nhai(160, 8),
        r702nptc(168, 8),
        r702npvc(176, 8),
        r702nh2c(184, 8),
        r702nh2b(192, 8),
        r702nh2i(200, 8),
        r702nh5c(208, 8),
        r702nh5b(216, 8),
        r702nh5i(224, 8),
        r702cdlv(232, 4),
        r702aesc(236, 8),
        r702aesb(244, 8),
        r702aesi(252, 8),
        r702asdc(260, 8),
        r702asdb(268, 8),
        r702asdi(276, 8),
        r702drgc(284, 8),
        r702drvc(308, 8),
        r702degc(332, 8),
        r702devc(356, 8),
        r702amgc(380, 8),
        r702amgb(388, 8),
        r702amgi(396, 8),
        r702amvc(404, 8),
        r702amvb(412, 8),
        r702amvi(420, 8),
        r702fpec(428, 8),
        r702fpeb(436, 8),
        r702fpei(444, 8),
        r702fpdc(452, 8),
        r702fpdb(460, 8),
        r702fpdi(468, 8),
        r702fptc(476, 8),
        r702fptb(484, 8),
        r702fpti(492, 8),
        r702fxec(500, 8),
        r702fxeb(508, 8),
        r702fxei(516, 8),
        r702fxdc(524, 8),
        r702fxdb(532, 8),
        r702fxdi(540, 8),
        r702fxtc(548, 8),
        r702fxtb(556, 8),
        r702fxti(564, 8),
        r702dqgc(572, 8),
        r702dqvc(596, 8);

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

