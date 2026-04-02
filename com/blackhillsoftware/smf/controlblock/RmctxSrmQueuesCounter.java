/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.controlblock;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

final class RmctxSrmQueuesCounter
extends SmfData {
    private RmctxSrmQueuesCounter(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long rmctzSrmOutWaitQueueCount() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long rmctzSrmLogicalOutWaitQueueCount() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long rmctzSrmOutReadyQueueCount() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long rmctzSrmLogicalOutReadyQueueCount() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long rmctzSrmInQueueCount() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long rmctzSrmInreadyQueueCount() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static RmctxSrmQueuesCounter create(byte[] Data2, int offset, int length) {
        return new RmctxSrmQueuesCounter(Data2, offset, length);
    }

    static enum Field {
        rmctzSrmOutWaitQueueCount(0, 4),
        rmctzSrmLogicalOutWaitQueueCount(4, 4),
        rmctzSrmOutReadyQueueCount(8, 4),
        rmctzSrmLogicalOutReadyQueueCount(12, 4),
        rmctzSrmInQueueCount(16, 4),
        rmctzSrmInreadyQueueCount(20, 4);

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

