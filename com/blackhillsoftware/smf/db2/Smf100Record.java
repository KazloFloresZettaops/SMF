/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2;

import com.blackhillsoftware.smf.NotAvailableException;
import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.db2.section.Q3st;
import com.blackhillsoftware.smf.db2.section.Q8st;
import com.blackhillsoftware.smf.db2.section.Q9st;
import com.blackhillsoftware.smf.db2.section.Qbgb;
import com.blackhillsoftware.smf.db2.section.Qbgl;
import com.blackhillsoftware.smf.db2.section.Qbsp;
import com.blackhillsoftware.smf.db2.section.Qbst;
import com.blackhillsoftware.smf.db2.section.Qdbp;
import com.blackhillsoftware.smf.db2.section.Qdst;
import com.blackhillsoftware.smf.db2.section.Qise;
import com.blackhillsoftware.smf.db2.section.Qisj;
import com.blackhillsoftware.smf.db2.section.Qist;
import com.blackhillsoftware.smf.db2.section.Qjst;
import com.blackhillsoftware.smf.db2.section.Qles;
import com.blackhillsoftware.smf.db2.section.Qlst;
import com.blackhillsoftware.smf.db2.section.Qsst;
import com.blackhillsoftware.smf.db2.section.Qtgs;
import com.blackhillsoftware.smf.db2.section.Qtst;
import com.blackhillsoftware.smf.db2.section.Qtxa;
import com.blackhillsoftware.smf.db2.section.Qvas;
import com.blackhillsoftware.smf.db2.section.Qvls;
import com.blackhillsoftware.smf.db2.section.Qw0225;
import com.blackhillsoftware.smf.db2.section.Qw02252;
import com.blackhillsoftware.smf.db2.section.Qw02253;
import com.blackhillsoftware.smf.db2.section.Qw02254;
import com.blackhillsoftware.smf.db2.section.Qw02255;
import com.blackhillsoftware.smf.db2.section.Qw02256;
import com.blackhillsoftware.smf.db2.section.Qw02257;
import com.blackhillsoftware.smf.db2.section.Qwos;
import com.blackhillsoftware.smf.db2.section.Qws0;
import com.blackhillsoftware.smf.db2.section.Qws1;
import com.blackhillsoftware.smf.db2.section.Qws2;
import com.blackhillsoftware.smf.db2.section.Qws3;
import com.blackhillsoftware.smf.db2.section.Qwsa;
import com.blackhillsoftware.smf.db2.section.Qwsb;
import com.blackhillsoftware.smf.db2.section.Qwsc;
import com.blackhillsoftware.smf.db2.section.Qwsd;
import com.blackhillsoftware.smf.db2.section.Qwt0;
import com.blackhillsoftware.smf.db2.section.Qxst;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public final class Smf100Record
extends SmfDb2Record {
    public static final int SM100CMP = 128;
    public static final int SM100END = 28;
    private Qws0 m_qws0 = null;
    private Qws1 m_qws1 = null;
    private Qws2 m_qws2 = null;
    private Qws3 m_qws3 = null;
    private Qwt0 m_qwt0 = null;
    private List<Qwsa> m_Qwsa = null;
    private List<Qwsb> m_Qwsb = null;
    private List<Qwsc> m_Qwsc = null;
    private List<Q3st> m_Q3st = null;
    private List<Q9st> m_Q9st = null;
    private List<Qwsd> m_Qwsd = null;
    private List<Qvls> m_Qvls = null;
    private List<Qvas> m_Qvas = null;
    private List<Qsst> m_Qsst = null;
    private List<Qlst> m_Qlst = null;
    private List<Qjst> m_Qjst = null;
    private List<Qdst> m_Qdst = null;
    private List<Qwos> m_Qwos = null;
    private List<Qxst> m_Qxst = null;
    private List<Qtst> m_Qtst = null;
    private List<Qbst> m_Qbst = null;
    private List<Qist> m_Qist = null;
    private List<Qtxa> m_Qtxa = null;
    private List<Qise> m_Qise = null;
    private List<Qbgl> m_Qbgl = null;
    private List<Qtgs> m_Qtgs = null;
    private List<Qles> m_Qles = null;
    private List<Qisj> m_Qisj = null;
    private List<Q8st> m_Q8st = null;
    private List<Qbsp> m_Qbsp = null;
    private List<Qdbp> m_Qdbp = null;
    private List<Qw0225> m_Qw0225 = null;
    private List<Qw02252> m_Qw02252 = null;
    private List<Qw02253> m_Qw02253 = null;
    private List<Qw02254> m_Qw02254 = null;
    private List<Qw02255> m_Qw02255 = null;
    private List<Qw02256> m_Qw02256 = null;
    private List<Qw02257> m_Qw02257 = null;
    private List<Qbgb> m_Qbgb = null;

    public Smf100Record(byte[] data) {
        super(data);
        if (this.recordType() != 100) {
            throw new IllegalArgumentException("Incorrect record type - record is record type " + Integer.toString(this.recordType()));
        }
    }

    public Smf100Record(SmfRecord record) {
        super(record);
        if (this.recordType() != 100) {
            throw new IllegalArgumentException("Incorrect record type - record is record type " + Integer.toString(this.recordType()));
        }
    }

    public static Smf100Record from(SmfRecord record) {
        return new Smf100Record(record);
    }

    public static Smf100Record from(byte[] data) {
        return new Smf100Record(data);
    }

    public int sm100len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int sm100sgd() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int sm100flg() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int sm100rty() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public LocalTime sm100tme() {
        return Util.Binary4x100STime(this.data, 6);
    }

    public long sm100tmeRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 6);
    }

    public LocalDate sm100dte() {
        return Util.SMFDate(this.data, 10);
    }

    public int sm100dteRawValue() {
        return Util.ConvertPacked4(this.data, 10);
    }

    public String sm100sid() {
        return Util.ConvertEbcdic(this.data, 14, 4);
    }

    public String sm100ssi() {
        return Util.ConvertEbcdic(this.data, 18, 4);
    }

    public int sm100stf() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public long sm100seq() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public boolean sm100cmp() {
        return Util.ConvertFlag(this.data, this.sm100seq(), 128, Field.sm100seq.length, 0);
    }

    public long sm100buf() {
        return Util.ConvertUnsignedBinary4(this.data, 24, Short.MAX_VALUE);
    }

    public Qws0 qws0() {
        if (this.m_qws0 == null) {
            if (this.ifcid() != 1) {
                throw new NotAvailableException("This method is only supported when (IFCID == 1)");
            }
            this.m_qws0 = Qws0.create(this.data, 28, this.qwhs().qwhsnsda() * (Qws0.Field.qws00pso.length() + Qws0.Field.qws00psl.length() + Qws0.Field.qws00psn.length()));
        }
        return this.m_qws0;
    }

    public Qws1 qws1() {
        if (this.m_qws1 == null) {
            if (this.ifcid() != 2) {
                throw new NotAvailableException("This method is only supported when (IFCID == 2)");
            }
            this.m_qws1 = Qws1.create(this.data, 28, this.qwhs().qwhsnsda() * (Qws1.Field.qws10pso.length() + Qws1.Field.qws10psl.length() + Qws1.Field.qws10psn.length()));
        }
        return this.m_qws1;
    }

    public Qws2 qws2() {
        if (this.m_qws2 == null) {
            if (this.ifcid() != 202) {
                throw new NotAvailableException("This method is only supported when (IFCID == 202)");
            }
            this.m_qws2 = Qws2.create(this.data, 28, this.qwhs().qwhsnsda() * (Qws2.Field.qws20pso.length() + Qws2.Field.qws20psl.length() + Qws2.Field.qws20psn.length()));
        }
        return this.m_qws2;
    }

    public Qws3 qws3() {
        if (this.m_qws3 == null) {
            if (this.ifcid() != 230) {
                throw new NotAvailableException("This method is only supported when (IFCID == 230)");
            }
            this.m_qws3 = Qws3.create(this.data, 28, this.qwhs().qwhsnsda() * (Qws3.Field.qws30pso.length() + Qws3.Field.qws30psl.length() + Qws3.Field.qws30psn.length()));
        }
        return this.m_qws3;
    }

    public Qwt0 qwt0() {
        if (this.m_qwt0 == null) {
            this.m_qwt0 = Qwt0.create(this.data, 28, this.qwhs().qwhsnsda() * (Qwt0.Field.qwt02pso.length() + Qwt0.Field.qwt02psl.length() + Qwt0.Field.qwt02psn.length()));
        }
        return this.m_qwt0;
    }

    public List<Qwsa> qwsa() {
        this.m_Qwsa = this.db2Sections(this.m_Qwsa, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r1o.offset(), Qwsa::create, 1);
        return this.m_Qwsa;
    }

    public List<Qwsb> qwsb() {
        this.m_Qwsb = this.db2Sections(this.m_Qwsb, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r2o.offset(), Qwsb::create, 1);
        return this.m_Qwsb;
    }

    public List<Qwsc> qwsc() {
        this.m_Qwsc = this.db2Sections(this.m_Qwsc, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r3o.offset(), Qwsc::create, 1);
        return this.m_Qwsc;
    }

    public List<Q3st> q3st() {
        this.m_Q3st = this.db2Sections(this.m_Q3st, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r4o.offset(), Q3st::create, 1);
        return this.m_Q3st;
    }

    public List<Q9st> q9st() {
        this.m_Q9st = this.db2Sections(this.m_Q9st, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r5o.offset(), Q9st::create, 1);
        return this.m_Q9st;
    }

    public List<Qwsd> qwsd() {
        this.m_Qwsd = this.db2Sections(this.m_Qwsd, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r6o.offset(), Qwsd::create, 1);
        return this.m_Qwsd;
    }

    public List<Qvls> qvls() {
        this.m_Qvls = this.db2Sections(this.m_Qvls, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r7o.offset(), Qvls::create, 1);
        return this.m_Qvls;
    }

    public List<Qvas> qvas() {
        this.m_Qvas = this.db2Sections(this.m_Qvas, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r8o.offset(), Qvas::create, 1);
        return this.m_Qvas;
    }

    public List<Qsst> qsst() {
        this.m_Qsst = this.db2Sections(this.m_Qsst, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00r9o.offset(), Qsst::create, 1);
        return this.m_Qsst;
    }

    public List<Qlst> qlst() {
        this.m_Qlst = this.db2Sections(this.m_Qlst, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00rao.offset(), Qlst::create, 1);
        return this.m_Qlst;
    }

    public List<Qjst> qjst() {
        this.m_Qjst = this.db2Sections(this.m_Qjst, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00rbo.offset(), Qjst::create, 1);
        return this.m_Qjst;
    }

    public List<Qdst> qdst() {
        this.m_Qdst = this.db2Sections(this.m_Qdst, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00rco.offset(), Qdst::create, 1);
        return this.m_Qdst;
    }

    public List<Qwos> qwos() {
        this.m_Qwos = this.db2Sections(this.m_Qwos, this.data, x -> this.qws0().getTriplet(x), Qws0.Field.qws00rdo.offset(), Qwos::create, 1);
        return this.m_Qwos;
    }

    public List<Qxst> qxst() {
        this.m_Qxst = this.db2Sections(this.m_Qxst, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r1o.offset(), Qxst::create, 2);
        return this.m_Qxst;
    }

    public List<Qtst> qtst() {
        this.m_Qtst = this.db2Sections(this.m_Qtst, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r2o.offset(), Qtst::create, 2);
        return this.m_Qtst;
    }

    public List<Qbst> qbst() {
        this.m_Qbst = this.db2Sections(this.m_Qbst, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r3o.offset(), Qbst::create, 2);
        return this.m_Qbst;
    }

    public List<Qist> qist() {
        this.m_Qist = this.db2Sections(this.m_Qist, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r4o.offset(), Qist::create, 2);
        return this.m_Qist;
    }

    public List<Qtxa> qtxa() {
        this.m_Qtxa = this.db2Sections(this.m_Qtxa, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r5o.offset(), Qtxa::create, 2);
        return this.m_Qtxa;
    }

    public List<Qise> qise() {
        this.m_Qise = this.db2Sections(this.m_Qise, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r6o.offset(), Qise::create, 2);
        return this.m_Qise;
    }

    public List<Qbgl> qbgl() {
        this.m_Qbgl = this.db2Sections(this.m_Qbgl, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r7o.offset(), Qbgl::create, 2);
        return this.m_Qbgl;
    }

    public List<Qtgs> qtgs() {
        this.m_Qtgs = this.db2Sections(this.m_Qtgs, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r8o.offset(), Qtgs::create, 2);
        return this.m_Qtgs;
    }

    public List<Qles> qles() {
        this.m_Qles = this.db2Sections(this.m_Qles, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10r9o.offset(), Qles::create, 2);
        return this.m_Qles;
    }

    public List<Qisj> qisj() {
        this.m_Qisj = this.db2Sections(this.m_Qisj, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10rao.offset(), Qisj::create, 2);
        return this.m_Qisj;
    }

    public List<Q8st> q8st() {
        this.m_Q8st = this.db2Sections(this.m_Q8st, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10rbo.offset(), Q8st::create, 2);
        return this.m_Q8st;
    }

    public List<Qbsp> qbsp() {
        this.m_Qbsp = this.db2Sections(this.m_Qbsp, this.data, x -> this.qws1().getTriplet(x), Qws1.Field.qws10rco.offset(), Qbsp::create, 2);
        return this.m_Qbsp;
    }

    public List<Qdbp> qdbp() {
        this.m_Qdbp = this.db2Sections(this.m_Qdbp, this.data, x -> this.qws2().getTriplet(x), Qws2.Field.qws20r1o.offset(), Qdbp::create, 202);
        return this.m_Qdbp;
    }

    public List<Qw0225> qw0225() {
        this.m_Qw0225 = this.db2Sections(this.m_Qw0225, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r1o.offset(), Qw0225::create, 225);
        return this.m_Qw0225;
    }

    public List<Qw02252> qw02252() {
        this.m_Qw02252 = this.db2Sections(this.m_Qw02252, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r2o.offset(), Qw02252::create, 225);
        return this.m_Qw02252;
    }

    public List<Qw02253> qw02253() {
        this.m_Qw02253 = this.db2Sections(this.m_Qw02253, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r3o.offset(), Qw02253::create, 225);
        return this.m_Qw02253;
    }

    public List<Qw02254> qw02254() {
        this.m_Qw02254 = this.db2Sections(this.m_Qw02254, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r4o.offset(), Qw02254::create, 225);
        return this.m_Qw02254;
    }

    public List<Qw02255> qw02255() {
        this.m_Qw02255 = this.db2Sections(this.m_Qw02255, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r5o.offset(), Qw02255::create, 225);
        return this.m_Qw02255;
    }

    public List<Qw02256> qw02256() {
        this.m_Qw02256 = this.db2Sections(this.m_Qw02256, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r6o.offset(), Qw02256::create, 225);
        return this.m_Qw02256;
    }

    public List<Qw02257> qw02257() {
        this.m_Qw02257 = this.db2Sections(this.m_Qw02257, this.data, x -> this.qwt0().getTriplet(x), Qwt0.Field.qwt02r7o.offset(), Qw02257::create, 225);
        return this.m_Qw02257;
    }

    public List<Qbgb> qbgb() {
        this.m_Qbgb = this.db2Sections(this.m_Qbgb, this.data, x -> this.qws3().getTriplet(x), Qws3.Field.qws30r1o.offset(), Qbgb::create, 230);
        return this.m_Qbgb;
    }

    static enum Field {
        sm100len(0, 2),
        sm100sgd(2, 2),
        sm100flg(4, 1),
        sm100rty(5, 1),
        sm100tme(6, 4),
        sm100dte(10, 4),
        sm100sid(14, 4),
        sm100ssi(18, 4),
        sm100stf(22, 2),
        sm100seq(24, 4),
        sm100buf(24, 4);

        private final int offset;
        private final int length;

        private Field(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        private Field() {
            this.offset = 0;
            this.length = 0;
        }

        int offset() {
            return this.offset;
        }

        int length() {
            return this.length;
        }
    }
}

