/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf41;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class Header
extends SmfData {
    private Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    Header(byte[] Data2) {
        super(Data2);
    }

    public int smf41len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf41seg() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int smf41flg() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int smf41rty() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public LocalTime smf41tme() {
        return Util.Binary4x100STime(this.data, 6);
    }

    public long smf41tmeRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 6);
    }

    public LocalDate smf41dte() {
        return Util.SMFDate(this.data, 10);
    }

    public int smf41dteRawValue() {
        return Util.ConvertPacked4(this.data, 10);
    }

    public String smf41sid() {
        return Util.ConvertEbcdic(this.data, 14, 4);
    }

    public String smf41ssi() {
        return Util.ConvertEbcdic(this.data, 18, 4);
    }

    public int smf41sty() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int smf41trp() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int smf41xxx() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public int smf41opd() {
        return Util.ConvertSignedBinary4(this.data, 28);
    }

    public int smf41lpd() {
        return Util.ConvertUnsignedBinary2(this.data, 32);
    }

    public int smf41npd() {
        return Util.ConvertUnsignedBinary2(this.data, 34);
    }

    public int smf41od1() {
        return Util.ConvertSignedBinary4(this.data, 36);
    }

    public int smf41ld1() {
        return Util.ConvertUnsignedBinary2(this.data, 40);
    }

    public int smf41nd1() {
        return Util.ConvertUnsignedBinary2(this.data, 42);
    }

    public int smf41od2() {
        return Util.ConvertSignedBinary4(this.data, 44);
    }

    public int smf41ld2() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public int smf41nd2() {
        return Util.ConvertUnsignedBinary2(this.data, 50);
    }

    public int smf41od3() {
        return Util.ConvertSignedBinary4(this.data, 52);
    }

    public int smf41ld3() {
        return Util.ConvertUnsignedBinary2(this.data, 56);
    }

    public int smf41nd3() {
        return Util.ConvertUnsignedBinary2(this.data, 58);
    }

    public int smf41od4() {
        return Util.ConvertSignedBinary4(this.data, 60);
    }

    public int smf41ld4() {
        return Util.ConvertUnsignedBinary2(this.data, 64);
    }

    public int smf41nd4() {
        return Util.ConvertUnsignedBinary2(this.data, 66);
    }

    public static Header create(byte[] Data2, int offset, int length) {
        return new Header(Data2, offset, length);
    }

    static enum Field {
        smf41len(0, 2),
        smf41seg(2, 2),
        smf41flg(4, 1),
        smf41rty(5, 1),
        smf41tme(6, 4),
        smf41dte(10, 4),
        smf41sid(14, 4),
        smf41ssi(18, 4),
        smf41sty(22, 2),
        smf41trp(24, 2),
        smf41xxx(26, 2),
        smf41opd(28, 4),
        smf41lpd(32, 2),
        smf41npd(34, 2),
        smf41od1(36, 4),
        smf41ld1(40, 2),
        smf41nd1(42, 2),
        smf41od2(44, 4),
        smf41ld2(48, 2),
        smf41nd2(50, 2),
        smf41od3(52, 4),
        smf41ld3(56, 2),
        smf41nd3(58, 2),
        smf41od4(60, 4),
        smf41ld4(64, 2),
        smf41nd4(66, 2);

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

