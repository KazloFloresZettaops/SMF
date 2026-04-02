/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class NonImpactPrintingSection
extends SmfData {
    public static final int SMF6BTS = 128;
    public static final int SMF6OPJ = 64;
    public static final int SMF6CSP = 32;

    private NonImpactPrintingSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf6ln2() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf6cps() {
        return Util.ConvertEbcdic(this.data, 2, 1);
    }

    public String smf6chr() {
        return Util.ConvertEbcdic(this.data, 10, 4);
    }

    public String smf6mid() {
        return Util.ConvertEbcdic(this.data, 26, 4);
    }

    public String smf6fli() {
        return Util.ConvertEbcdic(this.data, 30, 4);
    }

    public int smf6flc() {
        return Util.ConvertUnsignedBinary1(this.data, 34);
    }

    public int smf6bid() {
        return Util.ConvertUnsignedBinary1(this.data, 35);
    }

    public boolean smf6bts() {
        return Util.ConvertFlag(this.data, this.smf6bid(), 128);
    }

    public boolean smf6opj() {
        return Util.ConvertFlag(this.data, this.smf6bid(), 64);
    }

    public boolean smf6csp() {
        return Util.ConvertFlag(this.data, this.smf6bid(), 32);
    }

    public static NonImpactPrintingSection create(byte[] Data2, int offset, int length) {
        return new NonImpactPrintingSection(Data2, offset, length);
    }

    static enum Field {
        smf6ln2(0, 2),
        smf6cps(2, 8),
        smf6chr(10, 16),
        smf6mid(26, 4),
        smf6fli(30, 4),
        smf6flc(34, 1),
        smf6bid(35, 1);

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

