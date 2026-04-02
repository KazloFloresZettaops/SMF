/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ContainerSection
extends SmfData {
    private ContainerSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf30ContainerId() {
        return Util.ConvertEbcdic(this.data, 0, 64);
    }

    public String smf30ContainerQual() {
        return Util.ConvertEbcdic(this.data, 64, 32);
    }

    public String smf30PodId() {
        return Util.ConvertEbcdic(this.data, 96, 64);
    }

    public static ContainerSection create(byte[] Data2, int offset, int length) {
        return new ContainerSection(Data2, offset, length);
    }

    static enum Field {
        smf30ContainerId(0, 64),
        smf30ContainerQual(64, 32),
        smf30PodId(96, 64);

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

