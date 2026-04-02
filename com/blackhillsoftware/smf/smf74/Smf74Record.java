/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.CreateSection;
import com.blackhillsoftware.smf.internal.Triplet;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf74.Header;
import com.blackhillsoftware.smf.smf74.ProductSection;
import com.blackhillsoftware.smf.smf74.subtype1.DeviceControlDataSection;
import com.blackhillsoftware.smf.smf74.subtype1.DeviceDataSection;
import com.blackhillsoftware.smf.smf74.subtype10.ScmConfigurationMeasurementSection;
import com.blackhillsoftware.smf.smf74.subtype10.ScmDeviceInformationSection;
import com.blackhillsoftware.smf.smf74.subtype2.XcfControlDataSection;
import com.blackhillsoftware.smf.smf74.subtype2.XcfMemberDataSection;
import com.blackhillsoftware.smf.smf74.subtype2.XcfPathDataSection;
import com.blackhillsoftware.smf.smf74.subtype2.XcfSystemDataSection;
import com.blackhillsoftware.smf.smf74.subtype3.KernelControlDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfCacheDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfChannelPathDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfConnectivityDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfLocalCouplingFacilityDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfProcessorUtilizationDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfRemoteFacilityDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfRequestDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfStorageClassMemoryDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfStorageDataSection;
import com.blackhillsoftware.smf.smf74.subtype4.CfStructureDataSection;
import com.blackhillsoftware.smf.smf74.subtype5.CacheControlSection;
import com.blackhillsoftware.smf.smf74.subtype5.CacheControlUnitStatusDataSection;
import com.blackhillsoftware.smf.smf74.subtype5.CacheDeviceDataExtensionSection;
import com.blackhillsoftware.smf.smf74.subtype5.CacheDeviceDataSection;
import com.blackhillsoftware.smf.smf74.subtype5.CacheRaidRankExtentPoolDataSection;
import com.blackhillsoftware.smf.smf74.subtype6.HfsFileSystemSection;
import com.blackhillsoftware.smf.smf74.subtype6.HfsGlobalBufferSection;
import com.blackhillsoftware.smf.smf74.subtype6.HfsGlobalDataSection;
import com.blackhillsoftware.smf.smf74.subtype7.FcdConnectorDataSection;
import com.blackhillsoftware.smf.smf74.subtype7.FcdGlobalDataSection;
import com.blackhillsoftware.smf.smf74.subtype7.FcdPortDataSection;
import com.blackhillsoftware.smf.smf74.subtype7.FcdSwitchDataSection;
import com.blackhillsoftware.smf.smf74.subtype8.EssControlDataSection;
import com.blackhillsoftware.smf.smf74.subtype8.EssExtentPoolStatisticsSection;
import com.blackhillsoftware.smf.smf74.subtype8.EssLinkStatisticsSection;
import com.blackhillsoftware.smf.smf74.subtype8.EssRankArrayDataSection;
import com.blackhillsoftware.smf.smf74.subtype8.EssRankStatisticsSection;
import com.blackhillsoftware.smf.smf74.subtype8.SynchronousIoLinkStatisticsSection;
import com.blackhillsoftware.smf.smf74.subtype9.PcieDmaDataSection;
import com.blackhillsoftware.smf.smf74.subtype9.PcieFunctionDataSection;
import com.blackhillsoftware.smf.smf74.subtype9.PcieHardwareAcceleratorCompressionDataSection;
import com.blackhillsoftware.smf.smf74.subtype9.PcieHardwareAcceleratorDataSection;
import com.blackhillsoftware.smf.smf74.subtype9.SynchronousIoLinkDataSection;
import com.blackhillsoftware.smf.smf74.subtype9.SynchronousIoRtdDataSection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Smf74Record
extends SmfRecord {
    private static final CreateSection<ProductSection> buildProductSection = new CreateSection<ProductSection>(){

        @Override
        public ProductSection createSection(byte[] data, int offset, int length) {
            return ProductSection.create(data, offset, length);
        }
    };
    private static final CreateSection<DeviceControlDataSection> buildDeviceControlDataSection = new CreateSection<DeviceControlDataSection>(){

        @Override
        public DeviceControlDataSection createSection(byte[] data, int offset, int length) {
            return DeviceControlDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<DeviceDataSection> buildDeviceDataSection = new CreateSection<DeviceDataSection>(){

        @Override
        public DeviceDataSection createSection(byte[] data, int offset, int length) {
            return DeviceDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<XcfControlDataSection> buildXcfControlDataSection = new CreateSection<XcfControlDataSection>(){

        @Override
        public XcfControlDataSection createSection(byte[] data, int offset, int length) {
            return XcfControlDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<XcfSystemDataSection> buildXcfSystemDataSection = new CreateSection<XcfSystemDataSection>(){

        @Override
        public XcfSystemDataSection createSection(byte[] data, int offset, int length) {
            return XcfSystemDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<XcfPathDataSection> buildXcfPathDataSection = new CreateSection<XcfPathDataSection>(){

        @Override
        public XcfPathDataSection createSection(byte[] data, int offset, int length) {
            return XcfPathDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<XcfMemberDataSection> buildXcfMemberDataSection = new CreateSection<XcfMemberDataSection>(){

        @Override
        public XcfMemberDataSection createSection(byte[] data, int offset, int length) {
            return XcfMemberDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<KernelControlDataSection> buildKernelControlDataSection = new CreateSection<KernelControlDataSection>(){

        @Override
        public KernelControlDataSection createSection(byte[] data, int offset, int length) {
            return KernelControlDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfConnectivityDataSection> buildCfConnectivityDataSection = new CreateSection<CfConnectivityDataSection>(){

        @Override
        public CfConnectivityDataSection createSection(byte[] data, int offset, int length) {
            return CfConnectivityDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfStorageDataSection> buildCfStorageDataSection = new CreateSection<CfStorageDataSection>(){

        @Override
        public CfStorageDataSection createSection(byte[] data, int offset, int length) {
            return CfStorageDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfStructureDataSection> buildCfStructureDataSection = new CreateSection<CfStructureDataSection>(){

        @Override
        public CfStructureDataSection createSection(byte[] data, int offset, int length) {
            return CfStructureDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfProcessorUtilizationDataSection> buildCfProcessorUtilizationDataSection = new CreateSection<CfProcessorUtilizationDataSection>(){

        @Override
        public CfProcessorUtilizationDataSection createSection(byte[] data, int offset, int length) {
            return CfProcessorUtilizationDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfCacheDataSection> buildCfCacheDataSection = new CreateSection<CfCacheDataSection>(){

        @Override
        public CfCacheDataSection createSection(byte[] data, int offset, int length) {
            return CfCacheDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfRemoteFacilityDataSection> buildCfRemoteFacilityDataSection = new CreateSection<CfRemoteFacilityDataSection>(){

        @Override
        public CfRemoteFacilityDataSection createSection(byte[] data, int offset, int length) {
            return CfRemoteFacilityDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfChannelPathDataSection> buildCfChannelPathDataSection = new CreateSection<CfChannelPathDataSection>(){

        @Override
        public CfChannelPathDataSection createSection(byte[] data, int offset, int length) {
            return CfChannelPathDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CfStorageClassMemoryDataSection> buildCfStorageClassMemoryDataSection = new CreateSection<CfStorageClassMemoryDataSection>(){

        @Override
        public CfStorageClassMemoryDataSection createSection(byte[] data, int offset, int length) {
            return CfStorageClassMemoryDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CacheControlSection> buildCacheControlSection = new CreateSection<CacheControlSection>(){

        @Override
        public CacheControlSection createSection(byte[] data, int offset, int length) {
            return CacheControlSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CacheDeviceDataSection> buildCacheDeviceDataSection = new CreateSection<CacheDeviceDataSection>(){

        @Override
        public CacheDeviceDataSection createSection(byte[] data, int offset, int length) {
            return CacheDeviceDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CacheDeviceDataExtensionSection> buildCacheDeviceDataExtensionSection = new CreateSection<CacheDeviceDataExtensionSection>(){

        @Override
        public CacheDeviceDataExtensionSection createSection(byte[] data, int offset, int length) {
            return CacheDeviceDataExtensionSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CacheControlUnitStatusDataSection> buildCacheControlUnitStatusDataSection = new CreateSection<CacheControlUnitStatusDataSection>(){

        @Override
        public CacheControlUnitStatusDataSection createSection(byte[] data, int offset, int length) {
            return CacheControlUnitStatusDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<CacheRaidRankExtentPoolDataSection> buildCacheRaidRankExtentPoolDataSection = new CreateSection<CacheRaidRankExtentPoolDataSection>(){

        @Override
        public CacheRaidRankExtentPoolDataSection createSection(byte[] data, int offset, int length) {
            return CacheRaidRankExtentPoolDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<HfsGlobalDataSection> buildHfsGlobalDataSection = new CreateSection<HfsGlobalDataSection>(){

        @Override
        public HfsGlobalDataSection createSection(byte[] data, int offset, int length) {
            return HfsGlobalDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<HfsGlobalBufferSection> buildHfsGlobalBufferSection = new CreateSection<HfsGlobalBufferSection>(){

        @Override
        public HfsGlobalBufferSection createSection(byte[] data, int offset, int length) {
            return HfsGlobalBufferSection.create(data, offset, length);
        }
    };
    private static final CreateSection<HfsFileSystemSection> buildHfsFileSystemSection = new CreateSection<HfsFileSystemSection>(){

        @Override
        public HfsFileSystemSection createSection(byte[] data, int offset, int length) {
            return HfsFileSystemSection.create(data, offset, length);
        }
    };
    private static final CreateSection<FcdGlobalDataSection> buildFcdGlobalDataSection = new CreateSection<FcdGlobalDataSection>(){

        @Override
        public FcdGlobalDataSection createSection(byte[] data, int offset, int length) {
            return FcdGlobalDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<FcdSwitchDataSection> buildFcdSwitchDataSection = new CreateSection<FcdSwitchDataSection>(){

        @Override
        public FcdSwitchDataSection createSection(byte[] data, int offset, int length) {
            return FcdSwitchDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<FcdPortDataSection> buildFcdPortDataSection = new CreateSection<FcdPortDataSection>(){

        @Override
        public FcdPortDataSection createSection(byte[] data, int offset, int length) {
            return FcdPortDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<FcdConnectorDataSection> buildFcdConnectorDataSection = new CreateSection<FcdConnectorDataSection>(){

        @Override
        public FcdConnectorDataSection createSection(byte[] data, int offset, int length) {
            return FcdConnectorDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<EssControlDataSection> buildEssControlDataSection = new CreateSection<EssControlDataSection>(){

        @Override
        public EssControlDataSection createSection(byte[] data, int offset, int length) {
            return EssControlDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<EssLinkStatisticsSection> buildEssLinkStatisticsSection = new CreateSection<EssLinkStatisticsSection>(){

        @Override
        public EssLinkStatisticsSection createSection(byte[] data, int offset, int length) {
            return EssLinkStatisticsSection.create(data, offset, length);
        }
    };
    private static final CreateSection<EssExtentPoolStatisticsSection> buildEssExtentPoolStatisticsSection = new CreateSection<EssExtentPoolStatisticsSection>(){

        @Override
        public EssExtentPoolStatisticsSection createSection(byte[] data, int offset, int length) {
            return EssExtentPoolStatisticsSection.create(data, offset, length);
        }
    };
    private static final CreateSection<EssRankStatisticsSection> buildEssRankStatisticsSection = new CreateSection<EssRankStatisticsSection>(){

        @Override
        public EssRankStatisticsSection createSection(byte[] data, int offset, int length) {
            return EssRankStatisticsSection.create(data, offset, length);
        }
    };
    private static final CreateSection<EssRankArrayDataSection> buildEssRankArrayDataSection = new CreateSection<EssRankArrayDataSection>(){

        @Override
        public EssRankArrayDataSection createSection(byte[] data, int offset, int length) {
            return EssRankArrayDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<SynchronousIoLinkStatisticsSection> buildSynchronousIoLinkStatisticsSection = new CreateSection<SynchronousIoLinkStatisticsSection>(){

        @Override
        public SynchronousIoLinkStatisticsSection createSection(byte[] data, int offset, int length) {
            return SynchronousIoLinkStatisticsSection.create(data, offset, length);
        }
    };
    private static final CreateSection<PcieFunctionDataSection> buildPcieFunctionDataSection = new CreateSection<PcieFunctionDataSection>(){

        @Override
        public PcieFunctionDataSection createSection(byte[] data, int offset, int length) {
            return PcieFunctionDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<PcieDmaDataSection> buildPcieDmaDataSection = new CreateSection<PcieDmaDataSection>(){

        @Override
        public PcieDmaDataSection createSection(byte[] data, int offset, int length) {
            return PcieDmaDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<PcieHardwareAcceleratorDataSection> buildPcieHardwareAcceleratorDataSection = new CreateSection<PcieHardwareAcceleratorDataSection>(){

        @Override
        public PcieHardwareAcceleratorDataSection createSection(byte[] data, int offset, int length) {
            return PcieHardwareAcceleratorDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<PcieHardwareAcceleratorCompressionDataSection> buildPcieHardwareAcceleratorCompressionDataSection = new CreateSection<PcieHardwareAcceleratorCompressionDataSection>(){

        @Override
        public PcieHardwareAcceleratorCompressionDataSection createSection(byte[] data, int offset, int length) {
            return PcieHardwareAcceleratorCompressionDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<SynchronousIoLinkDataSection> buildSynchronousIoLinkDataSection = new CreateSection<SynchronousIoLinkDataSection>(){

        @Override
        public SynchronousIoLinkDataSection createSection(byte[] data, int offset, int length) {
            return SynchronousIoLinkDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<SynchronousIoRtdDataSection> buildSynchronousIoRtdDataSection = new CreateSection<SynchronousIoRtdDataSection>(){

        @Override
        public SynchronousIoRtdDataSection createSection(byte[] data, int offset, int length) {
            return SynchronousIoRtdDataSection.create(data, offset, length);
        }
    };
    private static final CreateSection<ScmDeviceInformationSection> buildScmDeviceInformationSection = new CreateSection<ScmDeviceInformationSection>(){

        @Override
        public ScmDeviceInformationSection createSection(byte[] data, int offset, int length) {
            return ScmDeviceInformationSection.create(data, offset, length);
        }
    };
    private static final CreateSection<ScmConfigurationMeasurementSection> buildScmConfigurationMeasurementSection = new CreateSection<ScmConfigurationMeasurementSection>(){

        @Override
        public ScmConfigurationMeasurementSection createSection(byte[] data, int offset, int length) {
            return ScmConfigurationMeasurementSection.create(data, offset, length);
        }
    };
    private static final int TRIPLETLENGTH = 8;
    private List<DeviceControlDataSection> m_deviceControlDataSections = null;
    private List<DeviceDataSection> m_deviceDataSections = null;
    private List<XcfControlDataSection> m_xcfControlDataSections = null;
    private List<XcfSystemDataSection> m_xcfSystemDataSections = null;
    private List<XcfPathDataSection> m_xcfPathDataSections = null;
    private List<XcfMemberDataSection> m_xcfMemberDataSections = null;
    private List<KernelControlDataSection> m_kernelControlDataSections = null;
    private List<CfConnectivityDataSection> m_cfConnectivityDataSections = null;
    private List<CfStorageDataSection> m_cfStorageDataSections = null;
    private List<CfStructureDataSection> m_cfStructureDataSections = null;
    private List<CfRequestDataSection> m_cfRequestDataSections = null;
    private List<CfProcessorUtilizationDataSection> m_cfProcessorUtilizationDataSections = null;
    private List<CfCacheDataSection> m_cfCacheDataSections = null;
    private List<CfRemoteFacilityDataSection> m_cfRemoteFacilityDataSections = null;
    private List<CfChannelPathDataSection> m_cfChannelPathDataSections = null;
    private List<CfStorageClassMemoryDataSection> m_cfStorageClassMemoryDataSections = null;
    private List<CacheControlSection> m_cacheControlSections = null;
    private List<CacheDeviceDataSection> m_cacheDeviceDataSections = null;
    private List<CacheDeviceDataExtensionSection> m_cacheDeviceDataExtensionSections = null;
    private List<CacheControlUnitStatusDataSection> m_cacheControlUnitStatusDataSections = null;
    private List<CacheRaidRankExtentPoolDataSection> m_cacheRaidRankExtentPoolDataSections = null;
    private List<HfsGlobalDataSection> m_hfsGlobalDataSections = null;
    private List<HfsGlobalBufferSection> m_hfsGlobalBufferSections = null;
    private List<HfsFileSystemSection> m_hfsFileSystemSections = null;
    private List<FcdGlobalDataSection> m_fcdGlobalDataSections = null;
    private List<FcdSwitchDataSection> m_fcdSwitchDataSections = null;
    private List<FcdPortDataSection> m_fcdPortDataSections = null;
    private List<FcdConnectorDataSection> m_fcdConnectorDataSections = null;
    private List<EssControlDataSection> m_essControlDataSections = null;
    private List<EssLinkStatisticsSection> m_essLinkStatisticsSections = null;
    private List<EssExtentPoolStatisticsSection> m_essExtentPoolStatisticsSections = null;
    private List<EssRankStatisticsSection> m_essRankStatisticsSections = null;
    private List<EssRankArrayDataSection> m_essRankArrayDataSections = null;
    private List<SynchronousIoLinkStatisticsSection> m_synchronousIoLinkStatisticsSections = null;
    private List<PcieFunctionDataSection> m_pcieFunctionDataSections = null;
    private List<PcieDmaDataSection> m_pcieDmaDataSections = null;
    private List<PcieHardwareAcceleratorDataSection> m_pcieHardwareAcceleratorDataSections = null;
    private List<PcieHardwareAcceleratorCompressionDataSection> m_pcieHardwareAcceleratorCompressionDataSections = null;
    private List<SynchronousIoLinkDataSection> m_synchronousIoLinkDataSections = null;
    private List<SynchronousIoRtdDataSection> m_synchronousIoRtdDataSections = null;
    private List<ScmConfigurationMeasurementSection> m_scmConfigurationMeasurementSections = null;
    private List<ScmDeviceInformationSection> m_scmDeviceInformationSections = null;
    private Header m_header = null;
    private ProductSection m_productSection = null;
    private CfLocalCouplingFacilityDataSection m_cfLocalCouplingFacilityDataSection;

    public Smf74Record(byte[] data) {
        super(data);
        if (this.recordType() != 74) {
            throw new IllegalArgumentException("Incorrect record type - record is record type " + Integer.toString(this.recordType()));
        }
    }

    public Smf74Record(SmfRecord record) {
        super(record);
        if (this.recordType() != 74) {
            throw new IllegalArgumentException("Incorrect record type - record is record type " + Integer.toString(this.recordType()));
        }
    }

    public static Smf74Record from(SmfRecord record) {
        return new Smf74Record(record);
    }

    public static Smf74Record from(byte[] data) {
        return new Smf74Record(data);
    }

    public Header header() {
        if (this.m_header == null) {
            Header tempHeader = new Header(this.data);
            this.m_header = Header.create(this.data, 0, Header.Field.smf74prs.offset() + tempHeader.smf74trn() * 8);
        }
        return this.m_header;
    }

    public ProductSection productSection() {
        if (this.m_productSection == null) {
            Triplet t = Triplets.ProductSection.getTriplet(this.header());
            this.m_productSection = buildProductSection.createSection(this.data, t.getOffset(), t.getLength());
        }
        return this.m_productSection;
    }

    public List<DeviceControlDataSection> deviceControlDataSections() {
        this.m_deviceControlDataSections = Util.sectionsFromTriplet(this.m_deviceControlDataSections, this.data, Triplets.DeviceControlDataSection.getTriplet(this.header()), buildDeviceControlDataSection);
        return this.m_deviceControlDataSections;
    }

    public List<DeviceDataSection> deviceDataSections() {
        this.m_deviceDataSections = Util.sectionsFromTriplet(this.m_deviceDataSections, this.data, Triplets.DeviceDataSection.getTriplet(this.header()), buildDeviceDataSection);
        return this.m_deviceDataSections;
    }

    public List<XcfControlDataSection> xcfControlDataSections() {
        this.m_xcfControlDataSections = Util.sectionsFromTriplet(this.m_xcfControlDataSections, this.data, Triplets.XcfControlDataSection.getTriplet(this.header()), buildXcfControlDataSection);
        return this.m_xcfControlDataSections;
    }

    public List<XcfSystemDataSection> xcfSystemDataSections() {
        this.m_xcfSystemDataSections = Util.sectionsFromTriplet(this.m_xcfSystemDataSections, this.data, Triplets.XcfSystemDataSection.getTriplet(this.header()), buildXcfSystemDataSection);
        return this.m_xcfSystemDataSections;
    }

    public List<XcfPathDataSection> xcfPathDataSections() {
        this.m_xcfPathDataSections = Util.sectionsFromTriplet(this.m_xcfPathDataSections, this.data, Triplets.XcfPathDataSection.getTriplet(this.header()), buildXcfPathDataSection);
        return this.m_xcfPathDataSections;
    }

    public List<XcfMemberDataSection> xcfMemberDataSections() {
        this.m_xcfMemberDataSections = Util.sectionsFromTriplet(this.m_xcfMemberDataSections, this.data, Triplets.XcfMemberDataSection.getTriplet(this.header()), buildXcfMemberDataSection);
        return this.m_xcfMemberDataSections;
    }

    public List<KernelControlDataSection> kernelControlDataSections() {
        this.m_kernelControlDataSections = Util.sectionsFromTriplet(this.m_kernelControlDataSections, this.data, Triplets.KernelControlDataSection.getTriplet(this.header()), buildKernelControlDataSection);
        return this.m_kernelControlDataSections;
    }

    public CfLocalCouplingFacilityDataSection cfLocalCouplingFacilityDataSection() {
        if (this.m_cfLocalCouplingFacilityDataSection == null) {
            Triplet t = Triplets.CfLocalCouplingFacilityDataSection.getTriplet(this.header());
            this.m_cfLocalCouplingFacilityDataSection = CfLocalCouplingFacilityDataSection.create(this.data, t.getOffset(), t.getLength(), this.productSection().smf74mfv(), this.productSection().smf74srl());
        }
        return this.m_cfLocalCouplingFacilityDataSection;
    }

    public List<CfConnectivityDataSection> cfConnectivityDataSections() {
        this.m_cfConnectivityDataSections = Util.sectionsFromTriplet(this.m_cfConnectivityDataSections, this.data, Triplets.CfConnectivityDataSection.getTriplet(this.header()), buildCfConnectivityDataSection);
        return this.m_cfConnectivityDataSections;
    }

    public List<CfStorageDataSection> cfStorageDataSections() {
        this.m_cfStorageDataSections = Util.sectionsFromTriplet(this.m_cfStorageDataSections, this.data, Triplets.CfStorageDataSection.getTriplet(this.header()), buildCfStorageDataSection);
        return this.m_cfStorageDataSections;
    }

    public List<CfStructureDataSection> cfStructureDataSections() {
        this.m_cfStructureDataSections = Util.sectionsFromTriplet(this.m_cfStructureDataSections, this.data, Triplets.CfStructureDataSection.getTriplet(this.header()), buildCfStructureDataSection);
        return this.m_cfStructureDataSections;
    }

    public List<CfRequestDataSection> cfRequestDataSections() {
        if (this.m_cfRequestDataSections != null) {
            return this.m_cfRequestDataSections;
        }
        Triplet t = Triplets.CfRequestDataSection.getTriplet(this.header());
        if (t.getCount() == 0) {
            return Collections.emptyList();
        }
        ArrayList<CfRequestDataSection> result = new ArrayList<CfRequestDataSection>(t.getCount());
        for (int i = 0; i < t.getCount(); ++i) {
            result.add(CfRequestDataSection.create(this.data, t.getOffset() + i * t.getLength(), t.getLength(), this.cfLocalCouplingFacilityDataSection().r744flvl()));
        }
        this.m_cfRequestDataSections = Collections.unmodifiableList(result);
        return this.m_cfRequestDataSections;
    }

    public List<CfProcessorUtilizationDataSection> cfProcessorUtilizationDataSections() {
        this.m_cfProcessorUtilizationDataSections = Util.sectionsFromTriplet(this.m_cfProcessorUtilizationDataSections, this.data, Triplets.CfProcessorUtilizationDataSection.getTriplet(this.header()), buildCfProcessorUtilizationDataSection);
        return this.m_cfProcessorUtilizationDataSections;
    }

    public List<CfCacheDataSection> cfCacheDataSections() {
        this.m_cfCacheDataSections = Util.sectionsFromTriplet(this.m_cfCacheDataSections, this.data, Triplets.CfCacheDataSection.getTriplet(this.header()), buildCfCacheDataSection);
        return this.m_cfCacheDataSections;
    }

    public List<CfRemoteFacilityDataSection> cfRemoteFacilityDataSections() {
        this.m_cfRemoteFacilityDataSections = Util.sectionsFromTriplet(this.m_cfRemoteFacilityDataSections, this.data, Triplets.CfRemoteFacilityDataSection.getTriplet(this.header()), buildCfRemoteFacilityDataSection);
        return this.m_cfRemoteFacilityDataSections;
    }

    public List<CfChannelPathDataSection> cfChannelPathDataSections() {
        this.m_cfChannelPathDataSections = Util.sectionsFromTriplet(this.m_cfChannelPathDataSections, this.data, Triplets.CfChannelPathDataSection.getTriplet(this.header()), buildCfChannelPathDataSection);
        return this.m_cfChannelPathDataSections;
    }

    public List<CfStorageClassMemoryDataSection> cfStorageClassMemoryDataSections() {
        this.m_cfStorageClassMemoryDataSections = Util.sectionsFromTriplet(this.m_cfStorageClassMemoryDataSections, this.data, Triplets.CfStorageClassMemoryDataSection.getTriplet(this.header()), buildCfStorageClassMemoryDataSection);
        return this.m_cfStorageClassMemoryDataSections;
    }

    public List<CacheControlSection> cacheControlSections() {
        this.m_cacheControlSections = Util.sectionsFromTriplet(this.m_cacheControlSections, this.data, Triplets.CacheControlSection.getTriplet(this.header()), buildCacheControlSection);
        return this.m_cacheControlSections;
    }

    public List<CacheDeviceDataSection> cacheDeviceDataSections() {
        this.m_cacheDeviceDataSections = Util.sectionsFromTriplet(this.m_cacheDeviceDataSections, this.data, Triplets.CacheDeviceDataSection.getTriplet(this.header()), buildCacheDeviceDataSection);
        return this.m_cacheDeviceDataSections;
    }

    public List<CacheDeviceDataExtensionSection> cacheDeviceDataExtensionSections() {
        this.m_cacheDeviceDataExtensionSections = Util.sectionsFromTriplet(this.m_cacheDeviceDataExtensionSections, this.data, Triplets.CacheDeviceDataExtensionSection.getTriplet(this.header()), buildCacheDeviceDataExtensionSection);
        return this.m_cacheDeviceDataExtensionSections;
    }

    public List<CacheControlUnitStatusDataSection> cacheControlUnitStatusDataSections() {
        this.m_cacheControlUnitStatusDataSections = Util.sectionsFromTriplet(this.m_cacheControlUnitStatusDataSections, this.data, Triplets.CacheControlUnitStatusDataSection.getTriplet(this.header()), buildCacheControlUnitStatusDataSection);
        return this.m_cacheControlUnitStatusDataSections;
    }

    public List<CacheRaidRankExtentPoolDataSection> cacheRaidRankExtentPoolDataSections() {
        this.m_cacheRaidRankExtentPoolDataSections = Util.sectionsFromTriplet(this.m_cacheRaidRankExtentPoolDataSections, this.data, Triplets.CacheRaidRankExtentPoolDataSection.getTriplet(this.header()), buildCacheRaidRankExtentPoolDataSection);
        return this.m_cacheRaidRankExtentPoolDataSections;
    }

    public List<HfsGlobalDataSection> hfsGlobalDataSections() {
        this.m_hfsGlobalDataSections = Util.sectionsFromTriplet(this.m_hfsGlobalDataSections, this.data, Triplets.HfsGlobalDataSection.getTriplet(this.header()), buildHfsGlobalDataSection);
        return this.m_hfsGlobalDataSections;
    }

    public List<HfsGlobalBufferSection> hfsGlobalBufferSections() {
        this.m_hfsGlobalBufferSections = Util.sectionsFromTriplet(this.m_hfsGlobalBufferSections, this.data, Triplets.HfsGlobalBufferSection.getTriplet(this.header()), buildHfsGlobalBufferSection);
        return this.m_hfsGlobalBufferSections;
    }

    public List<HfsFileSystemSection> hfsFileSystemSections() {
        this.m_hfsFileSystemSections = Util.sectionsFromTriplet(this.m_hfsFileSystemSections, this.data, Triplets.HfsFileSystemSection.getTriplet(this.header()), buildHfsFileSystemSection);
        return this.m_hfsFileSystemSections;
    }

    public List<FcdGlobalDataSection> fcdGlobalDataSections() {
        this.m_fcdGlobalDataSections = Util.sectionsFromTriplet(this.m_fcdGlobalDataSections, this.data, Triplets.FcdGlobalDataSection.getTriplet(this.header()), buildFcdGlobalDataSection);
        return this.m_fcdGlobalDataSections;
    }

    public List<FcdSwitchDataSection> fcdSwitchDataSections() {
        this.m_fcdSwitchDataSections = Util.sectionsFromTriplet(this.m_fcdSwitchDataSections, this.data, Triplets.FcdSwitchDataSection.getTriplet(this.header()), buildFcdSwitchDataSection);
        return this.m_fcdSwitchDataSections;
    }

    public List<FcdPortDataSection> fcdPortDataSections() {
        this.m_fcdPortDataSections = Util.sectionsFromTriplet(this.m_fcdPortDataSections, this.data, Triplets.FcdPortDataSection.getTriplet(this.header()), buildFcdPortDataSection);
        return this.m_fcdPortDataSections;
    }

    public List<FcdConnectorDataSection> fcdConnectorDataSections() {
        this.m_fcdConnectorDataSections = Util.sectionsFromTriplet(this.m_fcdConnectorDataSections, this.data, Triplets.FcdConnectorDataSection.getTriplet(this.header()), buildFcdConnectorDataSection);
        return this.m_fcdConnectorDataSections;
    }

    public List<EssControlDataSection> essControlDataSections() {
        this.m_essControlDataSections = Util.sectionsFromTriplet(this.m_essControlDataSections, this.data, Triplets.EssControlDataSection.getTriplet(this.header()), buildEssControlDataSection);
        return this.m_essControlDataSections;
    }

    public List<EssLinkStatisticsSection> essLinkStatisticsSections() {
        this.m_essLinkStatisticsSections = Util.sectionsFromTriplet(this.m_essLinkStatisticsSections, this.data, Triplets.EssLinkStatisticsSection.getTriplet(this.header()), buildEssLinkStatisticsSection);
        return this.m_essLinkStatisticsSections;
    }

    public List<EssExtentPoolStatisticsSection> essExtentPoolStatisticsSections() {
        this.m_essExtentPoolStatisticsSections = Util.sectionsFromTriplet(this.m_essExtentPoolStatisticsSections, this.data, Triplets.EssExtentPoolStatisticsSection.getTriplet(this.header()), buildEssExtentPoolStatisticsSection);
        return this.m_essExtentPoolStatisticsSections;
    }

    public List<EssRankStatisticsSection> essRankStatisticsSections() {
        this.m_essRankStatisticsSections = Util.sectionsFromTriplet(this.m_essRankStatisticsSections, this.data, Triplets.EssRankStatisticsSection.getTriplet(this.header()), buildEssRankStatisticsSection);
        return this.m_essRankStatisticsSections;
    }

    public List<EssRankArrayDataSection> essRankArrayDataSections() {
        this.m_essRankArrayDataSections = Util.sectionsFromTriplet(this.m_essRankArrayDataSections, this.data, Triplets.EssRankArrayDataSection.getTriplet(this.header()), buildEssRankArrayDataSection);
        return this.m_essRankArrayDataSections;
    }

    public List<SynchronousIoLinkStatisticsSection> synchronousIoLinkStatisticsSections() {
        this.m_synchronousIoLinkStatisticsSections = Util.sectionsFromTriplet(this.m_synchronousIoLinkStatisticsSections, this.data, Triplets.SynchronousIoLinkStatistics.getTriplet(this.header()), buildSynchronousIoLinkStatisticsSection);
        return this.m_synchronousIoLinkStatisticsSections;
    }

    public List<PcieFunctionDataSection> pcieFunctionDataSections() {
        this.m_pcieFunctionDataSections = Util.sectionsFromTriplet(this.m_pcieFunctionDataSections, this.data, Triplets.PcieFunctionDataSection.getTriplet(this.header()), buildPcieFunctionDataSection);
        return this.m_pcieFunctionDataSections;
    }

    public List<PcieDmaDataSection> pcieDmaDataSections() {
        this.m_pcieDmaDataSections = Util.sectionsFromTriplet(this.m_pcieDmaDataSections, this.data, Triplets.PcieDmaDataSection.getTriplet(this.header()), buildPcieDmaDataSection);
        return this.m_pcieDmaDataSections;
    }

    public List<PcieHardwareAcceleratorDataSection> pcieHardwareAcceleratorDataSections() {
        this.m_pcieHardwareAcceleratorDataSections = Util.sectionsFromTriplet(this.m_pcieHardwareAcceleratorDataSections, this.data, Triplets.PcieHardwareAcceleratorDataSection.getTriplet(this.header()), buildPcieHardwareAcceleratorDataSection);
        return this.m_pcieHardwareAcceleratorDataSections;
    }

    public List<PcieHardwareAcceleratorCompressionDataSection> pcieHardwareAcceleratorCompressionDataSections() {
        this.m_pcieHardwareAcceleratorCompressionDataSections = Util.sectionsFromTriplet(this.m_pcieHardwareAcceleratorCompressionDataSections, this.data, Triplets.PcieHardwareAcceleratorCompressionDataSection.getTriplet(this.header()), buildPcieHardwareAcceleratorCompressionDataSection);
        return this.m_pcieHardwareAcceleratorCompressionDataSections;
    }

    public List<SynchronousIoLinkDataSection> synchronousIoLinkDataSections() {
        this.m_synchronousIoLinkDataSections = Util.sectionsFromTriplet(this.m_synchronousIoLinkDataSections, this.data, Triplets.SynchronousIoLinkDataSection.getTriplet(this.header()), buildSynchronousIoLinkDataSection);
        return this.m_synchronousIoLinkDataSections;
    }

    public List<SynchronousIoRtdDataSection> synchronousIoRtdDataSection() {
        this.m_synchronousIoRtdDataSections = Util.sectionsFromTriplet(this.m_synchronousIoRtdDataSections, this.data, Triplets.SynchronousIoRtdDataSection.getTriplet(this.header()), buildSynchronousIoRtdDataSection);
        return this.m_synchronousIoRtdDataSections;
    }

    public List<ScmConfigurationMeasurementSection> scmConfigurationMeasurementSections() {
        this.m_scmConfigurationMeasurementSections = Util.sectionsFromTriplet(this.m_scmConfigurationMeasurementSections, this.data, Triplets.ScmConfigurationMeasurementSection.getTriplet(this.header()), buildScmConfigurationMeasurementSection);
        return this.m_scmConfigurationMeasurementSections;
    }

    public List<ScmDeviceInformationSection> scmDeviceInformationSections() {
        this.m_scmDeviceInformationSections = Util.sectionsFromTriplet(this.m_scmDeviceInformationSections, this.data, Triplets.ScmDeviceInformationSection.getTriplet(this.header()), buildScmDeviceInformationSection);
        return this.m_scmDeviceInformationSections;
    }

    private static enum Triplets {
        ProductSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf74prs(), header.smf74prl(), header.smf74prn());
            }
        }
        ,
        DeviceControlDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf74dcs(), header.smf74dcl(), header.smf74dcn());
            }
        }
        ,
        DeviceDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf74dds(), header.smf74ddl(), header.smf74ddn());
            }
        }
        ,
        XcfControlDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf742co(), header.smf742cl(), header.smf742cn());
            }
        }
        ,
        XcfSystemDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf742so(), header.smf742sl(), header.smf742sn());
            }
        }
        ,
        XcfPathDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf742po(), header.smf742pl(), header.smf742pn());
            }
        }
        ,
        XcfMemberDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf742mo(), header.smf742ml(), header.smf742mn());
            }
        }
        ,
        KernelControlDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf743po(), header.smf743pl(), header.smf743pn());
            }
        }
        ,
        CfLocalCouplingFacilityDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744fo(), header.smf744fl(), header.smf744fn());
            }
        }
        ,
        CfConnectivityDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744xo(), header.smf744xl(), header.smf744xn());
            }
        }
        ,
        CfStorageDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744go(), header.smf744gl(), header.smf744gn());
            }
        }
        ,
        CfStructureDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744qo(), header.smf744ql(), header.smf744qn());
            }
        }
        ,
        CfRequestDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744so(), header.smf744sl(), header.smf744sn());
            }
        }
        ,
        CfProcessorUtilizationDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744po(), header.smf744pl(), header.smf744pn());
            }
        }
        ,
        CfCacheDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744co(), header.smf744cl(), header.smf744cn());
            }
        }
        ,
        CfRemoteFacilityDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744ro(), header.smf744rl(), header.smf744rn());
            }
        }
        ,
        CfChannelPathDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744ho(), header.smf744hl(), header.smf744hn());
            }
        }
        ,
        CfStorageClassMemoryDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf744mo(), header.smf744ml(), header.smf744mn());
            }
        }
        ,
        CacheControlSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf745co(), header.smf745cl(), header.smf745cn());
            }
        }
        ,
        CacheDeviceDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf745do(), header.smf745dl(), header.smf745dn());
            }
        }
        ,
        CacheDeviceDataExtensionSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf745xo(), header.smf745xl(), header.smf745xn());
            }
        }
        ,
        CacheControlUnitStatusDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf745so(), header.smf745sl(), header.smf745sn());
            }
        }
        ,
        CacheRaidRankExtentPoolDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf7451o(), header.smf7451l(), header.smf7451n());
            }
        }
        ,
        HfsGlobalDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf746do(), header.smf746dl(), header.smf746dn());
            }
        }
        ,
        HfsGlobalBufferSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf746bo(), header.smf746bl(), header.smf746bn());
            }
        }
        ,
        HfsFileSystemSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf746fo(), header.smf746fl(), header.smf746fn());
            }
        }
        ,
        FcdGlobalDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf747go(), header.smf747gl(), header.smf747gn());
            }
        }
        ,
        FcdSwitchDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf747so(), header.smf747sl(), header.smf747sn());
            }
        }
        ,
        FcdPortDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf747po(), header.smf747pl(), header.smf747pn());
            }
        }
        ,
        FcdConnectorDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf747co(), header.smf747cl(), header.smf747cn());
            }
        }
        ,
        EssControlDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf748co(), header.smf748cl(), header.smf748cn());
            }
        }
        ,
        EssLinkStatisticsSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf748lo(), header.smf748ll(), header.smf748ln());
            }
        }
        ,
        EssExtentPoolStatisticsSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf748xo(), header.smf748xl(), header.smf748xn());
            }
        }
        ,
        EssRankStatisticsSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf748ro(), header.smf748rl(), header.smf748rn());
            }
        }
        ,
        EssRankArrayDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf748ao(), header.smf748al(), header.smf748an());
            }
        }
        ,
        SynchronousIoLinkStatistics{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf748so(), header.smf748sl(), header.smf748sn());
            }
        }
        ,
        PcieFunctionDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf749po(), header.smf749pl(), header.smf749pn());
            }
        }
        ,
        PcieDmaDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf749do(), header.smf749dl(), header.smf749dn());
            }
        }
        ,
        PcieHardwareAcceleratorDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf749fo(), header.smf749fl(), header.smf749fn());
            }
        }
        ,
        PcieHardwareAcceleratorCompressionDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf7491o(), header.smf7491l(), header.smf7491n());
            }
        }
        ,
        SynchronousIoLinkDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf749so(), header.smf749sl(), header.smf749sn());
            }
        }
        ,
        SynchronousIoRtdDataSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf749ro(), header.smf749rl(), header.smf749rn());
            }
        }
        ,
        ScmDeviceInformationSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf7410do(), header.smf7410dl(), header.smf7410dn());
            }
        }
        ,
        ScmConfigurationMeasurementSection{

            @Override
            Triplet getTriplet(Header header) {
                return new Triplet(header.smf7410co(), header.smf7410cl(), header.smf7410cn());
            }
        };


        abstract Triplet getTriplet(Header var1);
    }
}

