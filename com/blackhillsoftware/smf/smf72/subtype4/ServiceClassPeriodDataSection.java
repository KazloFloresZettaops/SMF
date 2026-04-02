/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;
import java.time.LocalDateTime;

public final class ServiceClassPeriodDataSection
extends SmfData {
    private ServiceClassPeriodDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r724pnam() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public LocalDateTime r724ptm() {
        return Util.Binary8xStckLocalTime(this.data, 8);
    }

    public BigInteger r724ptmRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public String r724lcnm() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public int r724perNum() {
        return Util.ConvertUnsignedBinary1(this.data, 24);
    }

    public long r724user() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long r724actv() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long r724acts() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long r724idls() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long r724page() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r724swap() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r724outr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long r724pgin() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long r724divs() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long r724lssa() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long r724pssa() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long r724upro() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long r724udev() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long r724dpro() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long r724ddev() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long r724dsto() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long r724djes() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long r724dhsm() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long r724dxcf() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long r724denq() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long r724dmnt() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long r724dmsg() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long r724unkn() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long r724vald() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long r724lsct() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long r724esct() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long r724psct() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public double r724actf() {
        return Util.ConvertLongFPHex(this.data, 136);
    }

    public double r724idle() {
        return Util.ConvertLongFPHex(this.data, 144);
    }

    public double r724slot() {
        return Util.ConvertLongFPHex(this.data, 152);
    }

    public double r724div() {
        return Util.ConvertLongFPHex(this.data, 160);
    }

    public double r724fix() {
        return Util.ConvertLongFPHex(this.data, 168);
    }

    public double r724lscf() {
        return Util.ConvertLongFPHex(this.data, 176);
    }

    public double r724lsef() {
        return Util.ConvertLongFPHex(this.data, 184);
    }

    public double r724psef() {
        return Util.ConvertLongFPHex(this.data, 192);
    }

    public Duration r724vect() {
        return Util.LongFpHex_US(this.data, 200);
    }

    public double r724vectSeconds() {
        return Util.ToSeconds(this.r724vect());
    }

    public double r724vectRawValue() {
        return Util.ConvertLongFPHex(this.data, 200);
    }

    public Duration r724et() {
        return Util.LongFpHex_US(this.data, 208);
    }

    public double r724etSeconds() {
        return Util.ToSeconds(this.r724et());
    }

    public double r724etRawValue() {
        return Util.ConvertLongFPHex(this.data, 208);
    }

    public Duration r724qt() {
        return Util.LongFpHex_US(this.data, 216);
    }

    public double r724qtSeconds() {
        return Util.ToSeconds(this.r724qt());
    }

    public double r724qtRawValue() {
        return Util.ConvertLongFPHex(this.data, 216);
    }

    public double r724end() {
        return Util.ConvertLongFPHex(this.data, 224);
    }

    public double r724tsv() {
        return Util.ConvertLongFPHex(this.data, 232);
    }

    public double r724vin() {
        return Util.ConvertLongFPHex(this.data, 240);
    }

    public double r724vlc() {
        return Util.ConvertLongFPHex(this.data, 248);
    }

    public double r724gpi() {
        return Util.ConvertLongFPHex(this.data, 256);
    }

    public Duration r724etx() {
        return Util.LongFpHex_US(this.data, 264);
    }

    public double r724etxSeconds() {
        return Util.ToSeconds(this.r724etx());
    }

    public double r724etxRawValue() {
        return Util.ConvertLongFPHex(this.data, 264);
    }

    public Duration r724qtx() {
        return Util.LongFpHex_US(this.data, 272);
    }

    public double r724qtxSeconds() {
        return Util.ToSeconds(this.r724qtx());
    }

    public double r724qtxRawValue() {
        return Util.ConvertLongFPHex(this.data, 272);
    }

    public static ServiceClassPeriodDataSection create(byte[] Data2, int offset, int length) {
        return new ServiceClassPeriodDataSection(Data2, offset, length);
    }

    static enum Field {
        r724pnam(0, 8),
        r724ptm(8, 8),
        r724lcnm(16, 8),
        r724perNum(24, 1),
        r724user(28, 4),
        r724actv(32, 4),
        r724acts(36, 4),
        r724idls(40, 4),
        r724page(44, 4),
        r724swap(48, 4),
        r724outr(52, 4),
        r724pgin(56, 4),
        r724divs(60, 4),
        r724lssa(64, 4),
        r724pssa(68, 4),
        r724upro(72, 4),
        r724udev(76, 4),
        r724dpro(80, 4),
        r724ddev(84, 4),
        r724dsto(88, 4),
        r724djes(92, 4),
        r724dhsm(96, 4),
        r724dxcf(100, 4),
        r724denq(104, 4),
        r724dmnt(108, 4),
        r724dmsg(112, 4),
        r724unkn(116, 4),
        r724vald(120, 4),
        r724lsct(124, 4),
        r724esct(128, 4),
        r724psct(132, 4),
        r724actf(136, 8),
        r724idle(144, 8),
        r724slot(152, 8),
        r724div(160, 8),
        r724fix(168, 8),
        r724lscf(176, 8),
        r724lsef(184, 8),
        r724psef(192, 8),
        r724vect(200, 8),
        r724et(208, 8),
        r724qt(216, 8),
        r724end(224, 8),
        r724tsv(232, 8),
        r724vin(240, 8),
        r724vlc(248, 8),
        r724gpi(256, 8),
        r724etx(264, 8),
        r724qtx(272, 8);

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

