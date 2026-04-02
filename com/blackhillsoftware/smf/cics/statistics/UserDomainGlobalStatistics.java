/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.NotAvailableException;
import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class UserDomainGlobalStatistics
extends StatisticsDataSection {
    public static final int USGIDE = 61;
    public static final int USGVERS = 1;

    private UserDomainGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int usglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int usgid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int usgdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public Duration usgtomrt() {
        throw new NotAvailableException("Units for this field are undefined - please contact Black Hill Software");
    }

    public double usgtomrtSeconds() {
        return Util.ToSeconds(this.usgtomrt());
    }

    public long usgtomrtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long usgtorc() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long usgtoec() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long usgdrrc() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long usgdrnfc() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long usgdesof() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long usgdeenf() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long usgdrcur() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long usgdrpk() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long usgtocur() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long usgtopk() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long usgenfk() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long usgenfun() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public static UserDomainGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new UserDomainGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        usglen(0, 2),
        usgid(2, 2),
        usgdvers(4, 1),
        usgtomrt(8, 4),
        usgtorc(12, 4),
        usgtoec(16, 4),
        usgdrrc(20, 4),
        usgdrnfc(24, 4),
        usgdesof(28, 4),
        usgdeenf(32, 4),
        usgdrcur(36, 4),
        usgdrpk(40, 4),
        usgtocur(44, 4),
        usgtopk(48, 4),
        usgenfk(52, 4),
        usgenfun(56, 4);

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

