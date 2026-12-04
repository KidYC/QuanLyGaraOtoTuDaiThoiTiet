package Entity;

import java.sql.Date; // hoặc java.util.Date tùy file gốc của bạn

public class PhieuTiepNhan {
    private String maPhieuTiepNhan;
    private Date ngayTiepNhan;
    private String tinhTrangXe;
    private String yeuCauKH;
    private String trangThai;
    private Xe xe;
    private LeTan leTan; // Khóa ngoại trỏ tới bảng LE_TAN

    public PhieuTiepNhan() {}

    // Giữ lại Constructor cũ (không có LeTan) để không làm lỗi các màn hình khác
    public PhieuTiepNhan(String maPhieuTiepNhan, Date ngayTiepNhan, String tinhTrangXe,
                         String yeuCauKH, String trangThai, Xe xe) {
        this.maPhieuTiepNhan = maPhieuTiepNhan;
        this.ngayTiepNhan = ngayTiepNhan;
        this.tinhTrangXe = tinhTrangXe;
        this.yeuCauKH = yeuCauKH;
        this.trangThai = trangThai;
        this.xe = xe;
    }

    // Constructor đầy đủ theo SQL mới
    public PhieuTiepNhan(String maPhieuTiepNhan, Date ngayTiepNhan, String tinhTrangXe,
                         String yeuCauKH, String trangThai, Xe xe, LeTan leTan) {
        this(maPhieuTiepNhan, ngayTiepNhan, tinhTrangXe, yeuCauKH, trangThai, xe);
        this.leTan = leTan;
    }

    // Các getter/setter cũ của bạn giữ nguyên...
    public String getMaPhieuTiepNhan() { return maPhieuTiepNhan; }
    public void setMaPhieuTiepNhan(String maPhieuTiepNhan) { this.maPhieuTiepNhan = maPhieuTiepNhan; }
    public Date getNgayTiepNhan() { return ngayTiepNhan; }
    public void setNgayTiepNhan(Date ngayTiepNhan) { this.ngayTiepNhan = ngayTiepNhan; }
    public String getTinhTrangXe() { return tinhTrangXe; }
    public void setTinhTrangXe(String tinhTrangXe) { this.tinhTrangXe = tinhTrangXe; }
    public String getYeuCauKH() { return yeuCauKH; }
    public void setYeuCauKH(String yeuCauKH) { this.yeuCauKH = yeuCauKH; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public Xe getXe() { return xe; }
    public void setXe(Xe xe) { this.xe = xe; }

    public LeTan getLeTan() { return leTan; }
    public void setLeTan(LeTan leTan) { this.leTan = leTan; }

    public String getBienSo() {
        return (this.xe != null) ? this.xe.getBienSo() : "";
    }

    public String getMaNhanVien() {
        return (this.leTan != null) ? this.leTan.getMaNhanVien() : null;
    }
}