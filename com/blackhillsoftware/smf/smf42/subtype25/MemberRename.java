/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype25;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MemberRename
extends SmfData {
    private MemberRename(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42qjb() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf42qst() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf42qpr() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf42qds() {
        return Util.ConvertEbcdic(this.data, 24, 44);
    }

    public String smf42qvs() {
        return Util.ConvertEbcdic(this.data, 68, 6);
    }

    public int smf42qml() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public String smf42qmn() {
        if (this.data.length >= 76 + this.smf42qml()) {
            return Util.ConvertEbcdic(this.data, 76, this.smf42qml());
        }
        return null;
    }

    public static MemberRename create(byte[] Data2, int offset, int length) {
        return new MemberRename(Data2, offset, length);
    }

    static enum Field {
        smf42qjb(0, 8),
        smf42qst(8, 8),
        smf42qpr(16, 8),
        smf42qds(24, 44),
        smf42qvs(68, 6),
        smf42qml(74, 2),
        smf42qmn(76, 0);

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

