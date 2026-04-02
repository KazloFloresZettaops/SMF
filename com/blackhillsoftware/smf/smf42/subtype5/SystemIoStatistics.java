/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class SystemIoStatistics
extends SmfData {
    private SystemIoStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long s42vsion() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration s42vsior() {
        return Util.Binary4US(this.data, 4);
    }

    public double s42vsiorSeconds() {
        return Util.ToSeconds(this.s42vsior());
    }

    public long s42vsiorRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration s42vsioc() {
        return Util.Binary4US(this.data, 8);
    }

    public double s42vsiocSeconds() {
        return Util.ToSeconds(this.s42vsioc());
    }

    public long s42vsiocRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42vsiop() {
        return Util.Binary4US(this.data, 12);
    }

    public double s42vsiopSeconds() {
        return Util.ToSeconds(this.s42vsiop());
    }

    public long s42vsiopRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42vsiod() {
        return Util.Binary4US(this.data, 16);
    }

    public double s42vsiodSeconds() {
        return Util.ToSeconds(this.s42vsiod());
    }

    public long s42vsiodRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public Duration s42vsioq() {
        return Util.Binary4US(this.data, 20);
    }

    public double s42vsioqSeconds() {
        return Util.ToSeconds(this.s42vsioq());
    }

    public long s42vsioqRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public Duration s42vsdao() {
        return Util.Binary4US(this.data, 24);
    }

    public double s42vsdaoSeconds() {
        return Util.ToSeconds(this.s42vsdao());
    }

    public long s42vsdaoRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public Duration s42vsdbt() {
        return Util.Binary4US(this.data, 28);
    }

    public double s42vsdbtSeconds() {
        return Util.ToSeconds(this.s42vsdbt());
    }

    public long s42vsdbtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public Duration s42vsicr() {
        return Util.Binary4US(this.data, 32);
    }

    public double s42vsicrSeconds() {
        return Util.ToSeconds(this.s42vsicr());
    }

    public long s42vsicrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public static SystemIoStatistics create(byte[] Data2, int offset, int length) {
        return new SystemIoStatistics(Data2, offset, length);
    }

    static enum Field {
        s42vsion(0, 4),
        s42vsior(4, 4),
        s42vsioc(8, 4),
        s42vsiop(12, 4),
        s42vsiod(16, 4),
        s42vsioq(20, 4),
        s42vsdao(24, 4),
        s42vsdbt(28, 4),
        s42vsicr(32, 4);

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

