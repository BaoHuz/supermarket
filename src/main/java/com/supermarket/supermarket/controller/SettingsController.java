package com.supermarket.supermarket.controller;

import com.supermarket.supermarket.model.NhanVien;
import com.supermarket.supermarket.repository.NhanVienRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/settings")
public class SettingsController {

    private final NhanVienRepository nhanVienRepository;

    @Value("${spring.application.name:supermarket}")
    private String appName;

    @Value("${spring.datasource.url:}")
    private String datasourceUrl;

    public SettingsController(NhanVienRepository nhanVienRepository) {
        this.nhanVienRepository = nhanVienRepository;
    }

    @GetMapping
    public String index(HttpSession session, Model model) {
        model.addAttribute("activePage", "settings");
        Object u = session.getAttribute("user");
        model.addAttribute("user", u);
        model.addAttribute("appName", appName);
        model.addAttribute("datasourceUrl", datasourceUrl);
        model.addAttribute("javaVersion", System.getProperty("java.version"));
        return "settings/index";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam("currentPassword") String currentPassword,
                                 @RequestParam("newPassword") String newPassword,
                                 @RequestParam("confirmPassword") String confirmPassword,
                                 HttpSession session,
                                 RedirectAttributes ra) {
        Object u = session.getAttribute("user");
        if (!(u instanceof NhanVien)) {
            ra.addFlashAttribute("error", "Bạn cần đăng nhập");
            return "redirect:/login";
        }
        NhanVien nv = (NhanVien) u;
        NhanVien db = nhanVienRepository.findById(nv.getMaNV()).orElse(null);
        if (db == null) {
            ra.addFlashAttribute("error", "Không tìm thấy người dùng");
            return "redirect:/settings";
        }
        String stored = db.getMatKhau();
        boolean match = false;
        if (stored != null && stored.startsWith("$2")) {
            try {
                match = org.springframework.security.crypto.bcrypt.BCrypt.checkpw(currentPassword, stored);
            } catch (IllegalArgumentException ex) {
                match = false;
            }
        } else {
            match = stored != null && stored.equals(currentPassword);
        }
        if (!match) {
            ra.addFlashAttribute("error", "Mật khẩu hiện tại không đúng");
            return "redirect:/settings";
        }
        if (newPassword == null || newPassword.length() < 6) {
            ra.addFlashAttribute("error", "Mật khẩu mới phải từ 6 ký tự");
            return "redirect:/settings";
        }
        if (!newPassword.equals(confirmPassword)) {
            ra.addFlashAttribute("error", "Xác nhận mật khẩu không khớp");
            return "redirect:/settings";
        }
        String hashed = org.springframework.security.crypto.bcrypt.BCrypt.hashpw(newPassword, org.springframework.security.crypto.bcrypt.BCrypt.gensalt(10));
        db.setMatKhau(hashed);
        nhanVienRepository.save(db);
        session.setAttribute("user", db);
        ra.addFlashAttribute("message", "Đã đổi mật khẩu");
        return "redirect:/settings";
    }
}
