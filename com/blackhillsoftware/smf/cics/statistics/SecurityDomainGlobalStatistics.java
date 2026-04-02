/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class SecurityDomainGlobalStatistics
extends StatisticsDataSection {
    public static final int XSGIDE = 46;
    public static final int XSGVERS = 1;

    private SecurityDomainGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int xsglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int xsgid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int xsgdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long xsgAceeIcrxNew() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long xsgAceeNoicrxNew() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long xsgAceeIcrxCur() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long xsgAceeIcrxPeak() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long xsgAceeNoicrxCur() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long xsgAceeNoicrxPeak() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long xsgAuthenFastPass() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long xsgAuthenFullPass() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long xsgAuthenFullFail() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long xsgAuthenKerbPass() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long xsgAuthenKerbFail() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long xsgAuthenJwtcPass() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long xsgAuthenJwtcFail() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long xsgAuthenJwtPass() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long xsgAuthenJwtFail() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long xsgAuthorResPass() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long xsgAuthorResFail() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long xsgAuthorComdPass() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long xsgAuthorComdFail() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long xsgAuthorSurPass() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long xsgAuthorSurFail() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long xsgAuthorNonCicsPass() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long xsgAuthorNonCicsFail() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long xsgEsmRequestsMax() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long xsgEsmRequestsCur() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long xsgEsmRequestsPeak() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long xsgEsmWaitersMax() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long xsgEsmWaitersCur() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long xsgEsmWaitersPeak() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long xsgAuthorFailNlNa() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long xsgAuthorFailNlNf() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public static SecurityDomainGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new SecurityDomainGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        xsglen(0, 2),
        xsgid(2, 2),
        xsgdvers(4, 1),
        xsgAceeIcrxNew(8, 4),
        xsgAceeNoicrxNew(12, 4),
        xsgAceeIcrxCur(16, 4),
        xsgAceeIcrxPeak(20, 4),
        xsgAceeNoicrxCur(24, 4),
        xsgAceeNoicrxPeak(28, 4),
        xsgAuthenFastPass(32, 4),
        xsgAuthenFullPass(36, 4),
        xsgAuthenFullFail(40, 4),
        xsgAuthenKerbPass(44, 4),
        xsgAuthenKerbFail(48, 4),
        xsgAuthenJwtcPass(52, 4),
        xsgAuthenJwtcFail(56, 4),
        xsgAuthenJwtPass(60, 4),
        xsgAuthenJwtFail(64, 4),
        xsgAuthorResPass(68, 4),
        xsgAuthorResFail(72, 4),
        xsgAuthorComdPass(76, 4),
        xsgAuthorComdFail(80, 4),
        xsgAuthorSurPass(84, 4),
        xsgAuthorSurFail(88, 4),
        xsgAuthorNonCicsPass(92, 4),
        xsgAuthorNonCicsFail(96, 4),
        xsgEsmRequestsMax(100, 4),
        xsgEsmRequestsCur(104, 4),
        xsgEsmRequestsPeak(108, 4),
        xsgEsmWaitersMax(112, 4),
        xsgEsmWaitersCur(116, 4),
        xsgEsmWaitersPeak(120, 4),
        xsgAuthorFailNlNa(124, 4),
        xsgAuthorFailNlNf(128, 4);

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

