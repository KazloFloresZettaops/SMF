/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf16;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class ZSortStatisticsSection
extends SmfData {
    public static final int ICEZSINF = 128;

    private ZSortStatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int icezsflg() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean icezsinf() {
        return Util.ConvertFlag(this.data, this.icezsflg(), 128);
    }

    public Duration icezsph1() {
        return Util.Binary4x100S(this.data, 4);
    }

    public double icezsph1Seconds() {
        return Util.ToSeconds(this.icezsph1());
    }

    public long icezsph1RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration icezsph3() {
        return Util.Binary4x100S(this.data, 8);
    }

    public double icezsph3Seconds() {
        return Util.ToSeconds(this.icezsph3());
    }

    public long icezsph3RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration icezstc1() {
        return Util.Binary4x100S(this.data, 12);
    }

    public double icezstc1Seconds() {
        return Util.ToSeconds(this.icezstc1());
    }

    public long icezstc1RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration icezstc3() {
        return Util.Binary4x100S(this.data, 16);
    }

    public double icezstc3Seconds() {
        return Util.ToSeconds(this.icezstc3());
    }

    public long icezstc3RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public byte[] icezsdia() {
        if (this.data.length >= 444) {
            byte[] result = new byte[400];
            System.arraycopy(this.data, 44, result, 0, 400);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(44) + " Data length: " + Integer.toString(400));
    }

    public int icezsdiv() {
        return Util.ConvertUnsignedBinary1(this.data, 444);
    }

    public static ZSortStatisticsSection create(byte[] Data2, int offset, int length) {
        return new ZSortStatisticsSection(Data2, offset, length);
    }

    static enum Field {
        icezsflg(0, 1),
        icezsph1(4, 4),
        icezsph3(8, 4),
        icezstc1(12, 4),
        icezstc3(16, 4),
        icezsdia(44, 400),
        icezsdiv(444, 1);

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

