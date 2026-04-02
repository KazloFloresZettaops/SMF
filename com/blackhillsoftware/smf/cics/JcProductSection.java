/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class JcProductSection
extends SmfData {
    private JcProductSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smfpsrvn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smfpsprn() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public String smfpsspn() {
        return Util.ConvertEbcdic(this.data, 10, 8);
    }

    public int smfpsmfl() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public int smfpsrsn() {
        return Util.ConvertPacked4(this.data, 22);
    }

    public int smfpsjid() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public int smfpsbkn() {
        return Util.ConvertPacked3(this.data, 27);
    }

    public long smfpslbw() {
        return Util.ConvertUnsignedBinary4(this.data, 30);
    }

    public int smfpsbal() {
        return Util.ConvertUnsignedBinary2(this.data, 34);
    }

    public String smfpsjnm() {
        return Util.ConvertEbcdic(this.data, 74, 8);
    }

    public String smfpsjbn() {
        return Util.ConvertEbcdic(this.data, 82, 8);
    }

    public LocalDate smfpsrsd() {
        return Util.SMFDate(this.data, 90);
    }

    public int smfpsrsdRawValue() {
        return Util.ConvertPacked4(this.data, 90);
    }

    public LocalTime smfpsrst() {
        return Util.Binary4x100STime(this.data, 94);
    }

    public long smfpsrstRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 94);
    }

    public String smfpsuif() {
        return Util.ConvertEbcdic(this.data, 98, 8);
    }

    public String smfpspdn() {
        return Util.ConvertEbcdic(this.data, 106, 8);
    }

    public static JcProductSection create(byte[] Data2, int offset, int length) {
        return new JcProductSection(Data2, offset, length);
    }

    static enum Field {
        smfpsrvn(0, 2),
        smfpsprn(2, 8),
        smfpsspn(10, 8),
        smfpsmfl(18, 2),
        smfpsrsn(22, 4),
        smfpsjid(26, 1),
        smfpsbkn(27, 3),
        smfpslbw(30, 4),
        smfpsbal(34, 2),
        smfpsjnm(74, 8),
        smfpsjbn(82, 8),
        smfpsrsd(90, 4),
        smfpsrst(94, 4),
        smfpsuif(98, 8),
        smfpspdn(106, 8);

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

