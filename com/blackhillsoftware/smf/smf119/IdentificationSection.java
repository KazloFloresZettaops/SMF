/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.values.RecordReason;

public final class IdentificationSection
extends SmfData {
    private IdentificationSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf119tiSysName() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf119tiSysplexName() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf119tiStack() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf119tiReleaseID() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public String smf119tiComp() {
        return Util.ConvertEbcdic(this.data, 32, 8);
    }

    public String smf119tiASName() {
        return Util.ConvertEbcdic(this.data, 40, 8);
    }

    public String smf119tiUserID() {
        return Util.ConvertEbcdic(this.data, 48, 8);
    }

    public long smf119tiAsid() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public int smf119tiAsid2() {
        return Util.ConvertUnsignedBinary2(this.data, 58);
    }

    public RecordReason smf119tiReason() {
        int value = Util.ConvertUnsignedBinary1(this.data, 60);
        return RecordReason.from(value);
    }

    public int smf119tiReasonRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 60);
    }

    public int smf119tiRecordID() {
        return Util.ConvertUnsignedBinary1(this.data, 61);
    }

    public static IdentificationSection create(byte[] Data2, int offset, int length) {
        return new IdentificationSection(Data2, offset, length);
    }

    static enum Field {
        smf119tiSysName(0, 8),
        smf119tiSysplexName(8, 8),
        smf119tiStack(16, 8),
        smf119tiReleaseID(24, 8),
        smf119tiComp(32, 8),
        smf119tiASName(40, 8),
        smf119tiUserID(48, 8),
        smf119tiAsid(56, 4),
        smf119tiAsid2(58, 2),
        smf119tiReason(60, 1),
        smf119tiRecordID(61, 1);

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

