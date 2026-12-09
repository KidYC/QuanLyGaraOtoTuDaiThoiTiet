package DAO;

import DB.connectSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ThongKeDoanhThu_DAO {

    public static class ThongKeDoanhThuModel {
        private int thang;
        private int nam;
        private int tongSoHoaDon;
        private double doanhThu;

        public ThongKeDoanhThuModel(int thang, int nam, int tongSoHoaDon, double doanhThu) {
            this.thang = thang;
            this.nam = nam;
            this.tongSoHoaDon = tongSoHoaDon;
            this.doanhThu = doanhThu;
        }

        public int getThang() { return thang; }
        public int getNam() { return nam; }
        public int getTongSoHoaDon() { return tongSoHoaDon; }
        public double getDoanhThu() { return doanhThu; }
    }

    public List<ThongKeDoanhThuModel> layDanhSachDoanhThu() throws SQLException {
        List<ThongKeDoanhThuModel> list = new ArrayList<>();
        String sql = "SELECT MONTH(hd.ngayLap) AS thang, " +
                "YEAR(hd.ngayLap) AS nam, " +
                "COUNT(DISTINCT hd.maHoaDon) AS tongSoHoaDon, " +
                "ISNULL(SUM(ct.soLuong * ct.donGia), 0) AS doanhThu " +
                "FROM HOA_DON hd " +
                "INNER JOIN THANH_TOAN tt ON hd.maHoaDon = tt.maHoaDon AND tt.trangThai = N'Đã thanh toán' " +
                "LEFT JOIN CHI_TIET_HOA_DON ct ON hd.maHoaDon = ct.maHD " +
                "GROUP BY YEAR(hd.ngayLap), MONTH(hd.ngayLap) " +
                "ORDER BY nam DESC, thang DESC";

        try (Connection con = connectSQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new ThongKeDoanhThuModel(
                        rs.getInt("thang"),
                        rs.getInt("nam"),
                        rs.getInt("tongSoHoaDon"),
                        rs.getDouble("doanhThu")
                ));
            }
        }
        return list;
    }

    public List<Object[]> layDanhSachHoaDonTheoThangNam(int thang, int nam) throws SQLException {
        List<Object[]> ds = new ArrayList<>();
        String sql = "SELECT hd.maHoaDon, hd.ngayLap, psc.bienSo, kh.hoTen, " +
                "COALESCE(NULLIF(LTRIM(RTRIM(tt.ghiChu)), N''), tt.trangThai, N'Chưa thanh toán') AS hinhThucThanhToan, " +
                "nv.hoTen AS tenNhanVien, " +
                "ISNULL(SUM(ct.soLuong * ct.donGia), 0) AS tongTien " +
                "FROM HOA_DON hd " +
                "INNER JOIN THANH_TOAN tt ON hd.maHoaDon = tt.maHoaDon AND tt.trangThai = N'Đã thanh toán' " +
                "LEFT JOIN PHIEU_SUA_CHUA psc ON hd.maPhieuSuaChua = psc.maPhieuSuaChua " +
                "LEFT JOIN XE x ON psc.bienSo = x.bienSo " +
                "LEFT JOIN KHACH_HANG kh ON x.maKhachHang = kh.maKhachHang " +
                "LEFT JOIN NHAN_VIEN nv ON hd.maNhanVien = nv.maNhanVien " +
                "LEFT JOIN CHI_TIET_HOA_DON ct ON hd.maHoaDon = ct.maHD " +
                "WHERE MONTH(hd.ngayLap) = ? AND YEAR(hd.ngayLap) = ? " +
                "GROUP BY hd.maHoaDon, hd.ngayLap, psc.bienSo, kh.hoTen, tt.ghiChu, tt.trangThai, nv.hoTen " +
                "ORDER BY hd.ngayLap DESC";

        try (Connection con = connectSQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, thang);
            ps.setInt(2, nam);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ds.add(new Object[]{
                            rs.getString("maHoaDon"),
                            rs.getTimestamp("ngayLap"),
                            rs.getString("bienSo"),
                            rs.getString("hoTen"),
                            rs.getString("hinhThucThanhToan"),
                            rs.getString("tenNhanVien"),
                            rs.getDouble("tongTien")
                    });
                }
            }
        }
        return ds;
    }

    public List<Object[]> layChiTietHoaDon(String maHoaDon) throws SQLException {
        List<Object[]> ds = new ArrayList<>();
        String sql = "SELECT CASE WHEN maDichVu IS NOT NULL THEN N'Dịch vụ' ELSE N'Phụ tùng' END AS loai, " +
                "noiDung, soLuong, donGia, (soLuong * donGia) AS thanhTien " +
                "FROM CHI_TIET_HOA_DON " +
                "WHERE maHD = ?";

        try (Connection con = connectSQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maHoaDon);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ds.add(new Object[]{
                            rs.getString("loai"),
                            rs.getString("noiDung"),
                            rs.getInt("soLuong"),
                            rs.getDouble("donGia"),
                            rs.getDouble("thanhTien")
                    });
                }
            }
        }
        return ds;
    }
}