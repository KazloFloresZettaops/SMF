/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf62;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class StatisticsSection
extends SmfData {
    static final int STATISTICSSECTIONLENGTH = Field.access$000(Field.smf62dkl) + Field.access$100(Field.smf62dkl);

    private StatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public LocalTime smf62tim() {
        return Util.Binary4x100STime(this.data, 0);
    }

    public long smf62timRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public LocalDate smf62dt() {
        return Util.SMFDate(this.data, 4);
    }

    public int smf62dtRawValue() {
        return Util.ConvertPacked4(this.data, 4);
    }

    public int smf62mc1() {
        return Util.ConvertUnsignedBinary1(this.data, 8);
    }

    public int smf62mc2() {
        return Util.ConvertUnsignedBinary1(this.data, 9);
    }

    public int smf62mc3() {
        return Util.ConvertUnsignedBinary1(this.data, 10);
    }

    public int smf62mc4() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int smf62det() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public String smf62dkl() {
        return Util.ConvertEbcdic(this.data, 14, 64);
    }

    public static StatisticsSection create(byte[] Data2, int offset, int length) {
        return new StatisticsSection(Data2, offset, length);
    }

    static enum Field {
        smf62tim(0, 4),
        smf62dt(4, 4),
        smf62mc1(8, 1),
        smf62mc2(9, 1),
        smf62mc3(10, 1),
        smf62mc4(11, 1),
        smf62det(12, 2),
        smf62dkl(14, 64);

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

        static /* synthetic */ int access$000(Field x0) {
            return x0.offset;
        }

        static /* synthetic */ int access$100(Field x0) {
            return x0.length;
        }
    }
}

