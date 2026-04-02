/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ZertDetailPolicyEnforcementSection
extends SmfData {
    private ZertDetailPolicyEnforcementSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf119scZertIPsecPol() {
        return Util.ConvertEbcdic(this.data, 0, 48);
    }

    public String smf119scZertTlsPol() {
        return Util.ConvertEbcdic(this.data, 48, 48);
    }

    public String smf119scZertSshPol() {
        return Util.ConvertEbcdic(this.data, 96, 48);
    }

    public String smf119scZertNoRecognizedPol() {
        return Util.ConvertEbcdic(this.data, 144, 48);
    }

    public static ZertDetailPolicyEnforcementSection create(byte[] Data2, int offset, int length) {
        return new ZertDetailPolicyEnforcementSection(Data2, offset, length);
    }

    static enum Field {
        smf119scZertIPsecPol(0, 48),
        smf119scZertTlsPol(48, 48),
        smf119scZertSshPol(96, 48),
        smf119scZertNoRecognizedPol(144, 48);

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

