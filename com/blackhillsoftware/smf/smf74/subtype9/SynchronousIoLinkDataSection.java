/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype9;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SynchronousIoLinkDataSection
extends SmfData {
    private SynchronousIoLinkDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r749snd() {
        return Util.ConvertEbcdic(this.data, 0, 26);
    }

    public String r749sndt() {
        return Util.ConvertEbcdic(this.data, 0, 6);
    }

    public String r749sndm() {
        return Util.ConvertEbcdic(this.data, 6, 3);
    }

    public String r749sndn() {
        return Util.ConvertEbcdic(this.data, 9, 3);
    }

    public String r749sndp() {
        return Util.ConvertEbcdic(this.data, 12, 2);
    }

    public String r749snds() {
        return Util.ConvertEbcdic(this.data, 14, 12);
    }

    public static SynchronousIoLinkDataSection create(byte[] Data2, int offset, int length) {
        return new SynchronousIoLinkDataSection(Data2, offset, length);
    }

    static enum Field {
        r749snd(0, 26),
        r749sndt(0, 6),
        r749sndm(6, 3),
        r749sndn(9, 3),
        r749sndp(12, 2),
        r749snds(14, 12);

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

