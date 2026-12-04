package Entity;

import java.util.Date;
import java.util.Objects;

public class NhanVien {
    protected String maNhanVien;
    protected String hoTen;
    protected String soDienThoai;
    protected String diaChi;
    protected Date ngayVaoLam;
    protected String trangThai;

    // Thuộc tính mở rộng phục vụ hiển thị GUI Quản lý nhân viên (lấy qua JOIN)
    private String tenDangNhap;
    private String chucVu;

    public NhanVien() {}

    // Constructor 6 tham số khớp đúng với bảng NHAN_VIEN trong SQL
    public NhanVien(String maNhanVien, String hoTen, String soDienThoai, String diaChi, Date ngayVaoLam, String trangThai) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.ngayVaoLam = ngayVaoLam;
        this.trangThai = trangThai;
    }

    // Giữ lại Constructor 8 tham số cũ để màn hình QuanLyNhanVien không bị lỗi
    public NhanVien(String maNhanVien, String hoTen, String soDienThoai, String diaChi,
                    Date ngayVaoLam, String tenDangNhap, String chucVu, String trangThai) {
        this(maNhanVien, hoTen, soDienThoai, diaChi, ngayVaoLam, trangThai);
        this.tenDangNhap = tenDangNhap;
        this.chucVu = chucVu;
    }

    // Giữ nguyên toàn bộ các hàm getter/setter cũ của bạn (bao gồm cả getMaNV/getMaNhanVien)
    public String getMaNV() { return maNhanVien; }
    public void setMaNV(String maNV) { this.maNhanVien = maNV; }
    public String getMaNhanVien() { return maNhanVien; }
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public Date getNgayVaoLam() { return ngayVaoLam; }
    public void setNgayVaoLam(Date ngayVaoLam) { this.ngayVaoLam = ngayVaoLam; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
    public String getChucVu() { return chucVu; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NhanVien nhanVien = (NhanVien) o;
        return Objects.equals(maNhanVien, nhanVien.maNhanVien);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maNhanVien);
    }

    @Override
    public String toString() {
        return hoTen;
    }
}