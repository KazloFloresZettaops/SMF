/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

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

    public static int smf98wicdataTripletsLen(byte[] data, int offset) {
        return Util.ConvertSignedBinary4(data, offset + 4);
    }

    public int aggBucketOf1() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int aggBucketLn1() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int aggBucketOn1() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int aggBucketOf2() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int aggBucketLn2() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int aggBucketOn2() {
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

    public int jobListOf() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int jobListLn() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int jobListOn() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public static WicData create(byte[] Data2, int offset, int length) {
        return new WicData(Data2, offset, length);
    }

    static enum Field {
        tripletsNum(0, 4),
        tripletsLen(4, 4),
        aggBucketOf1(8, 4),
        aggBucketLn1(12, 2),
        aggBucketOn1(14, 2),
        aggBucketOf2(16, 4),
        aggBucketLn2(20, 2),
        aggBucketOn2(22, 2),
        jobIndexOf(24, 4),
        jobIndexLn(28, 2),
        jobIndexOn(30, 2),
        jobListOf(32, 4),
        jobListLn(36, 2),
        jobListOn(38, 2);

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

