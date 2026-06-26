package com.supermarket.supermarket.repository;

import com.supermarket.supermarket.model.ChiTietPhieuNhap;
import com.supermarket.supermarket.model.ChiTietPhieuNhapPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChiTietPhieuNhapRepository extends JpaRepository<ChiTietPhieuNhap, ChiTietPhieuNhapPK> {
    java.util.List<ChiTietPhieuNhap> findByMaPN(Integer maPN);
}
