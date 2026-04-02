/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Triplet;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf72.ReassemblyBlock;
import java.util.List;

public final class ReassemblyArea
extends SmfData {
    private List<ReassemblyBlock> m_reassemblyBlocks = null;

    private ReassemblyArea(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public List<ReassemblyBlock> reassemblyBlocks() {
        this.m_reassemblyBlocks = Util.sectionsFromTriplet(this.m_reassemblyBlocks, this.data, new Triplet(this.smf72rio(), this.smf72ril(), this.smf72rin()), ReassemblyBlock::create);
        return this.m_reassemblyBlocks;
    }

    public int smf72rbr() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf72rsq() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int smf72rio() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int smf72ril() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int smf72rin() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public static ReassemblyArea create(byte[] Data2, int offset, int length) {
        return new ReassemblyArea(Data2, offset, length);
    }

    static enum Field {
        smf72rbr(0, 2),
        smf72rsq(2, 2),
        smf72rio(4, 4),
        smf72ril(8, 2),
        smf72rin(10, 2);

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

