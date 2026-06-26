package com.supermarket.supermarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "SanPham")
public class SanPham {

    @Id
    @Column(name = "MaSP")
    private Integer maSP;

    @Column(name = "TenSP")
    private String tenSP;

    @Column(name = "GiaVon")
    private Double giaVon;

    @Column(name = "GiaBan")
    private Double giaBan;

    @Column(name = "hinhanh")
    private String hinhAnh;

    @Column(name = "TonKho")
    private Integer tonKho;

    @Column(name = "MaLoai")
    private Integer maLoai;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaLoai", insertable = false, updatable = false)
    private LoaiSanPham loaiSanPham;

    public SanPham() {
    }

    public Integer getMaSP() {
        return maSP;
    }

    public void setMaSP(Integer maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public Double getGiaVon() {
        return giaVon;
    }

    public void setGiaVon(Double giaVon) {
        this.giaVon = giaVon;
    }

    public Double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(Double giaBan) {
        this.giaBan = giaBan;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public Integer getTonKho() {
        return tonKho;
    }

    public void setTonKho(Integer tonKho) {
        this.tonKho = tonKho;
    }

    public Integer getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(Integer maLoai) {
        this.maLoai = maLoai;
    }

    public LoaiSanPham getLoaiSanPham() {
        return loaiSanPham;
    }

    public void setLoaiSanPham(LoaiSanPham loaiSanPham) {
        this.loaiSanPham = loaiSanPham;
    }
}
