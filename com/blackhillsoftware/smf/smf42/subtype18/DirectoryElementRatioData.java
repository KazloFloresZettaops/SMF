/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype18;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class DirectoryElementRatioData
extends SmfData {
    public static final int SMF420IE_LEN = 80;

    private DirectoryElementRatioData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42iea() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42ieaSeconds() {
        return Util.ToSeconds(this.smf42iea());
    }

    public long smf42ieaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42ieb() {
        return Util.ConvertEbcdic(this.data, 18, 30);
    }

    public long smf42iec() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf42ied() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf42iee() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf42ief() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf42ieg() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf42ieh() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf42iei() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf42iej() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public static DirectoryElementRatioData create(byte[] Data2, int offset, int length) {
        return new DirectoryElementRatioData(Data2, offset, length);
    }

    static enum Field {
        smf42iea(0, 4),
        smf42ieb(18, 30),
        smf42iec(48, 4),
        smf42ied(52, 4),
        smf42iee(56, 4),
        smf42ief(60, 4),
        smf42ieg(64, 4),
        smf42ieh(68, 4),
        smf42iei(72, 4),
        smf42iej(76, 4);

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

