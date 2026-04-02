/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.smf98.JobSize;

public class SizeRange {
    private JobSize size;
    private double high;
    private double low;

    SizeRange(JobSize size, double high, double low) {
        this.size = size;
        this.high = high;
        this.low = low;
    }

    public JobSize size() {
        return this.size;
    }

    public double high() {
        return this.high;
    }

    public double low() {
        return this.low;
    }
}

