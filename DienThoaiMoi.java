package dto;

public class DienThoaiMoi extends SanPham {
    private int thoiGianBaoHanh; // Tính theo tháng

    public DienThoaiMoi(String maSP, String tenSP, String hangSX, double giaNhap, double giaBan, int soLuongTon, int thoiGianBaoHanh) {
        super(maSP, tenSP, hangSX, giaNhap, giaBan, soLuongTon);
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public int getThoiGianBaoHanh() { return thoiGianBaoHanh; }
    public void setThoiGianBaoHanh(int thoiGianBaoHanh) { this.thoiGianBaoHanh = thoiGianBaoHanh; }

    @Override
    public String getLoaiSP() {
        return "MOI";
    }

    @Override
    public String getThongTinRieng() {
        return "Bảo hành: " + thoiGianBaoHanh + " tháng";
    }
}
