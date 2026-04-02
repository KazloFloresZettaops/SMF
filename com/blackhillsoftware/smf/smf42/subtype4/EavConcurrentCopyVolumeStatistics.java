/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class EavConcurrentCopyVolumeStatistics
extends SmfData {
    public static final int S42VVL_LEN = 44;

    private EavConcurrentCopyVolumeStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42vvlnx() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public String s42vvlsr() {
        return Util.ConvertEbcdic(this.data, 4, 6);
    }

    public int s42vvldv() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public int s42vvlua() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public long s42vvctk() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42vvvtk() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42vvvrd() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42vvlrd() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42vvlrs() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42vvlep() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42vvlux() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public static EavConcurrentCopyVolumeStatistics create(byte[] Data2, int offset, int length) {
        return new EavConcurrentCopyVolumeStatistics(Data2, offset, length);
    }

    static enum Field {
        s42vvlnx(0, 4),
        s42vvlsr(4, 6),
        s42vvldv(12, 1),
        s42vvlua(13, 3),
        s42vvctk(16, 4),
        s42vvvtk(20, 4),
        s42vvvrd(24, 4),
        s42vvlrd(28, 4),
        s42vvlrs(32, 4),
        s42vvlep(36, 4),
        s42vvlux(40, 4);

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

