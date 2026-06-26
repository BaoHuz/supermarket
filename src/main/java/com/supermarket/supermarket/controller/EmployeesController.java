package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.repository.NhanVienRepository;
import com.supermarket.supermarket.model.NhanVien;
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
@RequestMapping("/employees")
public class EmployeesController {

    @Autowired
    private NhanVienRepository nhanVienRepository;

    @GetMapping
    public String index(@org.springframework.web.bind.annotation.RequestParam(value = "page", defaultValue = "0") int page,
                        @org.springframework.web.bind.annotation.RequestParam(value = "size", defaultValue = "10") int size,
                        Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.NhanVien> p =
                nhanVienRepository.findAll(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1)));
        model.addAttribute("activePage", "employees");
        model.addAttribute("employees", p.getContent());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "employees/index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("nv", new NhanVien());
        return "employees/add";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Integer id, Model model) {
        NhanVien nv = nhanVienRepository.findById(id).orElse(null);
        if (nv == null) return "redirect:/employees";
        model.addAttribute("nv", nv);
        return "employees/edit";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("nv") NhanVien nv, RedirectAttributes ra) {
        if (nv.getMaNV() == null) {
            Integer max = nhanVienRepository.findMaxMaNV();
            nv.setMaNV(max == null ? 1 : max + 1);
        }
        if (nv.getMatKhau() != null && !nv.getMatKhau().isBlank() && !nv.getMatKhau().startsWith("$2")) {
            nv.setMatKhau(org.springframework.security.crypto.bcrypt.BCrypt.hashpw(nv.getMatKhau(), org.springframework.security.crypto.bcrypt.BCrypt.gensalt(10)));
        }
        nhanVienRepository.save(nv);
        ra.addFlashAttribute("message", "Đã lưu nhân viên");
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String deleteConfirm(@PathVariable("id") Integer id, Model model) {
        NhanVien nv = nhanVienRepository.findById(id).orElse(null);
        if (nv == null) return "redirect:/employees";
        model.addAttribute("nv", nv);
        return "employees/delete";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes ra) {
        nhanVienRepository.deleteById(id);
        ra.addFlashAttribute("message", "Đã xóa nhân viên");
        return "redirect:/employees";
    }
}
