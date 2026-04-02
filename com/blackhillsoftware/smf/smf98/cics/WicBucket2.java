/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.cics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.JobPriority;
import com.blackhillsoftware.smf.smf98.JobSize;
import com.blackhillsoftware.smf.smf98.ProcessorClass;
import java.time.Duration;

public final class WicBucket2
extends SmfData {
    private WicBucket2(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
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

    public int actJobs() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public Duration actTotTimeTod() {
        return Util.Binary8StckInterval(this.data, 8);
    }

    public double actTotTimeTodSeconds() {
        return Util.ToSeconds(this.actTotTimeTod());
    }

    public long actTotTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public static WicBucket2 create(byte[] Data2, int offset, int length) {
        return new WicBucket2(Data2, offset, length);
    }

    static enum Field {
        cpuType(0, 2),
        priorityBucket(2, 2),
        jobsizeBucket(4, 2),
        actJobs(6, 2),
        actTotTimeTod(8, 8);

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

