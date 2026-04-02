/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qwhu
extends SmfData {
    public static final int QWHUEND = 22;

    private Qwhu(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qwhulen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qwhutyp() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public Duration qwhucpu() {
        return Util.Binary8StckInterval(this.data, 4);
    }

    public double qwhucpuSeconds() {
        return Util.ToSeconds(this.qwhucpu());
    }

    public long qwhucpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 4);
    }

    public int qwhucnt() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public Duration qwhuse() {
        return Util.Binary8StckInterval(this.data, 14);
    }

    public double qwhuseSeconds() {
        return Util.ToSeconds(this.qwhuse());
    }

    public long qwhuseRawValue() {
        return Util.ConvertSignedBinary8(this.data, 14);
    }

    public static Qwhu create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwhu(Data2, offset, length, parent);
    }

    static enum Field {
        qwhulen(0, 2),
        qwhutyp(2, 1),
        qwhucpu(4, 8),
        qwhucnt(12, 2),
        qwhuse(14, 8);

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

