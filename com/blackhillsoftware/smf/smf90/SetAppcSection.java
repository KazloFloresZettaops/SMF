/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.List;

public final class SetAppcSection
extends SmfData {
    private List<String> m_smf90apn;

    private SetAppcSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90apt() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90aptRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int smf90apc() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public List<String> smf90apn() {
        this.m_smf90apn = Util.sectionsFromTriplet(this.m_smf90apn, this.data, () -> Field.smf90apn.offset, () -> 8, () -> this.smf90apc(), Util::ConvertEbcdic);
        return this.m_smf90apn;
    }

    public static SetAppcSection create(byte[] Data2, int offset, int length) {
        return new SetAppcSection(Data2, offset, length);
    }

    static enum Field {
        smf90apt(0, 8),
        smf90apc(8, 4),
        smf90apn(12, 8);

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

