/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class CfListStructureStatistics
extends StatisticsDataSection {
    public static final int S6IDE = 126;
    public static final int S6VERS = 1;
    public static final int S6CLEN = 284;

    private CfListStructureStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s6len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int s6id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int s6dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public String s6name() {
        return Util.ConvertEbcdic(this.data, 8, 16);
    }

    public String s6pref() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String s6pool() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String s6cnname() {
        return Util.ConvertEbcdic(this.data, 24, 16);
    }

    public String s6cnpref() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public String s6cnsysn() {
        return Util.ConvertEbcdic(this.data, 32, 8);
    }

    public long s6size() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s6sizemx() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s6hdrs() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s6hdrsct() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s6hdrstd() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s6elemln() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s6elempw() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s6elempe() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s6elemrt() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s6entrrt() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s6entrct() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s6entrhi() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long s6entrlo() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long s6entrmx() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long s6elemct() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long s6elemhi() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long s6elemlo() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long s6elemmx() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long s6usedct() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long s6usedhi() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long s6freect() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long s6freehi() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long s6indxct() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long s6indxhi() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long s6applct() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long s6applhi() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long s6uowlct() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long s6uowlhi() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long s6rdict() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long s6wrict() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long s6rwict() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long s6dlict() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long s6crlct() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long s6mdlct() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long s6dllct() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long s6rddct() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long s6wrdct() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long s6rwdct() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long s6dldct() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long s6inlct() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long s6rdmct() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long s6wrmct() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long s6rduct() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long s6wruct() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long s6rwuct() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long s6dluct() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long s6rdact() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long s6wract() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long s6rwact() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long s6dlact() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long s6rrlct() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long s6asyct() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long s6rsp1ct() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long s6rsp2ct() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long s6rsp3ct() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long s6rsp4ct() {
        return Util.ConvertUnsignedBinary4(this.data, 260);
    }

    public long s6rsp5ct() {
        return Util.ConvertUnsignedBinary4(this.data, 264);
    }

    public long s6rsp6ct() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public long s6rsp7ct() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public long s6rsp8ct() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long s6rsp9ct() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public static CfListStructureStatistics create(byte[] Data2, int offset, int length) {
        return new CfListStructureStatistics(Data2, offset, length);
    }

    static enum Field {
        s6len(0, 2),
        s6id(2, 2),
        s6dvers(4, 1),
        s6name(8, 16),
        s6pref(8, 8),
        s6pool(16, 8),
        s6cnname(24, 16),
        s6cnpref(24, 8),
        s6cnsysn(32, 8),
        s6size(40, 4),
        s6sizemx(44, 4),
        s6hdrs(48, 4),
        s6hdrsct(52, 4),
        s6hdrstd(56, 4),
        s6elemln(60, 4),
        s6elempw(64, 4),
        s6elempe(68, 4),
        s6elemrt(72, 4),
        s6entrrt(76, 4),
        s6entrct(80, 4),
        s6entrhi(84, 4),
        s6entrlo(88, 4),
        s6entrmx(92, 4),
        s6elemct(96, 4),
        s6elemhi(100, 4),
        s6elemlo(104, 4),
        s6elemmx(108, 4),
        s6usedct(112, 4),
        s6usedhi(116, 4),
        s6freect(120, 4),
        s6freehi(124, 4),
        s6indxct(128, 4),
        s6indxhi(132, 4),
        s6applct(136, 4),
        s6applhi(140, 4),
        s6uowlct(144, 4),
        s6uowlhi(148, 4),
        s6rdict(152, 4),
        s6wrict(156, 4),
        s6rwict(160, 4),
        s6dlict(164, 4),
        s6crlct(168, 4),
        s6mdlct(172, 4),
        s6dllct(176, 4),
        s6rddct(180, 4),
        s6wrdct(184, 4),
        s6rwdct(188, 4),
        s6dldct(192, 4),
        s6inlct(196, 4),
        s6rdmct(200, 4),
        s6wrmct(204, 4),
        s6rduct(208, 4),
        s6wruct(212, 4),
        s6rwuct(216, 4),
        s6dluct(220, 4),
        s6rdact(224, 4),
        s6wract(228, 4),
        s6rwact(232, 4),
        s6dlact(236, 4),
        s6rrlct(240, 4),
        s6asyct(244, 4),
        s6rsp1ct(248, 4),
        s6rsp2ct(252, 4),
        s6rsp3ct(256, 4),
        s6rsp4ct(260, 4),
        s6rsp5ct(264, 4),
        s6rsp6ct(268, 4),
        s6rsp7ct(272, 4),
        s6rsp8ct(276, 4),
        s6rsp9ct(280, 4);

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

