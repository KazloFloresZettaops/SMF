/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class ArmSection
extends SmfData {
    private ArmSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf30rnm() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public String smf30rtp() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf30rrg() {
        return Util.ConvertEbcdic(this.data, 24, 16);
    }

    public String smf30rsn() {
        return Util.ConvertEbcdic(this.data, 40, 8);
    }

    public LocalTime smf30rgt() {
        return Util.Binary4x100STime(this.data, 48);
    }

    public long smf30rgtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public LocalDate smf30rgd() {
        return Util.SMFDate(this.data, 52);
    }

    public int smf30rgdRawValue() {
        return Util.ConvertPacked4(this.data, 52);
    }

    public LocalTime smf30rwt() {
        return Util.Binary4x100STime(this.data, 56);
    }

    public long smf30rwtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public LocalDate smf30rwd() {
        return Util.SMFDate(this.data, 60);
    }

    public int smf30rwdRawValue() {
        return Util.ConvertPacked4(this.data, 60);
    }

    public LocalTime smf30ryt() {
        return Util.Binary4x100STime(this.data, 64);
    }

    public long smf30rytRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public LocalDate smf30ryd() {
        return Util.SMFDate(this.data, 68);
    }

    public int smf30rydRawValue() {
        return Util.ConvertPacked4(this.data, 68);
    }

    public LocalTime smf30rtt() {
        return Util.Binary4x100STime(this.data, 72);
    }

    public long smf30rttRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public LocalDate smf30rtd() {
        return Util.SMFDate(this.data, 76);
    }

    public int smf30rtdRawValue() {
        return Util.ConvertPacked4(this.data, 76);
    }

    public static ArmSection create(byte[] Data2, int offset, int length) {
        return new ArmSection(Data2, offset, length);
    }

    static enum Field {
        smf30rnm(0, 16),
        smf30rtp(16, 8),
        smf30rrg(24, 16),
        smf30rsn(40, 8),
        smf30rgt(48, 4),
        smf30rgd(52, 4),
        smf30rwt(56, 4),
        smf30rwd(60, 4),
        smf30ryt(64, 4),
        smf30ryd(68, 4),
        smf30rtt(72, 4),
        smf30rtd(76, 4);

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

