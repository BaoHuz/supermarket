package com.supermarket.supermarket.repository;

import com.supermarket.supermarket.model.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface NhanVienRepository extends JpaRepository<NhanVien, Integer> {
    NhanVien findByTaiKhoan(String taiKhoan);

    @Query("select max(n.maNV) from NhanVien n")
    Integer findMaxMaNV();
}
