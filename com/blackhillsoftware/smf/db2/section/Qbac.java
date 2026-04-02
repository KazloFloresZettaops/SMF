/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.NotAvailableException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qbac
extends SmfData {
    public static final int QBACEND = 64;

    private Qbac(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qbacpid() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qbacget() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qbacsws() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qbacrio() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qbacseq() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qbacimw() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qbaclpf() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qbacdpf() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qbacsyi() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qbacioc() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qbacngt() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qbacsio() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public Duration qbacsyit() {
        throw new NotAvailableException("Units for this field are undefined - please contact Black Hill Software");
    }

    public double qbacsyitSeconds() {
        return Util.ToSeconds(this.qbacsyit());
    }

    public long qbacsyitRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public static Qbac create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qbac(Data2, offset, length, parent);
    }

    static enum Field {
        qbacpid(0, 4),
        qbacget(4, 4),
        qbacsws(8, 4),
        qbacrio(16, 4),
        qbacseq(20, 4),
        qbacimw(24, 4),
        qbaclpf(28, 4),
        qbacdpf(32, 4),
        qbacsyi(36, 4),
        qbacioc(40, 4),
        qbacngt(52, 4),
        qbacsio(56, 4),
        qbacsyit(60, 4);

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

