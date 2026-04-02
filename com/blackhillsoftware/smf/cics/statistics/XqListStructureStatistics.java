/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class XqListStructureStatistics
extends StatisticsDataSection {
    public static final int S1IDE = 121;
    public static final int S1VERS = 1;
    public static final int S1CLEN = 228;

    private XqListStructureStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s1len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int s1id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int s1dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public String s1name() {
        return Util.ConvertEbcdic(this.data, 8, 16);
    }

    public String s1pref() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String s1pool() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String s1cnname() {
        return Util.ConvertEbcdic(this.data, 24, 16);
    }

    public String s1cnpref() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public String s1cnsysn() {
        return Util.ConvertEbcdic(this.data, 32, 8);
    }

    public long s1size() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s1sizemx() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s1hdrs() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s1hdrsct() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s1hdrsqd() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s1elemln() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s1elempw() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s1elempe() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s1elemrt() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s1entrrt() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s1entrct() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s1entrhi() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long s1entrlo() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long s1entrmx() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long s1elemct() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long s1elemhi() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long s1elemlo() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long s1elemmx() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long s1usedct() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long s1usedhi() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long s1freect() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long s1freehi() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long s1indxct() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long s1indxhi() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long s1rdqct() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long s1wrqct() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long s1dlqct() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long s1crlct() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long s1dllct() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long s1rdlct() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long s1wrlct() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long s1rwlct() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long s1inqct() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long s1inlct() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long s1wract() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long s1rrqct() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long s1rrlct() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long s1asyct() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long s1rsp1ct() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long s1rsp2ct() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long s1rsp3ct() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long s1rsp4ct() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long s1rsp5ct() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long s1rsp6ct() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long s1rsp7ct() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long s1rsp8ct() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long s1rsp9ct() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public static XqListStructureStatistics create(byte[] Data2, int offset, int length) {
        return new XqListStructureStatistics(Data2, offset, length);
    }

    static enum Field {
        s1len(0, 2),
        s1id(2, 2),
        s1dvers(4, 1),
        s1name(8, 16),
        s1pref(8, 8),
        s1pool(16, 8),
        s1cnname(24, 16),
        s1cnpref(24, 8),
        s1cnsysn(32, 8),
        s1size(40, 4),
        s1sizemx(44, 4),
        s1hdrs(48, 4),
        s1hdrsct(52, 4),
        s1hdrsqd(56, 4),
        s1elemln(60, 4),
        s1elempw(64, 4),
        s1elempe(68, 4),
        s1elemrt(72, 4),
        s1entrrt(76, 4),
        s1entrct(80, 4),
        s1entrhi(84, 4),
        s1entrlo(88, 4),
        s1entrmx(92, 4),
        s1elemct(96, 4),
        s1elemhi(100, 4),
        s1elemlo(104, 4),
        s1elemmx(108, 4),
        s1usedct(112, 4),
        s1usedhi(116, 4),
        s1freect(120, 4),
        s1freehi(124, 4),
        s1indxct(128, 4),
        s1indxhi(132, 4),
        s1rdqct(136, 4),
        s1wrqct(140, 4),
        s1dlqct(144, 4),
        s1crlct(148, 4),
        s1dllct(152, 4),
        s1rdlct(156, 4),
        s1wrlct(160, 4),
        s1rwlct(164, 4),
        s1inqct(168, 4),
        s1inlct(172, 4),
        s1wract(176, 4),
        s1rrqct(180, 4),
        s1rrlct(184, 4),
        s1asyct(188, 4),
        s1rsp1ct(192, 4),
        s1rsp2ct(196, 4),
        s1rsp3ct(200, 4),
        s1rsp4ct(204, 4),
        s1rsp5ct(208, 4),
        s1rsp6ct(212, 4),
        s1rsp7ct(216, 4),
        s1rsp8ct(220, 4),
        s1rsp9ct(224, 4);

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

