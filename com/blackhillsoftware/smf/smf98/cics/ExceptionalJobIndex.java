/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.cics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.JobPriority;
import com.blackhillsoftware.smf.smf98.JobSize;
import com.blackhillsoftware.smf.smf98.ProcessorClass;
import com.blackhillsoftware.smf.smf98.cics.ExceptionalJob;
import java.util.List;

public final class ExceptionalJobIndex
extends SmfData {
    private List<ExceptionalJob> jobs;

    private ExceptionalJobIndex(byte[] Data2, int offset, int length, List<ExceptionalJob> jobs) {
        super(Data2, offset, length);
        this.jobs = jobs;
    }

    public ProcessorClass cpuType() {
        return ProcessorClass.from(this.cpuTypeRawValue());
    }

    public int cpuTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public JobPriority priorityBucket() {
        return JobPriority.from(this.priorityBucketRawValue());
    }

    public int priorityBucketRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public JobSize jobsizeBucket() {
        return JobSize.from(this.jobsizeBucketRawValue());
    }

    public int jobsizeBucketRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int topTransJobid() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public ExceptionalJob topTransJob() {
        return this.jobs.get(this.topTransJobid() - 1);
    }

    public int topAvgResptimeJobid() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public ExceptionalJob topAvgResptimeJob() {
        return this.jobs.get(this.topAvgResptimeJobid() - 1);
    }

    public int topAvgCputimeJobid() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public ExceptionalJob topAvgCputimeJob() {
        return this.jobs.get(this.topAvgCputimeJobid() - 1);
    }

    public int topTotTimeJobid() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public ExceptionalJob topTotTimeJob() {
        return this.jobs.get(this.topTotTimeJobid() - 1);
    }

    public static ExceptionalJobIndex create(byte[] Data2, int offset, int length, List<ExceptionalJob> jobs) {
        return new ExceptionalJobIndex(Data2, offset, length, jobs);
    }

    static enum Field {
        cpuType(0, 2),
        priorityBucket(2, 2),
        jobsizeBucket(4, 2),
        topTransJobid(6, 2),
        topAvgResptimeJobid(8, 2),
        topAvgCputimeJobid(10, 2),
        topTotTimeJobid(12, 2);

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

