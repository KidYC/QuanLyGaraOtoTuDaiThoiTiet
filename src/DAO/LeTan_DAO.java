package DAO;

import DB.connectSQL;
import Entity.LeTan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LeTan_DAO {

    // Lấy toàn bộ danh sách Lễ tân
    public List<LeTan> getAllLeTan() throws SQLException {
        List<LeTan> ds = new ArrayList<>();
        String sql = "SELECT lt.maNhanVien, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai " +
                "FROM LE_TAN lt " +
                "INNER JOIN NHAN_VIEN nv ON lt.maNhanVien = nv.maNhanVien";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ds.add(new LeTan(
                        rs.getString("maNhanVien"),
                        rs.getString("hoTen"),
                        rs.getString("soDienThoai"),
                        rs.getString("diaChi"),
                        rs.getDate("ngayVaoLam"),
                        rs.getString("trangThai")
                ));
            }
        }
        return ds;
    }

    // Tìm Lễ tân theo mã nhân viên
    public LeTan getLeTanByMa(String maNhanVien) throws SQLException {
        String sql = "SELECT lt.maNhanVien, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai " +
                "FROM LE_TAN lt " +
                "INNER JOIN NHAN_VIEN nv ON lt.maNhanVien = nv.maNhanVien " +
                "WHERE lt.maNhanVien = ?";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maNhanVien);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new LeTan(
                            rs.getString("maNhanVien"),
                            rs.getString("hoTen"),
                            rs.getString("soDienThoai"),
                            rs.getString("diaChi"),
                            rs.getDate("ngayVaoLam"),
                            rs.getString("trangThai")
                    );
                }
            }
        }
        return null;
    }

    // Lấy danh sách Lễ tân đang làm việc (dùng để đổ vào JComboBox hoặc phân công)
    public List<LeTan> getDanhSachLeTanDangLamViec() throws SQLException {
        List<LeTan> ds = new ArrayList<>();
        String sql = "SELECT lt.maNhanVien, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai " +
                "FROM LE_TAN lt " +
                "INNER JOIN NHAN_VIEN nv ON lt.maNhanVien = nv.maNhanVien " +
                "WHERE nv.trangThai = N'Đang làm việc'";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ds.add(new LeTan(
                        rs.getString("maNhanVien"),
                        rs.getString("hoTen"),
                        rs.getString("soDienThoai"),
                        rs.getString("diaChi"),
                        rs.getDate("ngayVaoLam"),
                        rs.getString("trangThai")
                ));
            }
        }
        return ds;
    }
}