/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class CfCacheDataSection
extends SmfData {
    private CfCacheDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public double r744crhc() {
        return Util.ConvertLongFPHex(this.data, 0);
    }

    public double r744crmd() {
        return Util.ConvertLongFPHex(this.data, 8);
    }

    public double r744crma() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r744crmn() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public double r744crmt() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public double r744cwh0() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public double r744cwh1() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public double r744cwmn() {
        return Util.ConvertLongFPHex(this.data, 56);
    }

    public double r744cwmi() {
        return Util.ConvertLongFPHex(this.data, 64);
    }

    public double r744cwmt() {
        return Util.ConvertLongFPHex(this.data, 72);
    }

    public double r744cder() {
        return Util.ConvertLongFPHex(this.data, 80);
    }

    public double r744cdtr() {
        return Util.ConvertLongFPHex(this.data, 88);
    }

    public double r744cxdr() {
        return Util.ConvertLongFPHex(this.data, 96);
    }

    public double r744cxfw() {
        return Util.ConvertLongFPHex(this.data, 104);
    }

    public double r744cxni() {
        return Util.ConvertLongFPHex(this.data, 112);
    }

    public double r744cxci() {
        return Util.ConvertLongFPHex(this.data, 120);
    }

    public double r744ccoc() {
        return Util.ConvertLongFPHex(this.data, 128);
    }

    public double r744crsm() {
        return Util.ConvertLongFPHex(this.data, 136);
    }

    public double r744ctsf() {
        return Util.ConvertLongFPHex(this.data, 144);
    }

    public long r744cdec() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long r744cdac() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long r744ctcc() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long r744cdta() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public double r744crlc() {
        return Util.ConvertLongFPHex(this.data, 168);
    }

    public double r744cprl() {
        return Util.ConvertLongFPHex(this.data, 176);
    }

    public double r744cxrl() {
        return Util.ConvertLongFPHex(this.data, 184);
    }

    public double r744cwuc() {
        return Util.ConvertLongFPHex(this.data, 192);
    }

    public static CfCacheDataSection create(byte[] Data2, int offset, int length) {
        return new CfCacheDataSection(Data2, offset, length);
    }

    static enum Field {
        r744crhc(0, 8),
        r744crmd(8, 8),
        r744crma(16, 8),
        r744crmn(24, 8),
        r744crmt(32, 8),
        r744cwh0(40, 8),
        r744cwh1(48, 8),
        r744cwmn(56, 8),
        r744cwmi(64, 8),
        r744cwmt(72, 8),
        r744cder(80, 8),
        r744cdtr(88, 8),
        r744cxdr(96, 8),
        r744cxfw(104, 8),
        r744cxni(112, 8),
        r744cxci(120, 8),
        r744ccoc(128, 8),
        r744crsm(136, 8),
        r744ctsf(144, 8),
        r744cdec(152, 4),
        r744cdac(156, 4),
        r744ctcc(160, 4),
        r744cdta(164, 4),
        r744crlc(168, 8),
        r744cprl(176, 8),
        r744cxrl(184, 8),
        r744cwuc(192, 8);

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

