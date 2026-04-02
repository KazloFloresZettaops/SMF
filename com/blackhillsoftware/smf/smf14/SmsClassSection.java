/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf14;

import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf14.ExtendedInformationSegment;

public final class SmsClassSection
extends ExtendedInformationSegment {
    private SmsClassSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf14mcn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf14dcn() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf14scn() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public static SmsClassSection create(byte[] Data2, int offset, int length) {
        return new SmsClassSection(Data2, offset, length);
    }

    static enum Field {
        smf14mcn(0, 8),
        smf14dcn(8, 8),
        smf14scn(16, 8);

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

