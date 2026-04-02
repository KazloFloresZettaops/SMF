/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf88;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class EventsSection
extends SmfData {
    private EventsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf88eds() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf88eri() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf88erc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf88esf() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf88ett() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf88etf() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf88eo() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf88efs() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smf88edo() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf88eaf() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf88lbl() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public static EventsSection create(byte[] Data2, int offset, int length) {
        return new EventsSection(Data2, offset, length);
    }

    static enum Field {
        smf88eds(0, 4),
        smf88eri(4, 4),
        smf88erc(8, 4),
        smf88esf(12, 4),
        smf88ett(16, 4),
        smf88etf(20, 4),
        smf88eo(24, 4),
        smf88efs(28, 4),
        smf88edo(32, 4),
        smf88eaf(36, 4),
        smf88lbl(40, 4);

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

