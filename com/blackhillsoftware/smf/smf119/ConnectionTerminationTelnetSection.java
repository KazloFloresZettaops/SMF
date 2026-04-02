/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.values.TelnetTerminationCode;

public final class ConnectionTerminationTelnetSection
extends SmfData {
    private ConnectionTerminationTelnetSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf119apTtTelLUName() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf119apTtTelAppl() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf119apTtTelLogmode() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public long smf119apTtTelStatus() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public int smf119apTtTelProto() {
        return Util.ConvertUnsignedBinary1(this.data, 27);
    }

    public TelnetTerminationCode smf119apTtTelTermCode() {
        int value = Util.ConvertUnsignedBinary1(this.data, 28);
        return TelnetTerminationCode.from(value);
    }

    public int smf119apTtTelTermCodeRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public static ConnectionTerminationTelnetSection create(byte[] Data2, int offset, int length) {
        return new ConnectionTerminationTelnetSection(Data2, offset, length);
    }

    static enum Field {
        smf119apTtTelLUName(0, 8),
        smf119apTtTelAppl(8, 8),
        smf119apTtTelLogmode(16, 8),
        smf119apTtTelStatus(24, 4),
        smf119apTtTelProto(27, 1),
        smf119apTtTelTermCode(28, 1);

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

