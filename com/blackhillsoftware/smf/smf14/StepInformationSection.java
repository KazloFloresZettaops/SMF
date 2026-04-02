/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf14;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class StepInformationSection
extends SmfData {
    private StepInformationSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf14spn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf14pgn() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smfjobid() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smfplxid() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public static StepInformationSection create(byte[] Data2, int offset, int length) {
        return new StepInformationSection(Data2, offset, length);
    }

    static enum Field {
        smf14spn(0, 8),
        smf14pgn(8, 8),
        smfjobid(16, 8),
        smfplxid(24, 8);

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

