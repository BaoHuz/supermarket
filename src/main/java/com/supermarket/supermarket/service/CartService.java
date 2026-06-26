package com.supermarket.supermarket.service;

import com.supermarket.supermarket.dto.CartItem;
import com.supermarket.supermarket.model.*;
import com.supermarket.supermarket.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@SessionScope
public class CartService {

    private List<CartItem> items = new ArrayList<>();

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Autowired
    private HoaDonRepository hoaDonRepository;

    @Autowired
    private ChiTietHoaDonRepository chiTietHoaDonRepository;

    @Autowired
    private KhachHangRepository khachHangRepository;

    public void addItem(Integer productId, int quantity) {
        Optional<SanPham> productOpt = sanPhamRepository.findById(productId);
        if (productOpt.isPresent()) {
            SanPham product = productOpt.get();
            for (CartItem item : items) {
                if (item.getSanPham().getMaSP().equals(productId)) {
                    item.setQuantity(item.getQuantity() + quantity);
                    return;
                }
            }
            items.add(new CartItem(product, quantity));
        }
    }

    public void updateItem(Integer productId, int quantity) {
        for (CartItem item : items) {
            if (item.getSanPham().getMaSP().equals(productId)) {
                if (quantity <= 0) {
                    items.remove(item);
                } else {
                    item.setQuantity(quantity);
                }
                return;
            }
        }
    }

    public void removeItem(Integer productId) {
        items.removeIf(item -> item.getSanPham().getMaSP().equals(productId));
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }

    public double getTotalAmount() {
        return items.stream().mapToDouble(CartItem::getTotalPrice).sum();
    }

    @Transactional
    public void checkout(Integer customerId, Integer userId) {
        if (items.isEmpty())
            return;

        HoaDon hoaDon = new HoaDon();
        Integer maxId = hoaDonRepository.findAll().stream()
                .mapToInt(HoaDon::getMaHD).max().orElse(10000);
        hoaDon.setMaHD(maxId + 1);

        hoaDon.setNgayLap(LocalDateTime.now());
        hoaDon.setTongTien(getTotalAmount());
        hoaDon.setMaNV(userId);
        hoaDon.setMaKH(customerId);

        hoaDonRepository.save(hoaDon);

        for (CartItem item : items) {
            ChiTietHoaDon cthd = new ChiTietHoaDon();
            cthd.setMaHD(hoaDon.getMaHD());
            cthd.setMaSP(item.getSanPham().getMaSP());
            cthd.setSoLuong(item.getQuantity());
            cthd.setDonGia(item.getSanPham().getGiaBan());
            cthd.setThanhTien(item.getTotalPrice());

            chiTietHoaDonRepository.save(cthd);

            SanPham sp = item.getSanPham();
            sp.setTonKho(sp.getTonKho() - item.getQuantity());
            sanPhamRepository.save(sp);
        }

        if (customerId != null) {
            Optional<KhachHang> khOpt = khachHangRepository.findById(customerId);
            if (khOpt.isPresent()) {
                KhachHang kh = khOpt.get();
                int diemCong = (int) (hoaDon.getTongTien() / 10000);
                int diemHienTai = kh.getDiemTichLuy() == null ? 0 : kh.getDiemTichLuy();
                kh.setDiemTichLuy(diemHienTai + diemCong);
                khachHangRepository.save(kh);
            }
        }

        clear();
    }
}
