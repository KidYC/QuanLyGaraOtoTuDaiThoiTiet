package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import DB.connectSQL;
import Entity.KyThuatVien;

public class KyThuatVien_DAO {

    public List<KyThuatVien> getAllKyThuatVien() throws SQLException {
        List<KyThuatVien> ds = new ArrayList<>();
        String sql = "SELECT ktv.maKTV, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai, ktv.tinhTrangCongViec " +
                "FROM KY_THUAT_VIEN ktv " +
                "INNER JOIN NHAN_VIEN nv ON ktv.maKTV = nv.maNhanVien";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ds.add(new KyThuatVien(
                        rs.getString("maKTV"),
                        rs.getString("hoTen"),
                        rs.getString("soDienThoai"),
                        rs.getString("diaChi"),
                        rs.getDate("ngayVaoLam"),
                        rs.getString("trangThai"),
                        rs.getString("tinhTrangCongViec")
                ));
            }
        }
        return ds;
    }

    public KyThuatVien getKyThuatVienByMa(String maKTV) throws SQLException {
        String sql = "SELECT ktv.maKTV, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai, ktv.tinhTrangCongViec " +
                "FROM KY_THUAT_VIEN ktv " +
                "INNER JOIN NHAN_VIEN nv ON ktv.maKTV = nv.maNhanVien " +
                "WHERE ktv.maKTV = ?";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKTV);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new KyThuatVien(
                            rs.getString("maKTV"),
                            rs.getString("hoTen"),
                            rs.getString("soDienThoai"),
                            rs.getString("diaChi"),
                            rs.getDate("ngayVaoLam"),
                            rs.getString("trangThai"),
                            rs.getString("tinhTrangCongViec")
                    );
                }
            }
        }
        return null;
    }

    public List<KyThuatVien> getDanhSachKTVRanh() throws SQLException {
        List<KyThuatVien> ds = new ArrayList<>();
        // Lọc theo tinhTrangCongViec = N'Đang rảnh' ở bảng KY_THUAT_VIEN và trạng thái đang làm việc ở NHAN_VIEN
        String sql = "SELECT ktv.maKTV, nv.hoTen, nv.soDienThoai, nv.diaChi, nv.ngayVaoLam, nv.trangThai, ktv.tinhTrangCongViec " +
                "FROM KY_THUAT_VIEN ktv " +
                "INNER JOIN NHAN_VIEN nv ON ktv.maKTV = nv.maNhanVien " +
                "WHERE ktv.tinhTrangCongViec = N'Đang rảnh' AND nv.trangThai = N'Đang làm việc'";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ds.add(new KyThuatVien(
                        rs.getString("maKTV"),
                        rs.getString("hoTen"),
                        rs.getString("soDienThoai"),
                        rs.getString("diaChi"),
                        rs.getDate("ngayVaoLam"),
                        rs.getString("trangThai"),
                        rs.getString("tinhTrangCongViec")
                ));
            }
        }
        return ds;
    }
}