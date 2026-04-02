/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class CacheControlUnitStatusDataSection
extends SmfData {
    public static final int R745SOS = 224;
    public static final int R745SDS = 16;
    public static final int R745SIM = 2;
    public static final int R745SNR = 1;
    public static final int R745SNHT = 128;
    public static final int R745SNIS = 64;
    public static final int R745DFWI = 32;
    public static final int R745SNDS = 16;
    public static final int R745SNPE = 8;
    public static final int R745SDCS = 192;
    public static final int R745SDFW = 48;
    public static final int R745SPDP = 8;
    public static final int R745SSDP = 4;
    public static final int R745SDPS = 3;
    public static final int R745SFDP = 128;
    public static final int R745SDPN = 64;
    public static final int R745SOD = 63;
    public static final int R745SCOL = 192;
    public static final int R745SFVS = 32;
    public static final int R745SDBP = 16;
    public static final int R745SVST = 12;
    public static final int R745SPDA = 3;

    private CacheControlUnitStatusDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r745svol() {
        return Util.ConvertEbcdic(this.data, 0, 6);
    }

    public int r745sunt() {
        return Util.ConvertUnsignedBinary3(this.data, 8);
    }

    public int r745sdev() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int r745sln() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int r745sft() {
        return Util.ConvertUnsignedBinary1(this.data, 16, 15);
    }

    public int r745sdid() {
        return Util.ConvertUnsignedBinary1(this.data, 17);
    }

    public int r745snad() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public int r745snss() {
        return Util.ConvertUnsignedBinary1(this.data, 19);
    }

    public int r745scs() {
        return Util.ConvertUnsignedBinary1(this.data, 20);
    }

    public boolean r745sds() {
        return Util.ConvertFlag(this.data, this.r745scs(), 16);
    }

    public boolean r745sim() {
        return Util.ConvertFlag(this.data, this.r745scs(), 2);
    }

    public boolean r745snr() {
        return Util.ConvertFlag(this.data, this.r745scs(), 1);
    }

    public int r745svss() {
        return Util.ConvertUnsignedBinary1(this.data, 21);
    }

    public boolean r745snht() {
        return Util.ConvertFlag(this.data, this.r745svss(), 128);
    }

    public boolean r745snis() {
        return Util.ConvertFlag(this.data, this.r745svss(), 64);
    }

    public boolean r745dfwi() {
        return Util.ConvertFlag(this.data, this.r745svss(), 32);
    }

    public boolean r745snds() {
        return Util.ConvertFlag(this.data, this.r745svss(), 16);
    }

    public boolean r745snpe() {
        return Util.ConvertFlag(this.data, this.r745svss(), 8);
    }

    public int r745scln() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int r745scsf() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public long r745scnf() {
        return Util.ConvertUnsignedBinary4(this.data, 26);
    }

    public long r745savl() {
        return Util.ConvertUnsignedBinary4(this.data, 30);
    }

    public long r745spin() {
        return Util.ConvertUnsignedBinary4(this.data, 34);
    }

    public long r745soff() {
        return Util.ConvertUnsignedBinary4(this.data, 38);
    }

    public int r745sds1() {
        return Util.ConvertUnsignedBinary1(this.data, 42);
    }

    public boolean r745spdp() {
        return Util.ConvertFlag(this.data, this.r745sds1(), 8);
    }

    public boolean r745ssdp() {
        return Util.ConvertFlag(this.data, this.r745sds1(), 4);
    }

    public int r745sds2() {
        return Util.ConvertUnsignedBinary1(this.data, 43);
    }

    public boolean r745sfdp() {
        return Util.ConvertFlag(this.data, this.r745sds2(), 128);
    }

    public boolean r745sdpn() {
        return Util.ConvertFlag(this.data, this.r745sds2(), 64);
    }

    public long r745scnv() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r745spnd() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public int r745sg2() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public boolean r745sfvs() {
        return Util.ConvertFlag(this.data, this.r745sg2(), 32);
    }

    public boolean r745sdbp() {
        return Util.ConvertFlag(this.data, this.r745sg2(), 16);
    }

    public int r745sgl() {
        return Util.ConvertUnsignedBinary1(this.data, 53);
    }

    public int r745ssid() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int r745ss0() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public int r745ss1() {
        return Util.ConvertUnsignedBinary1(this.data, 57);
    }

    public int r745sns0() {
        return Util.ConvertUnsignedBinary1(this.data, 58);
    }

    public int r745sns1() {
        return Util.ConvertUnsignedBinary1(this.data, 59);
    }

    public static CacheControlUnitStatusDataSection create(byte[] Data2, int offset, int length) {
        return new CacheControlUnitStatusDataSection(Data2, offset, length);
    }

    static enum Field {
        r745svol(0, 6),
        r745sunt(8, 3),
        r745sdev(12, 2),
        r745sln(14, 2),
        r745sft(16, 1),
        r745sdid(17, 1),
        r745snad(18, 1),
        r745snss(19, 1),
        r745scs(20, 1),
        r745svss(21, 1),
        r745scln(22, 2),
        r745scsf(24, 2),
        r745scnf(26, 4),
        r745savl(30, 4),
        r745spin(34, 4),
        r745soff(38, 4),
        r745sds1(42, 1),
        r745sds2(43, 1),
        r745scnv(44, 4),
        r745spnd(48, 4),
        r745sg2(52, 1),
        r745sgl(53, 1),
        r745ssid(54, 2),
        r745ss0(56, 1),
        r745ss1(57, 1),
        r745sns0(58, 1),
        r745sns1(59, 1);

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

