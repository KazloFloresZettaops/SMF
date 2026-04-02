/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetSchSection
extends SmfData {
    private List<String> m_smf90shn;

    private SetSchSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90sht() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90shtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90shc() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public List<String> smf90shn() {
        this.m_smf90shn = Util.sectionsFromTriplet(this.m_smf90shn, this.data, () -> Field.smf90shn.offset, () -> 8, () -> this.smf90shc(), Util::ConvertEbcdic);
        return this.m_smf90shn;
    }

    public static SetSchSection create(byte[] Data2, int offset, int length) {
        return new SetSchSection(Data2, offset, length);
    }

    static enum Field {
        smf90sht(0, 8),
        smf90shc(8, 4),
        smf90shn(12, 8);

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

