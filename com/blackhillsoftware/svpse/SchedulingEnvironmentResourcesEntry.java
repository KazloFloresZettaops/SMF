/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpse;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SchedulingEnvironmentResourcesEntry
extends SmfData {
    public static final int SVPSE_SR_ON = 4;
    public static final int SVPSE_SR_OFF = 8;

    private SchedulingEnvironmentResourcesEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String svpseSrSchenvName() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public String svpseSrResourceName() {
        return Util.ConvertEbcdic(this.data, 16, 16);
    }

    public int svpseSrResourceState() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public boolean svpseSrOn() {
        return Util.ConvertFlag(this.data, this.svpseSrResourceState(), 4);
    }

    public boolean svpseSrOff() {
        return Util.ConvertFlag(this.data, this.svpseSrResourceState(), 8);
    }

    public static SchedulingEnvironmentResourcesEntry create(byte[] Data2, int offset, int length) {
        return new SchedulingEnvironmentResourcesEntry(Data2, offset, length);
    }

    static enum Field {
        svpseSrSchenvName(0, 16),
        svpseSrResourceName(16, 16),
        svpseSrResourceState(32, 1);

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

