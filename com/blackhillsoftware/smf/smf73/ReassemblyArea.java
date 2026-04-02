/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf73;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Triplet;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf73.ReassemblyBlock;
import java.util.List;

public final class ReassemblyArea
extends SmfData {
    private List<ReassemblyBlock> m_reassemblyBlocks = null;

    private ReassemblyArea(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public List<ReassemblyBlock> reassemblyBlocks() {
        this.m_reassemblyBlocks = Util.sectionsFromTriplet(this.m_reassemblyBlocks, this.data, new Triplet(this.smf73rio(), this.smf73ril(), this.smf73rin()), ReassemblyBlock::create);
        return this.m_reassemblyBlocks;
    }

    public int smf73rbr() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf73rsq() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int smf73rio() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int smf73ril() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int smf73rin() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public static ReassemblyArea create(byte[] Data2, int offset, int length) {
        return new ReassemblyArea(Data2, offset, length);
    }

    static enum Field {
        smf73rbr(0, 2),
        smf73rsq(2, 2),
        smf73rio(4, 4),
        smf73ril(8, 2),
        smf73rin(10, 2);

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

