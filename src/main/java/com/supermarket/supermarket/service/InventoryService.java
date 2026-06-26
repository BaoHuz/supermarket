package com.supermarket.supermarket.service;

import com.supermarket.supermarket.dto.PhieuNhapDto;
import com.supermarket.supermarket.model.*;
import com.supermarket.supermarket.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private PhieuNhapRepository phieuNhapRepository;

    @Autowired
    private ChiTietPhieuNhapRepository chiTietPhieuNhapRepository;

    @Autowired
    private SanPhamRepository sanPhamRepository;

    public List<PhieuNhap> getAllPhieuNhaps() {
        return phieuNhapRepository.findAll();
    }

    public PhieuNhap getPhieuNhapById(Integer id) {
        return phieuNhapRepository.findById(id).orElse(null);
    }

    public List<ChiTietPhieuNhap> getChiTietPhieuNhap(Integer maPN) {
        return chiTietPhieuNhapRepository.findByMaPN(maPN);
    }

    @Transactional
    public void createPhieuNhap(PhieuNhapDto dto, Integer userId) {
        
        PhieuNhap pn = new PhieuNhap();

       
        Integer maxId = phieuNhapRepository.findAll().stream()
                .mapToInt(PhieuNhap::getMaPN).max().orElse(0);
        pn.setMaPN(maxId + 1);

        pn.setNgayNhap(LocalDateTime.now());
        pn.setNhaCungCap(dto.getNhaCungCap());
        pn.setMaNV(userId);

        
        double tongTien = dto.getChiTiets().stream()
                .mapToDouble(item -> item.getSoLuong() * item.getGiaNhap())
                .sum();
        pn.setTongTienNhap(tongTien);

        phieuNhapRepository.save(pn);

        
        for (PhieuNhapDto.ChiTietNhapDto itemDto : dto.getChiTiets()) {
            
            ChiTietPhieuNhap ctpn = new ChiTietPhieuNhap();
            ctpn.setMaPN(pn.getMaPN());
            ctpn.setMaSP(itemDto.getMaSP());
            ctpn.setSoLuongNhap(itemDto.getSoLuong());
            ctpn.setGiaNhap(itemDto.getGiaNhap());

            chiTietPhieuNhapRepository.save(ctpn);

            
            SanPham sp = sanPhamRepository.findById(itemDto.getMaSP()).orElse(null);
            if (sp != null) {
                sp.setTonKho(sp.getTonKho() + itemDto.getSoLuong());

            
                sp.setGiaVon(itemDto.getGiaNhap());

                sanPhamRepository.save(sp);
            }
        }
    }
}
