/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.time.Duration;

public final class Qbgb
extends SmfData {
    public static final int QBGBFOK = 0;
    public static final int QBGBFSC = 1;
    public static final int QBGBFAB = 2;
    public static final String QBGBGAY = Util.ConvertEbcdic(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(232).array(), 3, 1);
    public static final String QBGBGAN = Util.ConvertEbcdic(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(213).array(), 3, 1);
    public static final String QBGBGCY = Util.ConvertEbcdic(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(232).array(), 3, 1);
    public static final String QBGBGCN = Util.ConvertEbcdic(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(213).array(), 3, 1);
    public static final String QBGBDUY = Util.ConvertEbcdic(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(196).array(), 3, 1);
    public static final String QBGBDUS = Util.ConvertEbcdic(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(226).array(), 3, 1);
    public static final int QBGBEND = 96;

    private Qbgb(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qbgbgn() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int qbgbflgs() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long qbgberc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qbgbers() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qbgbgr1() {
        return Util.ConvertUnsignedBinary6(this.data, 16);
    }

    public long qbgbgr2() {
        return Util.ConvertUnsignedBinary6(this.data, 22);
    }

    public int qbgbgct() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public int qbgbggt() {
        return Util.ConvertUnsignedBinary1(this.data, 29);
    }

    public String qbgbgas() {
        return Util.ConvertEbcdic(this.data, 30, 1);
    }

    public String qbgbgcs() {
        return Util.ConvertEbcdic(this.data, 31, 1);
    }

    public long qbgbgck() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qbgbgsz() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qbgbgdr() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qbgbgdt() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qbgbdrr() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qbgbdtr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qbgbrxi() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qbgbtcc() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public String qbgbdup() {
        return Util.ConvertEbcdic(this.data, 64, 1);
    }

    public int qbgbgctn() {
        return Util.ConvertUnsignedBinary2(this.data, 66);
    }

    public long qbgbsz2() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qbgbgdr2() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qbgbgdt2() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public Duration qbgbart() {
        return Util.Binary8USSeconds(this.data, 80);
    }

    public double qbgbartSeconds() {
        return Util.ToSeconds(this.qbgbart());
    }

    public BigInteger qbgbartRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public Duration qbgbert() {
        return Util.Binary8USSeconds(this.data, 88);
    }

    public double qbgbertSeconds() {
        return Util.ToSeconds(this.qbgbert());
    }

    public BigInteger qbgbertRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public static Qbgb create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qbgb(Data2, offset, length, parent);
    }

    static enum Field {
        qbgbgn(0, 4),
        qbgbflgs(4, 1),
        qbgberc(8, 4),
        qbgbers(12, 4),
        qbgbgr1(16, 6),
        qbgbgr2(22, 6),
        qbgbgct(28, 1),
        qbgbggt(29, 1),
        qbgbgas(30, 1),
        qbgbgcs(31, 1),
        qbgbgck(32, 4),
        qbgbgsz(36, 4),
        qbgbgdr(40, 4),
        qbgbgdt(44, 4),
        qbgbdrr(48, 4),
        qbgbdtr(52, 4),
        qbgbrxi(56, 4),
        qbgbtcc(60, 4),
        qbgbdup(64, 1),
        qbgbgctn(66, 2),
        qbgbsz2(68, 4),
        qbgbgdr2(72, 4),
        qbgbgdt2(76, 4),
        qbgbart(80, 8),
        qbgbert(88, 8);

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

