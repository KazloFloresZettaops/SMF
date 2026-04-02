/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.CreateSection;
import com.blackhillsoftware.smf.internal.Triplet;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf78.subtype3.IoQueuingConfigurationDataSection;
import java.util.List;

public final class IoQueuingConfigurationControlSection
extends SmfData {
    private static final CreateSection<IoQueuingConfigurationDataSection> buildIoQueuingConfigurationDataSection = new CreateSection<IoQueuingConfigurationDataSection>(){

        @Override
        public IoQueuingConfigurationDataSection createSection(byte[] data, int offset, int length) {
            return IoQueuingConfigurationDataSection.create(data, offset, length);
        }
    };
    private List<IoQueuingConfigurationDataSection> m_ioQueuingConfigurationDataSections = null;
    public static final int R783CHPN = 8;

    private IoQueuingConfigurationControlSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public List<IoQueuingConfigurationDataSection> ioQueuingConfigurationDataSections() {
        this.m_ioQueuingConfigurationDataSections = Util.sectionsFromTriplet(this.m_ioQueuingConfigurationDataSections, this.data, Triplets.IoQueuingConfigurationDataSection.getTriplet(this), buildIoQueuingConfigurationDataSection);
        return this.m_ioQueuingConfigurationDataSections;
    }

    public int r783id1() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r783ntr() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int r783cpds() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int r783cpdl() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int r783cpdn() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public int r783amgc() {
        return Util.ConvertUnsignedBinary1(this.data, 15);
    }

    public long r783amgs() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static IoQueuingConfigurationControlSection create(byte[] Data2, int offset, int length) {
        return new IoQueuingConfigurationControlSection(Data2, offset, length);
    }

    private static enum Triplets {
        IoQueuingConfigurationDataSection{

            @Override
            Triplet getTriplet(IoQueuingConfigurationControlSection controlsection) {
                return new Triplet(controlsection.r783cpds(), controlsection.r783cpdl(), controlsection.r783cpdn());
            }
        };


        abstract Triplet getTriplet(IoQueuingConfigurationControlSection var1);
    }

    static enum Field {
        r783id1(0, 2),
        r783ntr(2, 2),
        r783cpds(4, 4),
        r783cpdl(8, 2),
        r783cpdn(10, 2),
        r783amgc(15, 1),
        r783amgs(16, 4);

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

