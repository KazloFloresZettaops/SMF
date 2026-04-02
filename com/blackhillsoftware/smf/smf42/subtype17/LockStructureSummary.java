/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype17;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class LockStructureSummary
extends SmfData {
    public static final int SMF420HB_LEN = 288;

    private LockStructureSummary(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42hba() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42hbaSeconds() {
        return Util.ToSeconds(this.smf42hba());
    }

    public long smf42hbaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42hbb() {
        return Util.ConvertEbcdic(this.data, 16, 16);
    }

    public String smf42hbc() {
        return Util.ConvertEbcdic(this.data, 32, 8);
    }

    public long smf42hbd() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf42hbe() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf42hbf() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf42hbi() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf42hbj() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf42hbk() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42hva() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42hvb() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42hvd() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42hve() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42hvf() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42hvg() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf42hda() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf42hdb() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf42hdc() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42hdd() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42hde() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42hdf() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42hdh() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf42hdi() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf42hdj() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf42hdk() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf42hdl() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long smf42hdm() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long smf42hdn() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long smf42hdo() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long smf42hdp() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long smf42hdq() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long smf42hdr() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long smf42hds() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long smf42hdt() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long smf42hdu() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long smf42hdv() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long smf42hdw() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long smf42hdx() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long smf42hfh() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public long smf42hfi() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long smf42hfj() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long smf42hfk() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public static LockStructureSummary create(byte[] Data2, int offset, int length) {
        return new LockStructureSummary(Data2, offset, length);
    }

    static enum Field {
        smf42hba(0, 4),
        smf42hbb(16, 16),
        smf42hbc(32, 8),
        smf42hbd(48, 4),
        smf42hbe(52, 4),
        smf42hbf(56, 4),
        smf42hbi(96, 4),
        smf42hbj(100, 4),
        smf42hbk(104, 4),
        smf42hva(120, 4),
        smf42hvb(124, 4),
        smf42hvd(128, 4),
        smf42hve(132, 4),
        smf42hvf(136, 4),
        smf42hvg(140, 4),
        smf42hda(144, 4),
        smf42hdb(148, 4),
        smf42hdc(152, 4),
        smf42hdd(156, 4),
        smf42hde(160, 4),
        smf42hdf(164, 4),
        smf42hdh(176, 4),
        smf42hdi(180, 4),
        smf42hdj(184, 4),
        smf42hdk(188, 4),
        smf42hdl(192, 4),
        smf42hdm(196, 4),
        smf42hdn(200, 4),
        smf42hdo(204, 4),
        smf42hdp(208, 4),
        smf42hdq(212, 4),
        smf42hdr(216, 4),
        smf42hds(220, 4),
        smf42hdt(224, 4),
        smf42hdu(228, 4),
        smf42hdv(232, 4),
        smf42hdw(236, 4),
        smf42hdx(240, 4),
        smf42hfh(272, 4),
        smf42hfi(276, 4),
        smf42hfj(280, 4),
        smf42hfk(284, 4);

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

