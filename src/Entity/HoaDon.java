package Entity;

import java.time.LocalDateTime;

public class HoaDon {
    private String maHoaDon;
    private LocalDateTime ngayLap;
    private PhieuSuaChua maPhieuSuaChua;
    private KeToan maNhanVien;

    public HoaDon() {
    }

    public HoaDon(String maHoaDon, LocalDateTime ngayLap,
                  PhieuSuaChua maPhieuSuaChua, KeToan maNhanVien) {
        this.maHoaDon = maHoaDon;
        this.ngayLap = ngayLap;
        this.maPhieuSuaChua = maPhieuSuaChua;
        this.maNhanVien = maNhanVien;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public LocalDateTime getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(LocalDateTime ngayLap) {
        this.ngayLap = ngayLap;
    }

    public PhieuSuaChua getMaPhieuSuaChua() {
        return maPhieuSuaChua;
    }

    public void setMaPhieuSuaChua(PhieuSuaChua maPhieuSuaChua) {
        this.maPhieuSuaChua = maPhieuSuaChua;
    }

    public KeToan getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(KeToan maNhanVien) {
        this.maNhanVien = maNhanVien;
    }
}