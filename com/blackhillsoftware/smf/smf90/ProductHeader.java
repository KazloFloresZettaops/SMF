/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ProductHeader
extends SmfData {
    public static final int SMF90LPR = 12;

    private ProductHeader(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf90tid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf90rvn() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String smf90pnm() {
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public static ProductHeader create(byte[] Data2, int offset, int length) {
        return new ProductHeader(Data2, offset, length);
    }

    static enum Field {
        smf90tid(0, 2),
        smf90rvn(2, 2),
        smf90pnm(4, 8);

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

