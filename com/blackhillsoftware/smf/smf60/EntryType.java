/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf60;

public enum EntryType {
    NonVsamDataset,
    GdgBase,
    Cluster,
    Dataset,
    VsamExtensionRecord,
    FreeSpace,
    AlternateIndex,
    ActiveGdsEntry,
    Index,
    GdgExtension,
    VVR,
    LibraryControlSystemLibraryRecord,
    MasterCatalog,
    NonVsamRecordHeader,
    OamNonVsamRecord,
    PageSpace,
    VvrSecondaryHeader,
    Path,
    TrueNameRecord,
    UserCatalog,
    Volume,
    LibraryControlSystemVolume,
    AliasRecord,
    Upgrade,
    VvrPrimaryHeader,
    NormalNonVsamRecord,
    Jes3Record,
    UnRecognized;


    public static EntryType fromInt(int i) {
        switch (i) {
            case 0: {
                return NormalNonVsamRecord;
            }
            case 1: {
                return Jes3Record;
            }
            case 193: {
                return NonVsamDataset;
            }
            case 194: {
                return GdgBase;
            }
            case 195: {
                return Cluster;
            }
            case 196: {
                return Dataset;
            }
            case 197: {
                return VsamExtensionRecord;
            }
            case 198: {
                return FreeSpace;
            }
            case 199: {
                return AlternateIndex;
            }
            case 200: {
                return ActiveGdsEntry;
            }
            case 201: {
                return Index;
            }
            case 209: {
                return GdgExtension;
            }
            case 210: {
                return VVR;
            }
            case 211: {
                return LibraryControlSystemLibraryRecord;
            }
            case 212: {
                return MasterCatalog;
            }
            case 213: {
                return NonVsamRecordHeader;
            }
            case 214: {
                return OamNonVsamRecord;
            }
            case 215: {
                return PageSpace;
            }
            case 216: {
                return VvrSecondaryHeader;
            }
            case 217: {
                return Path;
            }
            case 227: {
                return TrueNameRecord;
            }
            case 228: {
                return UserCatalog;
            }
            case 229: {
                return Volume;
            }
            case 230: {
                return LibraryControlSystemVolume;
            }
            case 231: {
                return AliasRecord;
            }
            case 232: {
                return Upgrade;
            }
            case 233: {
                return VvrPrimaryHeader;
            }
        }
        return UnRecognized;
    }
}

