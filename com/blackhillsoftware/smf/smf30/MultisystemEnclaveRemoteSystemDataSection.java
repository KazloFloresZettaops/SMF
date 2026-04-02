/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class MultisystemEnclaveRemoteSystemDataSection
extends SmfData {
    private MultisystemEnclaveRemoteSystemDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf30mky() {
        return Util.ConvertEbcdic(this.data, 0, 12);
    }

    public String smf30mrs() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long smf30mra() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration smf30mrd() {
        return Util.Binary4x100S(this.data, 12);
    }

    public double smf30mrdSeconds() {
        return Util.ToSeconds(this.smf30mrd());
    }

    public long smf30mrdRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public Duration smf30mri() {
        return Util.Binary4x100S(this.data, 16);
    }

    public double smf30mriSeconds() {
        return Util.ToSeconds(this.smf30mri());
    }

    public long smf30mriRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static MultisystemEnclaveRemoteSystemDataSection create(byte[] Data2, int offset, int length) {
        return new MultisystemEnclaveRemoteSystemDataSection(Data2, offset, length);
    }

    static enum Field {
        smf30mky(0, 12),
        smf30mrs(0, 8),
        smf30mra(8, 4),
        smf30mrd(12, 4),
        smf30mri(16, 4);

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

