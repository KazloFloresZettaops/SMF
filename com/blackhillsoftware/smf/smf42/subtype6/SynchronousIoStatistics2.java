/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SynchronousIoStatistics2
extends SmfData {
    private SynchronousIoStatistics2(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long s42sntwr() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long s42sntwo() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long s42sntws() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long s42sntwb() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long s42sntwm() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42sntwp() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42sntwe() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42sntwi() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42sntwc() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42sntwd() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42sntwa() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42sntwk() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42sntwv() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s42sntwl() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s42sntwt() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s42sntwn() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s42sntwg() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s42sntwy() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s42sntwu() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s42sntwf() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s42sntwq() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s42sntwz() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long s42sntww() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long s42sntwx() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long s42sntwh() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long s42sntdr() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long s42sntdx() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long s42sntwj() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public static SynchronousIoStatistics2 create(byte[] Data2, int offset, int length) {
        return new SynchronousIoStatistics2(Data2, offset, length);
    }

    static enum Field {
        s42sntwr(0, 4),
        s42sntwo(4, 4),
        s42sntws(8, 4),
        s42sntwb(12, 4),
        s42sntwm(16, 4),
        s42sntwp(20, 4),
        s42sntwe(24, 4),
        s42sntwi(28, 4),
        s42sntwc(32, 4),
        s42sntwd(36, 4),
        s42sntwa(40, 4),
        s42sntwk(44, 4),
        s42sntwv(48, 4),
        s42sntwl(52, 4),
        s42sntwt(56, 4),
        s42sntwn(60, 4),
        s42sntwg(64, 4),
        s42sntwy(68, 4),
        s42sntwu(72, 4),
        s42sntwf(76, 4),
        s42sntwq(80, 4),
        s42sntwz(84, 4),
        s42sntww(88, 4),
        s42sntwx(92, 4),
        s42sntwh(96, 4),
        s42sntdr(100, 4),
        s42sntdx(104, 4),
        s42sntwj(108, 4);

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

