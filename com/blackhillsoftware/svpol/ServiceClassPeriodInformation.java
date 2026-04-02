/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpol;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ServiceClassPeriodInformation
extends SmfData {
    public static final int SVPOLPRC = 128;
    public static final int SVPOLAVG = 64;
    public static final int SVPOLVEL = 32;
    public static final int SVPOLDSC = 16;
    public static final int SVPOLSTM = 8;
    public static final int SVPOLTEW = 128;
    public static final int SVPOL_RTU_MS = 1;
    public static final int SVPOL_RTU_SECOND = 2;
    public static final int SVPOL_RTU_MINUTE = 3;
    public static final int SVPOL_RTU_HOUR = 4;

    private ServiceClassPeriodInformation(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long svpoltyp() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public boolean svpolprc() {
        return Util.ConvertFlag(this.data, this.svpoltyp(), 128, Field.svpoltyp.length, 0);
    }

    public boolean svpolavg() {
        return Util.ConvertFlag(this.data, this.svpoltyp(), 64, Field.svpoltyp.length, 0);
    }

    public boolean svpolvel() {
        return Util.ConvertFlag(this.data, this.svpoltyp(), 32, Field.svpoltyp.length, 0);
    }

    public boolean svpoldsc() {
        return Util.ConvertFlag(this.data, this.svpoltyp(), 16, Field.svpoltyp.length, 0);
    }

    public int svpoltfl() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public boolean svpoltew() {
        return Util.ConvertFlag(this.data, this.svpoltfl(), 128);
    }

    public int svpolrtu() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int svpolper() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int svpolimp() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public long svpolval() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long svpoldur() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public boolean svpolRtuMs() {
        return Util.ConvertEquateValue(this.data, this.svpolrtu(), 1);
    }

    public boolean svpolRtuSecond() {
        return Util.ConvertEquateValue(this.data, this.svpolrtu(), 2);
    }

    public boolean svpolRtuMinute() {
        return Util.ConvertEquateValue(this.data, this.svpolrtu(), 3);
    }

    public boolean svpolRtuHour() {
        return Util.ConvertEquateValue(this.data, this.svpolrtu(), 4);
    }

    public static ServiceClassPeriodInformation create(byte[] Data2, int offset, int length) {
        return new ServiceClassPeriodInformation(Data2, offset, length);
    }

    static enum Field {
        svpoltyp(0, 4),
        svpoltfl(4, 1),
        svpolrtu(5, 1),
        svpolper(6, 2),
        svpolimp(8, 2),
        svpolval(12, 4),
        svpoldur(16, 4);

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

