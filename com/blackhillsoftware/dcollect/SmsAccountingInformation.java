/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.dcollect;

import com.blackhillsoftware.dcollect.DcollectRecord;
import com.blackhillsoftware.dcollect.DcollectType;
import com.blackhillsoftware.smf.VRecord;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class SmsAccountingInformation
extends DcollectRecord {
    SmsAccountingInformation(byte[] Data2) {
        super(Data2);
        if (!this.dcurctyp().equals((Object)DcollectType.AI)) {
            throw new IllegalArgumentException("Wrong record type " + this.dcurctyp().toString());
        }
    }

    SmsAccountingInformation(VRecord record) {
        super(record);
        if (!this.dcurctyp().equals((Object)DcollectType.AI)) {
            throw new IllegalArgumentException("Wrong record type " + this.dcurctyp().toString());
        }
    }

    public static SmsAccountingInformation from(VRecord record) {
        return new SmsAccountingInformation(record);
    }

    public LocalDate daiddate() {
        return Util.Dcollect_SMS_Date_10(this.data, 24);
    }

    public String daiddateRawValue() {
        return Util.ConvertEbcdic(this.data, 24, 10);
    }

    public String daiddsnm() {
        return Util.ConvertEbcdic(this.data, 34, 44);
    }

    public String daiddsmr() {
        return Util.ConvertEbcdic(this.data, 78, 8);
    }

    public String daidsrid() {
        return Util.ConvertEbcdic(this.data, 86, 8);
    }

    public LocalTime daidtime() {
        return Util.Dcollect_SMS_Time_8(this.data, 94);
    }

    public String daidtimeRawValue() {
        return Util.ConvertEbcdic(this.data, 94, 8);
    }

    public LocalDate daimdate() {
        return Util.Dcollect_SMS_Date_10(this.data, 102);
    }

    public String daimdateRawValue() {
        return Util.ConvertEbcdic(this.data, 102, 10);
    }

    public String daimdsnm() {
        return Util.ConvertEbcdic(this.data, 112, 44);
    }

    public String daimdsmr() {
        return Util.ConvertEbcdic(this.data, 156, 8);
    }

    public String daimsrid() {
        return Util.ConvertEbcdic(this.data, 164, 8);
    }

    public LocalTime daimtime() {
        return Util.Dcollect_SMS_Time_8(this.data, 172);
    }

    public String daimtimeRawValue() {
        return Util.ConvertEbcdic(this.data, 172, 8);
    }

    public LocalDate daisdate() {
        return Util.Dcollect_SMS_Date_10(this.data, 180);
    }

    public String daisdateRawValue() {
        return Util.ConvertEbcdic(this.data, 180, 10);
    }

    public String daisdsnm() {
        return Util.ConvertEbcdic(this.data, 190, 44);
    }

    public String daisdsmr() {
        return Util.ConvertEbcdic(this.data, 234, 8);
    }

    public String daissrid() {
        return Util.ConvertEbcdic(this.data, 242, 8);
    }

    public LocalTime daistime() {
        return Util.Dcollect_SMS_Time_8(this.data, 250);
    }

    public String daistimeRawValue() {
        return Util.ConvertEbcdic(this.data, 250, 8);
    }

    public LocalDate daigdate() {
        return Util.Dcollect_SMS_Date_10(this.data, 258);
    }

    public String daigdateRawValue() {
        return Util.ConvertEbcdic(this.data, 258, 10);
    }

    public String daigdsnm() {
        return Util.ConvertEbcdic(this.data, 268, 44);
    }

    public String daigdsmr() {
        return Util.ConvertEbcdic(this.data, 312, 8);
    }

    public String daigsrid() {
        return Util.ConvertEbcdic(this.data, 320, 8);
    }

    public LocalTime daigtime() {
        return Util.Dcollect_SMS_Time_8(this.data, 328);
    }

    public String daigtimeRawValue() {
        return Util.ConvertEbcdic(this.data, 328, 8);
    }

    static enum Field {
        daiddate(24, 10),
        daiddsnm(34, 44),
        daiddsmr(78, 8),
        daidsrid(86, 8),
        daidtime(94, 8),
        daimdate(102, 10),
        daimdsnm(112, 44),
        daimdsmr(156, 8),
        daimsrid(164, 8),
        daimtime(172, 8),
        daisdate(180, 10),
        daisdsnm(190, 44),
        daisdsmr(234, 8),
        daissrid(242, 8),
        daistime(250, 8),
        daigdate(258, 10),
        daigdsnm(268, 44),
        daigdsmr(312, 8),
        daigsrid(320, 8),
        daigtime(328, 8);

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

