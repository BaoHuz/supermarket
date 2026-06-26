package com.supermarket.supermarket.repository;

import com.supermarket.supermarket.model.ChiTietHoaDon;
import com.supermarket.supermarket.model.ChiTietHoaDonPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChiTietHoaDonRepository extends JpaRepository<ChiTietHoaDon, ChiTietHoaDonPK> {
    @org.springframework.data.jpa.repository.Query(
            "SELECT SUM( (ct.donGia - sp.giaVon) * ct.soLuong ) " +
            "FROM ChiTietHoaDon ct JOIN ct.sanPham sp JOIN ct.hoaDon hd " +
            "WHERE hd.ngayLap BETWEEN :start AND :end")
    Double sumProfitBetween(@org.springframework.data.repository.query.Param("start") java.time.LocalDateTime start,
                            @org.springframework.data.repository.query.Param("end") java.time.LocalDateTime end);

    @org.springframework.data.jpa.repository.Query(
            "SELECT sp.tenSP, SUM(ct.soLuong) AS total " +
            "FROM ChiTietHoaDon ct JOIN ct.sanPham sp JOIN ct.hoaDon hd " +
            "WHERE hd.ngayLap BETWEEN :start AND :end " +
            "GROUP BY sp.tenSP ORDER BY total DESC")
    java.util.List<Object[]> topSellingBetween(@org.springframework.data.repository.query.Param("start") java.time.LocalDateTime start,
                                               @org.springframework.data.repository.query.Param("end") java.time.LocalDateTime end);

    java.util.List<ChiTietHoaDon> findByMaHD(Integer maHD);
}
