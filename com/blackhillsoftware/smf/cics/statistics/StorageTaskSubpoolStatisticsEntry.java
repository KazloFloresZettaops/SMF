/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.cics.statistics.values.Location;
import com.blackhillsoftware.smf.cics.statistics.values.SmtAccess;
import com.blackhillsoftware.smf.cics.statistics.values.SmtDsaIndexes;
import com.blackhillsoftware.smf.internal.Util;

public final class StorageTaskSubpoolStatisticsEntry
extends SmfData {
    public static final int SMTBLEN = 36;

    private StorageTaskSubpoolStatisticsEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smtdsaname() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public Location smtlocn() {
        int value = Util.ConvertUnsignedBinary1(this.data, 8);
        return Location.from(value);
    }

    public int smtlocnRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 8);
    }

    public SmtAccess smtaccess() {
        int value = Util.ConvertUnsignedBinary1(this.data, 9);
        return SmtAccess.from(value);
    }

    public int smtaccessRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 9);
    }

    public SmtDsaIndexes smtdsaindex() {
        int value = Util.ConvertUnsignedBinary1(this.data, 10);
        return SmtDsaIndexes.from(value);
    }

    public int smtdsaindexRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 10);
    }

    public long smtgmreq() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smtfmreq() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smtces() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smtcps() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smtcne() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smthwmps() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public static StorageTaskSubpoolStatisticsEntry create(byte[] Data2, int offset, int length) {
        return new StorageTaskSubpoolStatisticsEntry(Data2, offset, length);
    }

    static enum Field {
        smtdsaname(0, 8),
        smtlocn(8, 1),
        smtaccess(9, 1),
        smtdsaindex(10, 1),
        smtgmreq(12, 4),
        smtfmreq(16, 4),
        smtces(20, 4),
        smtcps(24, 4),
        smtcne(28, 4),
        smthwmps(32, 4);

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

