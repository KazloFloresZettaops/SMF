/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

public enum ProgramLanguage {
    NA,
    NOTDEDUCED,
    NOTDEFINED,
    ASSEMBLER,
    C,
    COBOL,
    LE,
    PLI,
    JAVA,
    NOT_DEFINED_TO_EASYSMF;


    public static ProgramLanguage deduced(int value) {
        switch (value) {
            case 0: {
                return NA;
            }
            case 1: {
                return NOTDEDUCED;
            }
            case 2: {
                return NOTDEFINED;
            }
            case 3: {
                return ASSEMBLER;
            }
            case 4: {
                return C;
            }
            case 5: {
                return COBOL;
            }
            case 6: {
                return LE;
            }
            case 7: {
                return PLI;
            }
            case 8: {
                return JAVA;
            }
        }
        return NOT_DEFINED_TO_EASYSMF;
    }

    public static ProgramLanguage value(int value) {
        switch (value) {
            case 0: {
                return NA;
            }
            case 1: {
                return NOTDEFINED;
            }
            case 2: {
                return ASSEMBLER;
            }
            case 3: {
                return C;
            }
            case 4: {
                return COBOL;
            }
            case 5: {
                return LE;
            }
            case 6: {
                return PLI;
            }
        }
        return NOT_DEFINED_TO_EASYSMF;
    }
}

