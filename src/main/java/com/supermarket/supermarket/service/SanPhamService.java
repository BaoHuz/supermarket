package com.supermarket.supermarket.service;

import com.supermarket.supermarket.model.SanPham;
import com.supermarket.supermarket.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class SanPhamService {

    @Autowired
    private SanPhamRepository sanPhamRepository;

    public List<SanPham> getAllSanPhams() {
        return sanPhamRepository.findAll();
    }

    public Page<SanPham> getSanPhams(Pageable pageable) {
        return sanPhamRepository.findAll(pageable);
    }

    public SanPham getSanPhamById(Integer id) {
        return sanPhamRepository.findById(id).orElse(null);
    }

    public void saveSanPham(SanPham sanPham) {
        sanPhamRepository.save(sanPham);
    }

    public void deleteSanPham(Integer id) {
        sanPhamRepository.deleteById(id);
    }

    public Long getLowStockCount(Integer threshold) {
        return sanPhamRepository.countByTonKhoLessThan(threshold);
    }
}
