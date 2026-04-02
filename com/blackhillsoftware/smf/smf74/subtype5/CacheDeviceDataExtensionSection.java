/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CacheDeviceDataExtensionSection
extends SmfData {
    private CacheDeviceDataExtensionSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r745xdvn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r745xscs() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public String r745xcnt() {
        return Util.ConvertEbcdic(this.data, 4, 84);
    }

    public Duration r745xrsv() {
        return Util.Binary4MS(this.data, 4);
    }

    public double r745xrsvSeconds() {
        return Util.ToSeconds(this.r745xrsv());
    }

    public long r745xrsvRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public double r745xctc() {
        return Util.ConvertShortFPHex(this.data, 8);
    }

    public double r745xctr() {
        return Util.ConvertShortFPHex(this.data, 12);
    }

    public double r745xvrd() {
        return Util.ConvertShortFPHex(this.data, 16);
    }

    public double r745xvrh() {
        return Util.ConvertShortFPHex(this.data, 20);
    }

    public double r745xvwr() {
        return Util.ConvertShortFPHex(this.data, 24);
    }

    public double r745xvwh() {
        return Util.ConvertShortFPHex(this.data, 28);
    }

    public double r745xsrr() {
        return Util.ConvertShortFPHex(this.data, 32);
    }

    public double r745xfrd() {
        return Util.ConvertShortFPHex(this.data, 36);
    }

    public double r745xwcc() {
        return Util.ConvertShortFPHex(this.data, 40);
    }

    public double r745xprc() {
        return Util.ConvertShortFPHex(this.data, 44);
    }

    public double r745xct1() {
        return Util.ConvertShortFPHex(this.data, 48);
    }

    public double r745xct2() {
        return Util.ConvertShortFPHex(this.data, 52);
    }

    public double r745xct3() {
        return Util.ConvertShortFPHex(this.data, 56);
    }

    public double r745xct4() {
        return Util.ConvertShortFPHex(this.data, 60);
    }

    public double r745xct5() {
        return Util.ConvertShortFPHex(this.data, 64);
    }

    public double r745xct6() {
        return Util.ConvertShortFPHex(this.data, 68);
    }

    public double r745xct7() {
        return Util.ConvertShortFPHex(this.data, 72);
    }

    public double r745xct8() {
        return Util.ConvertShortFPHex(this.data, 76);
    }

    public double r745xct9() {
        return Util.ConvertShortFPHex(this.data, 80);
    }

    public double r745xcta() {
        return Util.ConvertShortFPHex(this.data, 84);
    }

    public static CacheDeviceDataExtensionSection create(byte[] Data2, int offset, int length) {
        return new CacheDeviceDataExtensionSection(Data2, offset, length);
    }

    static enum Field {
        r745xdvn(0, 2),
        r745xscs(2, 1),
        r745xcnt(4, 84),
        r745xrsv(4, 4),
        r745xctc(8, 4),
        r745xctr(12, 4),
        r745xvrd(16, 4),
        r745xvrh(20, 4),
        r745xvwr(24, 4),
        r745xvwh(28, 4),
        r745xsrr(32, 4),
        r745xfrd(36, 4),
        r745xwcc(40, 4),
        r745xprc(44, 4),
        r745xct1(48, 4),
        r745xct2(52, 4),
        r745xct3(56, 4),
        r745xct4(60, 4),
        r745xct5(64, 4),
        r745xct6(68, 4),
        r745xct7(72, 4),
        r745xct8(76, 4),
        r745xct9(80, 4),
        r745xcta(84, 4);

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

