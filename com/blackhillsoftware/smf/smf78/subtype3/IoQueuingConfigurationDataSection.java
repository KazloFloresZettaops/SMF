/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class IoQueuingConfigurationDataSection
extends SmfData {
    public static final int R783CPI = 128;
    public static final int R783CPO = 64;
    public static final int R783CPV = 32;
    public static final int R783VPOF = 16;
    public static final int R783VP = 8;
    public static final int R783NMCD = 4;
    public static final int R783CPM = 2;
    public static final int R783CPMR = 1;
    public static final int R783CPXM = 128;
    public static final int R783CPX2 = 64;
    public static final int R783CPTD = 32;

    private IoQueuingConfigurationDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r783cpid() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int r783cpst() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public boolean r783cpi() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 128);
    }

    public boolean r783cpo() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 64);
    }

    public boolean r783cpv() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 32);
    }

    public boolean r783vpof() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 16);
    }

    public boolean r783vp() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 8);
    }

    public boolean r783nmcd() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 4);
    }

    public boolean r783cpm() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 2);
    }

    public boolean r783cpmr() {
        return Util.ConvertFlag(this.data, this.r783cpst(), 1);
    }

    public int r783cun() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int r783cu1() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int r783cu2() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int r783cu3() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int r783cu4() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public long r783cub() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r783pt() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r783dpb() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public Duration r783cbt() {
        return Util.Binary4x128US(this.data, 28);
    }

    public double r783cbtSeconds() {
        return Util.ToSeconds(this.r783cbt());
    }

    public long r783cbtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public Duration r783cmr() {
        return Util.Binary4x128US(this.data, 32);
    }

    public double r783cmrSeconds() {
        return Util.ToSeconds(this.r783cmr());
    }

    public long r783cmrRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long r783sbs() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public int r783cpxf() {
        return Util.ConvertUnsignedBinary1(this.data, 44);
    }

    public boolean r783cpxm() {
        return Util.ConvertFlag(this.data, this.r783cpxf(), 128);
    }

    public boolean r783cpx2() {
        return Util.ConvertFlag(this.data, this.r783cpxf(), 64);
    }

    public boolean r783cptd() {
        return Util.ConvertFlag(this.data, this.r783cpxf(), 32);
    }

    public int r783cpat() {
        return Util.ConvertUnsignedBinary1(this.data, 45);
    }

    public long r783ctmw() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r783ctrd() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public static IoQueuingConfigurationDataSection create(byte[] Data2, int offset, int length) {
        return new IoQueuingConfigurationDataSection(Data2, offset, length);
    }

    static enum Field {
        r783cpid(0, 1),
        r783cpst(1, 1),
        r783cun(2, 2),
        r783cu1(4, 2),
        r783cu2(6, 2),
        r783cu3(8, 2),
        r783cu4(10, 2),
        r783cub(12, 4),
        r783pt(16, 4),
        r783dpb(24, 4),
        r783cbt(28, 4),
        r783cmr(32, 4),
        r783sbs(36, 4),
        r783cpxf(44, 1),
        r783cpat(45, 1),
        r783ctmw(48, 4),
        r783ctrd(52, 4);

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

