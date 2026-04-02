/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class IopInitiativeQueueAndUtilizationDataSection
extends SmfData {
    public static final int R783IQI = 128;

    private IopInitiativeQueueAndUtilizationDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r783iqid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r783iflg() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public boolean r783iqi() {
        return Util.ConvertFlag(this.data, this.r783iflg(), 128);
    }

    public long r783iqsm() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r783iqct() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public double r783iipb() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r783iipi() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public double r783iifs() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public double r783ipii() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public double r783icpb() {
        return Util.ConvertLongFPHex(this.data, 48);
    }

    public double r783idpb() {
        return Util.ConvertLongFPHex(this.data, 56);
    }

    public double r783icub() {
        return Util.ConvertLongFPHex(this.data, 64);
    }

    public double r783idvb() {
        return Util.ConvertLongFPHex(this.data, 72);
    }

    public double r783iscb() {
        return Util.ConvertLongFPHex(this.data, 80);
    }

    public double r783iecb() {
        return Util.ConvertLongFPHex(this.data, 88);
    }

    public static IopInitiativeQueueAndUtilizationDataSection create(byte[] Data2, int offset, int length) {
        return new IopInitiativeQueueAndUtilizationDataSection(Data2, offset, length);
    }

    static enum Field {
        r783iqid(0, 2),
        r783iflg(2, 1),
        r783iqsm(4, 4),
        r783iqct(8, 4),
        r783iipb(16, 8),
        r783iipi(24, 8),
        r783iifs(32, 8),
        r783ipii(40, 8),
        r783icpb(48, 8),
        r783idpb(56, 8),
        r783icub(64, 8),
        r783idvb(72, 8),
        r783iscb(80, 8),
        r783iecb(88, 8);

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

