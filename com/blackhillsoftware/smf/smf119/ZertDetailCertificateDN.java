/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.zert.DnType;

public final class ZertDetailCertificateDN
extends SmfData {
    private ZertDetailCertificateDN(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    static int smf119scDnLen(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, Field.smf119scDnLen.offset + offset);
    }

    public int smf119scDnLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public DnType smf119scDnType() {
        int value = Util.ConvertUnsignedBinary2(this.data, 2);
        return DnType.from(value);
    }

    public int smf119scDnTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String smf119scDn() {
        if (this.data.length >= 0 + this.smf119scDnLen()) {
            return Util.ConvertEbcdic(this.data, 4, -4 + this.smf119scDnLen());
        }
        return null;
    }

    public static ZertDetailCertificateDN create(byte[] Data2, int offset, int length) {
        return new ZertDetailCertificateDN(Data2, offset, length);
    }

    static enum Field {
        smf119scDnLen(0, 2),
        smf119scDnType(2, 2),
        smf119scDn(4, 0);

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

