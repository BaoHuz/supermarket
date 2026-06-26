package com.supermarket.supermarket.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "PhieuTraHang")
public class PhieuTraHang {

    @Id
    @Column(name = "MaPT")
    private Integer maPT;

    @Column(name = "NgayTra")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime ngayTra;

    @Column(name = "MaHD")
    private Integer maHD;

    @Column(name = "MaNV")
    private Integer maNV;

    @Column(name = "LyDoTra")
    private String lyDoTra;

    @Column(name = "SoTienHoan")
    private Double soTienHoan;

    @ManyToOne
    @JoinColumn(name = "MaHD", insertable = false, updatable = false)
    private HoaDon hoaDon;

    @ManyToOne
    @JoinColumn(name = "MaNV", insertable = false, updatable = false)
    private NhanVien nhanVien;

    public PhieuTraHang() {
    }

    public Integer getMaPT() {
        return maPT;
    }

    public void setMaPT(Integer maPT) {
        this.maPT = maPT;
    }

    public LocalDateTime getNgayTra() {
        return ngayTra;
    }

    public void setNgayTra(LocalDateTime ngayTra) {
        this.ngayTra = ngayTra;
    }

    public Integer getMaHD() {
        return maHD;
    }

    public void setMaHD(Integer maHD) {
        this.maHD = maHD;
    }

    public Integer getMaNV() {
        return maNV;
    }

    public void setMaNV(Integer maNV) {
        this.maNV = maNV;
    }

    public String getLyDoTra() {
        return lyDoTra;
    }

    public void setLyDoTra(String lyDoTra) {
        this.lyDoTra = lyDoTra;
    }

    public Double getSoTienHoan() {
        return soTienHoan;
    }

    public void setSoTienHoan(Double soTienHoan) {
        this.soTienHoan = soTienHoan;
    }

    public HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }
}
