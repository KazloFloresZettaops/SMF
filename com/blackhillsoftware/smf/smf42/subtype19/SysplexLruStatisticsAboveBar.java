/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexAverageBufferPoolCountsAboveBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexAverageBuffersAboveBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexTotalBufferPoolCountsAboveBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexTotalBuffersAboveBar;
import java.math.BigInteger;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public final class SysplexLruStatisticsAboveBar
extends SmfData {
    private List<SysplexAverageBufferPoolCountsAboveBar> m_smf2ajoe = new ArrayList<SysplexAverageBufferPoolCountsAboveBar>(16);
    private List<SysplexTotalBufferPoolCountsAboveBar> m_smf2ajri = null;
    private List<SysplexAverageBuffersAboveBar> m_smf2ajre = null;
    private List<SysplexTotalBuffersAboveBar> m_smf2ajrg = null;

    private SysplexLruStatisticsAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
        int entryLength;
        int i;
        for (i = 0; i < 16; ++i) {
            entryLength = 32;
            this.m_smf2ajoe.add(SysplexAverageBufferPoolCountsAboveBar.create(Data2, Field.smf2ajoe.offset + i * entryLength, entryLength));
        }
        this.m_smf2ajri = new ArrayList<SysplexTotalBufferPoolCountsAboveBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 32;
            this.m_smf2ajri.add(SysplexTotalBufferPoolCountsAboveBar.create(Data2, Field.smf2ajri.offset + i * entryLength, entryLength));
        }
        this.m_smf2ajre = new ArrayList<SysplexAverageBuffersAboveBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 4;
            this.m_smf2ajre.add(SysplexAverageBuffersAboveBar.create(Data2, Field.smf2ajre.offset + i * entryLength, entryLength));
        }
        this.m_smf2ajrg = new ArrayList<SysplexTotalBuffersAboveBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 4;
            this.m_smf2ajrg.add(SysplexTotalBuffersAboveBar.create(Data2, Field.smf2ajrg.offset + i * entryLength, entryLength));
        }
    }

    public Duration smf2ajna() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf2ajnaSeconds() {
        return Util.ToSeconds(this.smf2ajna());
    }

    public long smf2ajnaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration smf2ajne() {
        return Util.Binary8MSSeconds(this.data, 40);
    }

    public double smf2ajneSeconds() {
        return Util.ToSeconds(this.smf2ajne());
    }

    public BigInteger smf2ajneRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public Duration smf2ajnf() {
        return Util.Binary8MSSeconds(this.data, 48);
    }

    public double smf2ajnfSeconds() {
        return Util.ToSeconds(this.smf2ajnf());
    }

    public BigInteger smf2ajnfRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf2ajn7() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf2ajng() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf2ajnh() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf2ajni() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf2ajnj() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf2ajnk() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf2ajnl() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf2ajnm() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf2ajnn() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf2ajno() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf2ajnp() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf2ajnq() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf2ajnr() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf2ajns() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf2ajnt() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf2ajnu() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf2ajnv() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf2ajnw() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf2ajnx() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf2ajny() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf2ajnz() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf2ajoa() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf2ajob() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf2ajoc() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf2ajod() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public List<SysplexAverageBufferPoolCountsAboveBar> smf2ajoe() {
        return this.m_smf2ajoe;
    }

    public List<SysplexTotalBufferPoolCountsAboveBar> smf2ajri() {
        return this.m_smf2ajri;
    }

    public long smf2ajon() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf2ajoo() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf2ajop() {
        return Util.ConvertUnsignedBinary4(this.data, 1192);
    }

    public long smf2ajoq() {
        return Util.ConvertUnsignedBinary4(this.data, 1196);
    }

    public long smf2ajor() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf2ajos() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf2ajot() {
        return Util.ConvertUnsignedBinary4(this.data, 1208);
    }

    public long smf2ajov() {
        return Util.ConvertUnsignedBinary4(this.data, 1216);
    }

    public long smf2ajow() {
        return Util.ConvertUnsignedBinary4(this.data, 1220);
    }

    public long smf2ajox() {
        return Util.ConvertUnsignedBinary4(this.data, 1224);
    }

    public long smf2ajoy() {
        return Util.ConvertUnsignedBinary4(this.data, 1228);
    }

    public long smf2ajoz() {
        return Util.ConvertUnsignedBinary4(this.data, 1232);
    }

    public long smf2ajra() {
        return Util.ConvertUnsignedBinary4(this.data, 1236);
    }

    public long smf2ajrb() {
        return Util.ConvertUnsignedBinary4(this.data, 1240);
    }

    public long smf2ajrc() {
        return Util.ConvertUnsignedBinary4(this.data, 1244);
    }

    public List<SysplexAverageBuffersAboveBar> smf2ajre() {
        return this.m_smf2ajre;
    }

    public List<SysplexTotalBuffersAboveBar> smf2ajrg() {
        return this.m_smf2ajrg;
    }

    public long smf2ajta() {
        return Util.ConvertUnsignedBinary4(this.data, 1384);
    }

    public long smf2ajtb() {
        return Util.ConvertUnsignedBinary4(this.data, 1388);
    }

    public long smf2ajtc() {
        return Util.ConvertUnsignedBinary4(this.data, 1392);
    }

    public long smf2ajtd() {
        return Util.ConvertUnsignedBinary4(this.data, 1396);
    }

    public long smf2ajte() {
        return Util.ConvertUnsignedBinary4(this.data, 1400);
    }

    public long smf2ajtf() {
        return Util.ConvertUnsignedBinary4(this.data, 1404);
    }

    public long smf2ajtg() {
        return Util.ConvertUnsignedBinary4(this.data, 1408);
    }

    public long smf2ajth() {
        return Util.ConvertUnsignedBinary4(this.data, 1412);
    }

    public long smf2ajti() {
        return Util.ConvertUnsignedBinary4(this.data, 1416);
    }

    public long smf2ajtj() {
        return Util.ConvertUnsignedBinary4(this.data, 1420);
    }

    public long smf2ajtk() {
        return Util.ConvertUnsignedBinary4(this.data, 1424);
    }

    public long smf2ajtl() {
        return Util.ConvertUnsignedBinary4(this.data, 1428);
    }

    public long smf2ajtm() {
        return Util.ConvertUnsignedBinary4(this.data, 1432);
    }

    public long smf2ajtn() {
        return Util.ConvertUnsignedBinary4(this.data, 1436);
    }

    public long smf2ajto() {
        return Util.ConvertUnsignedBinary4(this.data, 1440);
    }

    public long smf2ajtp() {
        return Util.ConvertUnsignedBinary4(this.data, 1444);
    }

    public long smf2ajtq() {
        return Util.ConvertUnsignedBinary4(this.data, 1448);
    }

    public long smf2ajtr() {
        return Util.ConvertUnsignedBinary4(this.data, 1452);
    }

    public long smf2ajts() {
        return Util.ConvertUnsignedBinary4(this.data, 1456);
    }

    public long smf2ajtt() {
        return Util.ConvertUnsignedBinary4(this.data, 1460);
    }

    public long smf2ajua() {
        return Util.ConvertUnsignedBinary4(this.data, 1464);
    }

    public long smf2ajub() {
        return Util.ConvertUnsignedBinary4(this.data, 1468);
    }

    public static SysplexLruStatisticsAboveBar create(byte[] Data2, int offset, int length) {
        return new SysplexLruStatisticsAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2ajna(0, 4),
        smf2ajne(40, 8),
        smf2ajnf(48, 8),
        smf2ajn7(60, 4),
        smf2ajng(64, 4),
        smf2ajnh(68, 4),
        smf2ajni(72, 4),
        smf2ajnj(76, 4),
        smf2ajnk(80, 4),
        smf2ajnl(84, 4),
        smf2ajnm(88, 4),
        smf2ajnn(92, 4),
        smf2ajno(96, 4),
        smf2ajnp(100, 4),
        smf2ajnq(104, 4),
        smf2ajnr(108, 4),
        smf2ajns(112, 4),
        smf2ajnt(116, 4),
        smf2ajnu(120, 4),
        smf2ajnv(124, 4),
        smf2ajnw(128, 4),
        smf2ajnx(132, 4),
        smf2ajny(136, 4),
        smf2ajnz(140, 4),
        smf2ajoa(144, 4),
        smf2ajob(148, 4),
        smf2ajoc(152, 4),
        smf2ajod(156, 4),
        smf2ajoe(160, 512),
        smf2ajri(672, 512),
        smf2ajon(1184, 4),
        smf2ajoo(1188, 4),
        smf2ajop(1192, 4),
        smf2ajoq(1196, 4),
        smf2ajor(1200, 4),
        smf2ajos(1204, 4),
        smf2ajot(1208, 4),
        smf2ajov(1216, 4),
        smf2ajow(1220, 4),
        smf2ajox(1224, 4),
        smf2ajoy(1228, 4),
        smf2ajoz(1232, 4),
        smf2ajra(1236, 4),
        smf2ajrb(1240, 4),
        smf2ajrc(1244, 4),
        smf2ajre(1256, 64),
        smf2ajrg(1320, 64),
        smf2ajta(1384, 4),
        smf2ajtb(1388, 4),
        smf2ajtc(1392, 4),
        smf2ajtd(1396, 4),
        smf2ajte(1400, 4),
        smf2ajtf(1404, 4),
        smf2ajtg(1408, 4),
        smf2ajth(1412, 4),
        smf2ajti(1416, 4),
        smf2ajtj(1420, 4),
        smf2ajtk(1424, 4),
        smf2ajtl(1428, 4),
        smf2ajtm(1432, 4),
        smf2ajtn(1436, 4),
        smf2ajto(1440, 4),
        smf2ajtp(1444, 4),
        smf2ajtq(1448, 4),
        smf2ajtr(1452, 4),
        smf2ajts(1456, 4),
        smf2ajtt(1460, 4),
        smf2ajua(1464, 4),
        smf2ajub(1468, 4);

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

