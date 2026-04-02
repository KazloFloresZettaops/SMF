/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SynchronousIoStatistics3
extends SmfData {
    private SynchronousIoStatistics3(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42sndwh() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int s42sndwj() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int s42sndwn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public long s42sndwt() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long s42sndwo() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long s42sndws() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42sndwb() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42sndwm() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42sndwp() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42sndwe() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42sndwi() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42sndwc() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42sndwd() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42sndwu() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s42sndwk() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s42sndwv() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s42sndwx() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public static SynchronousIoStatistics3 create(byte[] Data2, int offset, int length) {
        return new SynchronousIoStatistics3(Data2, offset, length);
    }

    static enum Field {
        s42sndwh(2, 2),
        s42sndwj(5, 1),
        s42sndwn(6, 2),
        s42sndwt(8, 4),
        s42sndwo(12, 4),
        s42sndws(16, 4),
        s42sndwb(20, 4),
        s42sndwm(24, 4),
        s42sndwp(28, 4),
        s42sndwe(32, 4),
        s42sndwi(36, 4),
        s42sndwc(40, 4),
        s42sndwd(44, 4),
        s42sndwu(48, 4),
        s42sndwk(52, 4),
        s42sndwv(56, 4),
        s42sndwx(60, 4);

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

