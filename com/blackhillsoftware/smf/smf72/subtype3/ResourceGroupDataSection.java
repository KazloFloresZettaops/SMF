/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ResourceGroupDataSection
extends SmfData {
    public static final int R723GMXS = 128;
    public static final int R723GMNS = 64;
    public static final int R723GGPV = 32;
    public static final int R723GGPC = 16;
    public static final int R723GMLS = 8;
    public static final int R723GGMS = 4;
    public static final int R723GISP = 2;
    public static final int R723GTRG = 128;
    public static final int R723GCBP = 64;

    private ResourceGroupDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r723ggnm() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String r723ggde() {
        return Util.ConvertEbcdic(this.data, 8, 32);
    }

    public int r723gglt() {
        return Util.ConvertUnsignedBinary1(this.data, 40);
    }

    public boolean r723gmxs() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 128);
    }

    public boolean r723gmns() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 64);
    }

    public boolean r723ggpv() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 32);
    }

    public boolean r723ggpc() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 16);
    }

    public boolean r723gmls() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 8);
    }

    public boolean r723ggms() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 4);
    }

    public boolean r723gisp() {
        return Util.ConvertFlag(this.data, this.r723gglt(), 2);
    }

    public int r723ggtf() {
        return Util.ConvertUnsignedBinary1(this.data, 41);
    }

    public boolean r723gtrg() {
        return Util.ConvertFlag(this.data, this.r723ggtf(), 128);
    }

    public long r723ggmn() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r723ggmx() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r723ggml() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public String r723ggti() {
        return Util.ConvertEbcdic(this.data, 56, 8);
    }

    public String r723ggtn() {
        return Util.ConvertEbcdic(this.data, 64, 32);
    }

    public String r723ggky() {
        return Util.ConvertEbcdic(this.data, 96, 64);
    }

    public static ResourceGroupDataSection create(byte[] Data2, int offset, int length) {
        return new ResourceGroupDataSection(Data2, offset, length);
    }

    static enum Field {
        r723ggnm(0, 8),
        r723ggde(8, 32),
        r723gglt(40, 1),
        r723ggtf(41, 1),
        r723ggmn(44, 4),
        r723ggmx(48, 4),
        r723ggml(52, 4),
        r723ggti(56, 8),
        r723ggtn(64, 32),
        r723ggky(96, 64);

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

