package com.supermarket.supermarket.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "PhieuNhap")
public class PhieuNhap {

    @Id
    @Column(name = "MaPN")
    private Integer maPN;

    @Column(name = "NgayNhap")
    private LocalDateTime ngayNhap;

    @Column(name = "TongTienNhap")
    private Double tongTienNhap;

    @Column(name = "MaNV")
    private Integer maNV;

    @Column(name = "NhaCungCap")
    private String nhaCungCap;

    @ManyToOne
    @JoinColumn(name = "MaNV", insertable = false, updatable = false)
    private NhanVien nhanVien;

    public PhieuNhap() {
    }

    public Integer getMaPN() {
        return maPN;
    }

    public void setMaPN(Integer maPN) {
        this.maPN = maPN;
    }

    public LocalDateTime getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDateTime ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public Double getTongTienNhap() {
        return tongTienNhap;
    }

    public void setTongTienNhap(Double tongTienNhap) {
        this.tongTienNhap = tongTienNhap;
    }

    public Integer getMaNV() {
        return maNV;
    }

    public void setMaNV(Integer maNV) {
        this.maNV = maNV;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }
}
