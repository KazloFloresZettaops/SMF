/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetSmfLimSection
extends SmfData {
    private List<String> m_smf90t39Suffixes;

    private SetSmfLimSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90t39Timestamp() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90t39TimestampRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90t39NumSuffixes() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public List<String> smf90t39Suffixes() {
        this.m_smf90t39Suffixes = Util.sectionsFromTriplet(this.m_smf90t39Suffixes, this.data, () -> Field.smf90t39Suffixes.offset, () -> 2, () -> this.smf90t39NumSuffixes(), Util::ConvertEbcdic);
        return this.m_smf90t39Suffixes;
    }

    public static SetSmfLimSection create(byte[] Data2, int offset, int length) {
        return new SetSmfLimSection(Data2, offset, length);
    }

    static enum Field {
        smf90t39Timestamp(0, 8),
        smf90t39NumSuffixes(8, 4),
        smf90t39Suffixes(12, 76);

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

