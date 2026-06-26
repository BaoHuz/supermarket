package com.supermarket.supermarket.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        String path = request.getRequestURI();
        
        if (path.startsWith("/css/") || path.startsWith("/images/") || path.startsWith("/js/") || path.startsWith("/webjars/") || path.equals("/login") || path.equals("/register") || path.equals("/logout") || path.equals("/error")) {
            return true;
        }

        if (path.equals("/")) {
            return true;
        }

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        Object u = session.getAttribute("user");
        String role = null;
        if (u instanceof com.supermarket.supermarket.model.NhanVien nv) {
            role = nv.getChucVu();
        }

        if ("Admin".equalsIgnoreCase(role)) {
            return true;
        }

        if (role != null && (role.equals("Thu ngân") || role.equalsIgnoreCase("thu ngan") || role.equalsIgnoreCase("cashier"))) {
            if (path.startsWith("/pos") || path.startsWith("/invoices") || path.startsWith("/returns") || path.equals("/")) {
                return true;
            }
            if (path.startsWith("/customers")) {
                return true;
            }
            response.sendRedirect(request.getContextPath() + "/");
            return false;
        }

        if (role != null && (role.equals("Thủ kho") || role.equalsIgnoreCase("thu kho") || role.equalsIgnoreCase("warehouse"))) {
            if (path.startsWith("/inventory") || path.startsWith("/products") || path.startsWith("/categories") || path.equals("/")) {
                return true;
            }
            response.sendRedirect(request.getContextPath() + "/");
            return false;
        }

        response.sendRedirect(request.getContextPath() + "/");
        return false;
    }
}
