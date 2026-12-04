package Entity;

public class TaiKhoan {
    private String maTaiKhoan;
    private String tenDangNhap;
    private String matKhau;
    private String loaiTaiKhoan;
    private NhanVien nhanVien; // Chuyển từ String sang đối tượng NhanVien

    public TaiKhoan() {
    }

    // Constructor chuẩn OOP
    public TaiKhoan(String maTaiKhoan, String tenDangNhap, String matKhau, String loaiTaiKhoan, NhanVien nhanVien) {
        this.maTaiKhoan = maTaiKhoan;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.loaiTaiKhoan = loaiTaiKhoan;
        this.nhanVien = nhanVien;
    }

    public String getMaTaiKhoan() {
        return maTaiKhoan;
    }

    public void setMaTaiKhoan(String maTaiKhoan) {
        this.maTaiKhoan = maTaiKhoan;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getLoaiTaiKhoan() {
        return loaiTaiKhoan;
    }

    public void setLoaiTaiKhoan(String loaiTaiKhoan) {
        this.loaiTaiKhoan = loaiTaiKhoan;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    // --- Các hàm Helper giữ tương thích ngược với code giao diện cũ ---
    public String getMaNhanVien() {
        return (this.nhanVien != null) ? this.nhanVien.getMaNhanVien() : null;
    }

    public String getHoTen() {
        if (this.nhanVien != null && this.nhanVien.getHoTen() != null) {
            return this.nhanVien.getHoTen();
        }
        // Trường hợp tài khoản admin (nhanVien == null)
        if ("admin".equalsIgnoreCase(this.loaiTaiKhoan) || "admin".equalsIgnoreCase(this.tenDangNhap)) {
            return "Nguyễn Văn Hùng";
        }
        return "Quản trị viên";
    }
}