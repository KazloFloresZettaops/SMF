/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.NotAvailableException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ConnectionTerminationAppldataSection
extends SmfData {
    private ConnectionTerminationAppldataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public byte[] smf119apTtAppldata() {
        if (this.data.length >= 40) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 0, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(0) + " Data length: " + Integer.toString(40));
    }

    public String component() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String ftpConnType() {
        if (!this.component().startsWith("EZAFTP")) {
            throw new NotAvailableException("Only available for FTP connections");
        }
        return Util.ConvertEbcdic(this.data, 9, 1);
    }

    public static ConnectionTerminationAppldataSection create(byte[] Data2, int offset, int length) {
        return new ConnectionTerminationAppldataSection(Data2, offset, length);
    }

    static enum Field {
        smf119apTtAppldata(0, 40);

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

