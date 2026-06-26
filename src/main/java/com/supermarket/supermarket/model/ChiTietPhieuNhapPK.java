package com.supermarket.supermarket.model;

import java.io.Serializable;
import java.util.Objects;

public class ChiTietPhieuNhapPK implements Serializable {
    private Integer maPN;
    private Integer maSP;

    public ChiTietPhieuNhapPK() {
    }

    public ChiTietPhieuNhapPK(Integer maPN, Integer maSP) {
        this.maPN = maPN;
        this.maSP = maSP;
    }

    public Integer getMaPN() {
        return maPN;
    }

    public void setMaPN(Integer maPN) {
        this.maPN = maPN;
    }

    public Integer getMaSP() {
        return maSP;
    }

    public void setMaSP(Integer maSP) {
        this.maSP = maSP;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        ChiTietPhieuNhapPK that = (ChiTietPhieuNhapPK) o;
        return Objects.equals(maPN, that.maPN) && Objects.equals(maSP, that.maSP);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maPN, maSP);
    }
}
