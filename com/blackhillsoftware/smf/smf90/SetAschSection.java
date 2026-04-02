/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetAschSection
extends SmfData {
    private List<String> m_smf90scn;
    public static final int SMF90LTJ = 20;

    private SetAschSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90sct() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90sctRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90scc() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public List<String> smf90scn() {
        this.m_smf90scn = Util.sectionsFromTriplet(this.m_smf90scn, this.data, () -> Field.smf90scn.offset, () -> 8, () -> this.smf90scc(), Util::ConvertEbcdic);
        return this.m_smf90scn;
    }

    public static SetAschSection create(byte[] Data2, int offset, int length) {
        return new SetAschSection(Data2, offset, length);
    }

    static enum Field {
        smf90sct(0, 8),
        smf90scc(8, 4),
        smf90scn(12, 8);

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

