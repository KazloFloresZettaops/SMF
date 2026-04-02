/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetMpfSection
extends SmfData {
    private List<String> m_smf9014d;

    private SetMpfSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90tmp() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90tmpRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90cmp() {
        return Util.ConvertSignedBinary4(this.data, 48);
    }

    public List<String> smf9014d() {
        this.m_smf9014d = Util.sectionsFromTriplet(this.m_smf9014d, this.data, () -> Field.smf9014d.offset, () -> 2, () -> this.smf90cmp(), Util::ConvertEbcdic);
        return this.m_smf9014d;
    }

    public static SetMpfSection create(byte[] Data2, int offset, int length) {
        return new SetMpfSection(Data2, offset, length);
    }

    static enum Field {
        smf90tmp(0, 8),
        smf90cmp(48, 4),
        smf9014d(52, 78);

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

