/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.LocalDateTime;

public final class ControlUnitCacheSummary
extends SmfData {
    public static final int SMF42ENH = 128;
    public static final int SMF4202A_LEN = 88;

    private ControlUnitCacheSummary(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42scs() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf42ncs() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public int smf42cid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public long smf42css() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf42ssa() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf42sap() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf42ssu() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf42nsz() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf42spr() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public int smf42ssf() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public boolean smf42enh() {
        return Util.ConvertFlag(this.data, this.smf42ssf(), 128);
    }

    public long smf42lct() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf42lfw() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf42lrh() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long smf42lwm() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public LocalDateTime smf42lts() {
        return Util.Binary8_yyddhmsh(this.data, 48);
    }

    public BigInteger smf42ltsRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public int smf42lyy() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public int smf42ldd() {
        return Util.ConvertUnsignedBinary2(this.data, 50);
    }

    public long smf42ltm() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf42cct() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf42cfw() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf42crh() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf42cwm() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public LocalDateTime smf42cts() {
        return Util.Binary8_yyddhmsh(this.data, 72);
    }

    public BigInteger smf42ctsRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public int smf42cyy() {
        return Util.ConvertUnsignedBinary2(this.data, 72);
    }

    public int smf42cdd() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public long smf42ctm() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public int smf42ahr() {
        return Util.ConvertUnsignedBinary2(this.data, 80);
    }

    public int smf42afw() {
        return Util.ConvertUnsignedBinary2(this.data, 82);
    }

    public static ControlUnitCacheSummary create(byte[] Data2, int offset, int length) {
        return new ControlUnitCacheSummary(Data2, offset, length);
    }

    static enum Field {
        smf42scs(0, 1),
        smf42ncs(1, 1),
        smf42cid(2, 2),
        smf42css(4, 4),
        smf42ssa(8, 4),
        smf42sap(12, 4),
        smf42ssu(16, 4),
        smf42nsz(20, 4),
        smf42spr(24, 4),
        smf42ssf(28, 1),
        smf42lct(32, 4),
        smf42lfw(36, 4),
        smf42lrh(40, 4),
        smf42lwm(44, 4),
        smf42lts(48, 8),
        smf42lyy(48, 2),
        smf42ldd(50, 2),
        smf42ltm(52, 4),
        smf42cct(56, 4),
        smf42cfw(60, 4),
        smf42crh(64, 4),
        smf42cwm(68, 4),
        smf42cts(72, 8),
        smf42cyy(72, 2),
        smf42cdd(74, 2),
        smf42ctm(76, 4),
        smf42ahr(80, 2),
        smf42afw(82, 2);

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

