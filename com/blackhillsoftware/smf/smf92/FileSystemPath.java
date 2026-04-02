/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class FileSystemPath
extends SmfData {
    private FileSystemPath(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf92ppl() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    static int smf92ppl(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, offset + Field.smf92ppl.offset);
    }

    public String smf92ppn() {
        if (this.data.length >= 2 + this.smf92ppl()) {
            return Util.ConvertEbcdic(this.data, 2, this.smf92ppl());
        }
        return null;
    }

    public static FileSystemPath create(byte[] Data2, int offset, int length) {
        return new FileSystemPath(Data2, offset, length);
    }

    static enum Field {
        smf92ppl(0, 2),
        smf92ppn(2, 0);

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

