package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.repository.KhachHangRepository;
import com.supermarket.supermarket.model.KhachHang;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customers")
public class CustomersController {

    @Autowired
    private KhachHangRepository khachHangRepository;

    @GetMapping
    public String index(@org.springframework.web.bind.annotation.RequestParam(value = "page", defaultValue = "0") int page,
                        @org.springframework.web.bind.annotation.RequestParam(value = "size", defaultValue = "10") int size,
                        Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.KhachHang> p =
                khachHangRepository.findAll(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1)));
        model.addAttribute("activePage", "customers");
        model.addAttribute("customers", p.getContent());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "customers/index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("activePage", "customers");
        model.addAttribute("kh", new KhachHang());
        return "customers/add";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Integer id, Model model) {
        KhachHang kh = khachHangRepository.findById(id).orElse(null);
        if (kh == null)
            return "redirect:/customers";
        model.addAttribute("activePage", "customers");
        model.addAttribute("kh", kh);
        return "customers/edit";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("kh") KhachHang kh, RedirectAttributes ra) {
        if (kh.getMaKH() == null) {
            Integer max = khachHangRepository.findAll().stream().mapToInt(KhachHang::getMaKH).max().orElse(1);
            kh.setMaKH(max + 1);
        }
        khachHangRepository.save(kh);
        ra.addFlashAttribute("message", "Đã lưu khách hàng");
        return "redirect:/customers";
    }

    @GetMapping("/delete/{id}")
    public String deleteConfirm(@PathVariable("id") Integer id, Model model) {
        KhachHang kh = khachHangRepository.findById(id).orElse(null);
        if (kh == null)
            return "redirect:/customers";
        model.addAttribute("activePage", "customers");
        model.addAttribute("kh", kh);
        return "customers/delete";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes ra) {
        khachHangRepository.deleteById(id);
        ra.addFlashAttribute("message", "Đã xóa khách hàng");
        return "redirect:/customers";
    }
}
