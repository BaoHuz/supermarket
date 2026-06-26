package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.model.HoaDon;
import com.supermarket.supermarket.repository.HoaDonRepository;
import com.supermarket.supermarket.repository.ChiTietHoaDonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/invoices")
public class InvoicesController {

    @Autowired
    private HoaDonRepository hoaDonRepository;

    @Autowired
    private ChiTietHoaDonRepository chiTietHoaDonRepository;

    @GetMapping
    public String index(@org.springframework.web.bind.annotation.RequestParam(value = "page", defaultValue = "0") int page,
                        @org.springframework.web.bind.annotation.RequestParam(value = "size", defaultValue = "10") int size,
                        Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.HoaDon> p =
                hoaDonRepository.findAll(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1), org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "ngayLap")));
        model.addAttribute("activePage", "invoices");
        model.addAttribute("invoices", p.getContent());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "invoices/index";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable("id") Integer id, Model model) {
        HoaDon hd = hoaDonRepository.findById(id).orElse(null);
        if (hd == null) return "redirect:/invoices";
        model.addAttribute("invoice", hd);
        model.addAttribute("items", chiTietHoaDonRepository.findByMaHD(id));
        return "invoices/details";
    }

    @GetMapping("/create")
    public String create(RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Tạo hóa đơn thủ công chưa được hỗ trợ. Vui lòng dùng POS.");
        return "redirect:/invoices";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Chỉnh sửa hóa đơn chưa được hỗ trợ.");
        return "redirect:/invoices/details/" + id;
    }

    @GetMapping("/delete/{id}")
    public String deleteConfirm(@PathVariable("id") Integer id, Model model) {
        HoaDon hd = hoaDonRepository.findById(id).orElse(null);
        if (hd == null) return "redirect:/invoices";
        model.addAttribute("invoice", hd);
        return "invoices/delete";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Xóa hóa đơn chưa được hỗ trợ.");
        return "redirect:/invoices";
    }
}
