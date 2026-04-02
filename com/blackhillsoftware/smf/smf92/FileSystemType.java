/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

public enum FileSystemType {
    MVSLOCAL,
    REMOTE,
    PIPE,
    SOCKET,
    XPFS,
    CHARACTERSPECIAL,
    UNKNOWN;


    static FileSystemType fromValue(long value) {
        switch ((int)value) {
            case 1: {
                return MVSLOCAL;
            }
            case 2: {
                return REMOTE;
            }
            case 3: {
                return PIPE;
            }
            case 4: {
                return SOCKET;
            }
            case 5: {
                return XPFS;
            }
            case 6: {
                return CHARACTERSPECIAL;
            }
        }
        return UNKNOWN;
    }
}

