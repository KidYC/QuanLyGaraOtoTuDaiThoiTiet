package Entity;

import java.util.Date;

public class KyThuatVien extends NhanVien {
    private String tinhTrangCongViec;

    public KyThuatVien() {
        super();
    }

    // Constructor đầy đủ theo cấu trúc kế thừa mới
    public KyThuatVien(String maKTV, String hoTen, String soDienThoai, String diaChi,
                       Date ngayVaoLam, String trangThai, String tinhTrangCongViec) {
        super(maKTV, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai);
        this.tinhTrangCongViec = tinhTrangCongViec;
    }

    // Giữ lại Constructor 6 tham số cũ để không gãy các DAO/View đang gọi
    public KyThuatVien(String maKTV, String hoTen, String soDienThoai, String diaChi,
                       Date ngayVaoLam, String trangThai) {
        super(maKTV, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai);
    }

    // Map getMaKTV() về maNhanVien của lớp cha
    public String getMaKTV() {
        return this.maNhanVien;
    }

    public void setMaKTV(String maKTV) {
        this.maNhanVien = maKTV;
    }

    public String getTinhTrangCongViec() {
        return tinhTrangCongViec;
    }

    public void setTinhTrangCongViec(String tinhTrangCongViec) {
        this.tinhTrangCongViec = tinhTrangCongViec;
    }
}