package com.supermarket.supermarket.dto;

import java.util.ArrayList;
import java.util.List;

public class PhieuNhapDto {
    private String nhaCungCap;
    private List<ChiTietNhapDto> chiTiets = new ArrayList<>();

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public List<ChiTietNhapDto> getChiTiets() {
        return chiTiets;
    }

    public void setChiTiets(List<ChiTietNhapDto> chiTiets) {
        this.chiTiets = chiTiets;
    }

    public static class ChiTietNhapDto {
        private Integer maSP;
        private Integer soLuong;
        private Double giaNhap;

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

        public Double getGiaNhap() {
            return giaNhap;
        }

        public void setGiaNhap(Double giaNhap) {
            this.giaNhap = giaNhap;
        }
    }
}
