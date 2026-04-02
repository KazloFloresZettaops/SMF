/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class TransientDataGlobalStatistics
extends StatisticsDataSection {
    public static final int TQGIDE = 45;
    public static final int TQGVERS = 1;
    public static final int TQGCLEN = 108;

    private TransientDataGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int tqglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int tqgid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int tqgdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long tqganbfa() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long tqgamxiu() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long tqgatnal() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long tqgamxal() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long tqgatnwt() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long tqgamxwt() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long tqgacisz() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long tqgancis() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long tqgamxci() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long tqganosp() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long tqgactpt() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long tqgactgt() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long tqgactft() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long tqgactio() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long tqgsnsta() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long tqgstnal() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long tqgsmxal() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long tqgstnwt() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long tqgsmxwt() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long tqgacnal() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long tqgacnwt() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long tqgacniu() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long tqgscnal() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long tqgscnwt() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long tqgactci() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public static TransientDataGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new TransientDataGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        tqglen(0, 2),
        tqgid(2, 2),
        tqgdvers(4, 1),
        tqganbfa(8, 4),
        tqgamxiu(12, 4),
        tqgatnal(16, 4),
        tqgamxal(20, 4),
        tqgatnwt(24, 4),
        tqgamxwt(28, 4),
        tqgacisz(32, 4),
        tqgancis(36, 4),
        tqgamxci(40, 4),
        tqganosp(44, 4),
        tqgactpt(48, 4),
        tqgactgt(52, 4),
        tqgactft(56, 4),
        tqgactio(60, 4),
        tqgsnsta(64, 4),
        tqgstnal(68, 4),
        tqgsmxal(72, 4),
        tqgstnwt(76, 4),
        tqgsmxwt(80, 4),
        tqgacnal(84, 4),
        tqgacnwt(88, 4),
        tqgacniu(92, 4),
        tqgscnal(96, 4),
        tqgscnwt(100, 4),
        tqgactci(104, 4);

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

