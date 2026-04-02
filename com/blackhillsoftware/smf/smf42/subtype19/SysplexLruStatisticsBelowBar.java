/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexAverageBufferPoolCountsBelowBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexAverageBuffersBelowBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexTotalBufferPoolCountsBelowBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexTotalBuffersBelowBar;
import java.math.BigInteger;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public final class SysplexLruStatisticsBelowBar
extends SmfData {
    private List<SysplexAverageBufferPoolCountsBelowBar> m_smf42joe = new ArrayList<SysplexAverageBufferPoolCountsBelowBar>(16);
    private List<SysplexTotalBufferPoolCountsBelowBar> m_smf42jri = null;
    private List<SysplexAverageBuffersBelowBar> m_smf42jre = null;
    private List<SysplexTotalBuffersBelowBar> m_smf42jrg = null;

    private SysplexLruStatisticsBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
        int entryLength;
        int i;
        for (i = 0; i < 16; ++i) {
            entryLength = 32;
            this.m_smf42joe.add(SysplexAverageBufferPoolCountsBelowBar.create(Data2, Field.smf42joe.offset + i * entryLength, entryLength));
        }
        this.m_smf42jri = new ArrayList<SysplexTotalBufferPoolCountsBelowBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 32;
            this.m_smf42jri.add(SysplexTotalBufferPoolCountsBelowBar.create(Data2, Field.smf42jri.offset + i * entryLength, entryLength));
        }
        this.m_smf42jre = new ArrayList<SysplexAverageBuffersBelowBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 4;
            this.m_smf42jre.add(SysplexAverageBuffersBelowBar.create(Data2, Field.smf42jre.offset + i * entryLength, entryLength));
        }
        this.m_smf42jrg = new ArrayList<SysplexTotalBuffersBelowBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 4;
            this.m_smf42jrg.add(SysplexTotalBuffersBelowBar.create(Data2, Field.smf42jrg.offset + i * entryLength, entryLength));
        }
    }

    public Duration smf42jna() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42jnaSeconds() {
        return Util.ToSeconds(this.smf42jna());
    }

    public long smf42jnaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration smf42jne() {
        return Util.Binary8MSSeconds(this.data, 40);
    }

    public double smf42jneSeconds() {
        return Util.ToSeconds(this.smf42jne());
    }

    public BigInteger smf42jneRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public Duration smf42jnf() {
        return Util.Binary8MSSeconds(this.data, 48);
    }

    public double smf42jnfSeconds() {
        return Util.ToSeconds(this.smf42jnf());
    }

    public BigInteger smf42jnfRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf42jn7() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf42jng() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf42jnh() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf42jni() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf42jnj() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf42jnk() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf42jnl() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf42jnm() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf42jnn() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf42jno() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf42jnp() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf42jnq() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42jnr() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf42jns() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf42jnt() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf42jnu() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42jnv() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42jnw() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42jnx() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42jny() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42jnz() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf42joa() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf42job() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf42joc() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42jod() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public List<SysplexAverageBufferPoolCountsBelowBar> smf42joe() {
        return this.m_smf42joe;
    }

    public List<SysplexTotalBufferPoolCountsBelowBar> smf42jri() {
        return this.m_smf42jri;
    }

    public long smf42jon() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf42joo() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf42jop() {
        return Util.ConvertUnsignedBinary4(this.data, 1192);
    }

    public long smf42joq() {
        return Util.ConvertUnsignedBinary4(this.data, 1196);
    }

    public long smf42jor() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf42jos() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf42jot() {
        return Util.ConvertUnsignedBinary4(this.data, 1208);
    }

    public long smf42jov() {
        return Util.ConvertUnsignedBinary4(this.data, 1216);
    }

    public long smf42jow() {
        return Util.ConvertUnsignedBinary4(this.data, 1220);
    }

    public long smf42jox() {
        return Util.ConvertUnsignedBinary4(this.data, 1224);
    }

    public long smf42joy() {
        return Util.ConvertUnsignedBinary4(this.data, 1228);
    }

    public long smf42joz() {
        return Util.ConvertUnsignedBinary4(this.data, 1232);
    }

    public long smf42jra() {
        return Util.ConvertUnsignedBinary4(this.data, 1236);
    }

    public long smf42jrb() {
        return Util.ConvertUnsignedBinary4(this.data, 1240);
    }

    public long smf42jrc() {
        return Util.ConvertUnsignedBinary4(this.data, 1244);
    }

    public List<SysplexAverageBuffersBelowBar> smf42jre() {
        return this.m_smf42jre;
    }

    public List<SysplexTotalBuffersBelowBar> smf42jrg() {
        return this.m_smf42jrg;
    }

    public long smf42jta() {
        return Util.ConvertUnsignedBinary4(this.data, 1384);
    }

    public long smf42jtb() {
        return Util.ConvertUnsignedBinary4(this.data, 1388);
    }

    public long smf42jtc() {
        return Util.ConvertUnsignedBinary4(this.data, 1392);
    }

    public long smf42jtd() {
        return Util.ConvertUnsignedBinary4(this.data, 1396);
    }

    public long smf42jte() {
        return Util.ConvertUnsignedBinary4(this.data, 1400);
    }

    public long smf42jtf() {
        return Util.ConvertUnsignedBinary4(this.data, 1404);
    }

    public long smf42jtg() {
        return Util.ConvertUnsignedBinary4(this.data, 1408);
    }

    public long smf42jth() {
        return Util.ConvertUnsignedBinary4(this.data, 1412);
    }

    public long smf42jti() {
        return Util.ConvertUnsignedBinary4(this.data, 1416);
    }

    public long smf42jtj() {
        return Util.ConvertUnsignedBinary4(this.data, 1420);
    }

    public long smf42jtk() {
        return Util.ConvertUnsignedBinary4(this.data, 1424);
    }

    public long smf42jtl() {
        return Util.ConvertUnsignedBinary4(this.data, 1428);
    }

    public long smf42jtm() {
        return Util.ConvertUnsignedBinary4(this.data, 1432);
    }

    public long smf42jtn() {
        return Util.ConvertUnsignedBinary4(this.data, 1436);
    }

    public long smf42jto() {
        return Util.ConvertUnsignedBinary4(this.data, 1440);
    }

    public long smf42jtp() {
        return Util.ConvertUnsignedBinary4(this.data, 1444);
    }

    public long smf42jtq() {
        return Util.ConvertUnsignedBinary4(this.data, 1448);
    }

    public long smf42jtr() {
        return Util.ConvertUnsignedBinary4(this.data, 1452);
    }

    public long smf42jts() {
        return Util.ConvertUnsignedBinary4(this.data, 1456);
    }

    public long smf42jtt() {
        return Util.ConvertUnsignedBinary4(this.data, 1460);
    }

    public long smf42jua() {
        return Util.ConvertUnsignedBinary4(this.data, 1464);
    }

    public long smf42jub() {
        return Util.ConvertUnsignedBinary4(this.data, 1468);
    }

    public static SysplexLruStatisticsBelowBar create(byte[] Data2, int offset, int length) {
        return new SysplexLruStatisticsBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42jna(0, 4),
        smf42jne(40, 8),
        smf42jnf(48, 8),
        smf42jn7(60, 4),
        smf42jng(64, 4),
        smf42jnh(68, 4),
        smf42jni(72, 4),
        smf42jnj(76, 4),
        smf42jnk(80, 4),
        smf42jnl(84, 4),
        smf42jnm(88, 4),
        smf42jnn(92, 4),
        smf42jno(96, 4),
        smf42jnp(100, 4),
        smf42jnq(104, 4),
        smf42jnr(108, 4),
        smf42jns(112, 4),
        smf42jnt(116, 4),
        smf42jnu(120, 4),
        smf42jnv(124, 4),
        smf42jnw(128, 4),
        smf42jnx(132, 4),
        smf42jny(136, 4),
        smf42jnz(140, 4),
        smf42joa(144, 4),
        smf42job(148, 4),
        smf42joc(152, 4),
        smf42jod(156, 4),
        smf42joe(160, 512),
        smf42jri(672, 512),
        smf42jon(1184, 4),
        smf42joo(1188, 4),
        smf42jop(1192, 4),
        smf42joq(1196, 4),
        smf42jor(1200, 4),
        smf42jos(1204, 4),
        smf42jot(1208, 4),
        smf42jov(1216, 4),
        smf42jow(1220, 4),
        smf42jox(1224, 4),
        smf42joy(1228, 4),
        smf42joz(1232, 4),
        smf42jra(1236, 4),
        smf42jrb(1240, 4),
        smf42jrc(1244, 4),
        smf42jre(1256, 64),
        smf42jrg(1320, 64),
        smf42jta(1384, 4),
        smf42jtb(1388, 4),
        smf42jtc(1392, 4),
        smf42jtd(1396, 4),
        smf42jte(1400, 4),
        smf42jtf(1404, 4),
        smf42jtg(1408, 4),
        smf42jth(1412, 4),
        smf42jti(1416, 4),
        smf42jtj(1420, 4),
        smf42jtk(1424, 4),
        smf42jtl(1428, 4),
        smf42jtm(1432, 4),
        smf42jtn(1436, 4),
        smf42jto(1440, 4),
        smf42jtp(1444, 4),
        smf42jtq(1448, 4),
        smf42jtr(1452, 4),
        smf42jts(1456, 4),
        smf42jtt(1460, 4),
        smf42jua(1464, 4),
        smf42jub(1468, 4);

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

