/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qifa
extends SmfData {
    public static final int QIFAEND = 64;

    private Qifa(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public Duration qifaaiet() {
        return Util.Binary8StckInterval(this.data, 0);
    }

    public double qifaaietSeconds() {
        return Util.ToSeconds(this.qifaaiet());
    }

    public long qifaaietRawValue() {
        return Util.ConvertSignedBinary8(this.data, 0);
    }

    public Duration qifaaitt() {
        return Util.Binary8StckInterval(this.data, 8);
    }

    public double qifaaittSeconds() {
        return Util.ToSeconds(this.qifaaitt());
    }

    public long qifaaittRawValue() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public Duration qifaambt() {
        return Util.Binary8StckInterval(this.data, 16);
    }

    public double qifaambtSeconds() {
        return Util.ToSeconds(this.qifaambt());
    }

    public long qifaambtRawValue() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public Duration qifaamlt() {
        return Util.Binary8StckInterval(this.data, 24);
    }

    public double qifaamltSeconds() {
        return Util.ToSeconds(this.qifaamlt());
    }

    public long qifaamltRawValue() {
        return Util.ConvertSignedBinary8(this.data, 24);
    }

    public long qifaanif() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qifaanlr() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qifaanrc() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qifaanrr() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qifaandr() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qifaandd() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qifaanmb() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qifaantb() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public static Qifa create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qifa(Data2, offset, length, parent);
    }

    static enum Field {
        qifaaiet(0, 8),
        qifaaitt(8, 8),
        qifaambt(16, 8),
        qifaamlt(24, 8),
        qifaanif(32, 4),
        qifaanlr(36, 4),
        qifaanrc(40, 4),
        qifaanrr(44, 4),
        qifaandr(48, 4),
        qifaandd(52, 4),
        qifaanmb(56, 4),
        qifaantb(60, 4);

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

