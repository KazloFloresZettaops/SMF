/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype18;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CfCachePartitionActivityTotals
extends SmfData {
    public static final int SMF420IA_LEN = 196;

    private CfCachePartitionActivityTotals(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42iaa() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42iaaSeconds() {
        return Util.ToSeconds(this.smf42iaa());
    }

    public long smf42iaaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42ibg() {
        return Util.ConvertEbcdic(this.data, 48, 16);
    }

    public long smf42ibh() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public String smf42i01() {
        return Util.ConvertEbcdic(this.data, 68, 12);
    }

    public long smf42iad() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf42iae() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf42iaf() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf42iag() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf42iah() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf42iai() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf42iaj() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42iak() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf42ial() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf42iam() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf42ian() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42iao() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42iap() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42iaq() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42iar() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42ias() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf42iat() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf42iau() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf42iav() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42iaw() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42iax() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42iay() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42iaz() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf42iba() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf42ibb() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf42ibc() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf42ibd() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf42ibe() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf42ibf() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public static CfCachePartitionActivityTotals create(byte[] Data2, int offset, int length) {
        return new CfCachePartitionActivityTotals(Data2, offset, length);
    }

    static enum Field {
        smf42iaa(0, 4),
        smf42ibg(48, 16),
        smf42ibh(64, 4),
        smf42i01(68, 12),
        smf42iad(80, 4),
        smf42iae(84, 4),
        smf42iaf(88, 4),
        smf42iag(92, 4),
        smf42iah(96, 4),
        smf42iai(100, 4),
        smf42iaj(104, 4),
        smf42iak(108, 4),
        smf42ial(112, 4),
        smf42iam(116, 4),
        smf42ian(120, 4),
        smf42iao(124, 4),
        smf42iap(128, 4),
        smf42iaq(132, 4),
        smf42iar(136, 4),
        smf42ias(140, 4),
        smf42iat(144, 4),
        smf42iau(148, 4),
        smf42iav(152, 4),
        smf42iaw(156, 4),
        smf42iax(160, 4),
        smf42iay(164, 4),
        smf42iaz(168, 4),
        smf42iba(172, 4),
        smf42ibb(176, 4),
        smf42ibc(180, 4),
        smf42ibd(184, 4),
        smf42ibe(188, 4),
        smf42ibf(192, 4);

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

