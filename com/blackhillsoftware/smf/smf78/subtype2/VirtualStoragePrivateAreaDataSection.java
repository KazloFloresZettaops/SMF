/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype2;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf78.subtype2.Mixed1;
import com.blackhillsoftware.smf.smf78.subtype2.Mixed2;
import com.blackhillsoftware.smf.smf78.subtype2.Mixed3;
import java.math.BigInteger;
import java.time.Duration;
import java.time.LocalDate;

public final class VirtualStoragePrivateAreaDataSection
extends SmfData {
    public static final int R782ACTV = 32768;
    public static final int R782TERM = 16384;
    public static final int R782GLCH = 8192;
    public static final int R782INVL = 4096;
    public static final int R782SHRA = 2048;

    private VirtualStoragePrivateAreaDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Mixed1 r782lsfp() {
        return Mixed1.create(this.data, Field._R782LSFP.offset(), Field._R782LSFP.length());
    }

    public Mixed1 r782lsfb() {
        return Mixed1.create(this.data, Field._R782LSFB.offset(), Field._R782LSFB.length());
    }

    public Mixed1 r782lsal() {
        return Mixed1.create(this.data, Field._R782LSAL.offset(), Field._R782LSAL.length());
    }

    public Mixed1 r782lspa() {
        return Mixed1.create(this.data, Field._R782LSPA.offset(), Field._R782LSPA.length());
    }

    public Mixed1 r782usfp() {
        return Mixed1.create(this.data, Field._R782USFP.offset(), Field._R782USFP.length());
    }

    public Mixed1 r782usfb() {
        return Mixed1.create(this.data, Field._R782USFB.offset(), Field._R782USFB.length());
    }

    public Mixed1 r782usal() {
        return Mixed1.create(this.data, Field._R782USAL.offset(), Field._R782USAL.length());
    }

    public Mixed1 r782uspa() {
        return Mixed1.create(this.data, Field._R782USPA.offset(), Field._R782USPA.length());
    }

    public Mixed2 r782toby() {
        return Mixed2.create(this.data, Field._R782TOBY.offset(), Field._R782TOBY.length());
    }

    public Mixed2 r782shby() {
        return Mixed2.create(this.data, Field._R782SHBY.offset(), Field._R782SHBY.length());
    }

    public Mixed2 r782coby() {
        return Mixed2.create(this.data, Field._R782COBY.offset(), Field._R782COBY.length());
    }

    public Mixed3 r782tomo() {
        return Mixed3.create(this.data, Field._R782TOMO.offset(), Field._R782TOMO.length());
    }

    public Mixed3 r782shmo() {
        return Mixed3.create(this.data, Field._R782SHMO.offset(), Field._R782SHMO.length());
    }

    public Mixed3 r782como() {
        return Mixed3.create(this.data, Field._R782COMO.offset(), Field._R782COMO.length());
    }

    public Mixed3 r782lgmo() {
        return Mixed3.create(this.data, Field._R782LGMO.offset(), Field._R782LGMO.length());
    }

    public Mixed3 r782tofr() {
        return Mixed3.create(this.data, Field._R782TOFR.offset(), Field._R782TOFR.length());
    }

    public Mixed3 r782fifr() {
        return Mixed3.create(this.data, Field._R782FIFR.offset(), Field._R782FIFR.length());
    }

    public Mixed3 r782pafr() {
        return Mixed3.create(this.data, Field._R782PAFR.offset(), Field._R782PAFR.length());
    }

    public Mixed3 r782lsmo() {
        return Mixed3.create(this.data, Field._R782LSMO.offset(), Field._R782LSMO.length());
    }

    public Mixed3 r782gfmo() {
        return Mixed3.create(this.data, Field._R782GFMO.offset(), Field._R782GFMO.length());
    }

    public Mixed3 r782gffr() {
        return Mixed3.create(this.data, Field._R782GFFR.offset(), Field._R782GFFR.length());
    }

    public String r782jobn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public Duration r782rdtm() {
        return Util.Binary4x100S(this.data, 8);
    }

    public double r782rdtmSeconds() {
        return Util.ToSeconds(this.r782rdtm());
    }

    public long r782rdtmRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public LocalDate r782rddt() {
        return Util.SMFDate(this.data, 12);
    }

    public int r782rddtRawValue() {
        return Util.ConvertPacked4(this.data, 12);
    }

    public int r782subi() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public int r782subn() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public String r782step() {
        return Util.ConvertEbcdic(this.data, 20, 8);
    }

    public String r782pgmn() {
        return Util.ConvertEbcdic(this.data, 28, 8);
    }

    public int r782flgs() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public boolean r782actv() {
        return Util.ConvertFlag(this.data, this.r782flgs(), 32768);
    }

    public boolean r782term() {
        return Util.ConvertFlag(this.data, this.r782flgs(), 16384);
    }

    public boolean r782glch() {
        return Util.ConvertFlag(this.data, this.r782flgs(), 8192);
    }

    public boolean r782invl() {
        return Util.ConvertFlag(this.data, this.r782flgs(), 4096);
    }

    public boolean r782shra() {
        return Util.ConvertFlag(this.data, this.r782flgs(), 2048);
    }

    public int r782rsv() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public long r782samp() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long r782regr() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r782rgab() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r782rgaa() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long r782gmlb() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long r782gmla() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long r782urab() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long r782uraa() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    byte[] _R782LSFP() {
        if (this.data.length >= 112) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 72, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(72) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782LSFB() {
        if (this.data.length >= 152) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 112, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(112) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782LSAL() {
        if (this.data.length >= 192) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 152, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(152) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782LSPA() {
        if (this.data.length >= 232) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 192, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(192) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782USFP() {
        if (this.data.length >= 272) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 232, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(232) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782USFB() {
        if (this.data.length >= 312) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 272, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(272) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782USAL() {
        if (this.data.length >= 352) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 312, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(312) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782USPA() {
        if (this.data.length >= 392) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 352, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(352) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782TOBY() {
        if (this.data.length >= 440) {
            byte[] result = new byte[48];
            System.arraycopy(this.data, 392, result, 0, 48);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(392) + " Data length: " + Integer.toString(48));
    }

    byte[] _R782SHBY() {
        if (this.data.length >= 488) {
            byte[] result = new byte[48];
            System.arraycopy(this.data, 440, result, 0, 48);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(440) + " Data length: " + Integer.toString(48));
    }

    byte[] _R782COBY() {
        if (this.data.length >= 536) {
            byte[] result = new byte[48];
            System.arraycopy(this.data, 488, result, 0, 48);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(488) + " Data length: " + Integer.toString(48));
    }

    byte[] _R782TOMO() {
        if (this.data.length >= 576) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 536, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(536) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782SHMO() {
        if (this.data.length >= 616) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 576, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(576) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782COMO() {
        if (this.data.length >= 656) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 616, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(616) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782LGMO() {
        if (this.data.length >= 696) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 656, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(656) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782TOFR() {
        if (this.data.length >= 736) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 696, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(696) + " Data length: " + Integer.toString(40));
    }

    public long r782meml() {
        return Util.ConvertUnsignedBinary8(this.data, 736);
    }

    public BigInteger r782memlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 736);
    }

    byte[] _R782FIFR() {
        if (this.data.length >= 784) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 744, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(744) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782PAFR() {
        if (this.data.length >= 824) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 784, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(784) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782LSMO() {
        if (this.data.length >= 864) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 824, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(824) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782GFMO() {
        if (this.data.length >= 904) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 864, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(864) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782GFFR() {
        if (this.data.length >= 944) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 904, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(904) + " Data length: " + Integer.toString(40));
    }

    public static VirtualStoragePrivateAreaDataSection create(byte[] Data2, int offset, int length) {
        return new VirtualStoragePrivateAreaDataSection(Data2, offset, length);
    }

    static enum Field {
        r782jobn(0, 8),
        r782rdtm(8, 4),
        r782rddt(12, 4),
        r782subi(16, 2),
        r782subn(18, 2),
        r782step(20, 8),
        r782pgmn(28, 8),
        r782flgs(36, 2),
        r782rsv(38, 2),
        r782samp(40, 4),
        r782regr(44, 4),
        r782rgab(48, 4),
        r782rgaa(52, 4),
        r782gmlb(56, 4),
        r782gmla(60, 4),
        r782urab(64, 4),
        r782uraa(68, 4),
        _R782LSFP(72, 40),
        _R782LSFB(112, 40),
        _R782LSAL(152, 40),
        _R782LSPA(192, 40),
        _R782USFP(232, 40),
        _R782USFB(272, 40),
        _R782USAL(312, 40),
        _R782USPA(352, 40),
        _R782TOBY(392, 48),
        _R782SHBY(440, 48),
        _R782COBY(488, 48),
        _R782TOMO(536, 40),
        _R782SHMO(576, 40),
        _R782COMO(616, 40),
        _R782LGMO(656, 40),
        _R782TOFR(696, 40),
        r782meml(736, 8),
        _R782FIFR(744, 40),
        _R782PAFR(784, 40),
        _R782LSMO(824, 40),
        _R782GFMO(864, 40),
        _R782GFFR(904, 40);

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

