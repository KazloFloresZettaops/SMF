/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Qws2
extends SmfData {
    public static final int QWS20END = 16;

    private Qws2(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qws20pso() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int qws20psl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qws20psn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int qws20r1o() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int qws20r1l() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qws20r1n() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Qws2 create(byte[] Data2, int offset, int length) {
        return new Qws2(Data2, offset, length);
    }

    public static enum Field {
        qws20pso(0, 4),
        qws20psl(4, 2),
        qws20psn(6, 2),
        qws20r1o(8, 4),
        qws20r1l(12, 2),
        qws20r1n(14, 2);

        private final transient int offset;
        private final transient int length;

        private Field(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        private Field() {
            this.offset = 0;
            this.length = 0;
        }

        public int offset() {
            return this.offset;
        }

        public int length() {
            return this.length;
        }
    }
}

