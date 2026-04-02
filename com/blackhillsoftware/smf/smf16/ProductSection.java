/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf16;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ProductSection
extends SmfData {
    public static final int ICEPEND = 16;

    private ProductSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String icerecv() {
        return Util.ConvertEbcdic(this.data, 0, 2);
    }

    public String iceprdct() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public String icerelnm() {
        return Util.ConvertEbcdic(this.data, 10, 4);
    }

    public static ProductSection create(byte[] Data2, int offset, int length) {
        return new ProductSection(Data2, offset, length);
    }

    static enum Field {
        icerecv(0, 2),
        iceprdct(2, 8),
        icerelnm(10, 4);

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

