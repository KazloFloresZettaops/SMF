/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class IscIrcModeStatistics
extends StatisticsDataSection {
    public static final int A20IDR = 76;
    public static final int A20IDT = 77;
    public static final int A20VERS = 1;
    public static final int A20CLEN = 84;

    private IscIrcModeStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int a20len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int a20id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int a20dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public String a20sysn() {
        return Util.ConvertEbcdic(this.data, 8, 4);
    }

    public String a20mode() {
        return Util.ConvertEbcdic(this.data, 12, 8);
    }

    public int a20estam() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int a20e2hwm() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int a20ebhwm() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int a20e1hwm() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public long a20es1() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long a20es2() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long a20esbid() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long a20estas() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long a20estaq() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long a20estaf() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long a20estao() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long a20estag() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long a20estap() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public int a20ebid() {
        return Util.ConvertUnsignedBinary2(this.data, 64);
    }

    public int a20eqpct() {
        return Util.ConvertUnsignedBinary2(this.data, 66);
    }

    public int a20ezqpc() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int a20elmax() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public int a20emcon() {
        return Util.ConvertUnsignedBinary2(this.data, 72);
    }

    public int a20emaxs() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public int a20econw() {
        return Util.ConvertUnsignedBinary2(this.data, 76);
    }

    public int a20econl() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int a20e1ry() {
        return Util.ConvertUnsignedBinary2(this.data, 80);
    }

    public int a20e2ry() {
        return Util.ConvertUnsignedBinary2(this.data, 82);
    }

    public static IscIrcModeStatistics create(byte[] Data2, int offset, int length) {
        return new IscIrcModeStatistics(Data2, offset, length);
    }

    static enum Field {
        a20len(0, 2),
        a20id(2, 2),
        a20dvers(4, 1),
        a20sysn(8, 4),
        a20mode(12, 8),
        a20estam(20, 2),
        a20e2hwm(22, 2),
        a20ebhwm(24, 2),
        a20e1hwm(26, 2),
        a20es1(28, 4),
        a20es2(32, 4),
        a20esbid(36, 4),
        a20estas(40, 4),
        a20estaq(44, 4),
        a20estaf(48, 4),
        a20estao(52, 4),
        a20estag(56, 4),
        a20estap(60, 4),
        a20ebid(64, 2),
        a20eqpct(66, 2),
        a20ezqpc(68, 2),
        a20elmax(70, 2),
        a20emcon(72, 2),
        a20emaxs(74, 2),
        a20econw(76, 2),
        a20econl(78, 2),
        a20e1ry(80, 2),
        a20e2ry(82, 2);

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

