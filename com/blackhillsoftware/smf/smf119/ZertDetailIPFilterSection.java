/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.zert.IPFilterInAction;
import com.blackhillsoftware.smf.smf119.zert.IPFilterOutAction;

public final class ZertDetailIPFilterSection
extends SmfData {
    private ZertDetailIPFilterSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public IPFilterOutAction smf119scIPFltOutAct() {
        int value = Util.ConvertUnsignedBinary1(this.data, 0);
        return IPFilterOutAction.from(value);
    }

    public int smf119scIPFltOutActRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public IPFilterInAction smf119scIPFltInbAct() {
        int value = Util.ConvertUnsignedBinary1(this.data, 1);
        return IPFilterInAction.from(value);
    }

    public int smf119scIPFltInbActRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public String smf119scIPFltOutRuleName() {
        return Util.ConvertEbcdic(this.data, 4, 40);
    }

    public String smf119scIPFltOutRuleExt() {
        return Util.ConvertEbcdic(this.data, 44, 8);
    }

    public String smf119scIPfltInRuleName() {
        return Util.ConvertEbcdic(this.data, 52, 40);
    }

    public String smf119scIPFltInRuleExt() {
        return Util.ConvertEbcdic(this.data, 92, 8);
    }

    public static ZertDetailIPFilterSection create(byte[] Data2, int offset, int length) {
        return new ZertDetailIPFilterSection(Data2, offset, length);
    }

    static enum Field {
        smf119scIPFltOutAct(0, 1),
        smf119scIPFltInbAct(1, 1),
        smf119scIPFltOutRuleName(4, 40),
        smf119scIPFltOutRuleExt(44, 8),
        smf119scIPfltInRuleName(52, 40),
        smf119scIPFltInRuleExt(92, 8);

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

