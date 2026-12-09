package DAO;

import java.sql.*;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import DB.connectSQL;

public class TrangChu_DAO {

    public Map<String, Object> laySoLieuKPI() throws SQLException {
        Map<String, Object> data = new HashMap<>();
        String sql = "SELECT " +
                "(SELECT COUNT(*) FROM PHIEU_TIEP_NHAN WHERE trangThai = N'Đang xử lý') AS SoXeDangXuLy, " +
                "(SELECT COUNT(DISTINCT hd.maHoaDon) " +
                " FROM HOA_DON hd " +
                " INNER JOIN THANH_TOAN tt ON hd.maHoaDon = tt.maHoaDon AND tt.trangThai = N'Đã thanh toán' " +
                " WHERE MONTH(hd.ngayLap) = MONTH(GETDATE()) AND YEAR(hd.ngayLap) = YEAR(GETDATE())) AS SoHoaDonThangNay, " +
                "(SELECT ISNULL(SUM(ct.soLuong * ct.donGia), 0) " +
                " FROM HOA_DON hd " +
                " INNER JOIN THANH_TOAN tt ON hd.maHoaDon = tt.maHoaDon AND tt.trangThai = N'Đã thanh toán' " +
                " LEFT JOIN CHI_TIET_HOA_DON ct ON hd.maHoaDon = ct.maHD " +
                " WHERE MONTH(hd.ngayLap) = MONTH(GETDATE()) AND YEAR(hd.ngayLap) = YEAR(GETDATE())) AS DoanhThuThangNay, " +
                "(SELECT COUNT(*) FROM PHU_TUNG WHERE soLuongTon < 5) AS SoPhuTungSapHet";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                data.put("SoXeDangXuLy", rs.getInt("SoXeDangXuLy"));
                data.put("SoHoaDonThangNay", rs.getInt("SoHoaDonThangNay"));
                data.put("DoanhThuThangNay", rs.getDouble("DoanhThuThangNay"));
                data.put("SoPhuTungSapHet", rs.getInt("SoPhuTungSapHet"));
            }
        }
        return data;
    }

    public double[] layDoanhThu12Thang(int nam) throws SQLException {
        double[] doanhThu = new double[12];
        String sql = "SELECT MONTH(hd.ngayLap) AS Thang, " +
                "ISNULL(SUM(ct.soLuong * ct.donGia), 0) AS TongDoanhThu " +
                "FROM HOA_DON hd " +
                "INNER JOIN THANH_TOAN tt ON hd.maHoaDon = tt.maHoaDon AND tt.trangThai = N'Đã thanh toán' " +
                "LEFT JOIN CHI_TIET_HOA_DON ct ON hd.maHoaDon = ct.maHD " +
                "WHERE YEAR(hd.ngayLap) = ? " +
                "GROUP BY MONTH(hd.ngayLap)";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nam);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int thang = rs.getInt("Thang");
                    if (thang >= 1 && thang <= 12) {
                        doanhThu[thang - 1] = rs.getDouble("TongDoanhThu");
                    }
                }
            }
        }
        return doanhThu;
    }

    public int laySoXeDangXuLy() throws SQLException {
        String sql = "SELECT COUNT(*) AS SoLuong FROM PHIEU_TIEP_NHAN WHERE trangThai = N'Đang xử lý'";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("SoLuong");
            }
        }
        return 0;
    }

    public int laySoPhuTungSapHet() throws SQLException {
        String sql = "SELECT COUNT(*) AS SoLuong FROM PHU_TUNG WHERE soLuongTon < 5";
        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("SoLuong");
            }
        }
        return 0;
    }

    public Map<String, Integer> layTinhTrangXeTrongGara() throws SQLException {
        Map<String, Integer> ketQua = new LinkedHashMap<>();
        ketQua.put("Đang sửa", 0);
        ketQua.put("Chờ báo giá", 0);
        ketQua.put("Chờ phụ tùng", 0);
        ketQua.put("Hoàn thành", 0);

        String sql = "SELECT " +
                "SUM(CASE WHEN trangThai IN (N'Đang sửa chữa', N'Tạm dừng sửa chữa', N'Đang xử lý', N'Chờ kiểm tra chất lượng') THEN 1 ELSE 0 END) AS DangSua, " +
                "SUM(CASE WHEN trangThai IN (N'Đang chờ báo giá', N'Chờ xác nhận báo giá', N'Chờ báo giá') THEN 1 ELSE 0 END) AS ChoBaoGia, " +
                "SUM(CASE WHEN trangThai IN (N'Đang chờ xuất kho', N'Chờ xuất kho', N'Chờ phụ tùng') THEN 1 ELSE 0 END) AS ChoPhuTung, " +
                "SUM(CASE WHEN trangThai IN (N'Hoàn thành', N'Đã bàn giao') THEN 1 ELSE 0 END) AS HoanThanh " +
                "FROM PHIEU_SUA_CHUA";

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                ketQua.put("Đang sửa", rs.getInt("DangSua"));
                ketQua.put("Chờ báo giá", rs.getInt("ChoBaoGia"));
                ketQua.put("Chờ phụ tùng", rs.getInt("ChoPhuTung"));
                ketQua.put("Hoàn thành", rs.getInt("HoanThanh"));
            }
        }
        return ketQua;
    }
}