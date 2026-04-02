/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class VvdsIoStatistics
extends SmfData {
    public static final int SMF4205E_LEN = 128;

    private VvdsIoStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration s42vvior() {
        return Util.Binary4x128US(this.data, 0);
    }

    public double s42vviorSeconds() {
        return Util.ToSeconds(this.s42vvior());
    }

    public long s42vviorRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration s42vvioc() {
        return Util.Binary4x128US(this.data, 4);
    }

    public double s42vviocSeconds() {
        return Util.ToSeconds(this.s42vvioc());
    }

    public long s42vviocRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration s42vviop() {
        return Util.Binary4x128US(this.data, 8);
    }

    public double s42vviopSeconds() {
        return Util.ToSeconds(this.s42vviop());
    }

    public long s42vviopRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration s42vviod() {
        return Util.Binary4x128US(this.data, 12);
    }

    public double s42vviodSeconds() {
        return Util.ToSeconds(this.s42vviod());
    }

    public long s42vviodRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42vvioq() {
        return Util.Binary4x128US(this.data, 16);
    }

    public double s42vvioqSeconds() {
        return Util.ToSeconds(this.s42vvioq());
    }

    public long s42vvioqRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s42vvion() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s42vvcnd() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s42vvhit() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s42vvwcn() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s42vvwhi() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s42vvseq() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s42vvrlc() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s42vvicl() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public Duration s42vvdao() {
        return Util.Binary4x128US(this.data, 52);
    }

    public double s42vvdaoSeconds() {
        return Util.ToSeconds(this.s42vvdao());
    }

    public long s42vvdaoRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public Duration s42vvrdd() {
        return Util.Binary4x128US(this.data, 56);
    }

    public double s42vvrddSeconds() {
        return Util.ToSeconds(this.s42vvrdd());
    }

    public long s42vvrddRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s42vvrdt() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s42vvhrd() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s42vvhwr() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public Duration s42vvr1u() {
        return Util.Binary4US(this.data, 72);
    }

    public double s42vvr1uSeconds() {
        return Util.ToSeconds(this.s42vvr1u());
    }

    public long s42vvr1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public Duration s42vvc1u() {
        return Util.Binary4US(this.data, 76);
    }

    public double s42vvc1uSeconds() {
        return Util.ToSeconds(this.s42vvc1u());
    }

    public long s42vvc1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public Duration s42vvp1u() {
        return Util.Binary4US(this.data, 80);
    }

    public double s42vvp1uSeconds() {
        return Util.ToSeconds(this.s42vvp1u());
    }

    public long s42vvp1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public Duration s42vvd1u() {
        return Util.Binary4US(this.data, 84);
    }

    public double s42vvd1uSeconds() {
        return Util.ToSeconds(this.s42vvd1u());
    }

    public long s42vvd1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration s42vvq1u() {
        return Util.Binary4US(this.data, 88);
    }

    public double s42vvq1uSeconds() {
        return Util.ToSeconds(this.s42vvq1u());
    }

    public long s42vvq1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public Duration s42vva1u() {
        return Util.Binary4US(this.data, 92);
    }

    public double s42vva1uSeconds() {
        return Util.ToSeconds(this.s42vva1u());
    }

    public long s42vva1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration s42vvt1u() {
        return Util.Binary4US(this.data, 96);
    }

    public double s42vvt1uSeconds() {
        return Util.ToSeconds(this.s42vvt1u());
    }

    public long s42vvt1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public Duration s42vvb1u() {
        return Util.Binary4US(this.data, 100);
    }

    public double s42vvb1uSeconds() {
        return Util.ToSeconds(this.s42vvb1u());
    }

    public long s42vvb1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public Duration s42vvm1u() {
        return Util.Binary4US(this.data, 104);
    }

    public double s42vvm1uSeconds() {
        return Util.ToSeconds(this.s42vvm1u());
    }

    public long s42vvm1uRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public static VvdsIoStatistics create(byte[] Data2, int offset, int length) {
        return new VvdsIoStatistics(Data2, offset, length);
    }

    static enum Field {
        s42vvior(0, 4),
        s42vvioc(4, 4),
        s42vviop(8, 4),
        s42vviod(12, 4),
        s42vvioq(16, 4),
        s42vvion(20, 4),
        s42vvcnd(24, 4),
        s42vvhit(28, 4),
        s42vvwcn(32, 4),
        s42vvwhi(36, 4),
        s42vvseq(40, 4),
        s42vvrlc(44, 4),
        s42vvicl(48, 4),
        s42vvdao(52, 4),
        s42vvrdd(56, 4),
        s42vvrdt(60, 4),
        s42vvhrd(64, 4),
        s42vvhwr(68, 4),
        s42vvr1u(72, 4),
        s42vvc1u(76, 4),
        s42vvp1u(80, 4),
        s42vvd1u(84, 4),
        s42vvq1u(88, 4),
        s42vva1u(92, 4),
        s42vvt1u(96, 4),
        s42vvb1u(100, 4),
        s42vvm1u(104, 4);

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

