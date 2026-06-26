package com.supermarket.supermarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ChiTietPhieuNhap")
@IdClass(ChiTietPhieuNhapPK.class)
public class ChiTietPhieuNhap {

    @Id
    @Column(name = "MaPN")
    private Integer maPN;

    @Id
    @Column(name = "MaSP")
    private Integer maSP;

    @Column(name = "SoLuongNhap")
    private Integer soLuongNhap;

    @Column(name = "GiaNhap")
    private Double giaNhap;

    @ManyToOne
    @JoinColumn(name = "MaPN", insertable = false, updatable = false)
    private PhieuNhap phieuNhap;

    @ManyToOne
    @JoinColumn(name = "MaSP", insertable = false, updatable = false)
    private SanPham sanPham;

    public ChiTietPhieuNhap() {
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

    public Integer getSoLuongNhap() {
        return soLuongNhap;
    }

    public void setSoLuongNhap(Integer soLuongNhap) {
        this.soLuongNhap = soLuongNhap;
    }

    public Double getGiaNhap() {
        return giaNhap;
    }

    public void setGiaNhap(Double giaNhap) {
        this.giaNhap = giaNhap;
    }

    public PhieuNhap getPhieuNhap() {
        return phieuNhap;
    }

    public void setPhieuNhap(PhieuNhap phieuNhap) {
        this.phieuNhap = phieuNhap;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }
}
