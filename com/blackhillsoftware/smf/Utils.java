/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Utils {
    public static double divideDurations(Duration d1, Duration d2) {
        double d1d = (double)d1.get(ChronoUnit.SECONDS) + (double)d1.get(ChronoUnit.NANOS) / 1.0E9;
        double d2d = (double)d2.get(ChronoUnit.SECONDS) + (double)d2.get(ChronoUnit.NANOS) / 1.0E9;
        return d1d / d2d;
    }

    public static double ToSeconds(Duration d) {
        double nanos = d.toNanos();
        return nanos / 1.0E9;
    }

    public static <T> T oneOrNull(List<T> list) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List contains more than one item (" + list.size() + " items).");
    }
}

