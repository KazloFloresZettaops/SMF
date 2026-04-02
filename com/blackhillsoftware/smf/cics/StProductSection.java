/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public final class StProductSection
extends SmfData {
    private StProductSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smfstrvn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smfstprn() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public String smfstspn() {
        return Util.ConvertEbcdic(this.data, 10, 8);
    }

    public int smfstmfl() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public long smfstdtk() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public String smfstdid() {
        return Util.ConvertEbcdic(this.data, 28, 2);
    }

    public String smfstrqt() {
        return Util.ConvertEbcdic(this.data, 30, 3);
    }

    public String smfsticd() {
        return Util.ConvertEbcdic(this.data, 33, 3);
    }

    public LocalDate smfstdat() {
        return Util.EBCDIC8mmddyyyy(this.data, 36);
    }

    public String smfstdatRawValue() {
        return Util.ConvertEbcdic(this.data, 36, 8);
    }

    public LocalTime smfstclt() {
        return Util.EBCDIC6hhmmss(this.data, 44);
    }

    public String smfstcltRawValue() {
        return Util.ConvertEbcdic(this.data, 44, 6);
    }

    public LocalTime smfstint() {
        return Util.EBCDIC6hhmmss(this.data, 50);
    }

    public String smfstintRawValue() {
        return Util.ConvertEbcdic(this.data, 50, 6);
    }

    public long smfstino() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public BigInteger smfstrtk() {
        return Util.ConvertBigInteger(this.data, 60, 8);
    }

    public ZonedDateTime smfstrtkTime() {
        return Util.Binary8xStckTime(this.data, 60);
    }

    public LocalTime smfstlrt() {
        return Util.EBCDIC6hhmmss(this.data, 68);
    }

    public String smfstlrtRawValue() {
        return Util.ConvertEbcdic(this.data, 68, 6);
    }

    public ZonedDateTime smfstcst() {
        return Util.Binary8xStckTime(this.data, 74);
    }

    public BigInteger smfstcstRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 74);
    }

    public String smfstjbn() {
        return Util.ConvertEbcdic(this.data, 82, 8);
    }

    public LocalDate smfstrsd() {
        return Util.SMFDate(this.data, 90);
    }

    public int smfstrsdRawValue() {
        return Util.ConvertPacked4(this.data, 90);
    }

    public LocalTime smfstrst() {
        return Util.Binary4x100STime(this.data, 94);
    }

    public long smfstrstRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 94);
    }

    public String smfstuif() {
        return Util.ConvertEbcdic(this.data, 98, 8);
    }

    public String smfstpdn() {
        return Util.ConvertEbcdic(this.data, 106, 8);
    }

    public static StProductSection create(byte[] Data2, int offset, int length) {
        return new StProductSection(Data2, offset, length);
    }

    static enum Field {
        smfstrvn(0, 2),
        smfstprn(2, 8),
        smfstspn(10, 8),
        smfstmfl(18, 2),
        smfstdtk(24, 4),
        smfstdid(28, 2),
        smfstrqt(30, 3),
        smfsticd(33, 3),
        smfstdat(36, 8),
        smfstclt(44, 6),
        smfstint(50, 6),
        smfstino(56, 4),
        smfstrtk(60, 8),
        smfstlrt(68, 6),
        smfstcst(74, 8),
        smfstjbn(82, 8),
        smfstrsd(90, 4),
        smfstrst(94, 4),
        smfstuif(98, 8),
        smfstpdn(106, 8);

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

