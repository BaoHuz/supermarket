package com.supermarket.supermarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ChiTietHoaDon")
@IdClass(ChiTietHoaDonPK.class)
public class ChiTietHoaDon {

    @Id
    @Column(name = "MaHD")
    private Integer maHD;

    @Id
    @Column(name = "MaSP")
    private Integer maSP;

    @Column(name = "SoLuong")
    private Integer soLuong;

    @Column(name = "DonGia")
    private Double donGia;

    @Column(name = "ThanhTien")
    private Double thanhTien;

    @ManyToOne
    @JoinColumn(name = "MaHD", insertable = false, updatable = false)
    private HoaDon hoaDon;

    @ManyToOne
    @JoinColumn(name = "MaSP", insertable = false, updatable = false)
    private SanPham sanPham;

    public ChiTietHoaDon() {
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

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public Double getDonGia() {
        return donGia;
    }

    public void setDonGia(Double donGia) {
        this.donGia = donGia;
    }

    public Double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(Double thanhTien) {
        this.thanhTien = thanhTien;
    }

    public HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }
}
