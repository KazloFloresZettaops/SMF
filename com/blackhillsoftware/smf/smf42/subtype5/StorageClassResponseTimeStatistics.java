/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype6.SynchronousIoStatistics;
import java.math.BigInteger;
import java.time.Duration;

public final class StorageClassResponseTimeStatistics
extends SmfData {
    public static final int SMF4205A_LEN = 160;
    private SynchronousIoStatistics m_synchronousIoStatistics = null;

    private StorageClassResponseTimeStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
        if (length > Field.s42scsnl.offset + Field.s42scsnl.length && this.s42scsno() != 0) {
            this.m_synchronousIoStatistics = SynchronousIoStatistics.create(Data2, this.s42scsno(), this.s42scsnl());
        }
    }

    public int s42scrnl() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String s42scrnn() {
        if (this.data.length >= 2 + this.s42scrnl()) {
            return Util.ConvertEbcdic(this.data, 2, this.s42scrnl());
        }
        return null;
    }

    public Duration s42scior() {
        return Util.Binary4x128US(this.data, 32);
    }

    public double s42sciorSeconds() {
        return Util.ToSeconds(this.s42scior());
    }

    public long s42sciorRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public Duration s42scioc() {
        return Util.Binary4x128US(this.data, 36);
    }

    public double s42sciocSeconds() {
        return Util.ToSeconds(this.s42scioc());
    }

    public long s42sciocRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public Duration s42sciop() {
        return Util.Binary4x128US(this.data, 40);
    }

    public double s42sciopSeconds() {
        return Util.ToSeconds(this.s42sciop());
    }

    public long s42sciopRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public Duration s42sciod() {
        return Util.Binary4x128US(this.data, 44);
    }

    public double s42sciodSeconds() {
        return Util.ToSeconds(this.s42sciod());
    }

    public long s42sciodRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public Duration s42scioq() {
        return Util.Binary4x128US(this.data, 48);
    }

    public double s42scioqSeconds() {
        return Util.ToSeconds(this.s42scioq());
    }

    public long s42scioqRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s42scion() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s42sccnd() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s42schit() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s42scwcn() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s42scwhi() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s42scseq() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s42scrlc() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s42scicl() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public Duration s42scdao() {
        return Util.Binary4x128US(this.data, 84);
    }

    public double s42scdaoSeconds() {
        return Util.ToSeconds(this.s42scdao());
    }

    public long s42scdaoRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration s42scrdd() {
        return Util.Binary4x128US(this.data, 88);
    }

    public double s42scrddSeconds() {
        return Util.ToSeconds(this.s42scrdd());
    }

    public long s42scrddRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long s42scrdt() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long s42schrd() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long s42schwr() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public Duration s42scr1u() {
        return Util.Binary4US(this.data, 104);
    }

    public double s42scr1uSeconds() {
        return Util.ToSeconds(this.s42scr1u());
    }

    public long s42scr1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public Duration s42scc1u() {
        return Util.Binary4US(this.data, 108);
    }

    public double s42scc1uSeconds() {
        return Util.ToSeconds(this.s42scc1u());
    }

    public long s42scc1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public Duration s42scp1u() {
        return Util.Binary4US(this.data, 112);
    }

    public double s42scp1uSeconds() {
        return Util.ToSeconds(this.s42scp1u());
    }

    public long s42scp1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public Duration s42scd1u() {
        return Util.Binary4US(this.data, 116);
    }

    public double s42scd1uSeconds() {
        return Util.ToSeconds(this.s42scd1u());
    }

    public long s42scd1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public Duration s42scq1u() {
        return Util.Binary4US(this.data, 120);
    }

    public double s42scq1uSeconds() {
        return Util.ToSeconds(this.s42scq1u());
    }

    public long s42scq1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public Duration s42sca1u() {
        return Util.Binary4US(this.data, 124);
    }

    public double s42sca1uSeconds() {
        return Util.ToSeconds(this.s42sca1u());
    }

    public long s42sca1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public Duration s42sct1u() {
        return Util.Binary4US(this.data, 128);
    }

    public double s42sct1uSeconds() {
        return Util.ToSeconds(this.s42sct1u());
    }

    public long s42sct1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public Duration s42scb1u() {
        return Util.Binary4US(this.data, 132);
    }

    public double s42scb1uSeconds() {
        return Util.ToSeconds(this.s42scb1u());
    }

    public long s42scb1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public Duration s42scm1u() {
        return Util.Binary4US(this.data, 136);
    }

    public double s42scm1uSeconds() {
        return Util.ToSeconds(this.s42scm1u());
    }

    public long s42scm1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public int s42scsno() {
        return Util.ConvertSignedBinary4(this.data, 140);
    }

    public int s42scsnl() {
        return Util.ConvertUnsignedBinary2(this.data, 144);
    }

    public long s42sccnt() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public Duration s42sccrp() {
        return Util.Binary8USSeconds(this.data, 152);
    }

    public double s42sccrpSeconds() {
        return Util.ToSeconds(this.s42sccrp());
    }

    public BigInteger s42sccrpRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public SynchronousIoStatistics synchronousIoStatistics() {
        return this.m_synchronousIoStatistics;
    }

    public static StorageClassResponseTimeStatistics create(byte[] Data2, int offset, int length) {
        return new StorageClassResponseTimeStatistics(Data2, offset, length);
    }

    static enum Field {
        s42scrnl(0, 2),
        s42scrnn(2, 0),
        s42scior(32, 4),
        s42scioc(36, 4),
        s42sciop(40, 4),
        s42sciod(44, 4),
        s42scioq(48, 4),
        s42scion(52, 4),
        s42sccnd(56, 4),
        s42schit(60, 4),
        s42scwcn(64, 4),
        s42scwhi(68, 4),
        s42scseq(72, 4),
        s42scrlc(76, 4),
        s42scicl(80, 4),
        s42scdao(84, 4),
        s42scrdd(88, 4),
        s42scrdt(92, 4),
        s42schrd(96, 4),
        s42schwr(100, 4),
        s42scr1u(104, 4),
        s42scc1u(108, 4),
        s42scp1u(112, 4),
        s42scd1u(116, 4),
        s42scq1u(120, 4),
        s42sca1u(124, 4),
        s42sct1u(128, 4),
        s42scb1u(132, 4),
        s42scm1u(136, 4),
        s42scsno(140, 4),
        s42scsnl(144, 2),
        s42sccnt(148, 4),
        s42sccrp(152, 8);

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

