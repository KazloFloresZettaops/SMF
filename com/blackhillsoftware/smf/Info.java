/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import com.blackhillsoftware.smf.SmfRecord;

public class Info {
    public static String getVersion() {
        SmfRecord object = new SmfRecord(new byte[0]);
        Package objPackage = object.getClass().getPackage();
        String name = objPackage.getSpecificationTitle();
        String version = objPackage.getSpecificationVersion();
        return String.format("Package name: %s%nPackage version: %s%n", name, version);
    }
}

