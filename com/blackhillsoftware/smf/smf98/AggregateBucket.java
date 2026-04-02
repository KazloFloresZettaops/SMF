/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.JobPriority;
import com.blackhillsoftware.smf.smf98.JobSize;
import com.blackhillsoftware.smf.smf98.ProcessorClass;

public final class AggregateBucket
extends SmfData {
    private AggregateBucket(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ProcessorClass cpuType() {
        return ProcessorClass.from(this.cpuTypeRawValue());
    }

    public int cpuTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public JobPriority jobPriority() {
        return JobPriority.from(this.jobPriorityRawValue());
    }

    public int jobPriorityRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public JobSize jobSize() {
        return JobSize.from(this.jobSizeRawValue());
    }

    public int jobSizeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int customJobSize() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int eaContributors() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public byte[] eaData() {
        if (this.data.length >= 8) {
            byte[] result = new byte[this.data.length - Field.eaData.offset];
            System.arraycopy(this.data, 8, result, 0, this.data.length - Field.eaData.offset);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(8) + " Data length: " + Integer.toString(1));
    }

    public static AggregateBucket create(byte[] Data2, int offset, int length) {
        return new AggregateBucket(Data2, offset, length);
    }

    static enum Field {
        cpuType(0, 2),
        jobPriority(2, 2),
        jobSize(4, 2),
        customJobSize(4, 2),
        eaContributors(6, 2),
        eaData(8, 1);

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

