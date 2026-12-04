package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import DB.connectSQL;
import Entity.NhanVien;
import Entity.TaiKhoan;

public class TaiKhoan_DAO {
    public TaiKhoan dangNhap(String tenDangNhap, String matKhau) throws SQLException {
        String sql = "SELECT tk.maTaiKhoan, tk.tenDangNhap, tk.matKhau, tk.loaiTaiKhoan, " +
                "nv.maNhanVien, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai " +
                "FROM TAI_KHOAN tk " +
                "LEFT JOIN NHAN_VIEN nv ON tk.maNhanVien = nv.maNhanVien " +
                "WHERE tk.tenDangNhap = ? AND tk.matKhau = ?";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            ps.setString(2, matKhau);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    NhanVien nv = null;
                    String maNV = rs.getString("maNhanVien");
                    if (maNV != null) {
                        nv = new NhanVien(
                                maNV,
                                rs.getString("hoTen"),
                                rs.getString("soDienThoai"),
                                rs.getString("diaChi"),
                                rs.getDate("ngayVaoLam"),
                                rs.getString("trangThai")
                        );
                    }

                    return new TaiKhoan(
                            rs.getString("maTaiKhoan"),
                            rs.getString("tenDangNhap"),
                            rs.getString("matKhau"),
                            rs.getString("loaiTaiKhoan"),
                            nv
                    );
                }
            }
        }
        return null;
    }
}