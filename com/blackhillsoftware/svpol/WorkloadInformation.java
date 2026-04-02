/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpol;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class WorkloadInformation
extends SmfData {
    public static final int SVPOLWEW = 128;

    private WorkloadInformation(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String svpolwnm() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String svpolwde() {
        return Util.ConvertEbcdic(this.data, 8, 32);
    }

    public String svpolwen() {
        return Util.ConvertEbcdic(this.data, 40, 64);
    }

    public int svpolwfl() {
        return Util.ConvertUnsignedBinary1(this.data, 104);
    }

    public boolean svpolwew() {
        return Util.ConvertFlag(this.data, this.svpolwfl(), 128);
    }

    public static WorkloadInformation create(byte[] Data2, int offset, int length) {
        return new WorkloadInformation(Data2, offset, length);
    }

    static enum Field {
        svpolwnm(0, 8),
        svpolwde(8, 32),
        svpolwen(40, 64),
        svpolwfl(104, 1);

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

