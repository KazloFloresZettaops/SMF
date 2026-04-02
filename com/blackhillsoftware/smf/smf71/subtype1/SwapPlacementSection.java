/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf71.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SwapPlacementSection
extends SmfData {
    private SwapPlacementSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf71tot() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf71axd() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf71les() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf71lax() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf71esd() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf71mig() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static SwapPlacementSection create(byte[] Data2, int offset, int length) {
        return new SwapPlacementSection(Data2, offset, length);
    }

    static enum Field {
        smf71tot(0, 4),
        smf71axd(4, 4),
        smf71les(8, 4),
        smf71lax(12, 4),
        smf71esd(16, 4),
        smf71mig(20, 4);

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

