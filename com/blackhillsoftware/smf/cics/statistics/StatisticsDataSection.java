/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.cics.statistics.AsynchronousServiceGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.AtomserviceStatistics;
import com.blackhillsoftware.smf.cics.statistics.CapturespecResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.CfListStructureStatistics;
import com.blackhillsoftware.smf.cics.statistics.CfRequestStatistics;
import com.blackhillsoftware.smf.cics.statistics.CfServerStorageStatistics;
import com.blackhillsoftware.smf.cics.statistics.CfTableStatistics;
import com.blackhillsoftware.smf.cics.statistics.Db2GlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.Db2ResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.DbctlUnsolicitedStatistics;
import com.blackhillsoftware.smf.cics.statistics.DispatcherGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.DispatcherMvsTcbGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.DispatcherMvsTcbResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.DoctemplateResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.EnqueueManagerGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.EventBindingResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.EventProcessGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.EventProcessResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.EventbindingGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.FepiConnectionStatistics;
import com.blackhillsoftware.smf.cics.statistics.FepiPoolStatistics;
import com.blackhillsoftware.smf.cics.statistics.FepiTargetStatistics;
import com.blackhillsoftware.smf.cics.statistics.FileControlStatistics;
import com.blackhillsoftware.smf.cics.statistics.IpconnStatistics;
import com.blackhillsoftware.smf.cics.statistics.IscIrcModeStatistics;
import com.blackhillsoftware.smf.cics.statistics.IscIrcSystemStatistics;
import com.blackhillsoftware.smf.cics.statistics.IscLuitSntStatistics;
import com.blackhillsoftware.smf.cics.statistics.JvmServerStatistics;
import com.blackhillsoftware.smf.cics.statistics.LoaderGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.LoaderPrivateLibraryStatistics;
import com.blackhillsoftware.smf.cics.statistics.LoaderPrivateProgramStatistics;
import com.blackhillsoftware.smf.cics.statistics.LoaderPublicLibraryStatistics;
import com.blackhillsoftware.smf.cics.statistics.LoaderPublicProgramStatistics;
import com.blackhillsoftware.smf.cics.statistics.LogManagerGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.LogManagerJournalStatistics;
import com.blackhillsoftware.smf.cics.statistics.LogManagerLogstreamStatistics;
import com.blackhillsoftware.smf.cics.statistics.LsrPoolFileStatistics;
import com.blackhillsoftware.smf.cics.statistics.LsrPoolStatistics;
import com.blackhillsoftware.smf.cics.statistics.MonitoringGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.MqConnectionGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.MqMonitorStatistics;
import com.blackhillsoftware.smf.cics.statistics.NcListStructureStatistics;
import com.blackhillsoftware.smf.cics.statistics.NcStorageStatistics;
import com.blackhillsoftware.smf.cics.statistics.NodeJsAppStatistics;
import com.blackhillsoftware.smf.cics.statistics.PipelineStatistics;
import com.blackhillsoftware.smf.cics.statistics.PipelineWebserviceStatistics;
import com.blackhillsoftware.smf.cics.statistics.PrivateJvmProgramStatistics;
import com.blackhillsoftware.smf.cics.statistics.PrivateProgramdefStatistics;
import com.blackhillsoftware.smf.cics.statistics.ProgramManagerGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.PublicJvmProgramStatistics;
import com.blackhillsoftware.smf.cics.statistics.PublicProgramdefStatistics;
import com.blackhillsoftware.smf.cics.statistics.RecoveryManagerGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.ResLifeBundleStatistics;
import com.blackhillsoftware.smf.cics.statistics.SocketsGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.SocketsServiceStatistics;
import com.blackhillsoftware.smf.cics.statistics.StatisticsStatistics;
import com.blackhillsoftware.smf.cics.statistics.Stid;
import com.blackhillsoftware.smf.cics.statistics.StorageDomainSubpoolStatistics;
import com.blackhillsoftware.smf.cics.statistics.StorageManagerStatistics;
import com.blackhillsoftware.smf.cics.statistics.StorageTaskSubpoolStatistics;
import com.blackhillsoftware.smf.cics.statistics.SystemDumpGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.SystemDumpcodeStatistics;
import com.blackhillsoftware.smf.cics.statistics.TableManagerGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.TemporaryStorageStatistics;
import com.blackhillsoftware.smf.cics.statistics.TerminalAutoinstallStatistics;
import com.blackhillsoftware.smf.cics.statistics.TerminalStatistics;
import com.blackhillsoftware.smf.cics.statistics.TlsCipherStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransactionDumpGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransactionDumpcodeStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransactionManagerGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransactionManagerTclassStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransactionManagerTransactionStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransientDataGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.TransientDataQueueStatistics;
import com.blackhillsoftware.smf.cics.statistics.UserDomainGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.VtamGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.WebUrimapGlobalStatistics;
import com.blackhillsoftware.smf.cics.statistics.WebUrimapResourceStatistics;
import com.blackhillsoftware.smf.cics.statistics.XmlTransformStatistics;
import com.blackhillsoftware.smf.cics.statistics.XqListStructureStatistics;
import com.blackhillsoftware.smf.cics.statistics.XqQueueBufferPoolStatistics;
import com.blackhillsoftware.smf.cics.statistics.XqServerStorageStatistics;
import com.blackhillsoftware.smf.cics.statistics.cics420.MonitoringTransactionStatistics;
import com.blackhillsoftware.smf.internal.Util;

public class StatisticsDataSection
extends SmfData {
    protected StatisticsDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int stilen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public static int stilen(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, offset);
    }

    public int stid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public static int stid(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, offset + 2);
    }

    public String statisticsType() {
        return this.getClass().getSimpleName();
    }

    public String stidString() {
        return Stid.from(Util.ConvertUnsignedBinary2(this.data, 2)).toString();
    }

    public int stivers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    static int stivers(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary1(data, offset + 4);
    }

    public static StatisticsDataSection create(byte[] Data2, int offset, int length, int smfstrvn) {
        Stid statsType = Stid.from(StatisticsDataSection.stid(Data2, offset));
        StatisticsDataSection result = null;
        switch (statsType) {
            case STIXMG: {
                result = TransactionManagerGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIXMR: {
                result = TransactionManagerTransactionStatistics.create(Data2, offset, length);
                break;
            }
            case STIXMC: {
                result = TransactionManagerTclassStatistics.create(Data2, offset, length);
                break;
            }
            case STIFEPIP: {
                result = FepiPoolStatistics.create(Data2, offset, length);
                break;
            }
            case STIFEPIC: {
                result = FepiConnectionStatistics.create(Data2, offset, length);
                break;
            }
            case STIFEPIT: {
                result = FepiTargetStatistics.create(Data2, offset, length);
                break;
            }
            case STISMD: {
                result = StorageDomainSubpoolStatistics.create(Data2, offset, length);
                break;
            }
            case STISMT: {
                result = StorageTaskSubpoolStatistics.create(Data2, offset, length);
                break;
            }
            case STIVT: {
                result = VtamGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIPAUTO: {
                result = ProgramManagerGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIAUTO: {
                result = TerminalAutoinstallStatistics.create(Data2, offset, length);
                break;
            }
            case STILDR: {
                result = LoaderPublicProgramStatistics.create(Data2, offset, length);
                break;
            }
            case STIDBUSS: {
                result = DbctlUnsolicitedStatistics.create(Data2, offset, length);
                break;
            }
            case STISMDSA: {
                result = StorageManagerStatistics.create(Data2, offset, length);
                break;
            }
            case STILDG: {
                result = LoaderGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STILDB: {
                result = LoaderPublicLibraryStatistics.create(Data2, offset, length);
                break;
            }
            case STILDY: {
                result = LoaderPrivateLibraryStatistics.create(Data2, offset, length);
                break;
            }
            case STITCR: 
            case _82: {
                result = TerminalStatistics.create(Data2, offset, length);
                break;
            }
            case STILDP: {
                result = LoaderPrivateProgramStatistics.create(Data2, offset, length);
                break;
            }
            case STILSRR: {
                result = LsrPoolStatistics.create(Data2, offset, length);
                break;
            }
            case STILSRFR: 
            case _41: {
                result = LsrPoolFileStatistics.create(Data2, offset, length);
                break;
            }
            case STITDQR: {
                result = TransientDataQueueStatistics.create(Data2, offset, length);
                break;
            }
            case STITDQG: {
                result = TransientDataGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STITSQ: {
                result = TemporaryStorageStatistics.create(Data2, offset, length);
                break;
            }
            case STICONSR: 
            case _53: {
                result = IscIrcSystemStatistics.create(Data2, offset, length);
                break;
            }
            case STICONSS: {
                result = IscLuitSntStatistics.create(Data2, offset, length);
                break;
            }
            case STIUSG: {
                result = UserDomainGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case _60: {
                result = com.blackhillsoftware.smf.cics.statistics.cics420.DispatcherGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIDS: {
                if (smfstrvn >= 1680) {
                    result = DispatcherGlobalStatistics.create(Data2, offset, length);
                    break;
                }
                result = com.blackhillsoftware.smf.cics.statistics.cics510.DispatcherGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STITM: {
                result = TableManagerGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIDST: {
                result = DispatcherMvsTcbGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIDSR: {
                result = DispatcherMvsTcbResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIST: {
                result = StatisticsStatistics.create(Data2, offset, length);
                break;
            }
            case STIFCR: {
                result = FileControlStatistics.create(Data2, offset, length);
                break;
            }
            case STIMQG: {
                result = MqConnectionGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STICONMR: {
                result = IscIrcModeStatistics.create(Data2, offset, length);
                break;
            }
            case STIM: {
                result = MonitoringGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIMNR: {
                if (smfstrvn >= 1808) {
                    result = com.blackhillsoftware.smf.cics.statistics.MonitoringTransactionStatistics.create(Data2, offset, length);
                    break;
                }
                if (smfstrvn >= 1792) {
                    result = com.blackhillsoftware.smf.cics.statistics.cics530.MonitoringTransactionStatistics.create(Data2, offset, length);
                    break;
                }
                if (smfstrvn >= 1664) {
                    result = com.blackhillsoftware.smf.cics.statistics.cics510.MonitoringTransactionStatistics.create(Data2, offset, length);
                    break;
                }
                result = MonitoringTransactionStatistics.create(Data2, offset, length);
                break;
            }
            case STITDR: {
                result = TransactionDumpcodeStatistics.create(Data2, offset, length);
                break;
            }
            case STITDG: {
                result = TransactionDumpGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STISDR: {
                result = SystemDumpcodeStatistics.create(Data2, offset, length);
                break;
            }
            case STISDG: {
                result = SystemDumpGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STILGG: {
                result = LogManagerGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STILGR: {
                result = LogManagerJournalStatistics.create(Data2, offset, length);
                break;
            }
            case STILGS: {
                result = LogManagerLogstreamStatistics.create(Data2, offset, length);
                break;
            }
            case STINQG: {
                result = EnqueueManagerGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIRMG: {
                result = RecoveryManagerGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIRLR: {
                result = ResLifeBundleStatistics.create(Data2, offset, length);
                break;
            }
            case STIWBG: {
                result = WebUrimapGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STID2G: {
                result = Db2GlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STID2R: {
                result = Db2ResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIWBR: {
                result = WebUrimapResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIPIR: {
                result = PipelineStatistics.create(Data2, offset, length);
                break;
            }
            case STIPIW: {
                result = PipelineWebserviceStatistics.create(Data2, offset, length);
                break;
            }
            case STISOG: {
                result = SocketsGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STISOR: {
                result = SocketsServiceStatistics.create(Data2, offset, length);
                break;
            }
            case STIISR: {
                result = IpconnStatistics.create(Data2, offset, length);
                break;
            }
            case STIW2R: {
                result = AtomserviceStatistics.create(Data2, offset, length);
                break;
            }
            case STIDHD: {
                result = DoctemplateResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIMLR: {
                result = XmlTransformStatistics.create(Data2, offset, length);
                break;
            }
            case STISJS: {
                result = JvmServerStatistics.create(Data2, offset, length);
                break;
            }
            case STIPGR: {
                result = PublicJvmProgramStatistics.create(Data2, offset, length);
                break;
            }
            case STIPGD: {
                result = PublicProgramdefStatistics.create(Data2, offset, length);
                break;
            }
            case _121: {
                result = XqListStructureStatistics.create(Data2, offset, length);
                break;
            }
            case _122: {
                result = XqQueueBufferPoolStatistics.create(Data2, offset, length);
                break;
            }
            case _123: {
                result = XqServerStorageStatistics.create(Data2, offset, length);
                break;
            }
            case _124: {
                result = NcListStructureStatistics.create(Data2, offset, length);
                break;
            }
            case _125: {
                result = NcStorageStatistics.create(Data2, offset, length);
                break;
            }
            case _126: {
                result = CfListStructureStatistics.create(Data2, offset, length);
                break;
            }
            case _127: {
                result = CfTableStatistics.create(Data2, offset, length);
                break;
            }
            case _128: {
                result = CfRequestStatistics.create(Data2, offset, length);
                break;
            }
            case _129: {
                result = CfServerStorageStatistics.create(Data2, offset, length);
                break;
            }
            case STIECG: {
                result = EventbindingGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIECR: {
                result = EventBindingResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIEPG: {
                result = EventProcessGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STIECC: {
                result = CapturespecResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIEPR: {
                result = EventProcessResourceStatistics.create(Data2, offset, length);
                break;
            }
            case STIPGP: {
                result = PrivateJvmProgramStatistics.create(Data2, offset, length);
                break;
            }
            case STIPGE: {
                result = PrivateProgramdefStatistics.create(Data2, offset, length);
                break;
            }
            case STIMQR: {
                result = MqMonitorStatistics.create(Data2, offset, length);
                break;
            }
            case STIASG: {
                result = AsynchronousServiceGlobalStatistics.create(Data2, offset, length);
                break;
            }
            case STINDJ: {
                result = NodeJsAppStatistics.create(Data2, offset, length);
                break;
            }
            case STICIP: {
                result = TlsCipherStatistics.create(Data2, offset, length);
                break;
            }
            default: {
                result = new StatisticsDataSection(Data2, offset, length);
            }
        }
        return result;
    }

    static enum Field {
        stilen(0, 2),
        stid(2, 2),
        stivers(4, 1);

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

