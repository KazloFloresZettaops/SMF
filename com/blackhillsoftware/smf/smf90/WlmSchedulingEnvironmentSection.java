/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class WlmSchedulingEnvironmentSection
extends SmfData {
    private WlmSchedulingEnvironmentSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf9032s() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf9032n() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public long smf9032i() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public byte[] smf9032a() {
        if (this.data.length >= 17) {
            int schedulingDataLength = this.data.length - Field.smf9032a.offset;
            byte[] result = new byte[schedulingDataLength];
            System.arraycopy(this.data, 16, result, 0, schedulingDataLength);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(16) + " Data length: " + Integer.toString(1));
    }

    public static WlmSchedulingEnvironmentSection create(byte[] Data2, int offset, int length) {
        return new WlmSchedulingEnvironmentSection(Data2, offset, length);
    }

    static enum Field {
        smf9032s(0, 4),
        smf9032n(4, 4),
        smf9032i(8, 8),
        smf9032a(16, 1);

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

