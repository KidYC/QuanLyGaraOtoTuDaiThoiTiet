package DAO;
import DB.connectSQL;
import Entity.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class DAO_KeToan {

    public List<PhieuSuaChuaDaHoanThanh> layDanhSachPhieuSuaChuaDaHoanThanh()
            throws SQLException {

        List<PhieuSuaChuaDaHoanThanh> danhSach = new ArrayList<>();

        String sql = """
        SELECT
            PSC.maPhieuSuaChua,
            PSC.bienSo,
            KH.soDienThoai,
            NV.hoTen AS tenKyThuatVien,
            ISNULL(DV.tongTienDichVu, 0)
                + ISNULL(PT.tongTienPhuTung, 0) AS tongTien,
            PSC.trangThai
        FROM PHIEU_SUA_CHUA PSC

        LEFT JOIN XE X
            ON PSC.bienSo = X.bienSo

        LEFT JOIN KHACH_HANG KH
            ON X.maKhachHang = KH.maKhachHang

        LEFT JOIN KY_THUAT_VIEN KTV
            ON PSC.maKTV = KTV.maKTV

        LEFT JOIN NHAN_VIEN NV
            ON KTV.maKTV = NV.maNhanVien

        LEFT JOIN (
            SELECT
                maPhieuSuaChua,
                SUM(soLuong * donGia) AS tongTienDichVu
            FROM CHI_TIET_DICH_VU
            GROUP BY maPhieuSuaChua
        ) DV
            ON PSC.maPhieuSuaChua = DV.maPhieuSuaChua

        LEFT JOIN (
            SELECT
                maPhieuSuaChua,
                SUM(soLuong * donGia) AS tongTienPhuTung
            FROM CHI_TIET_PHIEU_SUA_CHUA
            GROUP BY maPhieuSuaChua
        ) PT
            ON PSC.maPhieuSuaChua = PT.maPhieuSuaChua

        WHERE PSC.trangThai = N'Hoàn thành'
        ORDER BY PSC.ngayLap DESC
        """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                PhieuSuaChuaDaHoanThanh p = new PhieuSuaChuaDaHoanThanh();

                PhieuSuaChua psc = new PhieuSuaChua();
                psc.setMaPhieuSuaChua(rs.getString("maPhieuSuaChua"));
                p.setMaPhieuSuaChua(psc);
                Xe xe = new Xe();
                xe.setBienSo(rs.getString("bienSo"));
                p.setBienSo(xe);
                p.setSoDienThoai(rs.getString("soDienThoai"));
                p.setHoTenKTV(rs.getString("tenKyThuatVien"));
                p.setTongTien(rs.getBigDecimal("tongTien"));
                p.setTrangThai(rs.getString("trangThai"));

                danhSach.add(p);
            }
        }

        return danhSach;
    }

    public List<ChiTietHoaDon> laydulieuchitiethoadonvathanhtoan() {
        List<ChiTietHoaDon> ds = new ArrayList<>();

        String sql = """
        
                SELECT
                                         HD.maHoaDon,
                                         PSC.maPhieuSuaChua,
                                         PSC.bienSo,
                                         CTPSC.maPhuTung,
                                         PT.tenPhuTung,
                                         CTPSC.soLuong,
                                         CTPSC.donGia,
                                         CTPSC.soLuong * CTPSC.donGia AS thanhTien
                                     FROM HOA_DON HD
                                     INNER JOIN PHIEU_SUA_CHUA PSC
                                         ON HD.maPhieuSuaChua = PSC.maPhieuSuaChua
                                     LEFT JOIN CHI_TIET_PHIEU_SUA_CHUA CTPSC
                                         ON PSC.maPhieuSuaChua = CTPSC.maPhieuSuaChua
                                     LEFT JOIN PHU_TUNG PT
                                         ON CTPSC.maPhuTung = PT.maPhuTung
                                     ORDER BY HD.maHoaDon DESC
        """;

        try (Connection con = DB.connectSQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ChiTietHoaDon ct = new ChiTietHoaDon();

                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getString("maHoaDon"));
                ct.setMaHoaDon(hd);

                PhieuSuaChua psc = new PhieuSuaChua();
                psc.setMaPhieuSuaChua(rs.getString("maPhieuSuaChua"));
                ct.setMaPhieuSuaChua(psc);

                Xe xe = new Xe();
                xe.setBienSo(rs.getString("bienSo"));
                ct.setBienSo(xe);

                PhuTung pt = new PhuTung();
                pt.setMaPhuTung(rs.getString("maPhuTung"));
                ct.setMaPhuTung(pt);
                ct.setTenPhuTung(rs.getString("tenPhuTung"));
                ct.setSoLuong(rs.getInt("soLuong"));
                ct.setDonGia(rs.getBigDecimal("donGia"));
                ct.setThanhTien(rs.getBigDecimal("thanhTien"));

                ds.add(ct);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ds;
    }
    public ThongTinThanhToan laythongtinthanhtoan()
            throws SQLException {

        String sql = """
        SELECT
            COALESCE((
                SELECT SUM(soLuong * donGia)
                FROM CHI_TIET_PHIEU_SUA_CHUA
            ), 0) AS tongTienPhuTung,

            COALESCE((
                SELECT SUM(thanhTien)
                FROM CHI_TIET_DICH_VU
            ), 0) AS tongTienDichVu,

            COALESCE((
                SELECT SUM(soLuong * donGia)
                FROM CHI_TIET_PHIEU_SUA_CHUA
            ), 0)
            +
            COALESCE((
                SELECT SUM(thanhTien)
                FROM CHI_TIET_DICH_VU
            ), 0) AS tongCong
        """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                ThongTinThanhToan tt = new ThongTinThanhToan();

                tt.setTongTienPhuTung(rs.getBigDecimal("tongTienPhuTung"));
                tt.setTongTienDichVu(rs.getBigDecimal("tongTienDichVu"));
                tt.setTongCong(rs.getBigDecimal("tongCong"));

                return tt;
            }
        }

        return null;
    }

    public boolean thanhToanHoaDon(
            String maHoaDon,
            BigDecimal soTien,
            String maPhuongThuc,
            String maNhanVien
    ) throws SQLException {

        String sql = """
                INSERT INTO THANH_TOAN
                    (maThanhToan, maHoaDon, soTienThanhToan,
                     maPhuongThuc, maNhanVien, trangThai)
                VALUES (?, ?, ?, ?, ?, N'Đã thanh toán')
                """;

        try (Connection conn = connectSQL.getConnection()) {

            conn.setAutoCommit(false);

            try {
                String maThanhToan = taoMaThanhToan(conn);

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, maThanhToan);
                    ps.setString(2, maHoaDon);
                    ps.setBigDecimal(3, soTien);
                    ps.setString(4, maPhuongThuc);
                    ps.setString(5, maNhanVien);

                    ps.executeUpdate();
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public String taoMaThanhToan(Connection conn) throws SQLException {

        String sql = """
                SELECT ISNULL(
                    MAX(TRY_CAST(SUBSTRING(maThanhToan, 3, LEN(maThanhToan)) AS INT)),
                    0
                ) + 1 AS soTiepTheo
                FROM THANH_TOAN
                WHERE maThanhToan LIKE 'TT%'
                """;

        try (
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                int soTiepTheo = rs.getInt("soTiepTheo");
                return String.format("TT%02d", soTiepTheo);
            }
        }

        return "TT01";
    }

    public int laySoHoaDonLonNhat() throws SQLException {

        String sql = """
                SELECT ISNULL(
                    MAX(TRY_CAST(SUBSTRING(maHoaDon, 3, 20) AS INT)),
                    0
                )
                FROM HOA_DON
                WHERE maHoaDon LIKE 'HD%'
                """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }
    public boolean themHoaDon(HoaDon hoaDon) throws SQLException {

        String sql = """
        INSERT INTO HOA_DON
            (maHoaDon, ngayLap, maPhuongThuc,
             maPhieuSuaChua, maNhanVien)
        VALUES (?, ?, ?, ?, ?)
        """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, hoaDon.getMaHoaDon());

            if (hoaDon.getNgayLap() != null) {
                ps.setTimestamp(
                        2,
                        Timestamp.valueOf(hoaDon.getNgayLap())
                );
            } else {
                ps.setNull(2, Types.TIMESTAMP);
            }

            if (hoaDon.getMaPhuongThuc() != null) {
                ps.setString(
                        3,
                        hoaDon.getMaPhuongThuc().getMaPhuongThuc()
                );
            } else {
                ps.setNull(3, Types.VARCHAR);
            }

            if (hoaDon.getMaPhieuSuaChua() != null) {
                ps.setString(
                        4,
                        hoaDon.getMaPhieuSuaChua().getMaPhieuSuaChua()
                );
            } else {
                ps.setNull(4, Types.VARCHAR);
            }

            if (hoaDon.getMaNhanVien() != null) {
                ps.setString(
                        5,
                        hoaDon.getMaNhanVien()
                                .getMaNhanVien()
                                .getMaNhanVien()
                );
            } else {
                ps.setNull(5, Types.VARCHAR);
            }

            return ps.executeUpdate() > 0;
        }
    }


    public List<ChiTietHoaDon> layChiTietTheoPhieuSuaChua(String maPSC)
            throws SQLException {

        List<ChiTietHoaDon> ds = new ArrayList<>();

        String sql = """
            SELECT
                DV.tenDichVu AS noiDung,
                1 AS soLuong,
                CTDV.donGia AS donGia,
                CTDV.donGia AS thanhTien,
                1 AS loaiSapXep
            FROM CHI_TIET_DICH_VU CTDV
            JOIN DICH_VU DV
                ON CTDV.maDichVu = DV.maDichVu
            WHERE CTDV.maPhieuSuaChua = ?

            UNION ALL

            SELECT
                PT.tenPhuTung AS noiDung,
                CTPSC.soLuong AS soLuong,
                CTPSC.donGia AS donGia,
                CTPSC.soLuong * CTPSC.donGia AS thanhTien,
                2 AS loaiSapXep
            FROM CHI_TIET_PHIEU_SUA_CHUA CTPSC
            JOIN PHU_TUNG PT
                ON CTPSC.maPhuTung = PT.maPhuTung
            WHERE CTPSC.maPhieuSuaChua = ?

            ORDER BY loaiSapXep, noiDung
            """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, maPSC);
            ps.setString(2, maPSC);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    ChiTietHoaDon ct = new ChiTietHoaDon();

                    ct.setNoiDung(rs.getString("noiDung"));
                    ct.setSoLuong(rs.getInt("soLuong"));
                    ct.setDonGia(rs.getBigDecimal("donGia"));
                    ct.setThanhTien(rs.getBigDecimal("thanhTien"));

                    ds.add(ct);
                }
            }
        }

        return ds;
    }

    public ThongTinHoaDon layThongTinChungTheoHoaDon(String maHoaDon)
            throws SQLException {

        String sql = """
        SELECT
            HD.maHoaDon,
            CONVERT(VARCHAR(10), HD.ngayLap, 103)
                + ' ' + CONVERT(VARCHAR(8), HD.ngayLap, 108) AS ngayLap,
            PSC.maPhieuSuaChua,
            KH.hoTen,
            PSC.bienSo,
            KH.soDienThoai,
            PT.tenPhuongThuc,
            CASE
                WHEN EXISTS (
                    SELECT 1
                    FROM THANH_TOAN TT
                    WHERE TT.maHoaDon = HD.maHoaDon
                )
                THEN N'Đã thanh toán'
                ELSE N'Chờ thanh toán'
            END AS trangThai
        FROM HOA_DON HD
        INNER JOIN PHIEU_SUA_CHUA PSC
            ON HD.maPhieuSuaChua = PSC.maPhieuSuaChua
        LEFT JOIN KHACH_HANG KH
            ON KH.bienSo = PSC.bienSo
        LEFT JOIN PHUONG_THUC_THANH_TOAN PT
            ON HD.maPhuongThuc = PT.maPhuongThuc
        WHERE HD.maHoaDon = ?
        """;

        try (Connection conn = connectSQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maHoaDon);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    HoaDon hd = new HoaDon();
                    hd.setMaHoaDon(rs.getString("maHoaDon"));

                    PhieuSuaChua psc = new PhieuSuaChua();
                    psc.setMaPhieuSuaChua(
                            rs.getString("maPhieuSuaChua")
                    );

                    Xe xe = new Xe();
                    xe.setBienSo(rs.getString("bienSo"));

                    return new ThongTinHoaDon(
                            hd,
                            rs.getString("ngayLap"),
                            psc,
                            rs.getString("hoTen"),
                            xe,
                            rs.getString("soDienThoai"),
                            rs.getString("tenPhuongThuc"),
                            rs.getString("trangThai")
                    );
                }
            }
        }
        return null;
    }
    public List<ChiTietHoaDon> layChiTietTheoMaHoaDon(String maHoaDon)
            throws SQLException {

        List<ChiTietHoaDon> ds = new ArrayList<>();

        String sql = """
        SELECT
            HD.maHoaDon,
            PSC.maPhieuSuaChua,
            PSC.bienSo,
            CTDV.maDichVu AS maNoiDung,
            DV.tenDichVu AS tenNoiDung,
            CTDV.soLuong,
            CTDV.donGia,
            CTDV.thanhTien,
            1 AS loaiSapXep
        FROM HOA_DON HD
        INNER JOIN PHIEU_SUA_CHUA PSC
            ON HD.maPhieuSuaChua = PSC.maPhieuSuaChua
        INNER JOIN CHI_TIET_DICH_VU CTDV
            ON PSC.maPhieuSuaChua = CTDV.maPhieuSuaChua
        INNER JOIN DICH_VU DV
            ON CTDV.maDichVu = DV.maDichVu
        WHERE HD.maHoaDon = ?

        UNION ALL

        SELECT
            HD.maHoaDon,
            PSC.maPhieuSuaChua,
            PSC.bienSo,
            CTPSC.maPhuTung AS maNoiDung,
            PT.tenPhuTung AS tenNoiDung,
            CTPSC.soLuong,
            CTPSC.donGia,
            CTPSC.soLuong * CTPSC.donGia AS thanhTien,
            2 AS loaiSapXep
        FROM HOA_DON HD
        INNER JOIN PHIEU_SUA_CHUA PSC
            ON HD.maPhieuSuaChua = PSC.maPhieuSuaChua
        INNER JOIN CHI_TIET_PHIEU_SUA_CHUA CTPSC
            ON PSC.maPhieuSuaChua = CTPSC.maPhieuSuaChua
        INNER JOIN PHU_TUNG PT
            ON CTPSC.maPhuTung = PT.maPhuTung
        WHERE HD.maHoaDon = ?

        ORDER BY loaiSapXep, tenNoiDung
        """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, maHoaDon);
            ps.setString(2, maHoaDon);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    ChiTietHoaDon ct = new ChiTietHoaDon();

                    HoaDon hd = new HoaDon();
                    hd.setMaHoaDon(rs.getString("maHoaDon"));
                    ct.setMaHoaDon(hd);

                    PhieuSuaChua psc = new PhieuSuaChua();
                    psc.setMaPhieuSuaChua(
                            rs.getString("maPhieuSuaChua")
                    );
                    ct.setMaPhieuSuaChua(psc);

                    Xe xe = new Xe();
                    xe.setBienSo(rs.getString("bienSo"));
                    ct.setBienSo(xe);

                    PhuTung pt = new PhuTung();
                    pt.setMaPhuTung(rs.getString("maNoiDung"));
                    ct.setMaPhuTung(pt);

                    ct.setTenPhuTung(
                            rs.getString("tenNoiDung")
                    );

                    ct.setSoLuong(rs.getInt("soLuong"));
                    ct.setDonGia(rs.getBigDecimal("donGia"));
                    ct.setThanhTien(rs.getBigDecimal("thanhTien"));

                    ds.add(ct);
                }
            }
        }

        return ds;
    }
    public ThongTinThanhToan layThongTinThanhToanTheoHoaDon(
            String maHoaDon
    ) throws SQLException {

        String sql = """
        SELECT
            COALESCE((
                SELECT SUM(CTPSC.soLuong * CTPSC.donGia)
                FROM CHI_TIET_PHIEU_SUA_CHUA CTPSC
                WHERE CTPSC.maPhieuSuaChua = HD.maPhieuSuaChua
            ), 0) AS tongTienPhuTung,

            COALESCE((
                SELECT SUM(CTDV.thanhTien)
                FROM CHI_TIET_DICH_VU CTDV
                WHERE CTDV.maPhieuSuaChua = HD.maPhieuSuaChua
            ), 0) AS tongTienDichVu

        FROM HOA_DON HD
        WHERE HD.maHoaDon = ?
        """;

        try (
                Connection conn = connectSQL.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, maHoaDon);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    BigDecimal tongPhuTung =
                            rs.getBigDecimal("tongTienPhuTung");

                    BigDecimal tongDichVu =
                            rs.getBigDecimal("tongTienDichVu");

                    if (tongPhuTung == null) {
                        tongPhuTung = BigDecimal.ZERO;
                    }

                    if (tongDichVu == null) {
                        tongDichVu = BigDecimal.ZERO;
                    }

                    BigDecimal tongCong =
                            tongPhuTung.add(tongDichVu);

                    ThongTinThanhToan tt =
                            new ThongTinThanhToan();

                    tt.setTongTienPhuTung(tongPhuTung);
                    tt.setTongTienDichVu(tongDichVu);
                    tt.setTongCong(tongCong);

                    return tt;
                }
            }
        }

        return null;
    }
}