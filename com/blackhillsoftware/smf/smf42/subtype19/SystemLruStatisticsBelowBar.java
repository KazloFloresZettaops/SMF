/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype19.SystemAverageBufferPoolCountsBelowBar;
import com.blackhillsoftware.smf.smf42.subtype19.SystemCalculatedMbBelowBar;
import java.math.BigInteger;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public final class SystemLruStatisticsBelowBar
extends SmfData {
    private List<SystemAverageBufferPoolCountsBelowBar> m_smf42jpy = new ArrayList<SystemAverageBufferPoolCountsBelowBar>(16);
    private List<SystemCalculatedMbBelowBar> m_smf42jqo = null;

    private SystemLruStatisticsBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
        int entryLength;
        int i;
        for (i = 0; i < 16; ++i) {
            entryLength = 32;
            this.m_smf42jpy.add(SystemAverageBufferPoolCountsBelowBar.create(Data2, Field.smf42jpy.offset + i * entryLength, entryLength));
        }
        this.m_smf42jqo = new ArrayList<SystemCalculatedMbBelowBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 4;
            this.m_smf42jqo.add(SystemCalculatedMbBelowBar.create(Data2, Field.smf42jqo.offset + i * entryLength, entryLength));
        }
    }

    public Duration smf42jpa() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42jpaSeconds() {
        return Util.ToSeconds(this.smf42jpa());
    }

    public long smf42jpaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42jpb() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public Duration smf42jpe() {
        return Util.Binary8MSSeconds(this.data, 40);
    }

    public double smf42jpeSeconds() {
        return Util.ToSeconds(this.smf42jpe());
    }

    public BigInteger smf42jpeRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public Duration smf42jpf() {
        return Util.Binary8MSSeconds(this.data, 48);
    }

    public double smf42jpfSeconds() {
        return Util.ToSeconds(this.smf42jpf());
    }

    public BigInteger smf42jpfRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf42jp6() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf42jpg() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf42jph() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf42jpi() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf42jp2() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf42jpj() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf42jpk() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf42jpl() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf42jpm() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf42jpn() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42jpo() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42jpp() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42jpq() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42jpr() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42jps() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42jpt() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42jpu() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42jpv() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42jpw() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42jpx() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public List<SystemAverageBufferPoolCountsBelowBar> smf42jpy() {
        return this.m_smf42jpy;
    }

    public long smf42jqg() {
        return Util.ConvertUnsignedBinary4(this.data, 696);
    }

    public long smf42jqh() {
        return Util.ConvertUnsignedBinary4(this.data, 700);
    }

    public long smf42jqi() {
        return Util.ConvertUnsignedBinary4(this.data, 704);
    }

    public long smf42jqj() {
        return Util.ConvertUnsignedBinary4(this.data, 708);
    }

    public long smf42jqk() {
        return Util.ConvertUnsignedBinary4(this.data, 712);
    }

    public long smf42jql() {
        return Util.ConvertUnsignedBinary4(this.data, 716);
    }

    public long smf42jqm() {
        return Util.ConvertUnsignedBinary4(this.data, 720);
    }

    public long smf42jqn() {
        return Util.ConvertUnsignedBinary4(this.data, 724);
    }

    public long smf42jq2() {
        return Util.ConvertUnsignedBinary4(this.data, 728);
    }

    public List<SystemCalculatedMbBelowBar> smf42jqo() {
        return this.m_smf42jqo;
    }

    public long smf42jsa() {
        return Util.ConvertUnsignedBinary4(this.data, 800);
    }

    public long smf42jsb() {
        return Util.ConvertUnsignedBinary4(this.data, 804);
    }

    public long smf42jsc() {
        return Util.ConvertUnsignedBinary4(this.data, 808);
    }

    public long smf42jsd() {
        return Util.ConvertUnsignedBinary4(this.data, 812);
    }

    public long smf42jse() {
        return Util.ConvertUnsignedBinary4(this.data, 816);
    }

    public long smf42jsf() {
        return Util.ConvertUnsignedBinary4(this.data, 820);
    }

    public long smf42jsg() {
        return Util.ConvertUnsignedBinary4(this.data, 824);
    }

    public long smf42jsh() {
        return Util.ConvertUnsignedBinary4(this.data, 828);
    }

    public long smf42jsi() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf42jsj() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf42jsk() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf42jsl() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf42jsm() {
        return Util.ConvertUnsignedBinary4(this.data, 848);
    }

    public long smf42jsn() {
        return Util.ConvertUnsignedBinary4(this.data, 852);
    }

    public long smf42jso() {
        return Util.ConvertUnsignedBinary4(this.data, 856);
    }

    public long smf42jsp() {
        return Util.ConvertUnsignedBinary4(this.data, 860);
    }

    public long smf42juc() {
        return Util.ConvertUnsignedBinary4(this.data, 864);
    }

    public long smf42jud() {
        return Util.ConvertUnsignedBinary4(this.data, 868);
    }

    public long smf42jue() {
        return Util.ConvertUnsignedBinary4(this.data, 872);
    }

    public long smf42juf() {
        return Util.ConvertUnsignedBinary4(this.data, 876);
    }

    public long smf42jug() {
        return Util.ConvertUnsignedBinary4(this.data, 880);
    }

    public static SystemLruStatisticsBelowBar create(byte[] Data2, int offset, int length) {
        return new SystemLruStatisticsBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42jpa(0, 4),
        smf42jpb(16, 8),
        smf42jpe(40, 8),
        smf42jpf(48, 8),
        smf42jp6(68, 4),
        smf42jpg(72, 4),
        smf42jph(76, 4),
        smf42jpi(80, 4),
        smf42jp2(84, 4),
        smf42jpj(88, 4),
        smf42jpk(92, 4),
        smf42jpl(96, 4),
        smf42jpm(100, 4),
        smf42jpn(104, 4),
        smf42jpo(120, 4),
        smf42jpp(124, 4),
        smf42jpq(128, 4),
        smf42jpr(132, 4),
        smf42jps(136, 4),
        smf42jpt(152, 4),
        smf42jpu(156, 4),
        smf42jpv(160, 4),
        smf42jpw(164, 4),
        smf42jpx(168, 4),
        smf42jpy(184, 512),
        smf42jqg(696, 4),
        smf42jqh(700, 4),
        smf42jqi(704, 4),
        smf42jqj(708, 4),
        smf42jqk(712, 4),
        smf42jql(716, 4),
        smf42jqm(720, 4),
        smf42jqn(724, 4),
        smf42jq2(728, 4),
        smf42jqo(736, 64),
        smf42jsa(800, 4),
        smf42jsb(804, 4),
        smf42jsc(808, 4),
        smf42jsd(812, 4),
        smf42jse(816, 4),
        smf42jsf(820, 4),
        smf42jsg(824, 4),
        smf42jsh(828, 4),
        smf42jsi(832, 4),
        smf42jsj(836, 4),
        smf42jsk(840, 4),
        smf42jsl(844, 4),
        smf42jsm(848, 4),
        smf42jsn(852, 4),
        smf42jso(856, 4),
        smf42jsp(860, 4),
        smf42juc(864, 4),
        smf42jud(868, 4),
        smf42jue(872, 4),
        smf42juf(876, 4),
        smf42jug(880, 4);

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

