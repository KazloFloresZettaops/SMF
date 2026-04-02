/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype5.CloudActivity;
import java.util.List;

public final class BackgroundActivity
extends SmfData {
    private List<CloudActivity> m_CloudActivity = null;

    private BackgroundActivity(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42vbgo1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int s42vbgl1() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int s42vbgn1() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public List<CloudActivity> cloudActivity() {
        this.m_CloudActivity = Util.sectionsFromTriplet(this.m_CloudActivity, this.data, () -> this.s42vbgo1(), () -> this.s42vbgl1(), () -> this.s42vbgn1(), CloudActivity::create);
        return this.m_CloudActivity;
    }

    public static BackgroundActivity create(byte[] Data2, int offset, int length) {
        return new BackgroundActivity(Data2, offset, length);
    }

    static enum Field {
        s42vbgo1(0, 4),
        s42vbgl1(4, 2),
        s42vbgn1(6, 2);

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

