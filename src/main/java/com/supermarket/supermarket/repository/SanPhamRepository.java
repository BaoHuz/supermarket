package com.supermarket.supermarket.repository;

import com.supermarket.supermarket.model.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SanPhamRepository extends JpaRepository<SanPham, Integer> {
    Long countByTonKhoLessThan(Integer quantity);
}
