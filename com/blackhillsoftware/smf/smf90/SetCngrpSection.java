/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetCngrpSection
extends SmfData {
    private List<String> m_smf90cgn;

    private SetCngrpSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90cgt() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90cgtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90cgc() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public List<String> smf90cgn() {
        this.m_smf90cgn = Util.sectionsFromTriplet(this.m_smf90cgn, this.data, () -> Field.smf90cgn.offset, () -> 8, () -> this.smf90cgc(), Util::ConvertEbcdic);
        return this.m_smf90cgn;
    }

    public static SetCngrpSection create(byte[] Data2, int offset, int length) {
        return new SetCngrpSection(Data2, offset, length);
    }

    static enum Field {
        smf90cgt(0, 8),
        smf90cgc(8, 4),
        smf90cgn(12, 8);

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

