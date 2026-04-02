/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype8;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class EssExtentPoolStatisticsSection
extends SmfData {
    public static final int R748XTCR = 128;

    private EssExtentPoolStatisticsSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r748xpid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r748xplt() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int r748xptq() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean r748xtcr() {
        return Util.ConvertFlag(this.data, this.r748xptq(), 128);
    }

    public long r748xrcp() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r748xrns() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long r748xrna() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r748xrsc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r748xvcp() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r748xvns() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long r748xvsc() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long r748xsdy() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long r748xtdy() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public static EssExtentPoolStatisticsSection create(byte[] Data2, int offset, int length) {
        return new EssExtentPoolStatisticsSection(Data2, offset, length);
    }

    static enum Field {
        r748xpid(0, 2),
        r748xplt(2, 1),
        r748xptq(3, 1),
        r748xrcp(4, 4),
        r748xrns(8, 4),
        r748xrna(12, 4),
        r748xrsc(16, 4),
        r748xvcp(20, 4),
        r748xvns(24, 4),
        r748xvsc(28, 4),
        r748xsdy(32, 4),
        r748xtdy(36, 4);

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

