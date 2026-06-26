package com.supermarket.supermarket.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "LoaiSanPham")
public class LoaiSanPham {

    @Id
    @Column(name = "MaLoai")
    private Integer maLoai;

    @Column(name = "TenLoai")
    private String tenLoai;

    public LoaiSanPham() {
    }

    public LoaiSanPham(Integer maLoai, String tenLoai) {
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
    }

    public Integer getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(Integer maLoai) {
        this.maLoai = maLoai;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
}
