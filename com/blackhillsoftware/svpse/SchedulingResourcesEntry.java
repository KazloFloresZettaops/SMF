/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpse;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SchedulingResourcesEntry
extends SmfData {
    public static final int SVPSE_ID = -488253470;

    private SchedulingResourcesEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String svpseReResourceName() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public String svpseReDescription() {
        return Util.ConvertEbcdic(this.data, 16, 32);
    }

    public static SchedulingResourcesEntry create(byte[] Data2, int offset, int length) {
        return new SchedulingResourcesEntry(Data2, offset, length);
    }

    static enum Field {
        svpseReResourceName(0, 16),
        svpseReDescription(16, 32);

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

