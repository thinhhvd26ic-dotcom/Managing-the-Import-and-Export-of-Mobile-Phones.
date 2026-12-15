package dao;

import config.DBConnection;
import dto.DienThoaiCu;
import dto.DienThoaiMoi;
import dto.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {

    public List<SanPham> getAll() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM sanpham ORDER BY ma_sp";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<SanPham> search(String keyword) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM sanpham WHERE ma_sp LIKE ? OR ten_sp LIKE ? OR hang_sx LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(SanPham sp) throws SQLException {
        String sql = "INSERT INTO sanpham(ma_sp, ten_sp, hang_sx, gia_nhap, gia_ban, so_luong_ton, loai_sp, thoi_gian_bao_hanh, phan_tram_pin) VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sp.getMaSP());
            ps.setString(2, sp.getTenSP());
            ps.setString(3, sp.getHangSX());
            ps.setDouble(4, sp.getGiaNhap());
            ps.setDouble(5, sp.getGiaBan());
            ps.setInt(6, sp.getSoLuongTon());
            ps.setString(7, sp.getLoaiSP());
            if (sp instanceof DienThoaiMoi) {
                ps.setInt(8, ((DienThoaiMoi) sp).getThoiGianBaoHanh());
                ps.setInt(9, 100);
            } else {
                ps.setInt(8, 0);
                ps.setInt(9, ((DienThoaiCu) sp).getPhanTramPin());
            }
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(SanPham sp) throws SQLException {
        String sql = "UPDATE sanpham SET ten_sp=?, hang_sx=?, gia_nhap=?, gia_ban=?, so_luong_ton=?, loai_sp=?, thoi_gian_bao_hanh=?, phan_tram_pin=? WHERE ma_sp=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sp.getTenSP());
            ps.setString(2, sp.getHangSX());
            ps.setDouble(3, sp.getGiaNhap());
            ps.setDouble(4, sp.getGiaBan());
            ps.setInt(5, sp.getSoLuongTon());
            ps.setString(6, sp.getLoaiSP());
            if (sp instanceof DienThoaiMoi) {
                ps.setInt(7, ((DienThoaiMoi) sp).getThoiGianBaoHanh());
                ps.setInt(8, 100);
            } else {
                ps.setInt(7, 0);
                ps.setInt(8, ((DienThoaiCu) sp).getPhanTramPin());
            }
            ps.setString(9, sp.getMaSP());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String maSP) throws SQLException {
        String sql = "DELETE FROM sanpham WHERE ma_sp=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSP);
            return ps.executeUpdate() > 0;
        }
    }

    private SanPham mapRow(ResultSet rs) throws SQLException {
        String loai = rs.getString("loai_sp");
        if ("MOI".equals(loai)) {
            return new DienThoaiMoi(
                rs.getString("ma_sp"), rs.getString("ten_sp"), rs.getString("hang_sx"),
                rs.getDouble("gia_nhap"), rs.getDouble("gia_ban"), rs.getInt("so_luong_ton"),
                rs.getInt("thoi_gian_bao_hanh")
            );
        } else {
            return new DienThoaiCu(
                rs.getString("ma_sp"), rs.getString("ten_sp"), rs.getString("hang_sx"),
                rs.getDouble("gia_nhap"), rs.getDouble("gia_ban"), rs.getInt("so_luong_ton"),
                rs.getInt("phan_tram_pin")
            );
        }
    }
}

