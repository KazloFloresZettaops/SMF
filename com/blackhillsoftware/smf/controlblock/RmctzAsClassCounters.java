/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.controlblock;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

final class RmctzAsClassCounters
extends SmfData {
    private RmctzAsClassCounters(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long rmctzStcCount() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long rmctzOmvsCount() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long rmctzAschCount() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long rmctzBtchCount() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long rmctzTsoCount() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static RmctzAsClassCounters create(byte[] Data2, int offset, int length) {
        return new RmctzAsClassCounters(Data2, offset, length);
    }

    static enum Field {
        rmctzStcCount(0, 4),
        rmctzOmvsCount(4, 4),
        rmctzAschCount(8, 4),
        rmctzBtchCount(12, 4),
        rmctzTsoCount(16, 4);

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

