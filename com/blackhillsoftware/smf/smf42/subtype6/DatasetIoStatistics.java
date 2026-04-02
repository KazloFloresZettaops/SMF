/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class DatasetIoStatistics
extends SmfData {
    public static final int S42DSIO_LEN = 152;

    private DatasetIoStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration s42dsior() {
        return Util.Binary4x128US(this.data, 0);
    }

    public double s42dsiorSeconds() {
        return Util.ToSeconds(this.s42dsior());
    }

    public long s42dsiorRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration s42dsioc() {
        return Util.Binary4x128US(this.data, 4);
    }

    public double s42dsiocSeconds() {
        return Util.ToSeconds(this.s42dsioc());
    }

    public long s42dsiocRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration s42dsiop() {
        return Util.Binary4x128US(this.data, 8);
    }

    public double s42dsiopSeconds() {
        return Util.ToSeconds(this.s42dsiop());
    }

    public long s42dsiopRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42dsiod() {
        return Util.Binary4x128US(this.data, 12);
    }

    public double s42dsiodSeconds() {
        return Util.ToSeconds(this.s42dsiod());
    }

    public long s42dsiodRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42dsioq() {
        return Util.Binary4x128US(this.data, 16);
    }

    public double s42dsioqSeconds() {
        return Util.ToSeconds(this.s42dsioq());
    }

    public long s42dsioqRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42dsion() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42dscnd() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42dshts() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42dswcn() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42dswhi() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42dsseq() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42dsrlc() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42dsicl() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public Duration s42dsdao() {
        return Util.Binary4x128US(this.data, 52);
    }

    public double s42dsdaoSeconds() {
        return Util.ToSeconds(this.s42dsdao());
    }

    public long s42dsdaoRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public Duration s42dsmxr() {
        return Util.Binary4x128US(this.data, 56);
    }

    public double s42dsmxrSeconds() {
        return Util.ToSeconds(this.s42dsmxr());
    }

    public long s42dsmxrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public Duration s42dsmxs() {
        return Util.Binary4x128US(this.data, 60);
    }

    public double s42dsmxsSeconds() {
        return Util.ToSeconds(this.s42dsmxs());
    }

    public long s42dsmxsRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public Duration s42dsrdd() {
        return Util.Binary4x128US(this.data, 64);
    }

    public double s42dsrddSeconds() {
        return Util.ToSeconds(this.s42dsrdd());
    }

    public long s42dsrddRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s42dsrdt() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s42dshrd() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s42dshwr() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public Duration s42dsr1u() {
        return Util.Binary4US(this.data, 80);
    }

    public double s42dsr1uSeconds() {
        return Util.ToSeconds(this.s42dsr1u());
    }

    public long s42dsr1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public Duration s42dsc1u() {
        return Util.Binary4US(this.data, 84);
    }

    public double s42dsc1uSeconds() {
        return Util.ToSeconds(this.s42dsc1u());
    }

    public long s42dsc1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration s42dsp1u() {
        return Util.Binary4US(this.data, 88);
    }

    public double s42dsp1uSeconds() {
        return Util.ToSeconds(this.s42dsp1u());
    }

    public long s42dsp1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public Duration s42dsd1u() {
        return Util.Binary4US(this.data, 92);
    }

    public double s42dsd1uSeconds() {
        return Util.ToSeconds(this.s42dsd1u());
    }

    public long s42dsd1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration s42dsq1u() {
        return Util.Binary4US(this.data, 96);
    }

    public double s42dsq1uSeconds() {
        return Util.ToSeconds(this.s42dsq1u());
    }

    public long s42dsq1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public Duration s42dsa1u() {
        return Util.Binary4US(this.data, 100);
    }

    public double s42dsa1uSeconds() {
        return Util.ToSeconds(this.s42dsa1u());
    }

    public long s42dsa1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public Duration s42dst1u() {
        return Util.Binary4US(this.data, 104);
    }

    public double s42dst1uSeconds() {
        return Util.ToSeconds(this.s42dst1u());
    }

    public long s42dst1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public Duration s42dsb1u() {
        return Util.Binary4US(this.data, 108);
    }

    public double s42dsb1uSeconds() {
        return Util.ToSeconds(this.s42dsb1u());
    }

    public long s42dsb1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public Duration s42dsm1u() {
        return Util.Binary4US(this.data, 112);
    }

    public double s42dsm1uSeconds() {
        return Util.ToSeconds(this.s42dsm1u());
    }

    public long s42dsm1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long s42dsios() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long s42dscnt() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public Duration s42dsrru() {
        return Util.Binary4US(this.data, 124);
    }

    public double s42dsrruSeconds() {
        return Util.ToSeconds(this.s42dsrru());
    }

    public long s42dsrruRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public Duration s42dsrsu() {
        return Util.Binary4US(this.data, 128);
    }

    public double s42dsrsuSeconds() {
        return Util.ToSeconds(this.s42dsrsu());
    }

    public long s42dsrsuRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public Duration s42snavgardelay() {
        return Util.Binary4US(this.data, 132);
    }

    public double s42snavgardelaySeconds() {
        return Util.ToSeconds(this.s42snavgardelay());
    }

    public long s42snavgardelayRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long s42snardelaycount() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public int s42dsmxi() {
        return Util.ConvertUnsignedBinary2(this.data, 140);
    }

    public Duration s42dscrp() {
        return Util.Binary8USSeconds(this.data, 144);
    }

    public double s42dscrpSeconds() {
        return Util.ToSeconds(this.s42dscrp());
    }

    public BigInteger s42dscrpRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public static DatasetIoStatistics create(byte[] Data2, int offset, int length) {
        return new DatasetIoStatistics(Data2, offset, length);
    }

    static enum Field {
        s42dsior(0, 4),
        s42dsioc(4, 4),
        s42dsiop(8, 4),
        s42dsiod(12, 4),
        s42dsioq(16, 4),
        s42dsion(20, 4),
        s42dscnd(24, 4),
        s42dshts(28, 4),
        s42dswcn(32, 4),
        s42dswhi(36, 4),
        s42dsseq(40, 4),
        s42dsrlc(44, 4),
        s42dsicl(48, 4),
        s42dsdao(52, 4),
        s42dsmxr(56, 4),
        s42dsmxs(60, 4),
        s42dsrdd(64, 4),
        s42dsrdt(68, 4),
        s42dshrd(72, 4),
        s42dshwr(76, 4),
        s42dsr1u(80, 4),
        s42dsc1u(84, 4),
        s42dsp1u(88, 4),
        s42dsd1u(92, 4),
        s42dsq1u(96, 4),
        s42dsa1u(100, 4),
        s42dst1u(104, 4),
        s42dsb1u(108, 4),
        s42dsm1u(112, 4),
        s42dsios(116, 4),
        s42dscnt(120, 4),
        s42dsrru(124, 4),
        s42dsrsu(128, 4),
        s42snavgardelay(132, 4),
        s42snardelaycount(136, 4),
        s42dsmxi(140, 2),
        s42dscrp(144, 8);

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

