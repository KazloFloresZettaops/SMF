/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class IefopzOldNewSection
extends SmfData {
    public static final int SMF90T38ON_OVOLPROVIDED = 128;
    public static final int SMF90T38ON_NVOLPROVIDED = 64;

    private IefopzOldNewSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf90t38onFlags() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean smf90t38onOVolProvided() {
        return Util.ConvertFlag(this.data, this.smf90t38onFlags(), 128);
    }

    public boolean smf90t38onNVolProvided() {
        return Util.ConvertFlag(this.data, this.smf90t38onFlags(), 64);
    }

    public String smf90t38onIefopzxxSuffix() {
        return Util.ConvertEbcdic(this.data, 2, 2);
    }

    public String smf90t38onODsname() {
        return Util.ConvertEbcdic(this.data, 4, 44);
    }

    public String smf90t38onORDsname() {
        return Util.ConvertEbcdic(this.data, 48, 44);
    }

    public String smf90t38onOVolume() {
        return Util.ConvertEbcdic(this.data, 92, 6);
    }

    public String smf90t38onNDsname() {
        return Util.ConvertEbcdic(this.data, 98, 44);
    }

    public String smf90t38onNRDsname() {
        return Util.ConvertEbcdic(this.data, 142, 44);
    }

    public String smf90t38onNVolume() {
        return Util.ConvertEbcdic(this.data, 186, 6);
    }

    public int smf90t38onNArch() {
        return Util.ConvertUnsignedBinary2(this.data, 192);
    }

    public static IefopzOldNewSection create(byte[] Data2, int offset, int length) {
        return new IefopzOldNewSection(Data2, offset, length);
    }

    static enum Field {
        smf90t38onFlags(0, 1),
        smf90t38onIefopzxxSuffix(2, 2),
        smf90t38onODsname(4, 44),
        smf90t38onORDsname(48, 44),
        smf90t38onOVolume(92, 6),
        smf90t38onNDsname(98, 44),
        smf90t38onNRDsname(142, 44),
        smf90t38onNVolume(186, 6),
        smf90t38onNArch(192, 2);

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

