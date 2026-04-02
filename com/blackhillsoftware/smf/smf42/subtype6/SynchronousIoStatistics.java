/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class SynchronousIoStatistics
extends SmfData {
    private SynchronousIoStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long s42snerd() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long s42snerh() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long s42snewr() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long s42snrdt() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long s42snros() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42snwtt() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42snwos() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42snseq() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42sncnd() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42snhts() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42snwcn() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42snwhi() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42snrms() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s42snwms() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public Duration s42snmxr() {
        return Util.Binary4US(this.data, 56);
    }

    public double s42snmxrSeconds() {
        return Util.ToSeconds(this.s42snmxr());
    }

    public long s42snmxrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public Duration s42snmxw() {
        return Util.Binary4US(this.data, 60);
    }

    public double s42snmxwSeconds() {
        return Util.ToSeconds(this.s42snmxw());
    }

    public long s42snmxwRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public Duration s42snrdu() {
        return Util.Binary4US(this.data, 64);
    }

    public double s42snrduSeconds() {
        return Util.ToSeconds(this.s42snrdu());
    }

    public long s42snrduRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public Duration s42snwtu() {
        return Util.Binary4US(this.data, 68);
    }

    public double s42snwtuSeconds() {
        return Util.ToSeconds(this.s42snwtu());
    }

    public long s42snwtuRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s42snconc() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s42snctr() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s42sncok() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public static SynchronousIoStatistics create(byte[] Data2, int offset, int length) {
        return new SynchronousIoStatistics(Data2, offset, length);
    }

    static enum Field {
        s42snerd(0, 4),
        s42snerh(4, 4),
        s42snewr(8, 4),
        s42snrdt(12, 4),
        s42snros(16, 4),
        s42snwtt(20, 4),
        s42snwos(24, 4),
        s42snseq(28, 4),
        s42sncnd(32, 4),
        s42snhts(36, 4),
        s42snwcn(40, 4),
        s42snwhi(44, 4),
        s42snrms(48, 4),
        s42snwms(52, 4),
        s42snmxr(56, 4),
        s42snmxw(60, 4),
        s42snrdu(64, 4),
        s42snwtu(68, 4),
        s42snconc(72, 4),
        s42snctr(76, 4),
        s42sncok(80, 4);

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

