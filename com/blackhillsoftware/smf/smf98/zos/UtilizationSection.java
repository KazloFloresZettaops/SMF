/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class UtilizationSection
extends SmfData {
    private UtilizationSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long cpusUnparkedCp() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long cpusUnparkedZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long cpusUnparkedZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long cpusUnparkedZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long avgNumUnparkedVlsCp() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long avgNumUnparkedVlsZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long avgNumUnparkedVlsZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long avgNumUnparkedVlsZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long avgCpuBusyCp() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long avgCpuBusyZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long avgCpuBusyZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long avgCpuBusyZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long avgCpuBusyVhCp() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long avgCpuBusyVhZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long avgCpuBusyVhZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long avgCpuBusyVhZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long avgCpuBusyVmCp() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long avgCpuBusyVmZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long avgCpuBusyVmZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long avgCpuBusyVmZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long avgCpuBusyVlCp() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long avgCpuBusyVlZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long avgCpuBusyVlZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long avgCpuBusyVlZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long avgCoreBusyCp() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long avgCoreBusyZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long avgCoreBusyZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long avgCoreBusyZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long avgCoreBusyVhCp() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long avgCoreBusyVhZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long avgCoreBusyVhZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long avgCoreBusyVhZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long avgCoreBusyVmCp() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long avgCoreBusyVmZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long avgCoreBusyVmZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long avgCoreBusyVmZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long avgCoreBusyVlCp() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long avgCoreBusyVlZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long avgCoreBusyVlZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long avgCoreBusyVlZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public Duration avgMttwTimeTod() {
        return Util.Binary8StckInterval(this.data, 120);
    }

    public double avgMttwTimeTodSeconds() {
        return Util.ToSeconds(this.avgMttwTimeTod());
    }

    public long avgMttwTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 120);
    }

    public Duration avgMttwCpTimeTod() {
        return Util.Binary8StckInterval(this.data, 120);
    }

    public double avgMttwCpTimeTodSeconds() {
        return Util.ToSeconds(this.avgMttwCpTimeTod());
    }

    public long avgMttwCpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 120);
    }

    public Duration avgMttwZcbpTimeTod() {
        return Util.Binary8StckInterval(this.data, 128);
    }

    public double avgMttwZcbpTimeTodSeconds() {
        return Util.ToSeconds(this.avgMttwZcbpTimeTod());
    }

    public long avgMttwZcbpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 128);
    }

    public Duration avgMttwZaapTimeTod() {
        return Util.Binary8StckInterval(this.data, 128);
    }

    public double avgMttwZaapTimeTodSeconds() {
        return Util.ToSeconds(this.avgMttwZaapTimeTod());
    }

    public long avgMttwZaapTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 128);
    }

    public Duration avgMttwZiipTimeTod() {
        return Util.Binary8StckInterval(this.data, 136);
    }

    public double avgMttwZiipTimeTodSeconds() {
        return Util.ToSeconds(this.avgMttwZiipTimeTod());
    }

    public long avgMttwZiipTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 136);
    }

    public long avgTasksPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long avgTasksPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long avgTasksPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long avgTasksPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long avgTasksPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long avgSrbsPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long avgSrbsPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long avgSrbsPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long avgSrbsPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long avgSrbsPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long avgHelpsPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long avgHelpsPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long avgHelpsPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long avgHelpsPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long avgHelpsPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long sigNumCpus() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long sigNumCpusCp() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long sigNumCpusZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long sigNumCpusZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long sigNumCpusZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public Duration sigAvgMttwTimeTod() {
        return Util.Binary8StckInterval(this.data, 192);
    }

    public double sigAvgMttwTimeTodSeconds() {
        return Util.ToSeconds(this.sigAvgMttwTimeTod());
    }

    public long sigAvgMttwTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 192);
    }

    public Duration sigAvgMttwCpTimeTod() {
        return Util.Binary8StckInterval(this.data, 192);
    }

    public double sigAvgMttwCpTimeTodSeconds() {
        return Util.ToSeconds(this.sigAvgMttwCpTimeTod());
    }

    public long sigAvgMttwCpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 192);
    }

    public Duration sigAvgMttwZcbpTimeTod() {
        return Util.Binary8StckInterval(this.data, 200);
    }

    public double sigAvgMttwZcbpTimeTodSeconds() {
        return Util.ToSeconds(this.sigAvgMttwZcbpTimeTod());
    }

    public long sigAvgMttwZcbpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 200);
    }

    public Duration sigAvgMttwZaapTimeTod() {
        return Util.Binary8StckInterval(this.data, 200);
    }

    public double sigAvgMttwZaapTimeTodSeconds() {
        return Util.ToSeconds(this.sigAvgMttwZaapTimeTod());
    }

    public long sigAvgMttwZaapTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 200);
    }

    public Duration sigAvgMttwZiipTimeTod() {
        return Util.Binary8StckInterval(this.data, 208);
    }

    public double sigAvgMttwZiipTimeTodSeconds() {
        return Util.ToSeconds(this.sigAvgMttwZiipTimeTod());
    }

    public long sigAvgMttwZiipTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 208);
    }

    public long sigAvgTasksPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long sigAvgTasksPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long sigAvgTasksPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long sigAvgTasksPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long sigAvgTasksPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long sigAvgSrbsPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long sigAvgSrbsPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long sigAvgSrbsPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long sigAvgSrbsPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long sigAvgSrbsPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long sigAvgHelpsPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long sigAvgHelpsPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long sigAvgHelpsPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long sigAvgHelpsPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long sigAvgHelpsPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long sigAvgCpuBusy() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long sigAvgCpuBusyCp() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long sigAvgCpuBusyZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long sigAvgCpuBusyZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long sigAvgCpuBusyZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 260);
    }

    public long sigAvgFDispsPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 264);
    }

    public long sigAvgFDispsPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 264);
    }

    public long sigAvgFDispsPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public long sigAvgFDispsPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public long sigAvgFDispsPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public int sigTopCpu() {
        return Util.ConvertUnsignedBinary2(this.data, 276);
    }

    public int sigTopCpuCp() {
        return Util.ConvertUnsignedBinary2(this.data, 276);
    }

    public int sigTopCpuZcbp() {
        return Util.ConvertUnsignedBinary2(this.data, 278);
    }

    public int sigTopCpuZaap() {
        return Util.ConvertUnsignedBinary2(this.data, 278);
    }

    public int sigTopCpuZiip() {
        return Util.ConvertUnsignedBinary2(this.data, 280);
    }

    public int sig2ndCpu() {
        return Util.ConvertUnsignedBinary2(this.data, 282);
    }

    public int sig2ndCpuCp() {
        return Util.ConvertUnsignedBinary2(this.data, 282);
    }

    public int sig2ndCpuZcbp() {
        return Util.ConvertUnsignedBinary2(this.data, 284);
    }

    public int sig2ndCpuZaap() {
        return Util.ConvertUnsignedBinary2(this.data, 284);
    }

    public int sig2ndCpuZiip() {
        return Util.ConvertUnsignedBinary2(this.data, 286);
    }

    public Duration sigTop2MttwTimeTod() {
        return Util.Binary8StckInterval(this.data, 288);
    }

    public double sigTop2MttwTimeTodSeconds() {
        return Util.ToSeconds(this.sigTop2MttwTimeTod());
    }

    public long sigTop2MttwTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 288);
    }

    public Duration sigTop2MttwCpTimeTod() {
        return Util.Binary8StckInterval(this.data, 288);
    }

    public double sigTop2MttwCpTimeTodSeconds() {
        return Util.ToSeconds(this.sigTop2MttwCpTimeTod());
    }

    public long sigTop2MttwCpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 288);
    }

    public Duration sigTop2MttwZcbpTimeTod() {
        return Util.Binary8StckInterval(this.data, 296);
    }

    public double sigTop2MttwZcbpTimeTodSeconds() {
        return Util.ToSeconds(this.sigTop2MttwZcbpTimeTod());
    }

    public long sigTop2MttwZcbpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 296);
    }

    public Duration sigTop2MttwZaapTimeTod() {
        return Util.Binary8StckInterval(this.data, 296);
    }

    public double sigTop2MttwZaapTimeTodSeconds() {
        return Util.ToSeconds(this.sigTop2MttwZaapTimeTod());
    }

    public long sigTop2MttwZaapTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 296);
    }

    public Duration sigTop2MttwZiipTimeTod() {
        return Util.Binary8StckInterval(this.data, 304);
    }

    public double sigTop2MttwZiipTimeTodSeconds() {
        return Util.ToSeconds(this.sigTop2MttwZiipTimeTod());
    }

    public long sigTop2MttwZiipTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 304);
    }

    public long avgFDispsPerWakeUp() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long avgFDispsPerWakeUpCp() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long avgFDispsPerWakeUpZcbp() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long avgFDispsPerWakeUpZaap() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long avgFDispsPerWakeUpZiip() {
        return Util.ConvertUnsignedBinary4(this.data, 320);
    }

    public static UtilizationSection create(byte[] Data2, int offset, int length) {
        return new UtilizationSection(Data2, offset, length);
    }

    static enum Field {
        cpusUnparkedCp(0, 4),
        cpusUnparkedZcbp(4, 4),
        cpusUnparkedZaap(4, 4),
        cpusUnparkedZiip(8, 4),
        avgNumUnparkedVlsCp(12, 4),
        avgNumUnparkedVlsZcbp(16, 4),
        avgNumUnparkedVlsZaap(16, 4),
        avgNumUnparkedVlsZiip(20, 4),
        avgCpuBusyCp(24, 4),
        avgCpuBusyZcbp(28, 4),
        avgCpuBusyZaap(28, 4),
        avgCpuBusyZiip(32, 4),
        avgCpuBusyVhCp(36, 4),
        avgCpuBusyVhZcbp(40, 4),
        avgCpuBusyVhZaap(40, 4),
        avgCpuBusyVhZiip(44, 4),
        avgCpuBusyVmCp(48, 4),
        avgCpuBusyVmZcbp(52, 4),
        avgCpuBusyVmZaap(52, 4),
        avgCpuBusyVmZiip(56, 4),
        avgCpuBusyVlCp(60, 4),
        avgCpuBusyVlZcbp(64, 4),
        avgCpuBusyVlZaap(64, 4),
        avgCpuBusyVlZiip(68, 4),
        avgCoreBusyCp(72, 4),
        avgCoreBusyZcbp(76, 4),
        avgCoreBusyZaap(76, 4),
        avgCoreBusyZiip(80, 4),
        avgCoreBusyVhCp(84, 4),
        avgCoreBusyVhZcbp(88, 4),
        avgCoreBusyVhZaap(88, 4),
        avgCoreBusyVhZiip(92, 4),
        avgCoreBusyVmCp(96, 4),
        avgCoreBusyVmZcbp(100, 4),
        avgCoreBusyVmZaap(100, 4),
        avgCoreBusyVmZiip(104, 4),
        avgCoreBusyVlCp(108, 4),
        avgCoreBusyVlZcbp(112, 4),
        avgCoreBusyVlZaap(112, 4),
        avgCoreBusyVlZiip(116, 4),
        avgMttwTimeTod(120, 8),
        avgMttwCpTimeTod(120, 8),
        avgMttwZcbpTimeTod(128, 8),
        avgMttwZaapTimeTod(128, 8),
        avgMttwZiipTimeTod(136, 8),
        avgTasksPerWakeUp(144, 4),
        avgTasksPerWakeUpCp(144, 4),
        avgTasksPerWakeUpZcbp(148, 4),
        avgTasksPerWakeUpZaap(148, 4),
        avgTasksPerWakeUpZiip(152, 4),
        avgSrbsPerWakeUp(156, 4),
        avgSrbsPerWakeUpCp(156, 4),
        avgSrbsPerWakeUpZcbp(160, 4),
        avgSrbsPerWakeUpZaap(160, 4),
        avgSrbsPerWakeUpZiip(164, 4),
        avgHelpsPerWakeUp(168, 4),
        avgHelpsPerWakeUpCp(168, 4),
        avgHelpsPerWakeUpZcbp(172, 4),
        avgHelpsPerWakeUpZaap(172, 4),
        avgHelpsPerWakeUpZiip(176, 4),
        sigNumCpus(180, 4),
        sigNumCpusCp(180, 4),
        sigNumCpusZcbp(184, 4),
        sigNumCpusZaap(184, 4),
        sigNumCpusZiip(188, 4),
        sigAvgMttwTimeTod(192, 8),
        sigAvgMttwCpTimeTod(192, 8),
        sigAvgMttwZcbpTimeTod(200, 8),
        sigAvgMttwZaapTimeTod(200, 8),
        sigAvgMttwZiipTimeTod(208, 8),
        sigAvgTasksPerWakeUp(216, 4),
        sigAvgTasksPerWakeUpCp(216, 4),
        sigAvgTasksPerWakeUpZcbp(220, 4),
        sigAvgTasksPerWakeUpZaap(220, 4),
        sigAvgTasksPerWakeUpZiip(224, 4),
        sigAvgSrbsPerWakeUp(228, 4),
        sigAvgSrbsPerWakeUpCp(228, 4),
        sigAvgSrbsPerWakeUpZcbp(232, 4),
        sigAvgSrbsPerWakeUpZaap(232, 4),
        sigAvgSrbsPerWakeUpZiip(236, 4),
        sigAvgHelpsPerWakeUp(240, 4),
        sigAvgHelpsPerWakeUpCp(240, 4),
        sigAvgHelpsPerWakeUpZcbp(244, 4),
        sigAvgHelpsPerWakeUpZaap(244, 4),
        sigAvgHelpsPerWakeUpZiip(248, 4),
        sigAvgCpuBusy(252, 4),
        sigAvgCpuBusyCp(252, 4),
        sigAvgCpuBusyZcbp(256, 4),
        sigAvgCpuBusyZaap(256, 4),
        sigAvgCpuBusyZiip(260, 4),
        sigAvgFDispsPerWakeUp(264, 4),
        sigAvgFDispsPerWakeUpCp(264, 4),
        sigAvgFDispsPerWakeUpZcbp(268, 4),
        sigAvgFDispsPerWakeUpZaap(268, 4),
        sigAvgFDispsPerWakeUpZiip(272, 4),
        sigTopCpu(276, 2),
        sigTopCpuCp(276, 2),
        sigTopCpuZcbp(278, 2),
        sigTopCpuZaap(278, 2),
        sigTopCpuZiip(280, 2),
        sig2ndCpu(282, 2),
        sig2ndCpuCp(282, 2),
        sig2ndCpuZcbp(284, 2),
        sig2ndCpuZaap(284, 2),
        sig2ndCpuZiip(286, 2),
        sigTop2MttwTimeTod(288, 8),
        sigTop2MttwCpTimeTod(288, 8),
        sigTop2MttwZcbpTimeTod(296, 8),
        sigTop2MttwZaapTimeTod(296, 8),
        sigTop2MttwZiipTimeTod(304, 8),
        avgFDispsPerWakeUp(312, 4),
        avgFDispsPerWakeUpCp(312, 4),
        avgFDispsPerWakeUpZcbp(316, 4),
        avgFDispsPerWakeUpZaap(316, 4),
        avgFDispsPerWakeUpZiip(320, 4);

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

