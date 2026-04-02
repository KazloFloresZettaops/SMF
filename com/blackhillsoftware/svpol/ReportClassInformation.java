/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpol;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ReportClassInformation
extends SmfData {
    public static final int SVPOLTRC = 128;

    private ReportClassInformation(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String svpolrnm() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String svpolrde() {
        return Util.ConvertEbcdic(this.data, 8, 32);
    }

    public long svpolrfl() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public boolean svpoltrc() {
        return Util.ConvertFlag(this.data, this.svpolrfl(), 128, Field.svpolrfl.length, 0);
    }

    public int svpolTrgIndex() {
        return Util.ConvertSignedBinary4(this.data, 44);
    }

    public String svpolTrgName() {
        return Util.ConvertEbcdic(this.data, 48, 8);
    }

    public static ReportClassInformation create(byte[] Data2, int offset, int length) {
        return new ReportClassInformation(Data2, offset, length);
    }

    static enum Field {
        svpolrnm(0, 8),
        svpolrde(8, 32),
        svpolrfl(40, 4),
        svpolTrgIndex(44, 4),
        svpolTrgName(48, 8);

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

