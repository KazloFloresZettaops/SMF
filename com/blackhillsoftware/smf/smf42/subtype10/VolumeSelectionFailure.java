/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype10;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.util.ArrayList;
import java.util.List;

public final class VolumeSelectionFailure
extends SmfData {
    private List<String> m_smf42sgs = null;

    private VolumeSelectionFailure(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42jbn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf42pgn() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf42stn() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf42ddn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public String smf42dsn() {
        return Util.ConvertEbcdic(this.data, 32, 44);
    }

    public long smf42rsp() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public String smf42unt() {
        return Util.ConvertEbcdic(this.data, 80, 2);
    }

    public int smf42dcl() {
        return Util.ConvertUnsignedBinary2(this.data, 82);
    }

    public String smf42dcn() {
        if (this.data.length >= 84 + this.smf42dcl()) {
            return Util.ConvertEbcdic(this.data, 84, this.smf42dcl());
        }
        return null;
    }

    public int smf42mcl() {
        return Util.ConvertUnsignedBinary2(this.data, 114);
    }

    public String smf42mcn() {
        if (this.data.length >= 116 + this.smf42mcl()) {
            return Util.ConvertEbcdic(this.data, 116, this.smf42mcl());
        }
        return null;
    }

    public int smf42sln() {
        return Util.ConvertUnsignedBinary2(this.data, 146);
    }

    public String smf42snm() {
        if (this.data.length >= 148 + this.smf42sln()) {
            return Util.ConvertEbcdic(this.data, 148, this.smf42sln());
        }
        return null;
    }

    public List<String> smf42sgs() {
        int entrylength;
        int entrycount;
        int offset;
        if (this.m_smf42sgs == null && this.data.length >= (offset = 178) + (entrycount = 15) * (entrylength = 32)) {
            this.m_smf42sgs = new ArrayList<String>();
            for (int i = 0; i < entrycount; ++i) {
                int length = Util.ConvertUnsignedBinary2(this.data, offset + i * entrylength);
                if (length <= 0) continue;
                this.m_smf42sgs.add(Util.ConvertEbcdic(this.data, offset + i * entrylength + 2, length));
            }
        }
        return this.m_smf42sgs;
    }

    public static VolumeSelectionFailure create(byte[] Data2, int offset, int length) {
        return new VolumeSelectionFailure(Data2, offset, length);
    }

    static enum Field {
        smf42jbn(0, 8),
        smf42pgn(8, 8),
        smf42stn(16, 8),
        smf42ddn(24, 8),
        smf42dsn(32, 44),
        smf42rsp(76, 4),
        smf42unt(80, 2),
        smf42dcl(82, 2),
        smf42dcn(84, 0),
        smf42mcl(114, 2),
        smf42mcn(116, 0),
        smf42sln(146, 2),
        smf42snm(148, 0);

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

