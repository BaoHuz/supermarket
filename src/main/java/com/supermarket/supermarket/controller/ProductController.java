package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.model.SanPham;
import com.supermarket.supermarket.service.LoaiSanPhamService;
import com.supermarket.supermarket.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private SanPhamService sanPhamService;

    @Autowired
    private LoaiSanPhamService loaiSanPhamService;

    @GetMapping
    public String listProducts(@RequestParam(value = "page", defaultValue = "0") int page,
                               @RequestParam(value = "size", defaultValue = "10") int size,
                               Model model) {
        org.springframework.data.domain.Page<com.supermarket.supermarket.model.SanPham> p =
                sanPhamService.getSanPhams(org.springframework.data.domain.PageRequest.of(Math.max(page, 0), Math.max(size, 1)));
        model.addAttribute("activePage", "products");
        model.addAttribute("sanPhams", p.getContent());
        model.addAttribute("totalPages", p.getTotalPages());
        model.addAttribute("currentPage", p.getNumber());
        model.addAttribute("size", p.getSize());
        return "products/index";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("activePage", "products");
        model.addAttribute("sanPham", new SanPham());
        model.addAttribute("loaiSanPhams", loaiSanPhamService.getAllLoaiSanPhams());
        return "products/add";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("sanPham") SanPham sanPham,
            @RequestParam("imageFile") MultipartFile multipartFile,
            RedirectAttributes redirectAttributes) throws IOException {

        String fileName = StringUtils.cleanPath(Objects.requireNonNull(multipartFile.getOriginalFilename()));

        if (!fileName.isEmpty()) {
            sanPham.setHinhAnh("images/" + fileName);
            String uploadDir = "src/main/resources/static/images/";
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            try (InputStream inputStream = multipartFile.getInputStream()) {
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
        } else if (sanPham.getMaSP() != null) {
            SanPham existing = sanPhamService.getSanPhamById(sanPham.getMaSP());
            if (existing != null && (sanPham.getHinhAnh() == null || sanPham.getHinhAnh().isEmpty())) {
                sanPham.setHinhAnh(existing.getHinhAnh());
            }
        }

        sanPhamService.saveSanPham(sanPham);
        redirectAttributes.addFlashAttribute("message", "Lưu sản phẩm thành công!");
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        SanPham sanPham = sanPhamService.getSanPhamById(id);
        if (sanPham == null) {
            return "redirect:/products";
        }
        model.addAttribute("activePage", "products");
        model.addAttribute("sanPham", sanPham);
        model.addAttribute("loaiSanPhams", loaiSanPhamService.getAllLoaiSanPhams());
        return "products/edit";
    }

    @GetMapping("/details/{id}")
    public String viewDetails(@PathVariable("id") Integer id, Model model) {
        SanPham sanPham = sanPhamService.getSanPhamById(id);
        if (sanPham == null) {
            return "redirect:/products";
        }
        model.addAttribute("activePage", "products");
        model.addAttribute("sanPham", sanPham);
        return "products/details";
    }

    @GetMapping("/delete/{id}")
    public String showDeleteConfirmation(@PathVariable("id") Integer id, Model model) {
        SanPham sanPham = sanPhamService.getSanPhamById(id);
        if (sanPham == null) {
            return "redirect:/products";
        }
        model.addAttribute("activePage", "products");
        model.addAttribute("sanPham", sanPham);
        return "products/delete";
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            sanPhamService.deleteSanPham(id);
            redirectAttributes.addFlashAttribute("message", "Xóa sản phẩm thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Không thể xóa sản phẩm này (có thể đang có ràng buộc dữ liệu).");
        }
        return "redirect:/products";
    }
}
