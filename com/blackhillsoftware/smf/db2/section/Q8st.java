/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.Q8stnameD;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;
import java.time.ZonedDateTime;

public final class Q8st
extends SmfData {
    private boolean utf8;
    private Q8stnameD m_Q8stnameD = null;
    public static final int Q8STCON = 128;
    public static final int Q8STEND = 888;

    private Q8st(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.utf8 = parent.qwhs().qwhsUnicode();
        if (this.data.length >= Field.q8stnameOff.offset + Field.q8stnameOff.length && this.q8stnameOff() != 0) {
            this.m_Q8stnameD = Q8stnameD.create(Data2, offset + this.q8stnameOff(), Util.ConvertUnsignedBinary2(Data2, offset + this.q8stnameOff()) + 2, this.utf8);
        }
    }

    public int q8stnameOff() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String q8stname() {
        if (this.m_Q8stnameD != null) {
            return this.m_Q8stnameD.q8stnameVar();
        }
        return null;
    }

    public String q8stprid() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public int q8stflg() {
        return Util.ConvertUnsignedBinary1(this.data, 10);
    }

    public boolean q8stcon() {
        return Util.ConvertFlag(this.data, this.q8stflg(), 128);
    }

    public long q8stconn() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger q8stconnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long q8streq() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger q8streqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long q8sttout() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger q8sttoutAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long q8stfail() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger q8stfailAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long q8stbyts() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger q8stbytsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long q8stbytr() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger q8stbytrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long q8stmsgs() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger q8stmsgsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long q8stmsgr() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger q8stmsgrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long q8stblks() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger q8stblksAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long q8stblkr() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger q8stblkrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long q8strows() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger q8strowsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long q8strowr() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger q8strowrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public Duration q8stscpu() {
        return Util.Binary8StckInterval(this.data, 112);
    }

    public double q8stscpuSeconds() {
        return Util.ToSeconds(this.q8stscpu());
    }

    public long q8stscpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 112);
    }

    public Duration q8stsela() {
        return Util.Binary8StckInterval(this.data, 120);
    }

    public double q8stselaSeconds() {
        return Util.ToSeconds(this.q8stsela());
    }

    public long q8stselaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 120);
    }

    public Duration q8sttcpu() {
        return Util.Binary8StckInterval(this.data, 128);
    }

    public double q8sttcpuSeconds() {
        return Util.ToSeconds(this.q8sttcpu());
    }

    public long q8sttcpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 128);
    }

    public Duration q8sttela() {
        return Util.Binary8StckInterval(this.data, 136);
    }

    public double q8sttelaSeconds() {
        return Util.ToSeconds(this.q8sttela());
    }

    public long q8sttelaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 136);
    }

    public Duration q8stacpu() {
        return Util.Binary8StckInterval(this.data, 144);
    }

    public double q8stacpuSeconds() {
        return Util.ToSeconds(this.q8stacpu());
    }

    public long q8stacpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 144);
    }

    public Duration q8staela() {
        return Util.Binary8StckInterval(this.data, 152);
    }

    public double q8staelaSeconds() {
        return Util.ToSeconds(this.q8staela());
    }

    public long q8staelaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 152);
    }

    public int q8sttate() {
        return Util.ConvertUnsignedBinary1(this.data, 161);
    }

    public int q8stactv() {
        return Util.ConvertUnsignedBinary2(this.data, 162);
    }

    public int q8stmaxa() {
        return Util.ConvertUnsignedBinary2(this.data, 164);
    }

    public int q8stavgq03() {
        return Util.ConvertUnsignedBinary2(this.data, 166);
    }

    public int q8stmaxq() {
        return Util.ConvertUnsignedBinary2(this.data, 168);
    }

    public int q8stccpu() {
        return Util.ConvertUnsignedBinary2(this.data, 170);
    }

    public int q8stskew() {
        return Util.ConvertUnsignedBinary2(this.data, 172);
    }

    public int q8stwcpu() {
        return Util.ConvertUnsignedBinary2(this.data, 174);
    }

    public int q8stwnod() {
        return Util.ConvertUnsignedBinary2(this.data, 176);
    }

    public int q8stavgq24() {
        return Util.ConvertUnsignedBinary2(this.data, 178);
    }

    public Duration q8stquew() {
        return Util.Binary8USSeconds(this.data, 184);
    }

    public double q8stquewSeconds() {
        return Util.ToSeconds(this.q8stquew());
    }

    public BigInteger q8stquewRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public Duration q8stquem() {
        return Util.Binary8USSeconds(this.data, 192);
    }

    public double q8stquemSeconds() {
        return Util.ToSeconds(this.q8stquem());
    }

    public BigInteger q8stquemRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long q8stmips() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger q8stmipsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long q8stcors() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger q8stcorsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long q8stsreq() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger q8stsreqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long q8stfreq() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger q8stfreqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long q8stfinv() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger q8stfinvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long q8stdska() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger q8stdskaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long q8stdsku() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger q8stdskuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public long q8stdskb() {
        return Util.ConvertUnsignedBinary8(this.data, 256);
    }

    public BigInteger q8stdskbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public long q8stcpmu() {
        return Util.ConvertUnsignedBinary8(this.data, 264);
    }

    public BigInteger q8stcpmuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 264);
    }

    public long q8stnmds() {
        return Util.ConvertUnsignedBinary8(this.data, 272);
    }

    public BigInteger q8stnmdsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public long q8stwpmu() {
        return Util.ConvertUnsignedBinary8(this.data, 280);
    }

    public BigInteger q8stwpmuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 280);
    }

    public long q8stwsma() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger q8stwsmaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long q8stwsmu() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger q8stwsmuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long q8stwsmm() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger q8stwsmmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public Duration q8stawat() {
        return Util.Binary8StckInterval(this.data, 312);
    }

    public double q8stawatSeconds() {
        return Util.ToSeconds(this.q8stawat());
    }

    public long q8stawatRawValue() {
        return Util.ConvertSignedBinary8(this.data, 312);
    }

    public long q8stnqsa() {
        return Util.ConvertUnsignedBinary8(this.data, 320);
    }

    public BigInteger q8stnqsaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 320);
    }

    public long q8stnqfa() {
        return Util.ConvertUnsignedBinary8(this.data, 328);
    }

    public BigInteger q8stnqfaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 328);
    }

    public long q8stnqcs() {
        return Util.ConvertUnsignedBinary8(this.data, 336);
    }

    public BigInteger q8stnqcsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 336);
    }

    public long q8stactv64() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger q8stactv64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long q8stmnqs() {
        return Util.ConvertUnsignedBinary8(this.data, 352);
    }

    public BigInteger q8stmnqsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public long q8stmaxa64() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger q8stmaxa64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public Duration q8sttcqs() {
        return Util.Binary8StckInterval(this.data, 368);
    }

    public double q8sttcqsSeconds() {
        return Util.ToSeconds(this.q8sttcqs());
    }

    public long q8sttcqsRawValue() {
        return Util.ConvertSignedBinary8(this.data, 368);
    }

    public Duration q8sttcqa() {
        return Util.Binary8StckInterval(this.data, 376);
    }

    public double q8sttcqaSeconds() {
        return Util.ToSeconds(this.q8sttcqa());
    }

    public long q8sttcqaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 376);
    }

    public Duration q8sttcms() {
        return Util.Binary8StckInterval(this.data, 384);
    }

    public double q8sttcmsSeconds() {
        return Util.ToSeconds(this.q8sttcms());
    }

    public long q8sttcmsRawValue() {
        return Util.ConvertSignedBinary8(this.data, 384);
    }

    public Duration q8sttcma() {
        return Util.Binary8StckInterval(this.data, 392);
    }

    public double q8sttcmaSeconds() {
        return Util.ToSeconds(this.q8sttcma());
    }

    public long q8sttcmaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 392);
    }

    public long q8stdsa() {
        return Util.ConvertUnsignedBinary8(this.data, 400);
    }

    public BigInteger q8stdsaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public long q8stmaxq64() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger q8stmaxq64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public long q8stwnod64() {
        return Util.ConvertUnsignedBinary8(this.data, 416);
    }

    public BigInteger q8stwnod64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 416);
    }

    public long q8stcql() {
        return Util.ConvertUnsignedBinary8(this.data, 424);
    }

    public BigInteger q8stcqlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 424);
    }

    public long q8stccpu64() {
        return Util.ConvertUnsignedBinary8(this.data, 432);
    }

    public BigInteger q8stccpu64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 432);
    }

    public long q8stwcpu64() {
        return Util.ConvertUnsignedBinary8(this.data, 440);
    }

    public BigInteger q8stwcpu64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 440);
    }

    public Duration q8sttccs() {
        return Util.Binary8USSeconds(this.data, 448);
    }

    public double q8sttccsSeconds() {
        return Util.ToSeconds(this.q8sttccs());
    }

    public BigInteger q8sttccsRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 448);
    }

    public Duration q8sttcca() {
        return Util.Binary8USSeconds(this.data, 456);
    }

    public double q8sttccaSeconds() {
        return Util.ToSeconds(this.q8sttcca());
    }

    public BigInteger q8sttccaRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 456);
    }

    public long q8stnlrs() {
        return Util.ConvertUnsignedBinary8(this.data, 464);
    }

    public BigInteger q8stnlrsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 464);
    }

    public long q8stnlra() {
        return Util.ConvertUnsignedBinary8(this.data, 472);
    }

    public BigInteger q8stnlraAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 472);
    }

    public long q8stnlts() {
        return Util.ConvertUnsignedBinary8(this.data, 480);
    }

    public BigInteger q8stnltsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 480);
    }

    public long q8stnlta() {
        return Util.ConvertUnsignedBinary8(this.data, 488);
    }

    public BigInteger q8stnltaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 488);
    }

    public long q8stnbs() {
        return Util.ConvertUnsignedBinary8(this.data, 496);
    }

    public BigInteger q8stnbsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 496);
    }

    public long q8stnba() {
        return Util.ConvertUnsignedBinary8(this.data, 504);
    }

    public BigInteger q8stnbaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 504);
    }

    public long q8stnis() {
        return Util.ConvertUnsignedBinary8(this.data, 512);
    }

    public BigInteger q8stnisAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 512);
    }

    public long q8stnia() {
        return Util.ConvertUnsignedBinary8(this.data, 520);
    }

    public BigInteger q8stniaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 520);
    }

    public long q8stnus() {
        return Util.ConvertUnsignedBinary8(this.data, 528);
    }

    public BigInteger q8stnusAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 528);
    }

    public long q8stnua() {
        return Util.ConvertUnsignedBinary8(this.data, 536);
    }

    public BigInteger q8stnuaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 536);
    }

    public long q8stnds() {
        return Util.ConvertUnsignedBinary8(this.data, 544);
    }

    public BigInteger q8stndsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 544);
    }

    public long q8stnda() {
        return Util.ConvertUnsignedBinary8(this.data, 552);
    }

    public BigInteger q8stndaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 552);
    }

    public long q8stcrl() {
        return Util.ConvertUnsignedBinary8(this.data, 560);
    }

    public BigInteger q8stcrlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 560);
    }

    public int q8stcss() {
        return Util.ConvertUnsignedBinary1(this.data, 568);
    }

    public ZonedDateTime q8sttlsc() {
        return Util.Db2TimeStamp(this.data, 576);
    }

    public BigInteger q8sttlscRawValue() {
        return Util.ConvertBigInteger(this.data, 576, 10);
    }

    public ZonedDateTime q8sttart() {
        return Util.Db2TimeStamp(this.data, 586);
    }

    public BigInteger q8sttartRawValue() {
        return Util.ConvertBigInteger(this.data, 586, 10);
    }

    public ZonedDateTime q8sttatc() {
        return Util.Db2TimeStamp(this.data, 596);
    }

    public BigInteger q8sttatcRawValue() {
        return Util.ConvertBigInteger(this.data, 596, 10);
    }

    public long q8stinsc() {
        return Util.ConvertUnsignedBinary8(this.data, 608);
    }

    public BigInteger q8stinscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 608);
    }

    public long q8stupdc() {
        return Util.ConvertUnsignedBinary8(this.data, 616);
    }

    public BigInteger q8stupdcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 616);
    }

    public long q8stdelc() {
        return Util.ConvertUnsignedBinary8(this.data, 624);
    }

    public BigInteger q8stdelcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 624);
    }

    public long q8stdrpc() {
        return Util.ConvertUnsignedBinary8(this.data, 632);
    }

    public BigInteger q8stdrpcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 632);
    }

    public long q8stcrtc() {
        return Util.ConvertUnsignedBinary8(this.data, 640);
    }

    public BigInteger q8stcrtcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 640);
    }

    public long q8stcmtc() {
        return Util.ConvertUnsignedBinary8(this.data, 648);
    }

    public BigInteger q8stcmtcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 648);
    }

    public long q8strbkc() {
        return Util.ConvertUnsignedBinary8(this.data, 656);
    }

    public BigInteger q8strbkcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 656);
    }

    public long q8stopnc() {
        return Util.ConvertUnsignedBinary8(this.data, 664);
    }

    public BigInteger q8stopncAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 664);
    }

    public long q8sttmud() {
        return Util.ConvertUnsignedBinary8(this.data, 672);
    }

    public BigInteger q8sttmudAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 672);
    }

    public long q8sttmps() {
        return Util.ConvertUnsignedBinary8(this.data, 680);
    }

    public BigInteger q8sttmpsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 680);
    }

    public long q8stcqls() {
        return Util.ConvertUnsignedBinary8(this.data, 688);
    }

    public BigInteger q8stcqlsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 688);
    }

    public long q8stoflw() {
        return Util.ConvertUnsignedBinary8(this.data, 696);
    }

    public BigInteger q8stoflwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 696);
    }

    public long q8stabhr() {
        return Util.ConvertUnsignedBinary8(this.data, 704);
    }

    public BigInteger q8stabhrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 704);
    }

    public long q8stanui() {
        return Util.ConvertUnsignedBinary8(this.data, 712);
    }

    public BigInteger q8stanuiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 712);
    }

    public long q8stanuo() {
        return Util.ConvertUnsignedBinary8(this.data, 720);
    }

    public BigInteger q8stanuoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 720);
    }

    public long q8sttsa() {
        return Util.ConvertUnsignedBinary8(this.data, 728);
    }

    public BigInteger q8sttsaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public long q8stlsa() {
        return Util.ConvertUnsignedBinary8(this.data, 736);
    }

    public BigInteger q8stlsaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 736);
    }

    public long q8sttdps() {
        return Util.ConvertUnsignedBinary8(this.data, 744);
    }

    public BigInteger q8sttdpsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 744);
    }

    public long q8stedps() {
        return Util.ConvertUnsignedBinary8(this.data, 752);
    }

    public BigInteger q8stedpsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 752);
    }

    public long q8sttdpa() {
        return Util.ConvertUnsignedBinary8(this.data, 760);
    }

    public BigInteger q8sttdpaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 760);
    }

    public long q8stedpa() {
        return Util.ConvertUnsignedBinary8(this.data, 768);
    }

    public BigInteger q8stedpaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 768);
    }

    public long q8stvlcs() {
        return Util.ConvertUnsignedBinary8(this.data, 776);
    }

    public BigInteger q8stvlcsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 776);
    }

    public static Q8st create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Q8st(Data2, offset, length, parent);
    }

    static enum Field {
        q8stnameOff(0, 2),
        q8stprid(2, 8),
        q8stflg(10, 1),
        q8stconn(16, 8),
        q8streq(24, 8),
        q8sttout(32, 8),
        q8stfail(40, 8),
        q8stbyts(48, 8),
        q8stbytr(56, 8),
        q8stmsgs(64, 8),
        q8stmsgr(72, 8),
        q8stblks(80, 8),
        q8stblkr(88, 8),
        q8strows(96, 8),
        q8strowr(104, 8),
        q8stscpu(112, 8),
        q8stsela(120, 8),
        q8sttcpu(128, 8),
        q8sttela(136, 8),
        q8stacpu(144, 8),
        q8staela(152, 8),
        q8sttate(161, 1),
        q8stactv(162, 2),
        q8stmaxa(164, 2),
        q8stavgq03(166, 2),
        q8stmaxq(168, 2),
        q8stccpu(170, 2),
        q8stskew(172, 2),
        q8stwcpu(174, 2),
        q8stwnod(176, 2),
        q8stavgq24(178, 2),
        q8stquew(184, 8),
        q8stquem(192, 8),
        q8stmips(200, 8),
        q8stcors(208, 8),
        q8stsreq(216, 8),
        q8stfreq(224, 8),
        q8stfinv(232, 8),
        q8stdska(240, 8),
        q8stdsku(248, 8),
        q8stdskb(256, 8),
        q8stcpmu(264, 8),
        q8stnmds(272, 8),
        q8stwpmu(280, 8),
        q8stwsma(288, 8),
        q8stwsmu(296, 8),
        q8stwsmm(304, 8),
        q8stawat(312, 8),
        q8stnqsa(320, 8),
        q8stnqfa(328, 8),
        q8stnqcs(336, 8),
        q8stactv64(344, 8),
        q8stmnqs(352, 8),
        q8stmaxa64(360, 8),
        q8sttcqs(368, 8),
        q8sttcqa(376, 8),
        q8sttcms(384, 8),
        q8sttcma(392, 8),
        q8stdsa(400, 8),
        q8stmaxq64(408, 8),
        q8stwnod64(416, 8),
        q8stcql(424, 8),
        q8stccpu64(432, 8),
        q8stwcpu64(440, 8),
        q8sttccs(448, 8),
        q8sttcca(456, 8),
        q8stnlrs(464, 8),
        q8stnlra(472, 8),
        q8stnlts(480, 8),
        q8stnlta(488, 8),
        q8stnbs(496, 8),
        q8stnba(504, 8),
        q8stnis(512, 8),
        q8stnia(520, 8),
        q8stnus(528, 8),
        q8stnua(536, 8),
        q8stnds(544, 8),
        q8stnda(552, 8),
        q8stcrl(560, 8),
        q8stcss(568, 1),
        q8sttlsc(576, 10),
        q8sttart(586, 10),
        q8sttatc(596, 10),
        q8stinsc(608, 8),
        q8stupdc(616, 8),
        q8stdelc(624, 8),
        q8stdrpc(632, 8),
        q8stcrtc(640, 8),
        q8stcmtc(648, 8),
        q8strbkc(656, 8),
        q8stopnc(664, 8),
        q8sttmud(672, 8),
        q8sttmps(680, 8),
        q8stcqls(688, 8),
        q8stoflw(696, 8),
        q8stabhr(704, 8),
        q8stanui(712, 8),
        q8stanuo(720, 8),
        q8sttsa(728, 8),
        q8stlsa(736, 8),
        q8sttdps(744, 8),
        q8stedps(752, 8),
        q8sttdpa(760, 8),
        q8stedpa(768, 8),
        q8stvlcs(776, 8);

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

