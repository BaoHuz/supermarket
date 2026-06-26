package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.service.CartService;
import com.supermarket.supermarket.service.SanPhamService;
import com.supermarket.supermarket.repository.KhachHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pos")
public class POSController {

    @Autowired
    private SanPhamService sanPhamService;

    @Autowired
    private CartService cartService;

    @Autowired
    private KhachHangRepository khachHangRepository;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("activePage", "pos");
        model.addAttribute("sanPhams", sanPhamService.getAllSanPhams());
        model.addAttribute("cartItems", cartService.getItems());
        model.addAttribute("totalAmount", cartService.getTotalAmount());
        model.addAttribute("khachHangs", khachHangRepository.findAll());
        return "pos/index";
    }

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable("id") Integer id) {
        cartService.addItem(id, 1);
        return "redirect:/pos";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") Integer id) {
        cartService.removeItem(id);
        return "redirect:/pos";
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam("id") Integer id, @RequestParam("quantity") int quantity) {
        cartService.updateItem(id, quantity);
        return "redirect:/pos";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam(value = "maKH", required = false) Integer maKH,
            jakarta.servlet.http.HttpSession session,
            RedirectAttributes redirectAttributes) {
        try {
            if (cartService.getItems().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Giỏ hàng đang trống!");
                return "redirect:/pos";
            }
            Integer userId = null;
            Object u = session.getAttribute("user");
            if (u instanceof com.supermarket.supermarket.model.NhanVien nv) {
                userId = nv.getMaNV();
            }
            if (userId == null) {
                redirectAttributes.addFlashAttribute("error", "Không xác định được nhân viên đang đăng nhập");
                return "redirect:/pos";
            }
            cartService.checkout(maKH, userId);
            redirectAttributes.addFlashAttribute("message", "Thanh toán thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi thanh toán: " + e.getMessage());
        }
        return "redirect:/pos";
    }
}
