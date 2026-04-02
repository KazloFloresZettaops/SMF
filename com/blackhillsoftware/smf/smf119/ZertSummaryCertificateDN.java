/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.zert.DnType;

public final class ZertSummaryCertificateDN
extends SmfData {
    private ZertSummaryCertificateDN(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf119ssDnLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    static int smf119ssDnLen(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, Field.smf119ssDnLen.offset + offset);
    }

    public DnType smf119ssDnType() {
        int value = Util.ConvertUnsignedBinary2(this.data, 2);
        return DnType.from(value);
    }

    public int smf119ssDnTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String smf119ssDn() {
        if (this.data.length >= 4 + this.smf119ssDnLen() - 4) {
            return Util.ConvertEbcdic(this.data, 4, this.smf119ssDnLen() - 4);
        }
        return null;
    }

    public static ZertSummaryCertificateDN create(byte[] Data2, int offset, int length) {
        return new ZertSummaryCertificateDN(Data2, offset, length);
    }

    static enum Field {
        smf119ssDnLen(0, 2),
        smf119ssDnType(2, 2),
        smf119ssDn(4, 0);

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

