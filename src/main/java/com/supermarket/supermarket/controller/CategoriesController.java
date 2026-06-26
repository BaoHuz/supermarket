package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.model.LoaiSanPham;
import com.supermarket.supermarket.repository.LoaiSanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")
public class CategoriesController {

    @Autowired
    private LoaiSanPhamRepository loaiSanPhamRepository;

    @GetMapping
    public String index(@org.springframework.web.bind.annotation.RequestParam(value = "page", defaultValue = "0") int page,
                        @org.springframework.web.bind.annotation.RequestParam(value = "size", defaultValue = "10") int size,
                        Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.LoaiSanPham> p =
                loaiSanPhamRepository.findAll(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1)));
        model.addAttribute("activePage", "categories");
        model.addAttribute("categories", p.getContent());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "categories/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("category", new LoaiSanPham());
        return "categories/add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("category") LoaiSanPham category, RedirectAttributes ra) {
        try {
            if (category.getMaLoai() == null) {
                Integer max = loaiSanPhamRepository.findAll().stream()
                        .mapToInt(LoaiSanPham::getMaLoai)
                        .max().orElse(0);
                category.setMaLoai(max + 1);
            }
            loaiSanPhamRepository.save(category);
            ra.addFlashAttribute("message", "Đã lưu loại sản phẩm");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi lưu: " + e.getMessage());
        }
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        LoaiSanPham cat = loaiSanPhamRepository.findById(id).orElse(null);
        if (cat == null) return "redirect:/categories";
        model.addAttribute("category", cat);
        return "categories/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("category") LoaiSanPham category, RedirectAttributes ra) {
        try {
            loaiSanPhamRepository.save(category);
            ra.addFlashAttribute("message", "Đã cập nhật loại sản phẩm");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi cập nhật: " + e.getMessage());
        }
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteConfirm(@PathVariable("id") Integer id, Model model) {
        LoaiSanPham cat = loaiSanPhamRepository.findById(id).orElse(null);
        if (cat == null) return "redirect:/categories";
        model.addAttribute("category", cat);
        return "categories/delete";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes ra) {
        try {
            loaiSanPhamRepository.deleteById(id);
            ra.addFlashAttribute("message", "Đã xóa loại sản phẩm");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi xóa: " + e.getMessage());
        }
        return "redirect:/categories";
    }
}
