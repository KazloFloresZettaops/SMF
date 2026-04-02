/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetAutoReplySection
extends SmfData {
    private List<String> m_smf90t33Suffixes;

    private SetAutoReplySection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90t33Timestamp() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90t33TimestampRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90t33NumSuffixes() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public List<String> smf90t33Suffixes() {
        this.m_smf90t33Suffixes = Util.sectionsFromTriplet(this.m_smf90t33Suffixes, this.data, () -> Field.smf90t33Suffixes.offset, () -> 2, () -> this.smf90t33NumSuffixes(), Util::ConvertEbcdic);
        return this.m_smf90t33Suffixes;
    }

    public static SetAutoReplySection create(byte[] Data2, int offset, int length) {
        return new SetAutoReplySection(Data2, offset, length);
    }

    static enum Field {
        smf90t33Timestamp(0, 8),
        smf90t33NumSuffixes(8, 4),
        smf90t33Suffixes(12, 2);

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

