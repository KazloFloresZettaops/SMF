/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.internal.SmfTimeUnit;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

class ToDuration {
    ToDuration() {
    }

    public static Duration from100thsOfSecond(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.HUNDREDTHS);
        return d;
    }

    public static Duration fromMilliSeconds(long x) {
        Duration d = Duration.ofMillis(x);
        return d;
    }

    public static Duration fromMinutes(long x) {
        Duration d = Duration.ofMinutes(x);
        return d;
    }

    public static Duration fromSeconds(double x) {
        Duration d = Duration.ofNanos((long)(x * 1.0E9));
        return d;
    }

    public static Duration from10MilliSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.HUNDREDTHS);
        return d;
    }

    public static Duration from16MilliSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.MILLISECONDS16);
        return d;
    }

    public static Duration from16MicroSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.MICROSECONDS16);
        return d;
    }

    public static Duration from128MicroSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.MICROSECONDS128);
        return d;
    }

    public static Duration from0_5MicroSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.MICROSECONDS0_5);
        return d;
    }

    public static Duration from2_5MicroSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.MICROSECONDS2_5);
        return d;
    }

    public static Duration from1024MicroSeconds(long x) {
        Duration d = Duration.of(x, SmfTimeUnit.MICROSECONDS1024);
        return d;
    }

    public static Duration fromMicroSeconds(long x) {
        Duration d = Duration.of(x, ChronoUnit.MICROS);
        return d;
    }

    public static Duration fromCpuTimer(long x) {
        Duration d = Duration.of(x / 4096L, ChronoUnit.MICROS);
        Duration dn = Duration.ofNanos(x % 4096L * 1000L / 4096L);
        d = d.plus(dn);
        return d;
    }

    public static Duration fromStckInterval(long x) {
        Duration d = Duration.of(x / 4096L, ChronoUnit.MICROS);
        Duration dn = Duration.ofNanos(x % 4096L * 1000L / 4096L);
        d = d.plus(dn);
        return d;
    }
}

