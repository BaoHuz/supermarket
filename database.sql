CREATE DATABASE supermarket;
GO

USE supermarket;
GO
CREATE TABLE NhanVien (
  MaNV INT PRIMARY KEY,
  TenNV NVARCHAR(50),
  TaiKhoan VARCHAR(20),
  MatKhau VARCHAR(255),
  ChucVu NVARCHAR(20)
);
CREATE TABLE KhachHang (
  MaKH INT PRIMARY KEY,
  TenKH NVARCHAR(50),
  SDT VARCHAR(10),
  DiemTichLuy INT
);
CREATE TABLE LoaiSanPham (
  MaLoai INT PRIMARY KEY,
  TenLoai NVARCHAR(255)
);
CREATE TABLE SanPham (
  MaSP INT PRIMARY KEY,
  TenSP NVARCHAR(100),
  GiaVon DECIMAL(18,0),
  GiaBan DECIMAL(18,0),
  hinhanh VARCHAR(255),
  TonKho INT,
  MaLoai INT,
  FOREIGN KEY (MaLoai) REFERENCES LoaiSanPham(MaLoai)
);
CREATE TABLE HoaDon (
  MaHD INT PRIMARY KEY,
  NgayLap DATETIME,
  TongTien DECIMAL(18,0),
  MaNV INT,
  MaKH INT,
  FOREIGN KEY (MaNV) REFERENCES NhanVien(MaNV),
  FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH)
);
CREATE TABLE ChiTietHoaDon (
  MaHD INT,
  MaSP INT,
  SoLuong INT,
  DonGia DECIMAL(18,0),
  ThanhTien DECIMAL(18,0),
  PRIMARY KEY (MaHD, MaSP),
  FOREIGN KEY (MaHD) REFERENCES HoaDon(MaHD),
  FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
);
CREATE TABLE PhieuTraHang (
  MaPT INT PRIMARY KEY,
  NgayTra DATETIME,
  MaHD INT,
  MaNV INT,
  LyDoTra NVARCHAR(200),
  SoTienHoan DECIMAL(18,0),
  FOREIGN KEY (MaHD) REFERENCES HoaDon(MaHD),
  FOREIGN KEY (MaNV) REFERENCES NhanVien(MaNV)
);
CREATE TABLE PhieuNhap (
  MaPN INT PRIMARY KEY,
  NgayNhap DATETIME,
  TongTienNhap DECIMAL(18,0),
  MaNV INT,
  NhaCungCap NVARCHAR(100),
  FOREIGN KEY (MaNV) REFERENCES NhanVien(MaNV)
);
CREATE TABLE ChiTietPhieuNhap (
  MaPN INT,
  MaSP INT,
  SoLuongNhap INT,
  GiaNhap DECIMAL(18,0),
  PRIMARY KEY (MaPN, MaSP),
  FOREIGN KEY (MaPN) REFERENCES PhieuNhap(MaPN),
  FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
);
INSERT INTO NhanVien (MaNV, TenNV, TaiKhoan, MatKhau, ChucVu) VALUES
(1, N'Nguyễn Văn A', 'quanli', '$2a$10$<hash_cho_123>', N'Admin'),
(2, N'Trần Thị B', 'banhang', '$2a$10$<hash_cho_456>', N'Thu ngân'),
(3, N'Lê Văn C', 'nvkho', '$2a$10$<hash_cho_789>', N'Thủ kho');

INSERT INTO KhachHang (MaKH, TenKH, SDT, DiemTichLuy) VALUES
(1, N'Phạm Minh', '0901234567', 150),
(2, N'Đặng Thị Lan', '0918765432', 50),
(3, N'Khách Lẻ', NULL, 0);

INSERT INTO LoaiSanPham (MaLoai, TenLoai) VALUES
(10, N'Đồ uống giải khát'),
(20, N'Thực phẩm tươi sống'),
(30, N'Đồ ăn vặt');

INSERT INTO SanPham (MaSP, TenSP, GiaVon, GiaBan, hinhanh, TonKho, MaLoai) VALUES
(100, N'Nước ngọt Coca Cola 330ml', 5000, 10000, 'images/coca.jpg', 200, 10),
(101, N'Sữa tươi Vinamilk 1L', 20000, 28000, 'images/vinamilk.jpg', 150, 10),
(200, N'Trứng gà (vỉ 10 quả)', 25000, 35000, 'images/trungga.jpg', 50, 20),
(300, N'Bánh Snack Khoai Tây', 8000, 15000, 'images/snack.jpg', 120, 30);

INSERT INTO PhieuNhap (MaPN, NgayNhap, TongTienNhap, MaNV, NhaCungCap) VALUES
(1, '2024-10-20 09:00:00', 3000000, 3, N'Công ty Đồ Uống X'),
(2, '2024-10-25 14:30:00', 1250000, 3, N'Trại Trứng Y');

INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoLuongNhap, GiaNhap) VALUES
(1, 100, 100, 5000),
(1, 101, 50, 20000),
(2, 200, 50, 25000);

INSERT INTO HoaDon (MaHD, NgayLap, TongTien, MaNV, MaKH) VALUES
(10001, '2024-11-01 10:15:00', 63000, 2, 1), -- Khách hàng 1: Sữa (28k) + Trứng (35k) = 63k
(10002, '2024-11-01 15:30:00', 25000, 2, 3), -- Khách lẻ: Snack (15k) + Coca (10k) = 25k
(10003, '2024-11-02 08:45:00', 10000, 2, 2);

-- Chi tiết cho Hóa đơn 10001: (Sữa + Trứng)
INSERT INTO ChiTietHoaDon (MaHD, MaSP, SoLuong, DonGia, ThanhTien) VALUES
(10001, 101, 1, 28000, 28000),
(10001, 200, 1, 35000, 35000);

-- Chi tiết cho Hóa đơn 10002: (Snack + Coca)
INSERT INTO ChiTietHoaDon (MaHD, MaSP, SoLuong, DonGia, ThanhTien) VALUES
(10002, 300, 1, 15000, 15000),
(10002, 100, 1, 10000, 10000);

-- Chi tiết cho Hóa đơn 10003: (Coca)
INSERT INTO ChiTietHoaDon (MaHD, MaSP, SoLuong, DonGia, ThanhTien) VALUES
(10003, 100, 1, 10000, 10000);

INSERT INTO PhieuTraHang (MaPT, NgayTra, MaHD, MaNV, LyDoTra, SoTienHoan) VALUES
(501, '2024-11-03 11:00:00', 10003, 2, N'Khách hàng đổi ý', 10000);
