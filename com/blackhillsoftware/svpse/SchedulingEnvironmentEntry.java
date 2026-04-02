/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpse;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SchedulingEnvironmentEntry
extends SmfData {
    private SchedulingEnvironmentEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String svpseSeSchenvName() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public String svpseSeDescription() {
        return Util.ConvertEbcdic(this.data, 16, 32);
    }

    public static SchedulingEnvironmentEntry create(byte[] Data2, int offset, int length) {
        return new SchedulingEnvironmentEntry(Data2, offset, length);
    }

    static enum Field {
        svpseSeSchenvName(0, 16),
        svpseSeDescription(16, 32);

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

