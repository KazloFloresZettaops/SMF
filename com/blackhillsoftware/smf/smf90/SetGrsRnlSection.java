/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetGrsRnlSection
extends SmfData {
    private List<String> m_smf90sgn;

    private SetGrsRnlSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90sgt() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90sgtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public String smf90sgs() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public int smf90sgc() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public List<String> smf90sgn() {
        this.m_smf90sgn = Util.sectionsFromTriplet(this.m_smf90sgn, this.data, () -> Field.smf90sgn.offset, () -> 2, () -> this.smf90sgc(), Util::ConvertEbcdic);
        return this.m_smf90sgn;
    }

    public static SetGrsRnlSection create(byte[] Data2, int offset, int length) {
        return new SetGrsRnlSection(Data2, offset, length);
    }

    static enum Field {
        smf90sgt(0, 8),
        smf90sgs(8, 8),
        smf90sgc(16, 4),
        smf90sgn(20, 78);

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

