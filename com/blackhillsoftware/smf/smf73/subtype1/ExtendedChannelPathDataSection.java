/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf73.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ExtendedChannelPathDataSection
extends SmfData {
    private ExtendedChannelPathDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf73ecp() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public double smf73eoc() {
        return Util.ConvertShortFPHex(this.data, 4);
    }

    public double smf73eod() {
        return Util.ConvertShortFPHex(this.data, 8);
    }

    public double smf73eos() {
        return Util.ConvertLongFPHex(this.data, 12);
    }

    public double smf73etc() {
        return Util.ConvertShortFPHex(this.data, 20);
    }

    public double smf73etd() {
        return Util.ConvertShortFPHex(this.data, 24);
    }

    public double smf73ets() {
        return Util.ConvertLongFPHex(this.data, 28);
    }

    public static ExtendedChannelPathDataSection create(byte[] Data2, int offset, int length) {
        return new ExtendedChannelPathDataSection(Data2, offset, length);
    }

    static enum Field {
        smf73ecp(0, 1),
        smf73eoc(4, 4),
        smf73eod(8, 4),
        smf73eos(12, 8),
        smf73etc(20, 4),
        smf73etd(24, 4),
        smf73ets(28, 8);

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

