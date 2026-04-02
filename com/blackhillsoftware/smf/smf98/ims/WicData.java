/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.ims;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class WicData
extends SmfData {
    private WicData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int tripletsNum() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int tripletsLen() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int bucket1Of() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int bucket1Ln() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int bucket1On() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int bucket2Of() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int bucket2Ln() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int bucket2On() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int jobIndexOf() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int jobIndexLn() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int jobIndexOn() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public int jobOf() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int jobLn() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int jobOn() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public static WicData create(byte[] Data2, int offset, int length) {
        return new WicData(Data2, offset, length);
    }

    static enum Field {
        tripletsNum(0, 4),
        tripletsLen(4, 4),
        bucket1Of(8, 4),
        bucket1Ln(12, 2),
        bucket1On(14, 2),
        bucket2Of(16, 4),
        bucket2Ln(20, 2),
        bucket2On(22, 2),
        jobIndexOf(24, 4),
        jobIndexLn(28, 2),
        jobIndexOn(30, 2),
        jobOf(32, 4),
        jobLn(36, 2),
        jobOn(38, 2);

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

