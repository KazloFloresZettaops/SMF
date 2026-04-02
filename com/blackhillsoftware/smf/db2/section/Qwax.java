/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qwax
extends SmfData {
    public static final int QWAXEND = 140;

    private Qwax(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public Duration qwaxalog() {
        return Util.Binary8StckInterval(this.data, 0);
    }

    public double qwaxalogSeconds() {
        return Util.ToSeconds(this.qwaxalog());
    }

    public long qwaxalogRawValue() {
        return Util.ConvertSignedBinary8(this.data, 0);
    }

    public long qwaxalct() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qwaxarnd() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration qwaxawdr() {
        return Util.Binary8StckInterval(this.data, 16);
    }

    public double qwaxawdrSeconds() {
        return Util.ToSeconds(this.qwaxawdr());
    }

    public long qwaxawdrRawValue() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public Duration qwaxawcl() {
        return Util.Binary8StckInterval(this.data, 24);
    }

    public double qwaxawclSeconds() {
        return Util.ToSeconds(this.qwaxawcl());
    }

    public long qwaxawclRawValue() {
        return Util.ConvertSignedBinary8(this.data, 24);
    }

    public long qwaxarnc() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public Duration qwaxawar() {
        return Util.Binary8StckInterval(this.data, 36);
    }

    public double qwaxawarSeconds() {
        return Util.ToSeconds(this.qwaxawar());
    }

    public long qwaxawarRawValue() {
        return Util.ConvertSignedBinary8(this.data, 36);
    }

    public long qwaxanar() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public Duration qwaxocse() {
        return Util.Binary8StckInterval(this.data, 48);
    }

    public double qwaxocseSeconds() {
        return Util.ToSeconds(this.qwaxocse());
    }

    public long qwaxocseRawValue() {
        return Util.ConvertSignedBinary8(this.data, 48);
    }

    public Duration qwaxslse() {
        return Util.Binary8StckInterval(this.data, 56);
    }

    public double qwaxslseSeconds() {
        return Util.ToSeconds(this.qwaxslse());
    }

    public long qwaxslseRawValue() {
        return Util.ConvertSignedBinary8(this.data, 56);
    }

    public Duration qwaxdsse() {
        return Util.Binary8StckInterval(this.data, 64);
    }

    public double qwaxdsseSeconds() {
        return Util.ToSeconds(this.qwaxdsse());
    }

    public long qwaxdsseRawValue() {
        return Util.ConvertSignedBinary8(this.data, 64);
    }

    public Duration qwaxotse() {
        return Util.Binary8StckInterval(this.data, 72);
    }

    public double qwaxotseSeconds() {
        return Util.ToSeconds(this.qwaxotse());
    }

    public long qwaxotseRawValue() {
        return Util.ConvertSignedBinary8(this.data, 72);
    }

    public long qwaxocns() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qwaxslns() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qwaxdsns() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qwaxotns() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public Duration qwaxawfc() {
        return Util.Binary8StckInterval(this.data, 96);
    }

    public double qwaxawfcSeconds() {
        return Util.ToSeconds(this.qwaxawfc());
    }

    public long qwaxawfcRawValue() {
        return Util.ConvertSignedBinary8(this.data, 96);
    }

    public long qwaxfcct() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long qwaxixle() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public Duration qwaxixlt() {
        return Util.Binary4US(this.data, 112);
    }

    public double qwaxixltSeconds() {
        return Util.ToSeconds(this.qwaxixlt());
    }

    public long qwaxixltRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public Duration qwaxPipeWait() {
        return Util.Binary8StckInterval(this.data, 116);
    }

    public double qwaxPipeWaitSeconds() {
        return Util.ToSeconds(this.qwaxPipeWait());
    }

    public long qwaxPipeWaitRawValue() {
        return Util.ConvertSignedBinary8(this.data, 116);
    }

    public long qwaxPipewaitCount() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public Duration qwaxLobcompWait() {
        return Util.Binary8StckInterval(this.data, 128);
    }

    public double qwaxLobcompWaitSeconds() {
        return Util.ToSeconds(this.qwaxLobcompWait());
    }

    public long qwaxLobcompWaitRawValue() {
        return Util.ConvertSignedBinary8(this.data, 128);
    }

    public long qwaxLobcompCount() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public static Qwax create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwax(Data2, offset, length, parent);
    }

    static enum Field {
        qwaxalog(0, 8),
        qwaxalct(8, 4),
        qwaxarnd(12, 4),
        qwaxawdr(16, 8),
        qwaxawcl(24, 8),
        qwaxarnc(32, 4),
        qwaxawar(36, 8),
        qwaxanar(44, 4),
        qwaxocse(48, 8),
        qwaxslse(56, 8),
        qwaxdsse(64, 8),
        qwaxotse(72, 8),
        qwaxocns(80, 4),
        qwaxslns(84, 4),
        qwaxdsns(88, 4),
        qwaxotns(92, 4),
        qwaxawfc(96, 8),
        qwaxfcct(104, 4),
        qwaxixle(108, 4),
        qwaxixlt(112, 4),
        qwaxPipeWait(116, 8),
        qwaxPipewaitCount(124, 4),
        qwaxLobcompWait(128, 8),
        qwaxLobcompCount(136, 4);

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

