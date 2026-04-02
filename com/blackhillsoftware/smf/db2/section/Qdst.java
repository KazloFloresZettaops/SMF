/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qdst
extends SmfData {
    public static final int QDSTEND = 156;

    private Qdst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qdstqdbt() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qdstcstr() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qdstwstr() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qdstrsat() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qdstrssu() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qdstqcrt() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qdstqcit() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qdstqmit() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qdstcnat() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qdsthwat() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qdsthwdt() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qdstnitc() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qdstcin2() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qdstmin2() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qdstqin2() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qdstnqr2() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qdstmqr2() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qdstnads() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qdstmads() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qdstndba() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qdstpool() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qdstncqc() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qdstnard() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qdstmard() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration qdstnqmn() {
        return Util.Binary8StckInterval(this.data, 96);
    }

    public double qdstnqmnSeconds() {
        return Util.ToSeconds(this.qdstnqmn());
    }

    public long qdstnqmnRawValue() {
        return Util.ConvertSignedBinary8(this.data, 96);
    }

    public Duration qdstnqmx() {
        return Util.Binary8StckInterval(this.data, 104);
    }

    public double qdstnqmxSeconds() {
        return Util.ToSeconds(this.qdstnqmx());
    }

    public long qdstnqmxRawValue() {
        return Util.ConvertSignedBinary8(this.data, 104);
    }

    public Duration qdstnqav() {
        return Util.Binary8StckInterval(this.data, 112);
    }

    public double qdstnqavSeconds() {
        return Util.ToSeconds(this.qdstnqav());
    }

    public long qdstnqavRawValue() {
        return Util.ConvertSignedBinary8(this.data, 112);
    }

    public long qdstnccw() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long qdstnlsc() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long qdstnakd() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long qdstmakd() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long qdstndbt() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long qdstntpl() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long qdstntru() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long qdstdbpq() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long qdstmdpq() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public static Qdst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qdst(Data2, offset, length, parent);
    }

    static enum Field {
        qdstqdbt(0, 4),
        qdstcstr(4, 4),
        qdstwstr(8, 4),
        qdstrsat(12, 4),
        qdstrssu(16, 4),
        qdstqcrt(20, 4),
        qdstqcit(24, 4),
        qdstqmit(28, 4),
        qdstcnat(32, 4),
        qdsthwat(36, 4),
        qdsthwdt(40, 4),
        qdstnitc(44, 4),
        qdstcin2(48, 4),
        qdstmin2(52, 4),
        qdstqin2(56, 4),
        qdstnqr2(60, 4),
        qdstmqr2(64, 4),
        qdstnads(68, 4),
        qdstmads(72, 4),
        qdstndba(76, 4),
        qdstpool(80, 4),
        qdstncqc(84, 4),
        qdstnard(88, 4),
        qdstmard(92, 4),
        qdstnqmn(96, 8),
        qdstnqmx(104, 8),
        qdstnqav(112, 8),
        qdstnccw(120, 4),
        qdstnlsc(124, 4),
        qdstnakd(128, 4),
        qdstmakd(132, 4),
        qdstndbt(136, 4),
        qdstntpl(140, 4),
        qdstntru(144, 4),
        qdstdbpq(148, 4),
        qdstmdpq(152, 4);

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

