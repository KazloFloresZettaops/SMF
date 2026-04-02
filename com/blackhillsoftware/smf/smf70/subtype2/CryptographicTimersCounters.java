/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf70.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CryptographicTimersCounters
extends SmfData {
    private double scaleFactor;

    private CryptographicTimersCounters(byte[] Data2, int offset, int length, double scaleFactor) {
        super(Data2, offset, length);
        this.scaleFactor = scaleFactor;
    }

    public Duration r7021met() {
        return Util.LongFPHex_SecondsScaled(this.data, 0, this.scaleFactor);
    }

    public double r7021metSeconds() {
        return this.r7021metRawValue() * this.scaleFactor;
    }

    public double r7021metRawValue() {
        return Util.ConvertLongFPHex(this.data, 0);
    }

    public double r7021mec() {
        return Util.ConvertLongFPHex(this.data, 8);
    }

    public Duration r7022met() {
        return Util.LongFPHex_SecondsScaled(this.data, 16, this.scaleFactor);
    }

    public double r7022metSeconds() {
        return this.r7022metRawValue() * this.scaleFactor;
    }

    public double r7022metRawValue() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r7022mec() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public Duration r7021crt() {
        return Util.LongFPHex_SecondsScaled(this.data, 32, this.scaleFactor);
    }

    public double r7021crtSeconds() {
        return this.r7021crtRawValue() * this.scaleFactor;
    }

    public double r7021crtRawValue() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public double r7021crc() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public Duration r7022crt() {
        return Util.LongFPHex_SecondsScaled(this.data, 48, this.scaleFactor);
    }

    public double r7022crtSeconds() {
        return this.r7022crtRawValue() * this.scaleFactor;
    }

    public double r7022crtRawValue() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public double r7022crc() {
        return Util.ConvertLongFPHex(this.data, 56);
    }

    public static CryptographicTimersCounters create(byte[] Data2, int offset, int length, double scaleFactor) {
        return new CryptographicTimersCounters(Data2, offset, length, scaleFactor);
    }

    static enum Field {
        r7021met(0, 8),
        r7021mec(8, 8),
        r7022met(16, 8),
        r7022mec(24, 8),
        r7021crt(32, 8),
        r7021crc(40, 8),
        r7022crt(48, 8),
        r7022crc(56, 8);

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

