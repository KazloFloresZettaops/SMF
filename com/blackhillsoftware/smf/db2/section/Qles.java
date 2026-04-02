/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qles
extends SmfData {
    public static final int QLESEND = 168;

    private Qles(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qlid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qllen() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String qleye() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qlecreat() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qletrmst() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qletrmer() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qletrmdl() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qlenumec() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qlenumem() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qlenumic() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qlenumim() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qlestgec() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qlestgem() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qlestgic() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qlestgim() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qlelowec() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qlelowem() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qlelowic() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qlelowim() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qlestg1m() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qlelow1m() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public Duration qleused() {
        return Util.Binary8StckInterval(this.data, 80);
    }

    public double qleusedSeconds() {
        return Util.ToSeconds(this.qleused());
    }

    public long qleusedRawValue() {
        return Util.ConvertSignedBinary8(this.data, 80);
    }

    public Duration qletime() {
        return Util.Binary8StckInterval(this.data, 88);
    }

    public double qletimeSeconds() {
        return Util.ToSeconds(this.qletime());
    }

    public long qletimeRawValue() {
        return Util.ConvertSignedBinary8(this.data, 88);
    }

    public Duration qlentrdy() {
        return Util.Binary8StckInterval(this.data, 96);
    }

    public double qlentrdySeconds() {
        return Util.ToSeconds(this.qlentrdy());
    }

    public long qlentrdyRawValue() {
        return Util.ConvertSignedBinary8(this.data, 96);
    }

    public Duration qletimew() {
        return Util.Binary8StckInterval(this.data, 104);
    }

    public double qletimewSeconds() {
        return Util.ToSeconds(this.qletimew());
    }

    public long qletimewRawValue() {
        return Util.ConvertSignedBinary8(this.data, 104);
    }

    public Duration qletimei() {
        return Util.Binary8StckInterval(this.data, 112);
    }

    public double qletimeiSeconds() {
        return Util.ToSeconds(this.qletimei());
    }

    public long qletimeiRawValue() {
        return Util.ConvertSignedBinary8(this.data, 112);
    }

    public Duration qletimet() {
        return Util.Binary8StckInterval(this.data, 120);
    }

    public double qletimetSeconds() {
        return Util.ToSeconds(this.qletimet());
    }

    public long qletimetRawValue() {
        return Util.ConvertSignedBinary8(this.data, 120);
    }

    public Duration qletimem() {
        return Util.Binary8StckInterval(this.data, 128);
    }

    public double qletimemSeconds() {
        return Util.ToSeconds(this.qletimem());
    }

    public long qletimemRawValue() {
        return Util.ConvertSignedBinary8(this.data, 128);
    }

    public static Qles create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qles(Data2, offset, length, parent);
    }

    static enum Field {
        qlid(0, 2),
        qllen(2, 2),
        qleye(4, 4),
        qlecreat(8, 4),
        qletrmst(12, 4),
        qletrmer(16, 4),
        qletrmdl(20, 4),
        qlenumec(24, 4),
        qlenumem(28, 4),
        qlenumic(32, 4),
        qlenumim(36, 4),
        qlestgec(40, 4),
        qlestgem(44, 4),
        qlestgic(48, 4),
        qlestgim(52, 4),
        qlelowec(56, 4),
        qlelowem(60, 4),
        qlelowic(64, 4),
        qlelowim(68, 4),
        qlestg1m(72, 4),
        qlelow1m(76, 4),
        qleused(80, 8),
        qletime(88, 8),
        qlentrdy(96, 8),
        qletimew(104, 8),
        qletimei(112, 8),
        qletimet(120, 8),
        qletimem(128, 8);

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

