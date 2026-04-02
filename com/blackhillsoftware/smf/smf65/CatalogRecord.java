/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf65;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class CatalogRecord
extends SmfData {
    private CatalogRecord(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf65crl() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    static int smf65crl(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, offset);
    }

    public byte[] data() {
        return this.getBytes(Field.smf65crl.length(), this.data.length - Field.smf65crl.length());
    }

    public static CatalogRecord create(byte[] Data2, int offset, int length) {
        return new CatalogRecord(Data2, offset, length);
    }

    static enum Field {
        smf65crl(0, 2);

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

