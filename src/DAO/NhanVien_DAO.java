package DAO;

import DB.connectSQL;
import Entity.NhanVien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhanVien_DAO {

    // 1. Lấy toàn bộ danh sách nhân viên từ bảng cha NHAN_VIEN
    public List<NhanVien> getAllNhanVien() throws SQLException {
        List<NhanVien> ds = new ArrayList<>();
        String sql = "SELECT nv.maNhanVien AS maNV, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, " +
                "tk.tenDangNhap, " +
                "COALESCE(tk.loaiTaiKhoan, " +
                "    CASE " +
                "        WHEN ktv.maKTV IS NOT NULL THEN N'Kỹ thuật viên' " +
                "        WHEN tkho.maNhanVien IS NOT NULL THEN N'Thủ kho' " +
                "        WHEN kt.maNhanVien IS NOT NULL THEN N'Kế toán' " +
                "        WHEN lt.maNhanVien IS NOT NULL THEN N'Lễ tân' " +
                "        ELSE N'Chưa phân loại' " +
                "    END) AS chucVu, " +
                "nv.trangThai " +
                "FROM NHAN_VIEN nv " +
                "LEFT JOIN TAI_KHOAN tk ON nv.maNhanVien = tk.maNhanVien " +
                "LEFT JOIN KY_THUAT_VIEN ktv ON nv.maNhanVien = ktv.maKTV " +
                "LEFT JOIN THU_KHO tkho ON nv.maNhanVien = tkho.maNhanVien " +
                "LEFT JOIN KE_TOAN kt ON nv.maNhanVien = kt.maNhanVien " +
                "LEFT JOIN LE_TAN lt ON nv.maNhanVien = lt.maNhanVien";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ds.add(new NhanVien(
                        rs.getString("maNV"),
                        rs.getString("hoTen"),
                        rs.getString("soDienThoai"),
                        rs.getString("diaChi"),
                        rs.getDate("ngayVaoLam"),
                        rs.getString("tenDangNhap"),
                        rs.getString("chucVu"),
                        rs.getString("trangThai")
                ));
            }
        }
        return ds;
    }

    private String phatSinhMaTaiKhoanTudong(Connection conn) throws SQLException {
        String sql = "SELECT MAX(maTaiKhoan) FROM TAI_KHOAN WHERE maTaiKhoan LIKE 'ACC%' AND LEN(maTaiKhoan) = 5";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next() && rs.getString(1) != null) {
                String maxMa = rs.getString(1);
                int so = Integer.parseInt(maxMa.substring(3));
                return String.format("ACC%02d", so + 1);
            }
        }
        return "ACC01";
    }

    // 2. Thêm nhân viên mới (Ghi vào NHAN_VIEN -> Bảng con -> TAI_KHOAN)
    public boolean themNhanVien(NhanVien nv, String matKhau) throws SQLException {
        Connection conn = null;
        try {
            conn = connectSQL.getConnection();
            conn.setAutoCommit(false);

            // Bước 1: Thêm thông tin chung vào bảng cha NHAN_VIEN
            String sqlNvCha = "INSERT INTO NHAN_VIEN (maNhanVien, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps1 = conn.prepareStatement(sqlNvCha)) {
                ps1.setString(1, nv.getMaNV());
                ps1.setString(2, nv.getHoTen());
                ps1.setString(3, nv.getSoDienThoai());
                ps1.setString(4, nv.getDiaChi());
                ps1.setDate(5, new java.sql.Date(nv.getNgayVaoLam().getTime()));
                ps1.setString(6, nv.getTrangThai());
                ps1.executeUpdate();
            }

            // Bước 2: Thêm khóa chính vào bảng con tương ứng
            String sqlNvCon = switch (nv.getChucVu()) {
                case "Kỹ thuật viên" -> "INSERT INTO KY_THUAT_VIEN (maKTV, tinhTrangCongViec) VALUES (?, N'Đang rảnh')";
                case "Thủ kho" -> "INSERT INTO THU_KHO (maNhanVien) VALUES (?)";
                case "Kế toán" -> "INSERT INTO KE_TOAN (maNhanVien) VALUES (?)";
                default -> "INSERT INTO LE_TAN (maNhanVien) VALUES (?)";
            };
            try (PreparedStatement ps2 = conn.prepareStatement(sqlNvCon)) {
                ps2.setString(1, nv.getMaNV());
                ps2.executeUpdate();
            }

            // Bước 3: Thêm tài khoản đăng nhập vào TAI_KHOAN
            String sqlTk = "INSERT INTO TAI_KHOAN (maTaiKhoan, tenDangNhap, matKhau, loaiTaiKhoan, maNhanVien) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps3 = conn.prepareStatement(sqlTk)) {
                ps3.setString(1, phatSinhMaTaiKhoanTudong(conn));
                ps3.setString(2, nv.getTenDangNhap());
                ps3.setString(3, matKhau);
                ps3.setString(4, nv.getChucVu());
                ps3.setString(5, nv.getMaNV());
                ps3.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException ex) {
            if (conn != null) conn.rollback();
            throw ex;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
        }
    }

    // 3. Cập nhật thông tin cá nhân trực tiếp trên bảng NHAN_VIEN
    public boolean capNhatNhanVien(NhanVien nv) throws SQLException {
        String sql = "UPDATE NHAN_VIEN SET hoTen = ?, soDienThoai = ?, diaChi = ?, ngayVaoLam = ? WHERE maNhanVien = ?";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nv.getHoTen());
            ps.setString(2, nv.getSoDienThoai());
            ps.setString(3, nv.getDiaChi());
            ps.setDate(4, new java.sql.Date(nv.getNgayVaoLam().getTime()));
            ps.setString(5, nv.getMaNV());
            return ps.executeUpdate() > 0;
        }
    }

    // 4. Cập nhật phân quyền trong TAI_KHOAN
    public boolean capNhatPhanQuyen(String maNV, String loaiTaiKhoanMoi) throws SQLException {
        String sql = "UPDATE TAI_KHOAN SET loaiTaiKhoan = ? WHERE maNhanVien = ?";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, loaiTaiKhoanMoi);
            ps.setString(2, maNV);
            return ps.executeUpdate() > 0;
        }
    }

    // 5. Xóa nhân viên (Xóa theo thứ tự: TAI_KHOAN -> Bảng con -> NHAN_VIEN)
    public boolean xoaNhanVien(String maNV, String chucVu) throws SQLException {
        Connection conn = null;
        try {
            conn = connectSQL.getConnection();
            conn.setAutoCommit(false);

            // Bước 1: Xóa tài khoản
            try (PreparedStatement ps1 = conn.prepareStatement("DELETE FROM TAI_KHOAN WHERE maNhanVien = ?")) {
                ps1.setString(1, maNV);
                ps1.executeUpdate();
            }

            // Bước 2: Xóa ở bảng con (Dùng prefix mã NV để xác định bảng con chính xác nhất kể cả khi đã phân quyền lại)
            String sqlXoaCon;
            if (maNV.startsWith("KTV")) {
                sqlXoaCon = "DELETE FROM KY_THUAT_VIEN WHERE maKTV = ?";
            } else if (maNV.startsWith("TK")) {
                sqlXoaCon = "DELETE FROM THU_KHO WHERE maNhanVien = ?";
            } else if (maNV.startsWith("KT")) {
                sqlXoaCon = "DELETE FROM KE_TOAN WHERE maNhanVien = ?";
            } else {
                sqlXoaCon = "DELETE FROM LE_TAN WHERE maNhanVien = ?";
            }

            try (PreparedStatement ps2 = conn.prepareStatement(sqlXoaCon)) {
                ps2.setString(1, maNV);
                ps2.executeUpdate();
            }

            // Bước 3: Xóa ở bảng cha NHAN_VIEN
            try (PreparedStatement ps3 = conn.prepareStatement("DELETE FROM NHAN_VIEN WHERE maNhanVien = ?")) {
                ps3.setString(1, maNV);
                ps3.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException ex) {
            if (conn != null) conn.rollback();
            throw ex;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
        }
    }
}