/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpol;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class GpmpSettings
extends SmfData {
    public static final int SVPOLEAY = 128;
    public static final int SVPOLALS = 64;
    public static final int SVPOLALC = 32;

    private GpmpSettings(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int svpolefl() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean svpoleay() {
        return Util.ConvertFlag(this.data, this.svpolefl(), 128);
    }

    public boolean svpolals() {
        return Util.ConvertFlag(this.data, this.svpolefl(), 64);
    }

    public boolean svpolalc() {
        return Util.ConvertFlag(this.data, this.svpolefl(), 32);
    }

    public static GpmpSettings create(byte[] Data2, int offset, int length) {
        return new GpmpSettings(Data2, offset, length);
    }

    static enum Field {
        svpolefl(0, 1);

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

