package Entity;

import java.util.Date;

public class LeTan extends NhanVien {

    public LeTan() {
        super();
    }

    public LeTan(String maNhanVien, String hoTen, String soDienThoai, String diaChi, Date ngayVaoLam, String trangThai) {
        super(maNhanVien, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai);
    }

    // Helper methods (ánh xạ về maNhanVien của lớp cha NhanVien)
    public String getMaLeTan() {
        return this.maNhanVien;
    }

    public void setMaLeTan(String maLeTan) {
        this.maNhanVien = maLeTan;
    }
}