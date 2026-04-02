/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class LogrecDatasetSection
extends SmfData {
    private LogrecDatasetSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf90log() {
        return Util.ConvertEbcdic(this.data, 0, 44);
    }

    public String smf9026m() {
        return Util.ConvertEbcdic(this.data, 44, 10);
    }

    public String smf9026g() {
        return Util.ConvertEbcdic(this.data, 54, 26);
    }

    public String smf9026n() {
        return Util.ConvertEbcdic(this.data, 80, 44);
    }

    public String smf9026r() {
        return Util.ConvertEbcdic(this.data, 124, 10);
    }

    public String smf9026h() {
        return Util.ConvertEbcdic(this.data, 134, 26);
    }

    public static LogrecDatasetSection create(byte[] Data2, int offset, int length) {
        return new LogrecDatasetSection(Data2, offset, length);
    }

    static enum Field {
        smf90log(0, 44),
        smf9026m(44, 10),
        smf9026g(54, 26),
        smf9026n(80, 44),
        smf9026r(124, 10),
        smf9026h(134, 26);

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

