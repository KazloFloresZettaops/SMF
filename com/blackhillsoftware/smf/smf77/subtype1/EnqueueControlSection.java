/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf77.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class EnqueueControlSection
extends SmfData {
    public static final int SMF77FUL = 128;
    public static final int SMF77MIS = 64;
    public static final int SMF77BTM = 32;
    public static final int SMF77ABD = 16;
    public static final int SMF77DET = 8;
    public static final int SMF77NON = 4;
    public static final int SMF77STR = 2;
    public static final int SMF77GMV = 1;
    public static final int SMF77GSP = 128;
    public static final int SMF77RGI = 64;

    private EnqueueControlSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf77fg1() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean smf77ful() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 128);
    }

    public boolean smf77mis() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 64);
    }

    public boolean smf77btm() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 32);
    }

    public boolean smf77abd() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 16);
    }

    public boolean smf77det() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 8);
    }

    public boolean smf77non() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 4);
    }

    public boolean smf77str() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 2);
    }

    public boolean smf77gmv() {
        return Util.ConvertFlag(this.data, this.smf77fg1(), 1);
    }

    public int smf77rf2() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public boolean smf77gsp() {
        return Util.ConvertFlag(this.data, this.smf77rf2(), 128);
    }

    public boolean smf77rgi() {
        return Util.ConvertFlag(this.data, this.smf77rf2(), 64);
    }

    public static EnqueueControlSection create(byte[] Data2, int offset, int length) {
        return new EnqueueControlSection(Data2, offset, length);
    }

    static enum Field {
        smf77fg1(0, 1),
        smf77rf2(1, 1);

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

