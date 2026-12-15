package dao;

import config.DBConnection;
import dto.ChiTietPhieu;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GiaoDichDAO {

    public boolean taoPhieuNhap(String maPN, String nhaCungCap, List<ChiTietPhieu> dsChiTiet) throws SQLException {
        String sqlPhieu = "INSERT INTO phieunhap(ma_pn, nha_cung_cap, tong_tien) VALUES(?,?,?)";
        String sqlCT = "INSERT INTO chitiet_phieunhap(ma_pn, ma_sp, so_luong, don_gia) VALUES(?,?,?,?)";
        String sqlUpdateKho = "UPDATE sanpham SET so_luong_ton = so_luong_ton + ? WHERE ma_sp = ?";

        double tongTien = 0;
        for (ChiTietPhieu ct : dsChiTiet) tongTien += ct.getThanhTien();

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Bắt đầu Transaction

            try (PreparedStatement psPhieu = conn.prepareStatement(sqlPhieu)) {
                psPhieu.setString(1, maPN);
                psPhieu.setString(2, nhaCungCap);
                psPhieu.setDouble(3, tongTien);
                psPhieu.executeUpdate();
            }

            try (PreparedStatement psCT = conn.prepareStatement(sqlCT);
                 PreparedStatement psKho = conn.prepareStatement(sqlUpdateKho)) {
                for (ChiTietPhieu ct : dsChiTiet) {
                    psCT.setString(1, maPN);
                    psCT.setString(2, ct.getMaSP());
                    psCT.setInt(3, ct.getSoLuong());
                    psCT.setDouble(4, ct.getDonGia());
                    psCT.executeUpdate();

                    psKho.setInt(1, ct.getSoLuong());
                    psKho.setString(2, ct.getMaSP());
                    psKho.executeUpdate();
                }
            }

            conn.commit(); // Thành công cả 3 bước
            return true;
        } catch (SQLException e) {
            if (conn != null) conn.rollback(); // Hủy toàn bộ nếu có lỗi
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public boolean taoPhieuXuat(String maPX, String khachHang, List<ChiTietPhieu> dsChiTiet) throws SQLException {
        String sqlPhieu = "INSERT INTO phieuxuat(ma_px, khach_hang, tong_tien) VALUES(?,?,?)";
        String sqlCT = "INSERT INTO chitiet_phieuxuat(ma_px, ma_sp, so_luong, don_gia) VALUES(?,?,?,?)";
        String sqlUpdateKho = "UPDATE sanpham SET so_luong_ton = so_luong_ton - ? WHERE ma_sp = ? AND so_luong_ton >= ?";

        double tongTien = 0;
        for (ChiTietPhieu ct : dsChiTiet) tongTien += ct.getThanhTien();

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement psPhieu = conn.prepareStatement(sqlPhieu)) {
                psPhieu.setString(1, maPX);
                psPhieu.setString(2, khachHang);
                psPhieu.setDouble(3, tongTien);
                psPhieu.executeUpdate();
            }

            try (PreparedStatement psCT = conn.prepareStatement(sqlCT);
                 PreparedStatement psKho = conn.prepareStatement(sqlUpdateKho)) {
                for (ChiTietPhieu ct : dsChiTiet) {
                    psKho.setInt(1, ct.getSoLuong());
                    psKho.setString(2, ct.getMaSP());
                    psKho.setInt(3, ct.getSoLuong());
                    int updated = psKho.executeUpdate();
                    if (updated == 0) {
                        throw new SQLException("Sản phẩm " + ct.getMaSP() + " không đủ tồn kho!");
                    }

                    psCT.setString(1, maPX);
                    psCT.setString(2, ct.getMaSP());
                    psCT.setInt(3, ct.getSoLuong());
                    psCT.setDouble(4, ct.getDonGia());
                    psCT.executeUpdate();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public List<Object[]> getLichSuGiaoDich() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT ma_pn AS ma, 'NHẬP KHO' AS loai, ngay_nhap AS ngay, nha_cung_cap AS doi_tac, tong_tien FROM phieunhap "
                   + "UNION ALL "
                   + "SELECT ma_px AS ma, 'XUẤT KHO' AS loai, ngay_xuat AS ngay, khach_hang AS doi_tac, tong_tien FROM phieuxuat "
                   + "ORDER BY ngay DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getString("ma"),
                    rs.getString("loai"),
                    rs.getTimestamp("ngay"),
                    rs.getString("doi_tac"),
                    rs.getDouble("tong_tien")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
