/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype9;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class SynchronousIoRtdDataSection
extends SmfData {
    public static final int R749RFRD = 128;
    public static final int R749RFWR = 64;

    private SynchronousIoRtdDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r749rflg() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean r749rfrd() {
        return Util.ConvertFlag(this.data, this.r749rflg(), 128);
    }

    public boolean r749rfwr() {
        return Util.ConvertFlag(this.data, this.r749rflg(), 64);
    }

    public Duration r749rtrv() {
        return Util.Binary4US(this.data, 4);
    }

    public double r749rtrvSeconds() {
        return Util.ToSeconds(this.r749rtrv());
    }

    public long r749rtrvRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r749rtsc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public static SynchronousIoRtdDataSection create(byte[] Data2, int offset, int length) {
        return new SynchronousIoRtdDataSection(Data2, offset, length);
    }

    static enum Field {
        r749rflg(0, 1),
        r749rtrv(4, 4),
        r749rtsc(8, 4);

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

