/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class UnixProcessSection
extends SmfData {
    private UnixProcessSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf30opi() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf30opg() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf30oui() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf30oug() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf30osi() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf30osc() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public Duration smf30ost() {
        return Util.Binary4x100S(this.data, 24);
    }

    public double smf30ostSeconds() {
        return Util.ToSeconds(this.smf30ost());
    }

    public long smf30ostRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf30odr() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smf30ofr() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf30ofw() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf30opr() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long smf30opw() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long smf30osr() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf30osw() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf30oll() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf30olp() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf30ogl() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf30ogp() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf30opp() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf30okr() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf30okw() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf30oms() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf30omr() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf30osy() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public static UnixProcessSection create(byte[] Data2, int offset, int length) {
        return new UnixProcessSection(Data2, offset, length);
    }

    static enum Field {
        smf30opi(0, 4),
        smf30opg(4, 4),
        smf30oui(8, 4),
        smf30oug(12, 4),
        smf30osi(16, 4),
        smf30osc(20, 4),
        smf30ost(24, 4),
        smf30odr(28, 4),
        smf30ofr(32, 4),
        smf30ofw(36, 4),
        smf30opr(40, 4),
        smf30opw(44, 4),
        smf30osr(48, 4),
        smf30osw(52, 4),
        smf30oll(56, 4),
        smf30olp(60, 4),
        smf30ogl(64, 4),
        smf30ogp(68, 4),
        smf30opp(72, 4),
        smf30okr(76, 4),
        smf30okw(80, 4),
        smf30oms(84, 4),
        smf30omr(88, 4),
        smf30osy(92, 4);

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

