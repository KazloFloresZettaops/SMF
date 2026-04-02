/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype2;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.CreateSection;
import com.blackhillsoftware.smf.internal.Triplet;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf78.subtype2.Mixed1;
import java.util.List;

public final class VirtualStorageCommonStorageDataSection
extends SmfData {
    private static final CreateSection<Mixed1> buildMixed1 = new CreateSection<Mixed1>(){

        @Override
        public Mixed1 createSection(byte[] data, int offset, int length) {
            return Mixed1.create(data, offset, length);
        }
    };
    private List<Mixed1> m_r782csak = null;
    private List<Mixed1> m_r782227k = null;
    private List<Mixed1> m_r782228k = null;
    private List<Mixed1> m_r782231k = null;
    private List<Mixed1> m_r782241k = null;
    public static final int R782RUCD = 128;

    private VirtualStorageCommonStorageDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Mixed1 r782sqau() {
        return Mixed1.create(this.data, Field._R782SQAU.offset(), Field._R782SQAU.length());
    }

    public Mixed1 r782csau() {
        return Mixed1.create(this.data, Field._R782CSAU.offset(), Field._R782CSAU.length());
    }

    public List<Mixed1> r782csak() {
        this.m_r782csak = Util.sectionsFromTriplet(this.m_r782csak, this.data, Triplets.R782CSAK.getTriplet(), buildMixed1);
        return this.m_r782csak;
    }

    public Mixed1 r782csaf() {
        return Mixed1.create(this.data, Field._R782CSAF.offset(), Field._R782CSAF.length());
    }

    public Mixed1 r782cslf() {
        return Mixed1.create(this.data, Field._R782CSLF.offset(), Field._R782CSLF.length());
    }

    public Mixed1 r782csal() {
        return Mixed1.create(this.data, Field._R782CSAL.offset(), Field._R782CSAL.length());
    }

    public Mixed1 r782sqaf() {
        return Mixed1.create(this.data, Field._R782SQAF.offset(), Field._R782SQAF.length());
    }

    public Mixed1 r782sqlf() {
        return Mixed1.create(this.data, Field._R782SQLF.offset(), Field._R782SQLF.length());
    }

    public Mixed1 r782sqal() {
        return Mixed1.create(this.data, Field._R782SQAL.offset(), Field._R782SQAL.length());
    }

    public Mixed1 r782sqex() {
        return Mixed1.create(this.data, Field._R782SQEX.offset(), Field._R782SQEX.length());
    }

    public List<Mixed1> r782227k() {
        this.m_r782227k = Util.sectionsFromTriplet(this.m_r782227k, this.data, Triplets.R782227K.getTriplet(), buildMixed1);
        return this.m_r782227k;
    }

    public List<Mixed1> r782228k() {
        this.m_r782228k = Util.sectionsFromTriplet(this.m_r782228k, this.data, Triplets.R782228K.getTriplet(), buildMixed1);
        return this.m_r782228k;
    }

    public List<Mixed1> r782231k() {
        this.m_r782231k = Util.sectionsFromTriplet(this.m_r782231k, this.data, Triplets.R782231K.getTriplet(), buildMixed1);
        return this.m_r782231k;
    }

    public List<Mixed1> r782241k() {
        this.m_r782241k = Util.sectionsFromTriplet(this.m_r782241k, this.data, Triplets.R782241K.getTriplet(), buildMixed1);
        return this.m_r782241k;
    }

    public Mixed1 r782226k() {
        return Mixed1.create(this.data, Field._R782226K.offset(), Field._R782226K.length());
    }

    public Mixed1 r782239k() {
        return Mixed1.create(this.data, Field._R782239K.offset(), Field._R782239K.length());
    }

    public Mixed1 r782245kK() {
        return Mixed1.create(this.data, Field._R782245K.offset(), Field._R782245K.length());
    }

    public long r782pa() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long r782ps() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r782epa() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long r782eps() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r782ca() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r782cs() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r782eca() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long r782ecs() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int r782flg() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public boolean r782rucd() {
        return Util.ConvertFlag(this.data, this.r782flg(), 128);
    }

    public long r782mla() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long r782mls() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r782emla() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r782emls() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long r782fla() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long r782fls() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long r782efla() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long r782efls() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long r782pla() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long r782pls() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long r782elpa() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long r782elps() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long r782sa() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long r782ss() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long r782esa() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long r782ess() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long r782na() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long r782ns() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long r782ena() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long r782ens() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long r782nl() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long r782enl() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long r782lpai() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long r782elpi() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long r782mr() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long r782emr() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    byte[] _R782SQAU() {
        if (this.data.length >= 184) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 144, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(144) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782CSAU() {
        if (this.data.length >= 224) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 184, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(184) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782CSAK() {
        if (this.data.length >= 584) {
            byte[] result = new byte[360];
            System.arraycopy(this.data, 224, result, 0, 360);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(224) + " Data length: " + Integer.toString(360));
    }

    byte[] _R782CSAF() {
        if (this.data.length >= 624) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 584, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(584) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782CSLF() {
        if (this.data.length >= 664) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 624, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(624) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782CSAL() {
        if (this.data.length >= 704) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 664, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(664) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782SQAF() {
        if (this.data.length >= 744) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 704, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(704) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782SQLF() {
        if (this.data.length >= 784) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 744, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(744) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782SQAL() {
        if (this.data.length >= 824) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 784, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(784) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782SQEX() {
        if (this.data.length >= 864) {
            byte[] result = new byte[40];
            System.arraycopy(this.data, 824, result, 0, 40);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(824) + " Data length: " + Integer.toString(40));
    }

    byte[] _R782227K() {
        if (this.data.length >= 1064) {
            byte[] result = new byte[200];
            System.arraycopy(this.data, 864, result, 0, 200);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(864) + " Data length: " + Integer.toString(200));
    }

    byte[] _R782228K() {
        if (this.data.length >= 1264) {
            byte[] result = new byte[200];
            System.arraycopy(this.data, 1064, result, 0, 200);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(1064) + " Data length: " + Integer.toString(200));
    }

    byte[] _R782231K() {
        if (this.data.length >= 1464) {
            byte[] result = new byte[200];
            System.arraycopy(this.data, 1264, result, 0, 200);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(1264) + " Data length: " + Integer.toString(200));
    }

    byte[] _R782241K() {
        if (this.data.length >= 1664) {
            byte[] result = new byte[200];
            System.arraycopy(this.data, 1464, result, 0, 200);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(1464) + " Data length: " + Integer.toString(200));
    }

    byte[] _R782226K() {
        if (this.data.length >= 1684) {
            byte[] result = new byte[20];
            System.arraycopy(this.data, 1664, result, 0, 20);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(1664) + " Data length: " + Integer.toString(20));
    }

    byte[] _R782239K() {
        if (this.data.length >= 1704) {
            byte[] result = new byte[20];
            System.arraycopy(this.data, 1684, result, 0, 20);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(1684) + " Data length: " + Integer.toString(20));
    }

    byte[] _R782245K() {
        if (this.data.length >= 1724) {
            byte[] result = new byte[20];
            System.arraycopy(this.data, 1704, result, 0, 20);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(1704) + " Data length: " + Integer.toString(20));
    }

    public long r782ruca() {
        return Util.ConvertUnsignedBinary4(this.data, 1724);
    }

    public long r782rucs() {
        return Util.ConvertUnsignedBinary4(this.data, 1728);
    }

    public long r782eruca() {
        return Util.ConvertUnsignedBinary4(this.data, 1732);
    }

    public long r782erucs() {
        return Util.ConvertUnsignedBinary4(this.data, 1736);
    }

    public static VirtualStorageCommonStorageDataSection create(byte[] Data2, int offset, int length) {
        return new VirtualStorageCommonStorageDataSection(Data2, offset, length);
    }

    static enum Field {
        r782pa(0, 4),
        r782ps(4, 4),
        r782epa(8, 4),
        r782eps(12, 4),
        r782ca(16, 4),
        r782cs(20, 4),
        r782eca(24, 4),
        r782ecs(28, 4),
        r782flg(32, 1),
        r782mla(40, 4),
        r782mls(44, 4),
        r782emla(48, 4),
        r782emls(52, 4),
        r782fla(56, 4),
        r782fls(60, 4),
        r782efla(64, 4),
        r782efls(68, 4),
        r782pla(72, 4),
        r782pls(76, 4),
        r782elpa(80, 4),
        r782elps(84, 4),
        r782sa(88, 4),
        r782ss(92, 4),
        r782esa(96, 4),
        r782ess(100, 4),
        r782na(104, 4),
        r782ns(108, 4),
        r782ena(112, 4),
        r782ens(116, 4),
        r782nl(120, 4),
        r782enl(124, 4),
        r782lpai(128, 4),
        r782elpi(132, 4),
        r782mr(136, 4),
        r782emr(140, 4),
        _R782SQAU(144, 40),
        _R782CSAU(184, 40),
        _R782CSAK(224, 360),
        _R782CSAF(584, 40),
        _R782CSLF(624, 40),
        _R782CSAL(664, 40),
        _R782SQAF(704, 40),
        _R782SQLF(744, 40),
        _R782SQAL(784, 40),
        _R782SQEX(824, 40),
        _R782227K(864, 200),
        _R782228K(1064, 200),
        _R782231K(1264, 200),
        _R782241K(1464, 200),
        _R782226K(1664, 20),
        _R782239K(1684, 20),
        _R782245K(1704, 20),
        r782ruca(1724, 4),
        r782rucs(1728, 4),
        r782eruca(1732, 4),
        r782erucs(1736, 4);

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

    private static enum Triplets {
        R782CSAK{

            @Override
            Triplet getTriplet() {
                return new Triplet(Field._R782CSAK.offset(), Field._R782CSAK.length() / 9, 9);
            }
        }
        ,
        R782227K{

            @Override
            Triplet getTriplet() {
                return new Triplet(Field._R782227K.offset(), Field._R782227K.length() / 10, 10);
            }
        }
        ,
        R782228K{

            @Override
            Triplet getTriplet() {
                return new Triplet(Field._R782228K.offset(), Field._R782228K.length() / 10, 10);
            }
        }
        ,
        R782231K{

            @Override
            Triplet getTriplet() {
                return new Triplet(Field._R782231K.offset(), Field._R782231K.length() / 10, 10);
            }
        }
        ,
        R782241K{

            @Override
            Triplet getTriplet() {
                return new Triplet(Field._R782241K.offset(), Field._R782241K.length() / 10, 10);
            }
        };


        abstract Triplet getTriplet();
    }
}

