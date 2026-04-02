/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qwsa
extends SmfData {
    public static final int QWSAEND = 60;

    private Qwsa(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public String qwsaproc() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public Duration qwsaejst() {
        return Util.Binary8StckInterval(this.data, 4);
    }

    public double qwsaejstSeconds() {
        return Util.ToSeconds(this.qwsaejst());
    }

    public long qwsaejstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 4);
    }

    public Duration qwsasrbt() {
        return Util.Binary8StckInterval(this.data, 12);
    }

    public double qwsasrbtSeconds() {
        return Util.ToSeconds(this.qwsasrbt());
    }

    public long qwsasrbtRawValue() {
        return Util.ConvertSignedBinary8(this.data, 12);
    }

    public int qwsaasid() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public long qwsaascb() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public Duration qwsapsrb() {
        return Util.Binary8StckInterval(this.data, 28);
    }

    public double qwsapsrbSeconds() {
        return Util.ToSeconds(this.qwsapsrb());
    }

    public long qwsapsrbRawValue() {
        return Util.ConvertSignedBinary8(this.data, 28);
    }

    public Duration qwsapsrbZiip() {
        return Util.Binary8StckInterval(this.data, 36);
    }

    public double qwsapsrbZiipSeconds() {
        return Util.ToSeconds(this.qwsapsrbZiip());
    }

    public long qwsapsrbZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 36);
    }

    public Duration qwsamcpu() {
        return Util.Binary8StckInterval(this.data, 44);
    }

    public double qwsamcpuSeconds() {
        return Util.ToSeconds(this.qwsamcpu());
    }

    public long qwsamcpuRawValue() {
        return Util.ConvertSignedBinary8(this.data, 44);
    }

    public Duration qwsaiipt() {
        return Util.Binary8StckInterval(this.data, 52);
    }

    public double qwsaiiptSeconds() {
        return Util.ToSeconds(this.qwsaiipt());
    }

    public long qwsaiiptRawValue() {
        return Util.ConvertSignedBinary8(this.data, 52);
    }

    public static Qwsa create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwsa(Data2, offset, length, parent);
    }

    static enum Field {
        qwsaproc(0, 4),
        qwsaejst(4, 8),
        qwsasrbt(12, 8),
        qwsaasid(20, 2),
        qwsaascb(24, 4),
        qwsapsrb(28, 8),
        qwsapsrbZiip(36, 8),
        qwsamcpu(44, 8),
        qwsaiipt(52, 8);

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

