/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf14;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class HiperBatchSection
extends SmfData {
    public static final int SMFHBEND = 20;

    private HiperBatchSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smfioreq() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smfchits() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smfnmwts() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smfphios() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smfcios() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static HiperBatchSection create(byte[] Data2, int offset, int length) {
        return new HiperBatchSection(Data2, offset, length);
    }

    static enum Field {
        smfioreq(0, 4),
        smfchits(4, 4),
        smfnmwts(8, 4),
        smfphios(12, 4),
        smfcios(16, 4);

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

