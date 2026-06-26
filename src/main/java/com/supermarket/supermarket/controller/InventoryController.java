package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.dto.PhieuNhapDto;
import com.supermarket.supermarket.model.PhieuNhap;
import com.supermarket.supermarket.service.InventoryService;
import com.supermarket.supermarket.service.SanPhamService;
import com.supermarket.supermarket.repository.PhieuNhapRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private SanPhamService sanPhamService;

    @Autowired
    private PhieuNhapRepository phieuNhapRepository;

    @GetMapping
    public String list(@org.springframework.web.bind.annotation.RequestParam(value = "page", defaultValue = "0") int page,
                       @org.springframework.web.bind.annotation.RequestParam(value = "size", defaultValue = "10") int size,
                       Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.PhieuNhap> p =
                phieuNhapRepository.findAll(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1)));
        model.addAttribute("activePage", "inventory");
        model.addAttribute("phieuNhaps", p.getContent());
        model.addAttribute("suppliers", phieuNhapRepository.aggregateSuppliers());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "inventory/index";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        PhieuNhapDto dto = new PhieuNhapDto();
        dto.getChiTiets().add(new PhieuNhapDto.ChiTietNhapDto());

        model.addAttribute("phieuNhapDto", dto);
        model.addAttribute("sanPhams", sanPhamService.getAllSanPhams());
        return "inventory/add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute PhieuNhapDto phieuNhapDto, RedirectAttributes redirectAttributes, HttpSession session) {
        try {
            phieuNhapDto.getChiTiets().removeIf(item -> item.getMaSP() == null || item.getSoLuong() == null);

            if (phieuNhapDto.getChiTiets().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Phiếu nhập phải có ít nhất 1 sản phẩm!");
                return "redirect:/inventory/create";
            }

            Integer userId = null;
            Object u = session.getAttribute("user");
            if (u instanceof com.supermarket.supermarket.model.NhanVien nv) {
                userId = nv.getMaNV();
            }
            inventoryService.createPhieuNhap(phieuNhapDto, userId);
            redirectAttributes.addFlashAttribute("message", "Nhập hàng thành công! Tồn kho đã được cập nhật.");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi khi nhập hàng: " + e.getMessage());
        }
        return "redirect:/inventory";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable("id") Integer id, Model model) {
        PhieuNhap phieuNhap = inventoryService.getPhieuNhapById(id);
        if (phieuNhap == null) {
            return "redirect:/inventory";
        }
        model.addAttribute("phieuNhap", phieuNhap);
        model.addAttribute("chiTiets", inventoryService.getChiTietPhieuNhap(id));
        return "inventory/details";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error",
                "Tính năng chỉnh sửa phiếu nhập chưa được hỗ trợ (do ảnh hưởng tồn kho).");
        return "redirect:/inventory/details/" + id;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, Model model) {
        PhieuNhap phieuNhap = inventoryService.getPhieuNhapById(id);
        if (phieuNhap == null) {
            return "redirect:/inventory";
        }
        model.addAttribute("phieuNhap", phieuNhap);
        return "inventory/delete";
    }

    @PostMapping("/delete/{id}")
    public String deleteConfirm(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error",
                "Tính năng xóa phiếu nhập chưa được hỗ trợ (cần logic đảo ngược tồn kho).");
        return "redirect:/inventory";
    }
}
