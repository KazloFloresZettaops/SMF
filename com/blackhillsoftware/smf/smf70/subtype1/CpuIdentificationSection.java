/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf70.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class CpuIdentificationSection
extends SmfData {
    private CpuIdentificationSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf70cin() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public int smf70ctn() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public long smf70can() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static CpuIdentificationSection create(byte[] Data2, int offset, int length) {
        return new CpuIdentificationSection(Data2, offset, length);
    }

    static enum Field {
        smf70cin(0, 16),
        smf70ctn(16, 2),
        smf70can(20, 4);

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

