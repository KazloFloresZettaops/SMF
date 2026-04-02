/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class StorageClassSummary
extends SmfData {
    public static final int SMF4201B_LEN = 48;

    private StorageClassSummary(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42pnl() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf42pnn() {
        if (this.data.length >= 2 + this.smf42pnl()) {
            return Util.ConvertEbcdic(this.data, 2, this.smf42pnl());
        }
        return null;
    }

    public long smf42srt() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf42srh() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf42sdt() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long smf42sdh() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public static StorageClassSummary create(byte[] Data2, int offset, int length) {
        return new StorageClassSummary(Data2, offset, length);
    }

    static enum Field {
        smf42pnl(0, 2),
        smf42pnn(2, 0),
        smf42srt(32, 4),
        smf42srh(36, 4),
        smf42sdt(40, 4),
        smf42sdh(44, 4);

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

