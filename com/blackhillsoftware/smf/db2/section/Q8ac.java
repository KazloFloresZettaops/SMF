/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.Q8acnameD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class Q8ac
extends SmfData {
    private Q8acnameD m_Q8acnameD = null;

    private Q8ac(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        boolean utf8 = parent.qwhs().qwhsUnicode();
        if (this.data.length >= Field.q8acnameOff.offset + Field.q8acnameOff.length && this.q8acnameOff() != 0) {
            this.m_Q8acnameD = Q8acnameD.create(Data2, offset + this.q8acnameOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.q8acnameOff()) + 2, utf8);
        }
    }

    public int q8acnameOff() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String q8acname() {
        if (this.m_Q8acnameD != null) {
            return this.m_Q8acnameD.q8acnameVar();
        }
        return null;
    }

    public String q8acprid() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public long q8acconn() {
        return Util.ConvertUnsignedBinary4(this.data, 10);
    }

    public long q8acreq() {
        return Util.ConvertUnsignedBinary4(this.data, 14);
    }

    public long q8actout() {
        return Util.ConvertUnsignedBinary4(this.data, 18);
    }

    public long q8acfail() {
        return Util.ConvertUnsignedBinary4(this.data, 22);
    }

    public long q8acbyts() {
        return Util.ConvertUnsignedBinary8(this.data, 26);
    }

    public BigInteger q8acbytsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 26);
    }

    public long q8acbytr() {
        return Util.ConvertUnsignedBinary8(this.data, 34);
    }

    public BigInteger q8acbytrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 34);
    }

    public long q8acmsgs() {
        return Util.ConvertUnsignedBinary4(this.data, 42);
    }

    public long q8acmsgr() {
        return Util.ConvertUnsignedBinary4(this.data, 46);
    }

    public long q8acblks() {
        return Util.ConvertUnsignedBinary4(this.data, 50);
    }

    public long q8acblkr() {
        return Util.ConvertUnsignedBinary4(this.data, 54);
    }

    public long q8acrows() {
        return Util.ConvertUnsignedBinary8(this.data, 58);
    }

    public BigInteger q8acrowsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 58);
    }

    public long q8acrowr() {
        return Util.ConvertUnsignedBinary8(this.data, 66);
    }

    public BigInteger q8acrowrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 66);
    }

    public Duration q8acscpu() {
        return Util.Binary8StckInterval(this.data, 74);
    }

    public double q8acscpuSeconds() {
        return Util.ToSeconds(this.q8acscpu());
    }

    public long q8acscpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 74);
    }

    public Duration q8acsela() {
        return Util.Binary8StckInterval(this.data, 82);
    }

    public double q8acselaSeconds() {
        return Util.ToSeconds(this.q8acsela());
    }

    public long q8acselaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 82);
    }

    public Duration q8actcpu() {
        return Util.Binary8StckInterval(this.data, 90);
    }

    public double q8actcpuSeconds() {
        return Util.ToSeconds(this.q8actcpu());
    }

    public long q8actcpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 90);
    }

    public Duration q8actela() {
        return Util.Binary8StckInterval(this.data, 98);
    }

    public double q8actelaSeconds() {
        return Util.ToSeconds(this.q8actela());
    }

    public long q8actelaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 98);
    }

    public Duration q8acacpu() {
        return Util.Binary8StckInterval(this.data, 106);
    }

    public double q8acacpuSeconds() {
        return Util.ToSeconds(this.q8acacpu());
    }

    public long q8acacpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 106);
    }

    public Duration q8acaela() {
        return Util.Binary8StckInterval(this.data, 114);
    }

    public double q8acaelaSeconds() {
        return Util.ToSeconds(this.q8acaela());
    }

    public long q8acaelaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 114);
    }

    public Duration q8acawat() {
        return Util.Binary8StckInterval(this.data, 122);
    }

    public double q8acawatSeconds() {
        return Util.ToSeconds(this.q8acawat());
    }

    public long q8acawatRawValue() {
        return Util.ConvertSignedBinary8(this.data, 122);
    }

    public long q8acinsc() {
        return Util.ConvertUnsignedBinary8(this.data, 130);
    }

    public BigInteger q8acinscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 130);
    }

    public long q8acupdc() {
        return Util.ConvertUnsignedBinary8(this.data, 138);
    }

    public BigInteger q8acupdcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 138);
    }

    public long q8acdelc() {
        return Util.ConvertUnsignedBinary8(this.data, 146);
    }

    public BigInteger q8acdelcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 146);
    }

    public long q8acdrpc() {
        return Util.ConvertUnsignedBinary8(this.data, 154);
    }

    public BigInteger q8acdrpcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 154);
    }

    public long q8accrtc() {
        return Util.ConvertUnsignedBinary8(this.data, 162);
    }

    public BigInteger q8accrtcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 162);
    }

    public long q8accmtc() {
        return Util.ConvertUnsignedBinary8(this.data, 170);
    }

    public BigInteger q8accmtcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 170);
    }

    public long q8acrbkc() {
        return Util.ConvertUnsignedBinary8(this.data, 178);
    }

    public BigInteger q8acrbkcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 178);
    }

    public long q8acopnc() {
        return Util.ConvertUnsignedBinary8(this.data, 186);
    }

    public BigInteger q8acopncAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 186);
    }

    public long q8acrowi() {
        return Util.ConvertUnsignedBinary8(this.data, 194);
    }

    public BigInteger q8acrowiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 194);
    }

    public long q8acrowu() {
        return Util.ConvertUnsignedBinary8(this.data, 202);
    }

    public BigInteger q8acrowuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 202);
    }

    public long q8acrowd() {
        return Util.ConvertUnsignedBinary8(this.data, 210);
    }

    public BigInteger q8acrowdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 210);
    }

    public long q8acrowc() {
        return Util.ConvertUnsignedBinary8(this.data, 218);
    }

    public BigInteger q8acrowcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 218);
    }

    public Duration q8actwdp() {
        return Util.Binary8StckInterval(this.data, 232);
    }

    public double q8actwdpSeconds() {
        return Util.ToSeconds(this.q8actwdp());
    }

    public long q8actwdpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 232);
    }

    public long q8acnwdp() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger q8acnwdpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public static Q8ac create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Q8ac(Data2, offset, length, parent);
    }

    static enum Field {
        q8acnameOff(0, 2),
        q8acprid(2, 8),
        q8acconn(10, 4),
        q8acreq(14, 4),
        q8actout(18, 4),
        q8acfail(22, 4),
        q8acbyts(26, 8),
        q8acbytr(34, 8),
        q8acmsgs(42, 4),
        q8acmsgr(46, 4),
        q8acblks(50, 4),
        q8acblkr(54, 4),
        q8acrows(58, 8),
        q8acrowr(66, 8),
        q8acscpu(74, 8),
        q8acsela(82, 8),
        q8actcpu(90, 8),
        q8actela(98, 8),
        q8acacpu(106, 8),
        q8acaela(114, 8),
        q8acawat(122, 8),
        q8acinsc(130, 8),
        q8acupdc(138, 8),
        q8acdelc(146, 8),
        q8acdrpc(154, 8),
        q8accrtc(162, 8),
        q8accmtc(170, 8),
        q8acrbkc(178, 8),
        q8acopnc(186, 8),
        q8acrowi(194, 8),
        q8acrowu(202, 8),
        q8acrowd(210, 8),
        q8acrowc(218, 8),
        q8actwdp(232, 8),
        q8acnwdp(240, 8);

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

