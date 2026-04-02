/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype24;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MemberAddReplace
extends SmfData {
    public static final int SMF42PXA = 128;
    public static final int SMF42PAD = 64;

    private MemberAddReplace(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42pjb() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf42pst() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf42ppr() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf42pds() {
        return Util.ConvertEbcdic(this.data, 24, 44);
    }

    public String smf42pvs() {
        return Util.ConvertEbcdic(this.data, 68, 6);
    }

    public int smf42pml() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public int smf42pf1() {
        return Util.ConvertUnsignedBinary1(this.data, 76);
    }

    public boolean smf42pxa() {
        return Util.ConvertFlag(this.data, this.smf42pf1(), 128);
    }

    public boolean smf42pad() {
        return Util.ConvertFlag(this.data, this.smf42pf1(), 64);
    }

    public String smf42pmn() {
        if (this.data.length >= 80 + this.smf42pml()) {
            return Util.ConvertEbcdic(this.data, 80, this.smf42pml());
        }
        return null;
    }

    public static MemberAddReplace create(byte[] Data2, int offset, int length) {
        return new MemberAddReplace(Data2, offset, length);
    }

    static enum Field {
        smf42pjb(0, 8),
        smf42pst(8, 8),
        smf42ppr(16, 8),
        smf42pds(24, 44),
        smf42pvs(68, 6),
        smf42pml(74, 2),
        smf42pf1(76, 1),
        smf42pmn(80, 0);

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

