/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype17;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CfLockStructureTotals
extends SmfData {
    public static final int SMF420HA_LEN = 288;

    private CfLockStructureTotals(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42haa() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42haaSeconds() {
        return Util.ToSeconds(this.smf42haa());
    }

    public long smf42haaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42hab() {
        return Util.ConvertEbcdic(this.data, 16, 16);
    }

    public long smf42hac() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf42had() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf42hae() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf42hah() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf42hai() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf42haj() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42hua() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42hub() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42hud() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42hue() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42huf() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42hug() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf42hca() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf42hcb() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf42hcc() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42hcd() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42hce() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42hcf() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42hch() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf42hci() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf42hcj() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf42hck() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf42hcl() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long smf42hcm() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long smf42hcn() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long smf42hco() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long smf42hcp() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long smf42hcq() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long smf42hcr() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long smf42hcs() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long smf42hct() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long smf42hcu() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long smf42hcv() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long smf42hcw() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long smf42hcx() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long smf42heh() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public long smf42hei() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long smf42hej() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long smf42hek() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public static CfLockStructureTotals create(byte[] Data2, int offset, int length) {
        return new CfLockStructureTotals(Data2, offset, length);
    }

    static enum Field {
        smf42haa(0, 4),
        smf42hab(16, 16),
        smf42hac(48, 4),
        smf42had(52, 4),
        smf42hae(56, 4),
        smf42hah(96, 4),
        smf42hai(100, 4),
        smf42haj(104, 4),
        smf42hua(120, 4),
        smf42hub(124, 4),
        smf42hud(128, 4),
        smf42hue(132, 4),
        smf42huf(136, 4),
        smf42hug(140, 4),
        smf42hca(144, 4),
        smf42hcb(148, 4),
        smf42hcc(152, 4),
        smf42hcd(156, 4),
        smf42hce(160, 4),
        smf42hcf(164, 4),
        smf42hch(176, 4),
        smf42hci(180, 4),
        smf42hcj(184, 4),
        smf42hck(188, 4),
        smf42hcl(192, 4),
        smf42hcm(196, 4),
        smf42hcn(200, 4),
        smf42hco(204, 4),
        smf42hcp(208, 4),
        smf42hcq(212, 4),
        smf42hcr(216, 4),
        smf42hcs(220, 4),
        smf42hct(224, 4),
        smf42hcu(228, 4),
        smf42hcv(232, 4),
        smf42hcw(236, 4),
        smf42hcx(240, 4),
        smf42heh(272, 4),
        smf42hei(276, 4),
        smf42hej(280, 4),
        smf42hek(284, 4);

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

