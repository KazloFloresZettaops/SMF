/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf64;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ExtentInformationSection
extends SmfData {
    static final int EXTENTINFORMATIONLENGTH = 26;

    private ExtentInformationSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf64fcc() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf64tcc() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public String smf64vsn() {
        return Util.ConvertEbcdic(this.data, 8, 6);
    }

    public int smf64cuu() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf64ind() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public long smf64uty() {
        return Util.ConvertUnsignedBinary4(this.data, 18);
    }

    public static ExtentInformationSection create(byte[] Data2, int offset, int length) {
        return new ExtentInformationSection(Data2, offset, length);
    }

    static enum Field {
        smf64fcc(0, 4),
        smf64tcc(4, 4),
        smf64vsn(8, 6),
        smf64cuu(14, 2),
        smf64ind(16, 2),
        smf64uty(18, 4);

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

