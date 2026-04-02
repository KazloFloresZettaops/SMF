/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype8;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class EssLinkStatisticsSection
extends SmfData {
    public static final int R748LBYT = 128;
    public static final int R748LTIM = 64;

    private EssLinkStatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r748laid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r748ltyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int r748lflg() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean r748lbyt() {
        return Util.ConvertFlag(this.data, this.r748lflg(), 128);
    }

    public boolean r748ltim() {
        return Util.ConvertFlag(this.data, this.r748lflg(), 64);
    }

    public double r748lerb() {
        return Util.ConvertLongFPHex(this.data, 8);
    }

    public double r748lewb() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r748lero() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public double r748lewo() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public Duration r748lert() {
        return Util.LongFpHex_MS(this.data, 40);
    }

    public double r748lertSeconds() {
        return Util.ToSeconds(this.r748lert());
    }

    public double r748lertRawValue() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public Duration r748lewt() {
        return Util.LongFpHex_MS(this.data, 48);
    }

    public double r748lewtSeconds() {
        return Util.ToSeconds(this.r748lewt());
    }

    public double r748lewtRawValue() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public double r748lpsb() {
        return Util.ConvertLongFPHex(this.data, 56);
    }

    public double r748lprb() {
        return Util.ConvertLongFPHex(this.data, 64);
    }

    public double r748lpso() {
        return Util.ConvertLongFPHex(this.data, 72);
    }

    public double r748lpro() {
        return Util.ConvertLongFPHex(this.data, 80);
    }

    public Duration r748lpst() {
        return Util.LongFpHex_MS(this.data, 88);
    }

    public double r748lpstSeconds() {
        return Util.ToSeconds(this.r748lpst());
    }

    public double r748lpstRawValue() {
        return Util.ConvertLongFPHex(this.data, 88);
    }

    public Duration r748lprt() {
        return Util.LongFpHex_MS(this.data, 96);
    }

    public double r748lprtSeconds() {
        return Util.ToSeconds(this.r748lprt());
    }

    public double r748lprtRawValue() {
        return Util.ConvertLongFPHex(this.data, 96);
    }

    public double r748lsrb() {
        return Util.ConvertLongFPHex(this.data, 104);
    }

    public double r748lswb() {
        return Util.ConvertLongFPHex(this.data, 112);
    }

    public double r748lsro() {
        return Util.ConvertLongFPHex(this.data, 120);
    }

    public double r748lswo() {
        return Util.ConvertLongFPHex(this.data, 128);
    }

    public Duration r748lsrt() {
        return Util.LongFpHex_MS(this.data, 136);
    }

    public double r748lsrtSeconds() {
        return Util.ToSeconds(this.r748lsrt());
    }

    public double r748lsrtRawValue() {
        return Util.ConvertLongFPHex(this.data, 136);
    }

    public Duration r748lswt() {
        return Util.LongFpHex_MS(this.data, 144);
    }

    public double r748lswtSeconds() {
        return Util.ToSeconds(this.r748lswt());
    }

    public double r748lswtRawValue() {
        return Util.ConvertLongFPHex(this.data, 144);
    }

    public double r748lflf() {
        return Util.ConvertShortFPHex(this.data, 152);
    }

    public double r748lfly() {
        return Util.ConvertShortFPHex(this.data, 156);
    }

    public double r748lfls() {
        return Util.ConvertShortFPHex(this.data, 160);
    }

    public double r748lfpq() {
        return Util.ConvertShortFPHex(this.data, 164);
    }

    public double r748lfit() {
        return Util.ConvertShortFPHex(this.data, 168);
    }

    public double r748lfcr() {
        return Util.ConvertShortFPHex(this.data, 172);
    }

    public double r748lfr1() {
        return Util.ConvertShortFPHex(this.data, 176);
    }

    public double r748lfr2() {
        return Util.ConvertShortFPHex(this.data, 180);
    }

    public double r748lfif() {
        return Util.ConvertShortFPHex(this.data, 184);
    }

    public double r748lfod() {
        return Util.ConvertShortFPHex(this.data, 188);
    }

    public double r748lfoa() {
        return Util.ConvertShortFPHex(this.data, 192);
    }

    public double r748lfdf() {
        return Util.ConvertShortFPHex(this.data, 196);
    }

    public double r748lfio() {
        return Util.ConvertShortFPHex(this.data, 200);
    }

    public double r748lftc() {
        return Util.ConvertShortFPHex(this.data, 204);
    }

    public long r748lfbc() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public static EssLinkStatisticsSection create(byte[] Data2, int offset, int length) {
        return new EssLinkStatisticsSection(Data2, offset, length);
    }

    static enum Field {
        r748laid(0, 2),
        r748ltyp(2, 1),
        r748lflg(3, 1),
        r748lerb(8, 8),
        r748lewb(16, 8),
        r748lero(24, 8),
        r748lewo(32, 8),
        r748lert(40, 8),
        r748lewt(48, 8),
        r748lpsb(56, 8),
        r748lprb(64, 8),
        r748lpso(72, 8),
        r748lpro(80, 8),
        r748lpst(88, 8),
        r748lprt(96, 8),
        r748lsrb(104, 8),
        r748lswb(112, 8),
        r748lsro(120, 8),
        r748lswo(128, 8),
        r748lsrt(136, 8),
        r748lswt(144, 8),
        r748lflf(152, 4),
        r748lfly(156, 4),
        r748lfls(160, 4),
        r748lfpq(164, 4),
        r748lfit(168, 4),
        r748lfcr(172, 4),
        r748lfr1(176, 4),
        r748lfr2(180, 4),
        r748lfif(184, 4),
        r748lfod(188, 4),
        r748lfoa(192, 4),
        r748lfdf(196, 4),
        r748lfio(200, 4),
        r748lftc(204, 4),
        r748lfbc(208, 4);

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

