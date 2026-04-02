/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.ims;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.JobPriority;
import com.blackhillsoftware.smf.smf98.JobSize;
import com.blackhillsoftware.smf.smf98.ProcessorClass;
import java.time.Duration;

public final class AggregateCpu
extends SmfData {
    private AggregateCpu(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ProcessorClass cpu() {
        return ProcessorClass.from(this.cpuRawValue());
    }

    public int cpuRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public JobPriority prty() {
        return JobPriority.from(this.prtyRawValue());
    }

    public int prtyRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public JobSize size() {
        return JobSize.from(this.sizeRawValue());
    }

    public int sizeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int rgnCt() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public Duration cpuTm() {
        return Util.Binary8StckInterval(this.data, 8);
    }

    public double cpuTmSeconds() {
        return Util.ToSeconds(this.cpuTm());
    }

    public long cpuTmRawValue() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public static AggregateCpu create(byte[] Data2, int offset, int length) {
        return new AggregateCpu(Data2, offset, length);
    }

    static enum Field {
        cpu(0, 2),
        prty(2, 2),
        size(4, 2),
        rgnCt(6, 2),
        cpuTm(8, 8);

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

