package com.supermarket.supermarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.supermarket.supermarket.repository.HoaDonRepository;
import com.supermarket.supermarket.repository.ChiTietHoaDonRepository;
import com.supermarket.supermarket.repository.PhieuNhapRepository;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Controller
public class HomeController {

    @Autowired
    private com.supermarket.supermarket.service.SanPhamService sanPhamService;

    @Autowired
    private HoaDonRepository hoaDonRepository;

    @Autowired
    private ChiTietHoaDonRepository chiTietHoaDonRepository;

    @Autowired
    private PhieuNhapRepository phieuNhapRepository;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        model.addAttribute("activePage", "home");
        model.addAttribute("sanPhams", sanPhamService.getAllSanPhams());
        Double todayRevenue = 0.0;
        Double todayProfit = 0.0;
        Long newOrders = 0L;
        Long lowStockCount = 0L;
        Long pendingPhieuNhap = 0L;

        try {
            LocalDateTime startOfDay = LocalDateTime.of(java.time.LocalDate.now(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(java.time.LocalDate.now(), LocalTime.MAX);

            todayRevenue = hoaDonRepository.sumTongTienBetween(startOfDay, endOfDay);
            todayProfit = chiTietHoaDonRepository.sumProfitBetween(startOfDay, endOfDay);
            newOrders = hoaDonRepository.countByNgayLapBetween(startOfDay, endOfDay);
            lowStockCount = sanPhamService.getLowStockCount(10);
            pendingPhieuNhap = phieuNhapRepository.countPendingWithoutDetails();
        } catch (Exception e) {
            e.printStackTrace();
        }

        model.addAttribute("todayRevenue", todayRevenue != null ? todayRevenue : 0.0);
        model.addAttribute("todayProfit", todayProfit != null ? todayProfit : 0.0);
        model.addAttribute("newOrders", newOrders != null ? newOrders : 0);
        model.addAttribute("lowStockCount", lowStockCount != null ? lowStockCount : 0);
        model.addAttribute("pendingPhieuNhap", pendingPhieuNhap != null ? pendingPhieuNhap : 0);

        try {
            model.addAttribute("recentOrders", hoaDonRepository.findTop5ByOrderByNgayLapDesc());
        } catch (Exception e) {
            model.addAttribute("recentOrders", java.util.Collections.emptyList());
        }

        try {
            java.time.LocalDateTime startOfDay = java.time.LocalDateTime.of(java.time.LocalDate.now(),
                    java.time.LocalTime.MIN);
            java.time.LocalDateTime endOfDay = java.time.LocalDateTime.of(java.time.LocalDate.now(),
                    java.time.LocalTime.MAX);
            java.util.List<Object[]> topSelling = chiTietHoaDonRepository.topSellingBetween(startOfDay, endOfDay);
            model.addAttribute("topSelling", topSelling);
        } catch (Exception e) {
            model.addAttribute("topSelling", java.util.Collections.emptyList());
        }

        Object u = session.getAttribute("user");
        String role = null;
        Integer userId = null;
        if (u instanceof com.supermarket.supermarket.model.NhanVien nv) {
            role = nv.getChucVu();
            userId = nv.getMaNV();
        }
        model.addAttribute("role", role);

        if (userId != null) {
            try {
                java.time.LocalDateTime startOfDay = java.time.LocalDateTime.of(java.time.LocalDate.now(),
                        java.time.LocalTime.MIN);
                java.time.LocalDateTime endOfDay = java.time.LocalDateTime.of(java.time.LocalDate.now(),
                        java.time.LocalTime.MAX);
                Double personalRevenue = hoaDonRepository.sumTongTienByMaNVBetween(userId, startOfDay, endOfDay);
                Long personalBills = hoaDonRepository.countByMaNVAndNgayLapBetween(userId, startOfDay, endOfDay);
                model.addAttribute("personalRevenueToday", personalRevenue != null ? personalRevenue : 0.0);
                model.addAttribute("personalBillsToday", personalBills != null ? personalBills : 0);
            } catch (Exception e) {
                model.addAttribute("personalRevenueToday", 0.0);
                model.addAttribute("personalBillsToday", 0);
            }
        }

        try {
            java.time.LocalDate today = java.time.LocalDate.now();
            java.util.List<String> labels = new java.util.ArrayList<>();
            java.util.List<Double> values = new java.util.ArrayList<>();
            for (int i = 6; i >= 0; i--) {
                java.time.LocalDate day = today.minusDays(i);
                java.time.LocalDateTime start = java.time.LocalDateTime.of(day, java.time.LocalTime.MIN);
                java.time.LocalDateTime end = java.time.LocalDateTime.of(day, java.time.LocalTime.MAX);
                Double v = hoaDonRepository.sumTongTienBetween(start, end);
                labels.add(day.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM")));
                values.add(v == null ? 0.0 : v);
            }
            model.addAttribute("chartLabels", labels);
            model.addAttribute("chartValues", values);
        } catch (Exception e) {
            model.addAttribute("chartLabels", java.util.Arrays.asList("", "", "", "", "", "", ""));
            model.addAttribute("chartValues", java.util.Arrays.asList(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        }

        return "home/index";
    }
}
