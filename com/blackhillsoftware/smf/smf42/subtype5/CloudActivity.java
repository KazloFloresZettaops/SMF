/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CloudActivity
extends SmfData {
    private CloudActivity(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long s42vbcrn() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long s42vbcwn() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long s42vbcrt() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long s42vbcwt() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration s42vbcre() {
        return Util.Binary4MS(this.data, 16);
    }

    public double s42vbcreSeconds() {
        return Util.ToSeconds(this.s42vbcre());
    }

    public long s42vbcreRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public Duration s42vbcwe() {
        return Util.Binary4MS(this.data, 20);
    }

    public double s42vbcweSeconds() {
        return Util.ToSeconds(this.s42vbcwe());
    }

    public long s42vbcweRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static CloudActivity create(byte[] Data2, int offset, int length) {
        return new CloudActivity(Data2, offset, length);
    }

    static enum Field {
        s42vbcrn(0, 4),
        s42vbcwn(4, 4),
        s42vbcrt(8, 4),
        s42vbcwt(12, 4),
        s42vbcre(16, 4),
        s42vbcwe(20, 4);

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

