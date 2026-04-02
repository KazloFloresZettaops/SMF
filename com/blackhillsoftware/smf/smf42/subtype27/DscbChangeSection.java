/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype27;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class DscbChangeSection
extends SmfData {
    public static final int SMF420RB_LEN = 140;

    private DscbChangeSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public byte[] smf42rdscb() {
        if (this.data.length >= 140) {
            byte[] result = new byte[140];
            System.arraycopy(this.data, 0, result, 0, 140);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(0) + " Data length: " + Integer.toString(140));
    }

    public String smf42rkey() {
        return Util.ConvertEbcdic(this.data, 0, 44);
    }

    public byte[] smf42rdsc() {
        if (this.data.length >= 140) {
            byte[] result = new byte[96];
            System.arraycopy(this.data, 44, result, 0, 96);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(44) + " Data length: " + Integer.toString(96));
    }

    public static DscbChangeSection create(byte[] Data2, int offset, int length) {
        return new DscbChangeSection(Data2, offset, length);
    }

    static enum Field {
        smf42rdscb(0, 140),
        smf42rkey(0, 44),
        smf42rdsc(44, 96);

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

