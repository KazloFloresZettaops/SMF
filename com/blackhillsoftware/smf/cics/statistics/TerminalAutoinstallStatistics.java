/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;
import java.time.LocalTime;

public final class TerminalAutoinstallStatistics
extends StatisticsDataSection {
    public static final int A04IDE = 24;
    public static final int A04VERS = 1;

    private TerminalAutoinstallStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int a04len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int a04id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int a04dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long a04vadat() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int a04vadsh() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long a04vadrj() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long a04vadlo() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public int a04vadpk() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int a04vadpx() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public long a04vadqt() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int a04vadqk() {
        return Util.ConvertUnsignedBinary2(this.data, 32);
    }

    public int a04vadqx() {
        return Util.ConvertUnsignedBinary2(this.data, 34);
    }

    public LocalTime a04rdint() {
        return Util.Packed_HHMMSS(this.data, 36);
    }

    public int a04rdintRawValue() {
        return Util.ConvertPacked4(this.data, 36);
    }

    public LocalTime a04rdidl() {
        return Util.Packed_HHMMSS(this.data, 40);
    }

    public int a04rdidlRawValue() {
        return Util.ConvertPacked4(this.data, 40);
    }

    public long a04skblt() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long a04skins() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long a04skdel() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long a04tiexp() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long a04rdrec() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long a04rdiss() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long a04rddel() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long a04cidct() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public Duration a04cidle() {
        return Util.Binary8StckInterval(this.data, 76);
    }

    public double a04cidleSeconds() {
        return Util.ToSeconds(this.a04cidle());
    }

    public long a04cidleRawValue() {
        return Util.ConvertSignedBinary8(this.data, 76);
    }

    public Duration a04cmaxi() {
        return Util.Binary8StckInterval(this.data, 84);
    }

    public double a04cmaxiSeconds() {
        return Util.ToSeconds(this.a04cmaxi());
    }

    public long a04cmaxiRawValue() {
        return Util.ConvertSignedBinary8(this.data, 84);
    }

    public long a04tidct() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration a04tidle() {
        return Util.Binary8StckInterval(this.data, 96);
    }

    public double a04tidleSeconds() {
        return Util.ToSeconds(this.a04tidle());
    }

    public long a04tidleRawValue() {
        return Util.ConvertSignedBinary8(this.data, 96);
    }

    public Duration a04tmaxi() {
        return Util.Binary8StckInterval(this.data, 104);
    }

    public double a04tmaxiSeconds() {
        return Util.ToSeconds(this.a04tmaxi());
    }

    public long a04tmaxiRawValue() {
        return Util.ConvertSignedBinary8(this.data, 104);
    }

    public static TerminalAutoinstallStatistics create(byte[] Data2, int offset, int length) {
        return new TerminalAutoinstallStatistics(Data2, offset, length);
    }

    static enum Field {
        a04len(0, 2),
        a04id(2, 2),
        a04dvers(4, 1),
        a04vadat(8, 4),
        a04vadsh(12, 2),
        a04vadrj(16, 4),
        a04vadlo(20, 4),
        a04vadpk(24, 2),
        a04vadpx(26, 2),
        a04vadqt(28, 4),
        a04vadqk(32, 2),
        a04vadqx(34, 2),
        a04rdint(36, 4),
        a04rdidl(40, 4),
        a04skblt(44, 4),
        a04skins(48, 4),
        a04skdel(52, 4),
        a04tiexp(56, 4),
        a04rdrec(60, 4),
        a04rdiss(64, 4),
        a04rddel(68, 4),
        a04cidct(72, 4),
        a04cidle(76, 8),
        a04cmaxi(84, 8),
        a04tidct(92, 4),
        a04tidle(96, 8),
        a04tmaxi(104, 8);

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

