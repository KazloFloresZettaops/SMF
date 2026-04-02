/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MnrDplEntry
extends SmfData {
    public static final int MNR_DPL_LEN = 40;

    private MnrDplEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String mnrDplProgramName() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String mnrDplSysid() {
        return Util.ConvertEbcdic(this.data, 8, 4);
    }

    public long mnrDplLinkReqs() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static MnrDplEntry create(byte[] Data2, int offset, int length) {
        return new MnrDplEntry(Data2, offset, length);
    }

    static enum Field {
        mnrDplProgramName(0, 8),
        mnrDplSysid(8, 4),
        mnrDplLinkReqs(24, 4);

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

