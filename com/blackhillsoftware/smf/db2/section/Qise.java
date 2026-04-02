/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qise
extends SmfData {
    public static final int QISEEND = 232;

    private Qise(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qisefail() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qisectg() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qisectl() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qisestmt() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qisedbdg() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qisedbdl() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qisektg() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qisektl() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qisedsi() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qisedsg() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qisedbd() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qisedfal() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qisedpge() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qisedfre() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qisedynp() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qisecfal() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qisecpge() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qisecfre() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long qiseskct() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long qiseskpt() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long qisekfal() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long qisekpge() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long qisekfre() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long qisecta() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qisekta() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long qisesfal() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long qisespge() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long qisesfre() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long qiseknfm() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long qiseknfa() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long qiseknfr() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long qisekspg() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long qisekspa() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long qiseklru() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long qisedlru() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long qisedylru() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long qisesqcb() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long qisesqkb() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long qisesqca() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qisesqcaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qisesqka() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qisesqkaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qisekspa8() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qisekspa8AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qisedpsl() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qisedpslAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qisedpsc() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qisedpscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qisedpsm() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qisedpsmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qisedpsf() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qisedpsfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public static Qise create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qise(Data2, offset, length, parent);
    }

    static enum Field {
        qisefail(0, 4),
        qisectg(8, 4),
        qisectl(12, 4),
        qisestmt(24, 4),
        qisedbdg(32, 4),
        qisedbdl(36, 4),
        qisektg(40, 4),
        qisektl(44, 4),
        qisedsi(56, 4),
        qisedsg(60, 4),
        qisedbd(64, 4),
        qisedfal(68, 4),
        qisedpge(72, 4),
        qisedfre(76, 4),
        qisedynp(80, 4),
        qisecfal(84, 4),
        qisecpge(88, 4),
        qisecfre(92, 4),
        qiseskct(96, 4),
        qiseskpt(100, 4),
        qisekfal(104, 4),
        qisekpge(108, 4),
        qisekfre(112, 4),
        qisecta(116, 4),
        qisekta(120, 4),
        qisesfal(124, 4),
        qisespge(128, 4),
        qisesfre(132, 4),
        qiseknfm(136, 4),
        qiseknfa(140, 4),
        qiseknfr(144, 4),
        qisekspg(148, 4),
        qisekspa(152, 4),
        qiseklru(156, 4),
        qisedlru(160, 4),
        qisedylru(164, 4),
        qisesqcb(168, 4),
        qisesqkb(172, 4),
        qisesqca(176, 8),
        qisesqka(184, 8),
        qisekspa8(192, 8),
        qisedpsl(200, 8),
        qisedpsc(208, 8),
        qisedpsm(216, 8),
        qisedpsf(224, 8);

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

