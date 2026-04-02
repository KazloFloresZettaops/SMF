/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype1Header
extends SmfData {
    private Subtype1Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int tripletsNum() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int tripletsLen() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int envOf() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int envLn() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int envOn() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int ecccOf() {
        return Util.ConvertSignedBinary4(this.data, 48);
    }

    public int ecccLn() {
        return Util.ConvertUnsignedBinary2(this.data, 52);
    }

    public int ecccOn() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int utOf() {
        return Util.ConvertSignedBinary4(this.data, 64);
    }

    public int utLn() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int utOn() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public int lockSpinSumOf() {
        return Util.ConvertSignedBinary4(this.data, 72);
    }

    public int lockSpinSumLn() {
        return Util.ConvertUnsignedBinary2(this.data, 76);
    }

    public int lockSpinSumOn() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int lockSpinDetOf() {
        return Util.ConvertSignedBinary4(this.data, 80);
    }

    public int lockSpinDetLn() {
        return Util.ConvertUnsignedBinary2(this.data, 84);
    }

    public int lockSpinDetOn() {
        return Util.ConvertUnsignedBinary2(this.data, 86);
    }

    public int lockSuspendSumOf() {
        return Util.ConvertSignedBinary4(this.data, 88);
    }

    public int lockSuspendSumLn() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int lockSuspendSumOn() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public int lockSuspendDetOf() {
        return Util.ConvertSignedBinary4(this.data, 96);
    }

    public int lockSuspendDetLn() {
        return Util.ConvertUnsignedBinary2(this.data, 100);
    }

    public int lockSuspendDetOn() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int lockLocalCMLDetOf() {
        return Util.ConvertSignedBinary4(this.data, 104);
    }

    public int lockLocalCMLDetLn() {
        return Util.ConvertUnsignedBinary2(this.data, 108);
    }

    public int lockLocalCMLDetOn() {
        return Util.ConvertUnsignedBinary2(this.data, 110);
    }

    public int priorityBucketOf() {
        return Util.ConvertSignedBinary4(this.data, 112);
    }

    public int priorityBucketLn() {
        return Util.ConvertUnsignedBinary2(this.data, 116);
    }

    public int priorityBucketOn() {
        return Util.ConvertUnsignedBinary2(this.data, 118);
    }

    public int consumeOf() {
        return Util.ConvertSignedBinary4(this.data, 120);
    }

    public int consumeLn() {
        return Util.ConvertUnsignedBinary2(this.data, 124);
    }

    public int consumeOn() {
        return Util.ConvertUnsignedBinary2(this.data, 126);
    }

    public int lockSuspendMaxDetOf() {
        return Util.ConvertSignedBinary4(this.data, 128);
    }

    public int lockSuspendMaxDetLn() {
        return Util.ConvertUnsignedBinary2(this.data, 132);
    }

    public int lockSuspendMaxDetOn() {
        return Util.ConvertUnsignedBinary2(this.data, 134);
    }

    public int lockSuspendMaxSumOf() {
        return Util.ConvertSignedBinary4(this.data, 136);
    }

    public int lockSuspendMaxSumLn() {
        return Util.ConvertUnsignedBinary2(this.data, 140);
    }

    public int lockSuspendMaxSumOn() {
        return Util.ConvertUnsignedBinary2(this.data, 142);
    }

    public static Subtype1Header create(byte[] Data2, int offset, int length) {
        return new Subtype1Header(Data2, offset, length);
    }

    static enum Field {
        tripletsNum(0, 4),
        tripletsLen(4, 4),
        envOf(8, 4),
        envLn(12, 2),
        envOn(14, 2),
        ecccOf(48, 4),
        ecccLn(52, 2),
        ecccOn(54, 2),
        utOf(64, 4),
        utLn(68, 2),
        utOn(70, 2),
        lockSpinSumOf(72, 4),
        lockSpinSumLn(76, 2),
        lockSpinSumOn(78, 2),
        lockSpinDetOf(80, 4),
        lockSpinDetLn(84, 2),
        lockSpinDetOn(86, 2),
        lockSuspendSumOf(88, 4),
        lockSuspendSumLn(92, 2),
        lockSuspendSumOn(94, 2),
        lockSuspendDetOf(96, 4),
        lockSuspendDetLn(100, 2),
        lockSuspendDetOn(102, 2),
        lockLocalCMLDetOf(104, 4),
        lockLocalCMLDetLn(108, 2),
        lockLocalCMLDetOn(110, 2),
        priorityBucketOf(112, 4),
        priorityBucketLn(116, 2),
        priorityBucketOn(118, 2),
        consumeOf(120, 4),
        consumeLn(124, 2),
        consumeOn(126, 2),
        lockSuspendMaxDetOf(128, 4),
        lockSuspendMaxDetLn(132, 2),
        lockSuspendMaxDetOn(134, 2),
        lockSuspendMaxSumOf(136, 4),
        lockSuspendMaxSumLn(140, 2),
        lockSuspendMaxSumOn(142, 2);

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

