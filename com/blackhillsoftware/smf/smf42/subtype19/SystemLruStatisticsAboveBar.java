/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype19.SystemAverageBufferPoolCountsAboveBar;
import com.blackhillsoftware.smf.smf42.subtype19.SystemCalculatedMbAboveBar;
import java.math.BigInteger;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public final class SystemLruStatisticsAboveBar
extends SmfData {
    private List<SystemAverageBufferPoolCountsAboveBar> m_smf2ajpy = new ArrayList<SystemAverageBufferPoolCountsAboveBar>(16);
    private List<SystemCalculatedMbAboveBar> m_smf2ajqo = null;

    private SystemLruStatisticsAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
        int entryLength;
        int i;
        for (i = 0; i < 16; ++i) {
            entryLength = 32;
            this.m_smf2ajpy.add(SystemAverageBufferPoolCountsAboveBar.create(Data2, Field.smf2ajpy.offset + i * entryLength, entryLength));
        }
        this.m_smf2ajqo = new ArrayList<SystemCalculatedMbAboveBar>(16);
        for (i = 0; i < 16; ++i) {
            entryLength = 4;
            this.m_smf2ajqo.add(SystemCalculatedMbAboveBar.create(Data2, Field.smf2ajqo.offset + i * entryLength, entryLength));
        }
    }

    public Duration smf2ajpa() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf2ajpaSeconds() {
        return Util.ToSeconds(this.smf2ajpa());
    }

    public long smf2ajpaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf2ajpb() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public Duration smf2ajpe() {
        return Util.Binary8MSSeconds(this.data, 40);
    }

    public double smf2ajpeSeconds() {
        return Util.ToSeconds(this.smf2ajpe());
    }

    public BigInteger smf2ajpeRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public Duration smf2ajpf() {
        return Util.Binary8MSSeconds(this.data, 48);
    }

    public double smf2ajpfSeconds() {
        return Util.ToSeconds(this.smf2ajpf());
    }

    public BigInteger smf2ajpfRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf2ajp6() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf2ajpg() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf2ajph() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf2ajpi() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf2ajp2() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf2ajpj() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf2ajpk() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf2ajpl() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf2ajpm() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf2ajpn() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf2ajpo() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf2ajpp() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf2ajpq() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf2ajpr() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf2ajps() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf2ajpt() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf2ajpu() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf2ajpv() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf2ajpw() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf2ajpx() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public List<SystemAverageBufferPoolCountsAboveBar> smf42jpy() {
        return this.m_smf2ajpy;
    }

    public long smf2ajqg() {
        return Util.ConvertUnsignedBinary8(this.data, 696);
    }

    public BigInteger smf2ajqgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 696);
    }

    public long smf2ajqh() {
        return Util.ConvertUnsignedBinary8(this.data, 704);
    }

    public BigInteger smf2ajqhAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 704);
    }

    public long smf2ajqi() {
        return Util.ConvertUnsignedBinary8(this.data, 712);
    }

    public BigInteger smf2ajqiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 712);
    }

    public long smf2ajqj() {
        return Util.ConvertUnsignedBinary8(this.data, 720);
    }

    public BigInteger smf2ajqjAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 720);
    }

    public long smf2ajqk() {
        return Util.ConvertUnsignedBinary8(this.data, 728);
    }

    public BigInteger smf2ajqkAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public long smf2ajql() {
        return Util.ConvertUnsignedBinary8(this.data, 736);
    }

    public BigInteger smf2ajqlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 736);
    }

    public long smf2ajqm() {
        return Util.ConvertUnsignedBinary8(this.data, 744);
    }

    public BigInteger smf2ajqmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 744);
    }

    public long smf2ajqn() {
        return Util.ConvertUnsignedBinary8(this.data, 752);
    }

    public BigInteger smf2ajqnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 752);
    }

    public long smf2ajq2() {
        return Util.ConvertUnsignedBinary4(this.data, 760);
    }

    public List<SystemCalculatedMbAboveBar> smf2ajqo() {
        return this.m_smf2ajqo;
    }

    public long smf2ajsa() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf2ajsb() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf2ajsc() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf2ajsd() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf2ajse() {
        return Util.ConvertUnsignedBinary4(this.data, 848);
    }

    public long smf2ajsf() {
        return Util.ConvertUnsignedBinary4(this.data, 852);
    }

    public long smf2ajsg() {
        return Util.ConvertUnsignedBinary4(this.data, 856);
    }

    public long smf2ajsh() {
        return Util.ConvertUnsignedBinary4(this.data, 860);
    }

    public long smf2ajsi() {
        return Util.ConvertUnsignedBinary4(this.data, 864);
    }

    public long smf2ajsj() {
        return Util.ConvertUnsignedBinary4(this.data, 868);
    }

    public long smf2ajsk() {
        return Util.ConvertUnsignedBinary4(this.data, 872);
    }

    public long smf2ajsl() {
        return Util.ConvertUnsignedBinary4(this.data, 876);
    }

    public long smf2ajsm() {
        return Util.ConvertUnsignedBinary4(this.data, 880);
    }

    public long smf2ajsn() {
        return Util.ConvertUnsignedBinary4(this.data, 884);
    }

    public long smf2ajso() {
        return Util.ConvertUnsignedBinary4(this.data, 888);
    }

    public long smf2ajsp() {
        return Util.ConvertUnsignedBinary4(this.data, 892);
    }

    public long smf2ajuc() {
        return Util.ConvertUnsignedBinary4(this.data, 896);
    }

    public long smf2ajud() {
        return Util.ConvertUnsignedBinary4(this.data, 900);
    }

    public long smf2ajue() {
        return Util.ConvertUnsignedBinary4(this.data, 904);
    }

    public long smf2ajuf() {
        return Util.ConvertUnsignedBinary4(this.data, 908);
    }

    public long smf2ajug() {
        return Util.ConvertUnsignedBinary4(this.data, 912);
    }

    public static SystemLruStatisticsAboveBar create(byte[] Data2, int offset, int length) {
        return new SystemLruStatisticsAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2ajpa(0, 4),
        smf2ajpb(16, 8),
        smf2ajpe(40, 8),
        smf2ajpf(48, 8),
        smf2ajp6(68, 4),
        smf2ajpg(72, 4),
        smf2ajph(76, 4),
        smf2ajpi(80, 4),
        smf2ajp2(84, 4),
        smf2ajpj(88, 4),
        smf2ajpk(92, 4),
        smf2ajpl(96, 4),
        smf2ajpm(100, 4),
        smf2ajpn(104, 4),
        smf2ajpo(120, 4),
        smf2ajpp(124, 4),
        smf2ajpq(128, 4),
        smf2ajpr(132, 4),
        smf2ajps(136, 4),
        smf2ajpt(152, 4),
        smf2ajpu(156, 4),
        smf2ajpv(160, 4),
        smf2ajpw(164, 4),
        smf2ajpx(168, 4),
        smf2ajpy(184, 512),
        smf2ajqg(696, 8),
        smf2ajqh(704, 8),
        smf2ajqi(712, 8),
        smf2ajqj(720, 8),
        smf2ajqk(728, 8),
        smf2ajql(736, 8),
        smf2ajqm(744, 8),
        smf2ajqn(752, 8),
        smf2ajq2(760, 4),
        smf2ajqo(768, 64),
        smf2ajsa(832, 4),
        smf2ajsb(836, 4),
        smf2ajsc(840, 4),
        smf2ajsd(844, 4),
        smf2ajse(848, 4),
        smf2ajsf(852, 4),
        smf2ajsg(856, 4),
        smf2ajsh(860, 4),
        smf2ajsi(864, 4),
        smf2ajsj(868, 4),
        smf2ajsk(872, 4),
        smf2ajsl(876, 4),
        smf2ajsm(880, 4),
        smf2ajsn(884, 4),
        smf2ajso(888, 4),
        smf2ajsp(892, 4),
        smf2ajuc(896, 4),
        smf2ajud(900, 4),
        smf2ajue(904, 4),
        smf2ajuf(908, 4),
        smf2ajug(912, 4);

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

