/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class VtocDataIoStatistics
extends SmfData {
    public static final int SMF4205C_LEN = 128;

    private VtocDataIoStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration s42vdior() {
        return Util.Binary4x128US(this.data, 0);
    }

    public double s42vdiorSeconds() {
        return Util.ToSeconds(this.s42vdior());
    }

    public long s42vdiorRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration s42vdioc() {
        return Util.Binary4x128US(this.data, 4);
    }

    public double s42vdiocSeconds() {
        return Util.ToSeconds(this.s42vdioc());
    }

    public long s42vdiocRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration s42vdiop() {
        return Util.Binary4x128US(this.data, 8);
    }

    public double s42vdiopSeconds() {
        return Util.ToSeconds(this.s42vdiop());
    }

    public long s42vdiopRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42vdiod() {
        return Util.Binary4x128US(this.data, 12);
    }

    public double s42vdiodSeconds() {
        return Util.ToSeconds(this.s42vdiod());
    }

    public long s42vdiodRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42vdioq() {
        return Util.Binary4x128US(this.data, 16);
    }

    public double s42vdioqSeconds() {
        return Util.ToSeconds(this.s42vdioq());
    }

    public long s42vdioqRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42vdion() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42vdcnd() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42vdhit() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42vdwcn() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42vdwhi() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42vdseq() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42vdrlc() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42vdicl() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public Duration s42vddao() {
        return Util.Binary4x128US(this.data, 52);
    }

    public double s42vddaoSeconds() {
        return Util.ToSeconds(this.s42vddao());
    }

    public long s42vddaoRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public Duration s42vdrdd() {
        return Util.Binary4x128US(this.data, 56);
    }

    public double s42vdrddSeconds() {
        return Util.ToSeconds(this.s42vdrdd());
    }

    public long s42vdrddRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s42vdrdt() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s42vdhrd() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s42vdhwr() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public Duration s42vdr1u() {
        return Util.Binary4US(this.data, 72);
    }

    public double s42vdr1uSeconds() {
        return Util.ToSeconds(this.s42vdr1u());
    }

    public long s42vdr1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public Duration s42vdc1u() {
        return Util.Binary4US(this.data, 76);
    }

    public double s42vdc1uSeconds() {
        return Util.ToSeconds(this.s42vdc1u());
    }

    public long s42vdc1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public Duration s42vdp1u() {
        return Util.Binary4US(this.data, 80);
    }

    public double s42vdp1uSeconds() {
        return Util.ToSeconds(this.s42vdp1u());
    }

    public long s42vdp1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public Duration s42vdd1u() {
        return Util.Binary4US(this.data, 84);
    }

    public double s42vdd1uSeconds() {
        return Util.ToSeconds(this.s42vdd1u());
    }

    public long s42vdd1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration s42vdq1u() {
        return Util.Binary4US(this.data, 88);
    }

    public double s42vdq1uSeconds() {
        return Util.ToSeconds(this.s42vdq1u());
    }

    public long s42vdq1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public Duration s42vda1u() {
        return Util.Binary4US(this.data, 92);
    }

    public double s42vda1uSeconds() {
        return Util.ToSeconds(this.s42vda1u());
    }

    public long s42vda1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration s42vdt1u() {
        return Util.Binary4US(this.data, 96);
    }

    public double s42vdt1uSeconds() {
        return Util.ToSeconds(this.s42vdt1u());
    }

    public long s42vdt1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public Duration s42vdb1u() {
        return Util.Binary4US(this.data, 100);
    }

    public double s42vdb1uSeconds() {
        return Util.ToSeconds(this.s42vdb1u());
    }

    public long s42vdb1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public Duration s42vdm1u() {
        return Util.Binary4US(this.data, 104);
    }

    public double s42vdm1uSeconds() {
        return Util.ToSeconds(this.s42vdm1u());
    }

    public long s42vdm1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public static VtocDataIoStatistics create(byte[] Data2, int offset, int length) {
        return new VtocDataIoStatistics(Data2, offset, length);
    }

    static enum Field {
        s42vdior(0, 4),
        s42vdioc(4, 4),
        s42vdiop(8, 4),
        s42vdiod(12, 4),
        s42vdioq(16, 4),
        s42vdion(20, 4),
        s42vdcnd(24, 4),
        s42vdhit(28, 4),
        s42vdwcn(32, 4),
        s42vdwhi(36, 4),
        s42vdseq(40, 4),
        s42vdrlc(44, 4),
        s42vdicl(48, 4),
        s42vddao(52, 4),
        s42vdrdd(56, 4),
        s42vdrdt(60, 4),
        s42vdhrd(64, 4),
        s42vdhwr(68, 4),
        s42vdr1u(72, 4),
        s42vdc1u(76, 4),
        s42vdp1u(80, 4),
        s42vdd1u(84, 4),
        s42vdq1u(88, 4),
        s42vda1u(92, 4),
        s42vdt1u(96, 4),
        s42vdb1u(100, 4),
        s42vdm1u(104, 4);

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

