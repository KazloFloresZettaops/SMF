/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qw02252
extends SmfData {
    private Qw02252(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qw0225at() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qw0225db() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qw0225ce() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qw0225dw() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qw0225gw() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qw0225pf() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qw0225pl() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qw0225pt() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public static Qw02252 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw02252(Data2, offset, length, parent);
    }

    static enum Field {
        qw0225at(0, 4),
        qw0225db(4, 4),
        qw0225ce(8, 4),
        qw0225dw(12, 4),
        qw0225gw(16, 4),
        qw0225pf(20, 4),
        qw0225pl(24, 4),
        qw0225pt(28, 4);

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

