/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.ibm.jzos.ZFile
 */
package com.blackhillsoftware.util;

import com.ibm.jzos.ZFile;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class DD {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static List<String> readAllLines(String dd) throws IOException {
        ArrayList<String> lines = new ArrayList<String>();
        try (ZFile input = null;){
            String line;
            input = new ZFile(dd, "rt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(input.getInputStream()));
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }
}

