package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.model.NhanVien;
import com.supermarket.supermarket.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("nv", new NhanVien());
        return "auth/login";
    }

    @PostMapping("/login")
    public String loginSubmit(@ModelAttribute("nv") NhanVien nv, HttpSession session, Model model) {
        return authService.authenticate(nv.getTaiKhoan(), nv.getMatKhau())
                .map(user -> {
                    session.setAttribute("user", user);
                    return "redirect:/";
                }).orElseGet(() -> {
                    model.addAttribute("error", "Tài khoản hoặc mật khẩu không đúng");
                    return "auth/login";
                });
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("nv", new NhanVien());
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute("nv") NhanVien nv, HttpSession session, Model model) {
        if (nv.getTaiKhoan() == null || nv.getMatKhau() == null) {
            model.addAttribute("error", "Vui lòng nhập đầy đủ thông tin");
            return "auth/register";
        }
        NhanVien saved = authService.register(nv);
        session.setAttribute("user", saved);
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
