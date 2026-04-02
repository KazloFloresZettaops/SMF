/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.NotAvailableException;
import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.smf42.Header;
import com.blackhillsoftware.smf.smf42.ProductSection;
import com.blackhillsoftware.smf.smf42.Subtype10Header;
import com.blackhillsoftware.smf.smf42.Subtype11Header;
import com.blackhillsoftware.smf.smf42.Subtype15Header;
import com.blackhillsoftware.smf.smf42.Subtype16Header;
import com.blackhillsoftware.smf.smf42.Subtype17Header;
import com.blackhillsoftware.smf.smf42.Subtype18Header;
import com.blackhillsoftware.smf.smf42.Subtype19Header;
import com.blackhillsoftware.smf.smf42.Subtype1Header;
import com.blackhillsoftware.smf.smf42.Subtype20Header;
import com.blackhillsoftware.smf.smf42.Subtype21Header;
import com.blackhillsoftware.smf.smf42.Subtype22Header;
import com.blackhillsoftware.smf.smf42.Subtype23Header;
import com.blackhillsoftware.smf.smf42.Subtype24Header;
import com.blackhillsoftware.smf.smf42.Subtype25Header;
import com.blackhillsoftware.smf.smf42.Subtype27Header;
import com.blackhillsoftware.smf.smf42.Subtype2Header;
import com.blackhillsoftware.smf.smf42.Subtype3Header;
import com.blackhillsoftware.smf.smf42.Subtype4Header;
import com.blackhillsoftware.smf.smf42.Subtype5Header;
import com.blackhillsoftware.smf.smf42.Subtype6Header;
import com.blackhillsoftware.smf.smf42.Subtype9Header;
import java.util.function.Supplier;

public class Smf42Record
extends SmfRecord {
    private Header m_header = null;
    private ProductSection m_productSection = null;
    private Subtype1Header m1_header = null;
    private Subtype2Header m2_header = null;
    private Subtype3Header m3_header = null;
    private Subtype4Header m4_header = null;
    private Subtype5Header m5_header = null;
    private Subtype6Header m6_header = null;
    private Subtype9Header m9_header = null;
    private Subtype10Header m10_header = null;
    private Subtype11Header m11_header = null;
    private Subtype15Header m15_header = null;
    private Subtype16Header m16_header = null;
    private Subtype17Header m17_header = null;
    private Subtype18Header m18_header = null;
    private Subtype19Header m19_header = null;
    private Subtype20Header m20_header = null;
    private Subtype21Header m21_header = null;
    private Subtype22Header m22_header = null;
    private Subtype23Header m23_header = null;
    private Subtype24Header m24_header = null;
    private Subtype25Header m25_header = null;
    private Subtype27Header m27_header = null;

    public Smf42Record(byte[] data) {
        super(data);
        if (this.recordType() != 42) {
            throw new IllegalArgumentException("Incorrect record type - record is record type " + Integer.toString(this.recordType()));
        }
    }

    public Smf42Record(SmfRecord record) {
        super(record);
        if (this.recordType() != 42) {
            throw new IllegalArgumentException("Incorrect record type - record is record type " + Integer.toString(this.recordType()));
        }
    }

    public static Smf42Record from(SmfRecord record) {
        return new Smf42Record(record);
    }

    public static Smf42Record from(byte[] data) {
        return new Smf42Record(data);
    }

    public Header header() {
        if (this.m_header == null) {
            this.m_header = Header.create(this.data, 0, 36);
        }
        return this.m_header;
    }

    public ProductSection productSection() {
        if (this.m_productSection == null) {
            this.m_productSection = ProductSection.create(this.data, this.header().smf42ops(), this.header().smf42lps());
        }
        return this.m_productSection;
    }

    protected <T> T createHeader(T arg, int subtype, Supplier<T> supplier) {
        if (arg != null) {
            return arg;
        }
        if (this.header().smf42sty() != subtype) {
            throw new NotAvailableException("This method is only supported when subtype == " + Integer.toString(subtype));
        }
        return supplier.get();
    }

    public Subtype1Header subtype1Header() {
        this.m1_header = this.createHeader(this.m1_header, 1, () -> Subtype1Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m1_header;
    }

    public Subtype2Header subtype2Header() {
        this.m2_header = this.createHeader(this.m2_header, 2, () -> Subtype2Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m2_header;
    }

    public Subtype3Header subtype3Header() {
        this.m3_header = this.createHeader(this.m3_header, 3, () -> Subtype3Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m3_header;
    }

    public Subtype4Header subtype4Header() {
        this.m4_header = this.createHeader(this.m4_header, 4, () -> Subtype4Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m4_header;
    }

    public Subtype5Header subtype5Header() {
        this.m5_header = this.createHeader(this.m5_header, 5, () -> Subtype5Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m5_header;
    }

    public Subtype6Header subtype6Header() {
        this.m6_header = this.createHeader(this.m6_header, 6, () -> Subtype6Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m6_header;
    }

    public Subtype9Header subtype9Header() {
        this.m9_header = this.createHeader(this.m9_header, 9, () -> Subtype9Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m9_header;
    }

    public Subtype10Header subtype10Header() {
        this.m10_header = this.createHeader(this.m10_header, 10, () -> Subtype10Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m10_header;
    }

    public Subtype11Header subtype11Header() {
        this.m11_header = this.createHeader(this.m11_header, 11, () -> Subtype11Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m11_header;
    }

    public Subtype15Header subtype15Header() {
        this.m15_header = this.createHeader(this.m15_header, 15, () -> Subtype15Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m15_header;
    }

    public Subtype16Header subtype16Header() {
        this.m16_header = this.createHeader(this.m16_header, 16, () -> Subtype16Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m16_header;
    }

    public Subtype17Header subtype17Header() {
        this.m17_header = this.createHeader(this.m17_header, 17, () -> Subtype17Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m17_header;
    }

    public Subtype18Header subtype18Header() {
        this.m18_header = this.createHeader(this.m18_header, 18, () -> Subtype18Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m18_header;
    }

    public Subtype19Header subtype19Header() {
        this.m19_header = this.createHeader(this.m19_header, 19, () -> Subtype19Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m19_header;
    }

    public Subtype20Header subtype20Header() {
        this.m20_header = this.createHeader(this.m20_header, 20, () -> Subtype20Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m20_header;
    }

    public Subtype21Header subtype21Header() {
        this.m21_header = this.createHeader(this.m21_header, 21, () -> Subtype21Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m21_header;
    }

    public Subtype22Header subtype22Header() {
        this.m22_header = this.createHeader(this.m22_header, 22, () -> Subtype22Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m22_header;
    }

    public Subtype23Header subtype23Header() {
        this.m23_header = this.createHeader(this.m23_header, 23, () -> Subtype23Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m23_header;
    }

    public Subtype24Header subtype24Header() {
        this.m24_header = this.createHeader(this.m24_header, 24, () -> Subtype24Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m24_header;
    }

    public Subtype25Header subtype25Header() {
        this.m25_header = this.createHeader(this.m25_header, 25, () -> Subtype25Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m25_header;
    }

    public Subtype27Header subtype27Header() {
        this.m27_header = this.createHeader(this.m27_header, 27, () -> Subtype27Header.create(this.data, 36, this.header().smf42ops() - 36));
        return this.m27_header;
    }
}

