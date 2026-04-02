/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.Token;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.values.TttlsFips140level;
import com.blackhillsoftware.smf.smf119.values.TttlsSessionReuse;
import com.blackhillsoftware.smf.smf119.values.TttlsSslProtocol;
import com.blackhillsoftware.smf.smf119.values.TttlsSslSecurityType;

public final class ConnectionTerminationATTLSSection
extends SmfData {
    private ConnectionTerminationATTLSSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public TttlsSslProtocol smf119apTttTlsSp() {
        int value = Util.ConvertUnsignedBinary2(this.data, 0);
        return TttlsSslProtocol.from(value);
    }

    public int smf119apTttTlsSpRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf119apTttTlsNc() {
        return Util.ConvertEbcdic(this.data, 2, 2);
    }

    public TttlsSslSecurityType smf119apTttTlsSt() {
        int value = Util.ConvertUnsignedBinary1(this.data, 4);
        return TttlsSslSecurityType.from(value);
    }

    public int smf119apTttTlsStRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public TttlsFips140level smf119apTttTlsFp() {
        int value = Util.ConvertUnsignedBinary1(this.data, 5);
        return TttlsFips140level.from(value);
    }

    public int smf119apTttTlsFpRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int smf119apTttTlsSessIdLen() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public String smf119apTttTlsUid() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf119apTttTlsNc4() {
        return Util.ConvertEbcdic(this.data, 16, 4);
    }

    public Token smf119apTtttlsSessid() {
        if (this.data.length >= 52) {
            return new Token(this.data, 20, 32);
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(20) + " Data length: " + Integer.toString(32));
    }

    public TttlsSessionReuse smf119apTttTlsRu() {
        int value = Util.ConvertUnsignedBinary1(this.data, 52);
        return TttlsSessionReuse.from(value);
    }

    public int smf119apTttTlsRuRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public String smf119apTttTlsNks() {
        return Util.ConvertEbcdic(this.data, 56, 4);
    }

    public static ConnectionTerminationATTLSSection create(byte[] Data2, int offset, int length) {
        return new ConnectionTerminationATTLSSection(Data2, offset, length);
    }

    static enum Field {
        smf119apTttTlsSp(0, 2),
        smf119apTttTlsNc(2, 2),
        smf119apTttTlsSt(4, 1),
        smf119apTttTlsFp(5, 1),
        smf119apTttTlsSessIdLen(6, 2),
        smf119apTttTlsUid(8, 8),
        smf119apTttTlsNc4(16, 4),
        smf119apTtttlsSessid(20, 32),
        smf119apTttTlsRu(52, 1),
        smf119apTttTlsNks(56, 4);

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

