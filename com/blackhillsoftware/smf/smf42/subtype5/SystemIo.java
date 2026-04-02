/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype5.SystemIoHighResponseTime;
import com.blackhillsoftware.smf.smf42.subtype5.SystemIoStatistics;
import java.util.List;

public final class SystemIo
extends SmfData {
    private List<SystemIoStatistics> m_SystemIoStatistics = null;
    private List<SystemIoHighResponseTime> m_SystemIoHighResponseTime = null;
    public static final int SMF4205H_LEN = 16;

    private SystemIo(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42vsyo1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int s42vsyl1() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int s42vsyn1() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int s42vsyo2() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int s42vsyl2() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int s42vsyn2() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public List<SystemIoStatistics> systemIoStatistics() {
        this.m_SystemIoStatistics = Util.sectionsFromTriplet(this.m_SystemIoStatistics, this.data, () -> this.s42vsyo1(), () -> this.s42vsyl1(), () -> this.s42vsyn1(), SystemIoStatistics::create);
        return this.m_SystemIoStatistics;
    }

    public List<SystemIoHighResponseTime> systemIoHighResponseTime() {
        this.m_SystemIoHighResponseTime = Util.sectionsFromTriplet(this.m_SystemIoHighResponseTime, this.data, () -> this.s42vsyo2(), () -> this.s42vsyl2(), () -> this.s42vsyn2(), SystemIoHighResponseTime::create);
        return this.m_SystemIoHighResponseTime;
    }

    public static SystemIo create(byte[] Data2, int offset, int length) {
        return new SystemIo(Data2, offset, length);
    }

    static enum Field {
        s42vsyo1(0, 4),
        s42vsyl1(4, 2),
        s42vsyn1(6, 2),
        s42vsyo2(8, 4),
        s42vsyl2(12, 2),
        s42vsyn2(14, 2);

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

