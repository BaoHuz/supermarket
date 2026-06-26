package com.supermarket.supermarket.repository;

import com.supermarket.supermarket.model.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface HoaDonRepository extends JpaRepository<HoaDon, Integer> {
    @Query("SELECT SUM(h.tongTien) FROM HoaDon h WHERE h.ngayLap >= :start AND h.ngayLap <= :end")
    Double sumTongTienBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    Long countByNgayLapBetween(LocalDateTime start, LocalDateTime end);

    List<HoaDon> findTop5ByOrderByNgayLapDesc();

    @Query("SELECT SUM(h.tongTien) FROM HoaDon h WHERE h.maNV = :maNV AND h.ngayLap >= :start AND h.ngayLap <= :end")
    Double sumTongTienByMaNVBetween(@Param("maNV") Integer maNV, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    Long countByMaNVAndNgayLapBetween(Integer maNV, LocalDateTime start, LocalDateTime end);
}
