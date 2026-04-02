/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class EventAudit
extends SmfData {
    public static final int SMF4203A_LEN = 192;

    private EventAudit(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42eac() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long smf42erc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf42ers() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf42eua() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public String smf42evo() {
        return Util.ConvertEbcdic(this.data, 20, 6);
    }

    public int smf42esa() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public int smf42eos() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public int smf42ens() {
        return Util.ConvertUnsignedBinary1(this.data, 29);
    }

    public int smf42efl() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public String smf42ety() {
        return Util.ConvertEbcdic(this.data, 32, 8);
    }

    public String smf42ern() {
        return Util.ConvertEbcdic(this.data, 40, 32);
    }

    public int smf42enl() {
        return Util.ConvertUnsignedBinary2(this.data, 40);
    }

    public String smf42enm() {
        if (this.data.length >= 42 + this.smf42enl()) {
            return Util.ConvertEbcdic(this.data, 42, this.smf42enl());
        }
        return null;
    }

    public String smf42evl() {
        return Util.ConvertEbcdic(this.data, 72, 6);
    }

    public String smf42esy() {
        return Util.ConvertEbcdic(this.data, 80, 8);
    }

    public String smf42est() {
        return Util.ConvertEbcdic(this.data, 88, 12);
    }

    public String smf42esd() {
        return Util.ConvertEbcdic(this.data, 104, 44);
    }

    public String smf42ead() {
        return Util.ConvertEbcdic(this.data, 148, 44);
    }

    public static EventAudit create(byte[] Data2, int offset, int length) {
        return new EventAudit(Data2, offset, length);
    }

    static enum Field {
        smf42eac(0, 8),
        smf42erc(8, 4),
        smf42ers(12, 4),
        smf42eua(16, 4),
        smf42evo(20, 6),
        smf42esa(26, 1),
        smf42eos(28, 1),
        smf42ens(29, 1),
        smf42efl(30, 2),
        smf42ety(32, 8),
        smf42ern(40, 32),
        smf42enl(40, 2),
        smf42enm(42, 0),
        smf42evl(72, 6),
        smf42esy(80, 8),
        smf42est(88, 12),
        smf42esd(104, 44),
        smf42ead(148, 44);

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

