package dto;

public abstract class SanPham {
    private String maSP;
    private String tenSP;
    private String hangSX;
    private double giaNhap;
    private double giaBan;
    private int soLuongTon;

    public SanPham(String maSP, String tenSP, String hangSX, double giaNhap, double giaBan, int soLuongTon) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.hangSX = hangSX;
        this.giaNhap = giaNhap;
        this.giaBan = giaBan;
        this.soLuongTon = soLuongTon;
    }

    // Phương thức trừu tượng để lớp con ghi đè (Đa hình)
    public abstract String getLoaiSP();
    public abstract String getThongTinRieng();

    public String getMaSP() { return maSP; }
    public void setMaSP(String maSP) { this.maSP = maSP; }

    public String getTenSP() { return tenSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }

    public String getHangSX() { return hangSX; }
    public void setHangSX(String hangSX) { this.hangSX = hangSX; }

    public double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }

    public double getGiaBan() { return giaBan; }
    public void setGiaBan(double giaBan) { this.giaBan = giaBan; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }
}
