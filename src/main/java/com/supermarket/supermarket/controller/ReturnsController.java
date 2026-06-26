package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.model.PhieuTraHang;
import com.supermarket.supermarket.repository.PhieuTraHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/returns")
public class ReturnsController {

    @Autowired
    private PhieuTraHangRepository phieuTraHangRepository;

    @GetMapping
    public String index(@org.springframework.web.bind.annotation.RequestParam(value = "page", defaultValue = "0") int page,
                        @org.springframework.web.bind.annotation.RequestParam(value = "size", defaultValue = "10") int size,
                        Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.PhieuTraHang> p =
                phieuTraHangRepository.findAll(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1)));
        model.addAttribute("activePage", "returns");
        model.addAttribute("returns", p.getContent());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "returns/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        PhieuTraHang pt = new PhieuTraHang();
        pt.setNgayTra(java.time.LocalDateTime.now());
        model.addAttribute("activePage", "returns");
        model.addAttribute("phieuTra", pt);
        return "returns/add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("phieuTra") PhieuTraHang pt, RedirectAttributes ra) {
        try {
            if (pt.getMaPT() == null) {
                Integer max = phieuTraHangRepository.findAll().stream()
                        .mapToInt(PhieuTraHang::getMaPT)
                        .max().orElse(0);
                pt.setMaPT(max + 1);
            }
            if (pt.getNgayTra() == null) {
                pt.setNgayTra(java.time.LocalDateTime.now());
            }
            phieuTraHangRepository.save(pt);
            ra.addFlashAttribute("message", "Đã lưu phiếu trả hàng");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi lưu: " + e.getMessage());
        }
        return "redirect:/returns";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        PhieuTraHang pt = phieuTraHangRepository.findById(id).orElse(null);
        if (pt == null) return "redirect:/returns";
        model.addAttribute("activePage", "returns");
        model.addAttribute("phieuTra", pt);
        return "returns/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("phieuTra") PhieuTraHang pt, RedirectAttributes ra) {
        try {
            phieuTraHangRepository.save(pt);
            ra.addFlashAttribute("message", "Đã cập nhật phiếu trả hàng");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi cập nhật: " + e.getMessage());
        }
        return "redirect:/returns";
    }

    @GetMapping("/delete/{id}")
    public String deleteConfirm(@PathVariable("id") Integer id, Model model) {
        PhieuTraHang pt = phieuTraHangRepository.findById(id).orElse(null);
        if (pt == null) return "redirect:/returns";
        model.addAttribute("activePage", "returns");
        model.addAttribute("phieuTra", pt);
        return "returns/delete";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes ra) {
        try {
            phieuTraHangRepository.deleteById(id);
            ra.addFlashAttribute("message", "Đã xóa phiếu trả hàng");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi xóa: " + e.getMessage());
        }
        return "redirect:/returns";
    }
}
