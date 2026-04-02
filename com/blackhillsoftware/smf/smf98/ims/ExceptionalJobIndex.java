/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.ims;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.JobPriority;
import com.blackhillsoftware.smf.smf98.JobSize;
import com.blackhillsoftware.smf.smf98.ProcessorClass;
import com.blackhillsoftware.smf.smf98.ims.ExceptionalJob;
import java.util.List;

public final class ExceptionalJobIndex
extends SmfData {
    private List<ExceptionalJob> jobs;

    private ExceptionalJobIndex(byte[] Data2, int offset, int length, List<ExceptionalJob> jobs) {
        super(Data2, offset, length);
        this.jobs = jobs;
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

    public int tct() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public ExceptionalJob tctJob() {
        return this.jobs.get(this.tct() - 1);
    }

    public int apt() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public ExceptionalJob aptJob() {
        return this.jobs.get(this.apt() - 1);
    }

    public int aet() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public ExceptionalJob aetJob() {
        return this.jobs.get(this.aet() - 1);
    }

    public int tcp() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public ExceptionalJob tcpJob() {
        return this.jobs.get(this.tcp() - 1);
    }

    public static ExceptionalJobIndex create(byte[] Data2, int offset, int length, List<ExceptionalJob> jobs) {
        return new ExceptionalJobIndex(Data2, offset, length, jobs);
    }

    static enum Field {
        cpu(0, 2),
        prty(2, 2),
        size(4, 2),
        tct(6, 2),
        apt(8, 2),
        aet(10, 2),
        tcp(12, 2);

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

