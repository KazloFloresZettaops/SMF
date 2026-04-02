/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype8;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class SynchronousIoLinkStatisticsSection
extends SmfData {
    public static final int R748SBYT = 128;
    public static final int R748STIM = 64;

    private SynchronousIoLinkStatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r748siid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r748styp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int r748sspd() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public int r748swdh() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int r748sste() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int r748sflg() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public boolean r748sbyt() {
        return Util.ConvertFlag(this.data, this.r748sflg(), 128);
    }

    public boolean r748stim() {
        return Util.ConvertFlag(this.data, this.r748sflg(), 64);
    }

    public double r748scbr() {
        return Util.ConvertLongFPHex(this.data, 8);
    }

    public double r748scro() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r748scrs() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public Duration r748scrt() {
        return Util.LongFpHex_MS(this.data, 32);
    }

    public double r748scrtSeconds() {
        return Util.ToSeconds(this.r748scrt());
    }

    public double r748scrtRawValue() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public double r748scbw() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public double r748scwo() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public double r748scws() {
        return Util.ConvertLongFPHex(this.data, 56);
    }

    public Duration r748scwt() {
        return Util.LongFpHex_MS(this.data, 64);
    }

    public double r748scwtSeconds() {
        return Util.ToSeconds(this.r748scwt());
    }

    public double r748scwtRawValue() {
        return Util.ConvertLongFPHex(this.data, 64);
    }

    public double r748snbw() {
        return Util.ConvertLongFPHex(this.data, 72);
    }

    public double r748snwo() {
        return Util.ConvertLongFPHex(this.data, 80);
    }

    public double r748snws() {
        return Util.ConvertLongFPHex(this.data, 88);
    }

    public Duration r748snwt() {
        return Util.LongFpHex_MS(this.data, 96);
    }

    public double r748snwtSeconds() {
        return Util.ToSeconds(this.r748snwt());
    }

    public double r748snwtRawValue() {
        return Util.ConvertLongFPHex(this.data, 96);
    }

    public static SynchronousIoLinkStatisticsSection create(byte[] Data2, int offset, int length) {
        return new SynchronousIoLinkStatisticsSection(Data2, offset, length);
    }

    static enum Field {
        r748siid(0, 2),
        r748styp(2, 1),
        r748sspd(3, 1),
        r748swdh(4, 1),
        r748sste(5, 1),
        r748sflg(6, 1),
        r748scbr(8, 8),
        r748scro(16, 8),
        r748scrs(24, 8),
        r748scrt(32, 8),
        r748scbw(40, 8),
        r748scwo(48, 8),
        r748scws(56, 8),
        r748scwt(64, 8),
        r748snbw(72, 8),
        r748snwo(80, 8),
        r748snws(88, 8),
        r748snwt(96, 8);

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

