/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class VtocIndexIoStatistics
extends SmfData {
    public static final int SMF4205D_LEN = 128;

    private VtocIndexIoStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration s42vxior() {
        return Util.Binary4x128US(this.data, 0);
    }

    public double s42vxiorSeconds() {
        return Util.ToSeconds(this.s42vxior());
    }

    public long s42vxiorRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration s42vxioc() {
        return Util.Binary4x128US(this.data, 4);
    }

    public double s42vxiocSeconds() {
        return Util.ToSeconds(this.s42vxioc());
    }

    public long s42vxiocRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration s42vxiop() {
        return Util.Binary4x128US(this.data, 8);
    }

    public double s42vxiopSeconds() {
        return Util.ToSeconds(this.s42vxiop());
    }

    public long s42vxiopRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42vxiod() {
        return Util.Binary4x128US(this.data, 12);
    }

    public double s42vxiodSeconds() {
        return Util.ToSeconds(this.s42vxiod());
    }

    public long s42vxiodRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42vxioq() {
        return Util.Binary4x128US(this.data, 16);
    }

    public double s42vxioqSeconds() {
        return Util.ToSeconds(this.s42vxioq());
    }

    public long s42vxioqRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42vxion() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42vxcnd() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42vxhit() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42vxwcn() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42vxwhi() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42vxseq() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42vxrlc() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42vxicl() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public Duration s42vxdao() {
        return Util.Binary4x128US(this.data, 52);
    }

    public double s42vxdaoSeconds() {
        return Util.ToSeconds(this.s42vxdao());
    }

    public long s42vxdaoRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public Duration s42vxrdd() {
        return Util.Binary4x128US(this.data, 56);
    }

    public double s42vxrddSeconds() {
        return Util.ToSeconds(this.s42vxrdd());
    }

    public long s42vxrddRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s42vxrdt() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s42vxhrd() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s42vxhwr() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public Duration s42vxr1u() {
        return Util.Binary4US(this.data, 72);
    }

    public double s42vxr1uSeconds() {
        return Util.ToSeconds(this.s42vxr1u());
    }

    public long s42vxr1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public Duration s42vxc1u() {
        return Util.Binary4US(this.data, 76);
    }

    public double s42vxc1uSeconds() {
        return Util.ToSeconds(this.s42vxc1u());
    }

    public long s42vxc1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public Duration s42vxp1u() {
        return Util.Binary4US(this.data, 80);
    }

    public double s42vxp1uSeconds() {
        return Util.ToSeconds(this.s42vxp1u());
    }

    public long s42vxp1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public Duration s42vxd1u() {
        return Util.Binary4US(this.data, 84);
    }

    public double s42vxd1uSeconds() {
        return Util.ToSeconds(this.s42vxd1u());
    }

    public long s42vxd1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration s42vxq1u() {
        return Util.Binary4US(this.data, 88);
    }

    public double s42vxq1uSeconds() {
        return Util.ToSeconds(this.s42vxq1u());
    }

    public long s42vxq1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public Duration s42vxa1u() {
        return Util.Binary4US(this.data, 92);
    }

    public double s42vxa1uSeconds() {
        return Util.ToSeconds(this.s42vxa1u());
    }

    public long s42vxa1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration s42vxt1u() {
        return Util.Binary4US(this.data, 96);
    }

    public double s42vxt1uSeconds() {
        return Util.ToSeconds(this.s42vxt1u());
    }

    public long s42vxt1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public Duration s42vxb1u() {
        return Util.Binary4US(this.data, 100);
    }

    public double s42vxb1uSeconds() {
        return Util.ToSeconds(this.s42vxb1u());
    }

    public long s42vxb1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public Duration s42vxm1u() {
        return Util.Binary4US(this.data, 104);
    }

    public double s42vxm1uSeconds() {
        return Util.ToSeconds(this.s42vxm1u());
    }

    public long s42vxm1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public static VtocIndexIoStatistics create(byte[] Data2, int offset, int length) {
        return new VtocIndexIoStatistics(Data2, offset, length);
    }

    static enum Field {
        s42vxior(0, 4),
        s42vxioc(4, 4),
        s42vxiop(8, 4),
        s42vxiod(12, 4),
        s42vxioq(16, 4),
        s42vxion(20, 4),
        s42vxcnd(24, 4),
        s42vxhit(28, 4),
        s42vxwcn(32, 4),
        s42vxwhi(36, 4),
        s42vxseq(40, 4),
        s42vxrlc(44, 4),
        s42vxicl(48, 4),
        s42vxdao(52, 4),
        s42vxrdd(56, 4),
        s42vxrdt(60, 4),
        s42vxhrd(64, 4),
        s42vxhwr(68, 4),
        s42vxr1u(72, 4),
        s42vxc1u(76, 4),
        s42vxp1u(80, 4),
        s42vxd1u(84, 4),
        s42vxq1u(88, 4),
        s42vxa1u(92, 4),
        s42vxt1u(96, 4),
        s42vxb1u(100, 4),
        s42vxm1u(104, 4);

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

