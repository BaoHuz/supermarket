package com.supermarket.supermarket.model;

import java.io.Serializable;
import java.util.Objects;

public class ChiTietHoaDonPK implements Serializable {
    private Integer maHD;
    private Integer maSP;

    public ChiTietHoaDonPK() {
    }

    public ChiTietHoaDonPK(Integer maHD, Integer maSP) {
        this.maHD = maHD;
        this.maSP = maSP;
    }

    public Integer getMaHD() {
        return maHD;
    }

    public void setMaHD(Integer maHD) {
        this.maHD = maHD;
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
        ChiTietHoaDonPK that = (ChiTietHoaDonPK) o;
        return Objects.equals(maHD, that.maHD) && Objects.equals(maSP, that.maSP);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maHD, maSP);
    }
}
