/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype18;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CfCachePartitionSummary
extends SmfData {
    public static final int SMF420IC_LEN = 196;

    private CfCachePartitionSummary(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42ica() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42icaSeconds() {
        return Util.ToSeconds(this.smf42ica());
    }

    public long smf42icaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42icb() {
        return Util.ConvertEbcdic(this.data, 18, 30);
    }

    public String smf42idg() {
        return Util.ConvertEbcdic(this.data, 48, 16);
    }

    public long smf42idh() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf42icd() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf42ice() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf42icf() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf42icg() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf42ich() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf42ici() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf42icj() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42ick() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf42icl() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf42icm() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf42icn() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42ico() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42icp() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42icq() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42icr() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42ics() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf42ict() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf42icu() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf42icv() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42icw() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42icx() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42icy() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42icz() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf42ida() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf42idb() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf42idc() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf42idd() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf42ide() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf42idf() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public static CfCachePartitionSummary create(byte[] Data2, int offset, int length) {
        return new CfCachePartitionSummary(Data2, offset, length);
    }

    static enum Field {
        smf42ica(0, 4),
        smf42icb(18, 30),
        smf42idg(48, 16),
        smf42idh(64, 4),
        smf42icd(80, 4),
        smf42ice(84, 4),
        smf42icf(88, 4),
        smf42icg(92, 4),
        smf42ich(96, 4),
        smf42ici(100, 4),
        smf42icj(104, 4),
        smf42ick(108, 4),
        smf42icl(112, 4),
        smf42icm(116, 4),
        smf42icn(120, 4),
        smf42ico(124, 4),
        smf42icp(128, 4),
        smf42icq(132, 4),
        smf42icr(136, 4),
        smf42ics(140, 4),
        smf42ict(144, 4),
        smf42icu(148, 4),
        smf42icv(152, 4),
        smf42icw(156, 4),
        smf42icx(160, 4),
        smf42icy(164, 4),
        smf42icz(168, 4),
        smf42ida(172, 4),
        smf42idb(176, 4),
        smf42idc(180, 4),
        smf42idd(184, 4),
        smf42ide(188, 4),
        smf42idf(192, 4);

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

