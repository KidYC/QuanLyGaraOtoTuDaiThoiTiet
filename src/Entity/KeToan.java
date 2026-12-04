package Entity;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class KeToan extends NhanVien {

    public KeToan() {
        super();
    }

    // Constructor chuẩn kế thừa từ NhanVien
    public KeToan(String maNhanVien, String hoTen, String soDienThoai, String diaChi, Date ngayVaoLam, String trangThai) {
        super(maNhanVien, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai);
    }

    // Giữ lại Constructor cũ (nhận đối tượng NhanVien và LocalDateTime) để không làm lỗi View/DAO cũ
    public KeToan(NhanVien nv, LocalDateTime ngayVaoLam) {
        super();
        if (nv != null) {
            this.maNhanVien = nv.getMaNhanVien();
            this.hoTen = nv.getHoTen();
            this.soDienThoai = nv.getSoDienThoai();
            this.diaChi = nv.getDiaChi();
            this.trangThai = nv.getTrangThai();
        }
        if (ngayVaoLam != null) {
            this.ngayVaoLam = Date.from(ngayVaoLam.atZone(ZoneId.systemDefault()).toInstant());
        }
    }

    // Giữ lại setter nhận đối tượng NhanVien để tương thích code cũ của nhóm
    public void setMaNhanVien(NhanVien nv) {
        if (nv != null) {
            this.maNhanVien = nv.getMaNhanVien();
            this.hoTen = nv.getHoTen();
            this.soDienThoai = nv.getSoDienThoai();
            this.diaChi = nv.getDiaChi();
            this.ngayVaoLam = nv.getNgayVaoLam();
            this.trangThai = nv.getTrangThai();
        }
    }

    // Helper lấy mã nhân viên dạng String (gọi từ lớp cha)
    public String getMaKeToan() {
        return this.maNhanVien;
    }

    public void setMaKeToan(String maKeToan) {
        this.maNhanVien = maKeToan;
    }
}