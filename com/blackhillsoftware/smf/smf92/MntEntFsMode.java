/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MntEntFsMode
extends SmfData {
    public static final int MNTENTFSMODEPRIVATE = 4;
    public static final int MNTENTFSMODEUNBINDABLE = 2;
    public static final int MNTENTFSMODEREMOUNT = 128;
    public static final int MNTENTFSMODEREC = 64;
    public static final int MNTENTFSMODEMOVE = 32;
    public static final int MNTENTFSMODEBIND = 16;
    public static final int MNTENTFSSYNCHONLY = 1;
    public static final int MNTENTSECACL = 128;
    public static final int MNTENTFSAUNMOUNT = 64;
    public static final int MNTENTFSCLIENT = 32;
    public static final int MNTENTFSNOAUTOMOVE = 16;
    public static final int MNTENTFSMODENOSEC = 8;
    public static final int MNTENTFSMODEEXPORT = 4;
    public static final int MNTENTFSMODENOSUID = 2;
    public static final int MNTENTFSMODERDONLY = 1;
    public static final int MNTENTFSMODERDWR = 0;

    private MntEntFsMode(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long mntEntFsMode() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int mntEntFsMode1() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int mntEntFsMode2() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public boolean mntentfsmodeprivate() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode2(), 4);
    }

    public boolean mntentfsmodeunbindable() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode2(), 2);
    }

    public int mntEntFsMode3() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public boolean mntentfsmoderemount() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode3(), 128);
    }

    public boolean mntentfsmoderec() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode3(), 64);
    }

    public boolean mntentfsmodemove() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode3(), 32);
    }

    public boolean mntentfsmodebind() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode3(), 16);
    }

    public boolean mntEntFsSynchOnly() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode3(), 1);
    }

    public int mntEntFsMode4() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean mntEntFsSecAcl() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 128);
    }

    public boolean mntEntFsAUnmount() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 64);
    }

    public boolean mntEntFsClient() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 32);
    }

    public boolean mntEntFsNoAutomove() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 16);
    }

    public boolean mntEntFsModeNoSec() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 8);
    }

    public boolean mntEntFsModeExport() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 4);
    }

    public boolean mntEntFsModeNoSuid() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 2);
    }

    public boolean mntEntFsModeRdOnly() {
        return Util.ConvertFlag(this.data, this.mntEntFsMode4(), 1);
    }

    public boolean mntEntFsModeRdwr() {
        return Util.ConvertEquateValue(this.data, this.mntEntFsMode4(), 0, 1);
    }

    public static MntEntFsMode create(byte[] Data2, int offset, int length) {
        return new MntEntFsMode(Data2, offset, length);
    }

    static enum Field {
        mntEntFsMode(0, 4),
        mntEntFsMode1(0, 1),
        mntEntFsMode2(1, 1),
        mntEntFsMode3(2, 1),
        mntEntFsMode4(3, 1);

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

