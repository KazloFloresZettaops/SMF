/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.controlblock;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

final class RmctzRmfCpuSamplingEntry
extends SmfData {
    private RmctzRmfCpuSamplingEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long rmctzRmfCpUsingSamples() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long rmctzRmfZcbpUsingSamples() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long rmctzRmfIfaUsingSamples() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long rmctzRmfSupUsingSamples() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long rmctzRmfCpDelaySamples() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long rmctzRmfZcbpDelaySamples() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long rmctzRmfIfaDelaySamples() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long rmctzRmfSupDelaySamples() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static RmctzRmfCpuSamplingEntry create(byte[] Data2, int offset, int length) {
        return new RmctzRmfCpuSamplingEntry(Data2, offset, length);
    }

    static enum Field {
        rmctzRmfCpUsingSamples(0, 4),
        rmctzRmfZcbpUsingSamples(4, 4),
        rmctzRmfIfaUsingSamples(4, 4),
        rmctzRmfSupUsingSamples(8, 4),
        rmctzRmfCpDelaySamples(12, 4),
        rmctzRmfZcbpDelaySamples(16, 4),
        rmctzRmfIfaDelaySamples(16, 4),
        rmctzRmfSupDelaySamples(20, 4);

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

