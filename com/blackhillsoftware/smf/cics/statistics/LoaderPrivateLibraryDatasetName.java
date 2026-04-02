/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class LoaderPrivateLibraryDatasetName
extends SmfData {
    private LoaderPrivateLibraryDatasetName(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String ldyDsname() {
        return Util.ConvertEbcdic(this.data, 0, 44);
    }

    public static LoaderPrivateLibraryDatasetName create(byte[] Data2, int offset, int length) {
        return new LoaderPrivateLibraryDatasetName(Data2, offset, length);
    }

    static enum Field {
        ldyDsname(0, 44);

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

