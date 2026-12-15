package dto;

public class DienThoaiCu extends SanPham {
    private int phanTramPin; // Tính theo %

    public DienThoaiCu(String maSP, String tenSP, String hangSX, double giaNhap, double giaBan, int soLuongTon, int phanTramPin) {
        super(maSP, tenSP, hangSX, giaNhap, giaBan, soLuongTon);
        this.phanTramPin = phanTramPin;
    }

    public int getPhanTramPin() { return phanTramPin; }
    public void setPhanTramPin(int phanTramPin) { this.phanTramPin = phanTramPin; }

    @Override
    public String getLoaiSP() {
        return "CU";
    }

    @Override
    public String getThongTinRieng() {
        return "Pin: " + phanTramPin + "%";
    }
}
