/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

public enum FileType {
    DIRECTORY,
    CHARACTERSPECIAL,
    REGULARFILE,
    NAMEDPIPE,
    SYMBOLICLINK,
    BLOCKSPECIAL,
    SOCKET,
    UNKNOWN;


    static FileType fromValue(int value) {
        switch (value) {
            case 1: {
                return DIRECTORY;
            }
            case 2: {
                return CHARACTERSPECIAL;
            }
            case 3: {
                return REGULARFILE;
            }
            case 4: {
                return NAMEDPIPE;
            }
            case 5: {
                return SYMBOLICLINK;
            }
            case 6: {
                return BLOCKSPECIAL;
            }
            case 7: {
                return SOCKET;
            }
        }
        return UNKNOWN;
    }
}

