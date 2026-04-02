/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ConcurrentCopyVolumeStatistics
extends SmfData {
    public static final int S42CVL_LEN = 36;

    private ConcurrentCopyVolumeStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42cvlnx() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public String s42cvlsr() {
        return Util.ConvertEbcdic(this.data, 4, 6);
    }

    public int s42cvldv() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public int s42cvlua() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public long s42cvltk() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42cvlrd() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42cvlrs() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42cvlep() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42cvlux() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public static ConcurrentCopyVolumeStatistics create(byte[] Data2, int offset, int length) {
        return new ConcurrentCopyVolumeStatistics(Data2, offset, length);
    }

    static enum Field {
        s42cvlnx(0, 4),
        s42cvlsr(4, 6),
        s42cvldv(12, 1),
        s42cvlua(13, 3),
        s42cvltk(16, 4),
        s42cvlrd(20, 4),
        s42cvlrs(24, 4),
        s42cvlep(28, 4),
        s42cvlux(32, 4);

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

