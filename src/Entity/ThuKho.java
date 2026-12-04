package Entity;

import java.util.Date;

public class ThuKho extends NhanVien {

    public ThuKho() {
        super();
    }

    // Constructor rút gọn dùng cho phiếu nhập / kiểm kê
    public ThuKho(String maNhanVien, String hoTen, String soDienThoai) {
        super();
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
    }

    public ThuKho(String maNhanVien, String hoTen, String soDienThoai, String diaChi, Date ngayVaoLam, String trangThai) {
        super(maNhanVien, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai);
    }
}