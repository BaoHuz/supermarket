package com.supermarket.supermarket.service;

import com.supermarket.supermarket.model.NhanVien;
import com.supermarket.supermarket.repository.NhanVienRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final NhanVienRepository nhanVienRepository;

    public AuthService(NhanVienRepository nhanVienRepository) {
        this.nhanVienRepository = nhanVienRepository;
    }

    public Optional<NhanVien> authenticate(String username, String password) {
        NhanVien nv = nhanVienRepository.findByTaiKhoan(username);
        if (nv == null) return Optional.empty();
        if (nv.getMatKhau() == null) return Optional.empty();
        // stored password may be bcrypt-hashed; check accordingly
        String stored = nv.getMatKhau();
        if (stored == null) return Optional.empty();

        
        if (stored.startsWith("$2")) {
            try {
                if (BCrypt.checkpw(password, stored)) {
                    return Optional.of(nv);
                }
            } catch (IllegalArgumentException ex) {
               
            }
        }

        
        if (stored.equals(password)) {
            
            return Optional.of(nv);
        }
        return Optional.empty();
    }

    public NhanVien register(NhanVien nv) {
        if (nv.getMatKhau() != null && !nv.getMatKhau().isBlank() && !nv.getMatKhau().startsWith("$2")) {
            String hashed = BCrypt.hashpw(nv.getMatKhau(), BCrypt.gensalt(10));
            nv.setMatKhau(hashed);
        }

        if (nv.getMaNV() == null) {
            Integer max = nhanVienRepository.findMaxMaNV();
            nv.setMaNV((max == null) ? 1 : (max + 1));
        }
        return nhanVienRepository.save(nv);
    }
}
