/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

public enum FileSystemEventType {
    LOGFILERECOVERY,
    SUCCESSFULGROW,
    FAILEDGROW,
    DATASETMOVED,
    SYSPLEXTAKEOVER,
    DISABLEDDUEZFSASSERTION,
    DISABLEDDUEIOERROR,
    ONLINESALVAGERESULTS,
    SHRUNK,
    SALVAGEREPAIRPHASE1COMPLETE,
    SALVAGEREPAIRPHASE2COMPLETE,
    ENCRYPTIONRESULTS,
    DECRYPTIONRESULTS,
    COMPRESSIONRESULTS,
    DECOMPRESSIONRESULTS,
    UNKNOWN;


    static FileSystemEventType fromValue(int value) {
        switch (value) {
            case 1: {
                return LOGFILERECOVERY;
            }
            case 2: {
                return SUCCESSFULGROW;
            }
            case 3: {
                return FAILEDGROW;
            }
            case 4: {
                return DATASETMOVED;
            }
            case 5: {
                return SYSPLEXTAKEOVER;
            }
            case 6: {
                return DISABLEDDUEZFSASSERTION;
            }
            case 7: {
                return DISABLEDDUEIOERROR;
            }
            case 8: {
                return ONLINESALVAGERESULTS;
            }
            case 9: {
                return SHRUNK;
            }
            case 10: {
                return SALVAGEREPAIRPHASE1COMPLETE;
            }
            case 11: {
                return SALVAGEREPAIRPHASE2COMPLETE;
            }
            case 12: {
                return ENCRYPTIONRESULTS;
            }
            case 13: {
                return DECRYPTIONRESULTS;
            }
            case 14: {
                return COMPRESSIONRESULTS;
            }
            case 15: {
                return DECOMPRESSIONRESULTS;
            }
        }
        return UNKNOWN;
    }
}

