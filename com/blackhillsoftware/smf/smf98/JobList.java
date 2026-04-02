/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class JobList
extends SmfData {
    private JobList(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int asid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String jobName() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public byte[] activityArea() {
        if (this.data.length >= 10) {
            byte[] result = new byte[this.data.length - Field.activityArea.offset];
            System.arraycopy(this.data, 10, result, 0, this.data.length - Field.activityArea.offset);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(10) + " Data length: " + Integer.toString(1));
    }

    public static JobList create(byte[] Data2, int offset, int length) {
        return new JobList(Data2, offset, length);
    }

    static enum Field {
        asid(0, 2),
        jobName(2, 8),
        activityArea(10, 1);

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

