/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf75;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Triplet;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf75.ReassemblyBlock;
import java.util.List;

public final class ReassemblyArea
extends SmfData {
    private List<ReassemblyBlock> m_reassemblyBlocks = null;

    private ReassemblyArea(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public List<ReassemblyBlock> reassemblyBlocks() {
        this.m_reassemblyBlocks = Util.sectionsFromTriplet(this.m_reassemblyBlocks, this.data, new Triplet(this.smf75rio(), this.smf75ril(), this.smf75rin()), ReassemblyBlock::create);
        return this.m_reassemblyBlocks;
    }

    public int smf75rbr() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf75rsq() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int smf75rio() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int smf75ril() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int smf75rin() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public static ReassemblyArea create(byte[] Data2, int offset, int length) {
        return new ReassemblyArea(Data2, offset, length);
    }

    static enum Field {
        smf75rbr(0, 2),
        smf75rsq(2, 2),
        smf75rio(4, 4),
        smf75ril(8, 2),
        smf75rin(10, 2);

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

