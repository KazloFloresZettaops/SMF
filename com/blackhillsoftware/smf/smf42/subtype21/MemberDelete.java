/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype21;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MemberDelete
extends SmfData {
    public static final int SMF42LXA = 128;

    private MemberDelete(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42ljb() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf42lst() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf42lpr() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf42lds() {
        return Util.ConvertEbcdic(this.data, 24, 44);
    }

    public String smf42lvs() {
        return Util.ConvertEbcdic(this.data, 68, 6);
    }

    public int smf42lnl() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public int smf42lfl() {
        return Util.ConvertUnsignedBinary1(this.data, 76);
    }

    public boolean smf42lxa() {
        return Util.ConvertFlag(this.data, this.smf42lfl(), 128);
    }

    public String smf42lmn() {
        if (this.data.length >= 80 + this.smf42lnl()) {
            return Util.ConvertEbcdic(this.data, 80, this.smf42lnl());
        }
        return null;
    }

    public static MemberDelete create(byte[] Data2, int offset, int length) {
        return new MemberDelete(Data2, offset, length);
    }

    static enum Field {
        smf42ljb(0, 8),
        smf42lst(8, 8),
        smf42lpr(16, 8),
        smf42lds(24, 44),
        smf42lvs(68, 6),
        smf42lnl(74, 2),
        smf42lfl(76, 1),
        smf42lmn(80, 0);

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

