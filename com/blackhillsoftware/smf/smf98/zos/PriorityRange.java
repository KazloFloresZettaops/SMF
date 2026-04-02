/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.smf98.JobPriority;

public class PriorityRange {
    private JobPriority priority;
    private int high;
    private int low;

    PriorityRange(JobPriority priority, int high, int low) {
        this.priority = priority;
        this.high = high;
        this.low = low;
    }

    public JobPriority priority() {
        return this.priority;
    }

    public int high() {
        return this.high;
    }

    public int low() {
        return this.low;
    }
}

