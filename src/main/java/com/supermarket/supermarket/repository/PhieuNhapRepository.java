package com.supermarket.supermarket.repository;

import com.supermarket.supermarket.model.PhieuNhap;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhieuNhapRepository extends JpaRepository<PhieuNhap, Integer> {
    @org.springframework.data.jpa.repository.Query("SELECT COUNT(pn) FROM PhieuNhap pn WHERE NOT EXISTS (SELECT ct FROM ChiTietPhieuNhap ct WHERE ct.maPN = pn.maPN)")
    Long countPendingWithoutDetails();

    @org.springframework.data.jpa.repository.Query("SELECT pn.nhaCungCap, COUNT(pn), COALESCE(SUM(pn.tongTienNhap),0) FROM PhieuNhap pn GROUP BY pn.nhaCungCap ORDER BY pn.nhaCungCap ASC")
    java.util.List<Object[]> aggregateSuppliers();
}
