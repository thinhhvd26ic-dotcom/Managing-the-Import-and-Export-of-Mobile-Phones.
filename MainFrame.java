package gui;

import bus.KhoBUS;
import dto.ChiTietPhieu;
import dto.DienThoaiCu;
import dto.DienThoaiMoi;
import dto.SanPham;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private final KhoBUS bus = new KhoBUS();
    private final DecimalFormat df = new DecimalFormat("#,###");
    private List<SanPham> dsSanPhamHienTai = new ArrayList<>();

    // Tab 1: Sản phẩm
    private JTextField txtMa, txtTen, txtHang, txtGiaNhap, txtGiaBan, txtTon, txtThuocTinhRieng, txtTimKiem;
    private JComboBox<String> cboLoai;
    private JLabel lblThuocTinhRieng;
    private DefaultTableModel modelSP;
    private JTable tblSP;

    // Tab 2: Nhập kho
    private DefaultTableModel modelKhoNhap, modelGioNhap;
    private JTable tblKhoNhap, tblGioNhap;
    private JTextField txtMaPN, txtNCC, txtSLNhap, txtGiaNhapPhieu;
    private final List<ChiTietPhieu> gioNhap = new ArrayList<>();

    // Tab 3: Xuất kho
    private DefaultTableModel modelKhoXuat, modelGioXuat;
    private JTable tblKhoXuat, tblGioXuat;
    private JTextField txtMaPX, txtKhachHang, txtSLXuat, txtGiaXuatPhieu;
    private final List<ChiTietPhieu> gioXuat = new ArrayList<>();

    // Tab 4: Thống kê
    private JLabel lblTongSP, lblTongTon, lblTongGiaTri;
    private DefaultTableModel modelSapHet, modelLichSu;

    public MainFrame() {
        setTitle("HỆ THỐNG QUẢN LÝ XUẤT NHẬP KHO ĐIỆN THOẠI (OOP)");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.addTab("1. Quản lý Sản phẩm", createSanPhamPanel());
        tabs.addTab("2. Nhập kho", createNhapKhoPanel());
        tabs.addTab("3. Xuất kho", createXuatKhoPanel());
        tabs.addTab("4. Thống kê & Lịch sử", createThongKePanel());

        tabs.addChangeListener(e -> loadAllData());
        add(tabs);

        loadAllData();
    }

    // ==================== TAB 1: QUẢN LÝ SẢN PHẨM ====================
    private JPanel createSanPhamPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 4, 10, 8));
        txtMa = new JTextField();
        txtTen = new JTextField();
        txtHang = new JTextField();
        txtGiaNhap = new JTextField();
        txtGiaBan = new JTextField();
        txtTon = new JTextField("0");
        cboLoai = new JComboBox<>(new String[]{"MOI", "CU"});
        lblThuocTinhRieng = new JLabel("Bảo hành (tháng):");
        txtThuocTinhRieng = new JTextField("12");

        cboLoai.addActionListener(e -> {
            if ("MOI".equals(cboLoai.getSelectedItem())) {
                lblThuocTinhRieng.setText("Bảo hành (tháng):");
                txtThuocTinhRieng.setText("12");
            } else {
                lblThuocTinhRieng.setText("Phần trăm pin (%):");
                txtThuocTinhRieng.setText("90");
            }
        });

        form.add(new JLabel("Mã SP:")); form.add(txtMa);
        form.add(new JLabel("Tên điện thoại:")); form.add(txtTen);
        form.add(new JLabel("Hãng sản xuất:")); form.add(txtHang);
        form.add(new JLabel("Loại máy:")); form.add(cboLoai);
        form.add(new JLabel("Giá nhập (VNĐ):")); form.add(txtGiaNhap);
        form.add(new JLabel("Giá bán (VNĐ):")); form.add(txtGiaBan);
        form.add(new JLabel("Số lượng tồn:")); form.add(txtTon);
        form.add(lblThuocTinhRieng); form.add(txtThuocTinhRieng);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới");
        txtTimKiem = new JTextField(18);
        JButton btnTim = new JButton("Tìm kiếm");

        btnPanel.add(btnThem); btnPanel.add(btnSua); btnPanel.add(btnXoa); btnPanel.add(btnLamMoi);
        btnPanel.add(new JLabel("   Tìm:")); btnPanel.add(txtTimKiem); btnPanel.add(btnTim);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(form, BorderLayout.CENTER);
        top.add(btnPanel, BorderLayout.SOUTH);

        modelSP = new DefaultTableModel(new String[]{"Mã SP", "Tên điện thoại", "Hãng", "Giá nhập", "Giá bán", "Tồn kho", "Loại", "Chi tiết (Đa hình)"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tblSP = new JTable(modelSP);
        tblSP.setRowHeight(24);

        tblSP.getSelectionModel().addListSelectionListener(e -> {
            int row = tblSP.getSelectedRow();
            if (row >= 0 && row < dsSanPhamHienTai.size()) {
                SanPham sp = dsSanPhamHienTai.get(row);
                txtMa.setText(sp.getMaSP());
                txtMa.setEditable(false);
                txtTen.setText(sp.getTenSP());
                txtHang.setText(sp.getHangSX());
                txtGiaNhap.setText(String.valueOf((long) sp.getGiaNhap()));
                txtGiaBan.setText(String.valueOf((long) sp.getGiaBan()));
                txtTon.setText(String.valueOf(sp.getSoLuongTon()));
                cboLoai.setSelectedItem(sp.getLoaiSP());
                if (sp instanceof DienThoaiMoi) {
                    txtThuocTinhRieng.setText(String.valueOf(((DienThoaiMoi) sp).getThoiGianBaoHanh()));
                } else {
                    txtThuocTinhRieng.setText(String.valueOf(((DienThoaiCu) sp).getPhanTramPin()));
                }
            }
        });

        btnThem.addActionListener(e -> {
            SanPham sp = getSanPhamFromForm();
            if (sp == null) return;
            String kq = bus.themSanPham(sp);
            if ("OK".equals(kq)) {
                JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
                clearFormSP();
                loadAllData();
            } else JOptionPane.showMessageDialog(this, kq, "Lỗi", JOptionPane.ERROR_MESSAGE);
        });

        btnSua.addActionListener(e -> {
            SanPham sp = getSanPhamFromForm();
            if (sp == null) return;
            String kq = bus.suaSanPham(sp);
            if ("OK".equals(kq)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                clearFormSP();
                loadAllData();
            } else JOptionPane.showMessageDialog(this, kq, "Lỗi", JOptionPane.ERROR_MESSAGE);
        });

        btnXoa.addActionListener(e -> {
            String ma = txtMa.getText().trim();
            if (ma.isEmpty()) { JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần xóa!"); return; }
            int cf = JOptionPane.showConfirmDialog(this, "Xóa sản phẩm " + ma + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (cf == JOptionPane.YES_OPTION) {
                String kq = bus.xoaSanPham(ma);
                if ("OK".equals(kq)) {
                    JOptionPane.showMessageDialog(this, "Đã xóa!");
                    clearFormSP();
                    loadAllData();
                } else JOptionPane.showMessageDialog(this, kq, "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnLamMoi.addActionListener(e -> { clearFormSP(); loadAllData(); });
        btnTim.addActionListener(e -> fillTableSP(bus.timKiemSanPham(txtTimKiem.getText().trim())));

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblSP), BorderLayout.CENTER);
        return panel;
    }

    private SanPham getSanPhamFromForm() {
        try {
            String ma = txtMa.getText().trim();
            String ten = txtTen.getText().trim();
            String hang = txtHang.getText().trim();
            double giaNhap = Double.parseDouble(txtGiaNhap.getText().trim());
            double giaBan = Double.parseDouble(txtGiaBan.getText().trim());
            int ton = Integer.parseInt(txtTon.getText().trim());
            int rieng = Integer.parseInt(txtThuocTinhRieng.getText().trim());
            if ("MOI".equals(cboLoai.getSelectedItem())) {
                return new DienThoaiMoi(ma, ten, hang, giaNhap, giaBan, ton, rieng);
            } else {
                return new DienThoaiCu(ma, ten, hang, giaNhap, giaBan, ton, rieng);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số hợp lệ cho Giá, Tồn kho và Bảo hành/Pin!");
            return null;
        }
    }

    private void clearFormSP() {
        txtMa.setText(""); txtMa.setEditable(true);
        txtTen.setText(""); txtHang.setText("");
        txtGiaNhap.setText(""); txtGiaBan.setText("");
        txtTon.setText("0"); txtTimKiem.setText("");
        tblSP.clearSelection();
    }

    // ==================== TAB 2: NHẬP KHO ====================
    private JPanel createNhapKhoPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 12, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Bên trái: Chọn sản phẩm từ kho
        JPanel left = new JPanel(new BorderLayout(5, 5));
        left.setBorder(BorderFactory.createTitledBorder("1. Chọn sản phẩm cần nhập"));
        modelKhoNhap = new DefaultTableModel(new String[]{"Mã SP", "Tên SP", "Tồn", "Giá nhập"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tblKhoNhap = new JTable(modelKhoNhap);

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSLNhap = new JTextField("5", 5);
        txtGiaNhapPhieu = new JTextField(10);
        JButton btnThemGio = new JButton("Thêm vào phiếu >>");
        addPanel.add(new JLabel("SL:")); addPanel.add(txtSLNhap);
        addPanel.add(new JLabel("Đơn giá:")); addPanel.add(txtGiaNhapPhieu);
        addPanel.add(btnThemGio);

        tblKhoNhap.getSelectionModel().addListSelectionListener(e -> {
            int row = tblKhoNhap.getSelectedRow();
            if (row >= 0 && row < dsSanPhamHienTai.size()) {
                txtGiaNhapPhieu.setText(String.valueOf((long) dsSanPhamHienTai.get(row).getGiaNhap()));
            }
        });

        left.add(new JScrollPane(tblKhoNhap), BorderLayout.CENTER);
        left.add(addPanel, BorderLayout.SOUTH);

        // Bên phải: Thông tin phiếu nhập
        JPanel right = new JPanel(new BorderLayout(5, 5));
        right.setBorder(BorderFactory.createTitledBorder("2. Chi tiết Phiếu Nhập"));
        JPanel info = new JPanel(new GridLayout(2, 2, 5, 5));
        txtMaPN = new JTextField("PN" + System.currentTimeMillis() % 10000);
        txtNCC = new JTextField("Nhà phân phối chính hãng");
        info.add(new JLabel("Mã phiếu nhập:")); info.add(txtMaPN);
        info.add(new JLabel("Nhà cung cấp:")); info.add(txtNCC);

        modelGioNhap = new DefaultTableModel(new String[]{"Mã SP", "Tên SP", "SL", "Đơn giá", "Thành tiền"}, 0);
        tblGioNhap = new JTable(modelGioNhap);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnXoaGio = new JButton("Xóa giỏ");
        JButton btnXacNhan = new JButton("Xác nhận NHẬP KHO");
        bottom.add(btnXoaGio); bottom.add(btnXacNhan);

        right.add(info, BorderLayout.NORTH);
        right.add(new JScrollPane(tblGioNhap), BorderLayout.CENTER);
        right.add(bottom, BorderLayout.SOUTH);

        btnThemGio.addActionListener(e -> {
            int row = tblKhoNhap.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Chọn sản phẩm bên trái!"); return; }
            try {
                SanPham sp = dsSanPhamHienTai.get(row);
                int sl = Integer.parseInt(txtSLNhap.getText().trim());
                double gia = Double.parseDouble(txtGiaNhapPhieu.getText().trim());
                if (sl <= 0 || gia < 0) { JOptionPane.showMessageDialog(this, "SL phải > 0!"); return; }
                themVaoGio(gioNhap, sp, sl, gia);
                refreshTableGio(modelGioNhap, gioNhap);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số lượng hoặc đơn giá không hợp lệ!");
            }
        });

        btnXoaGio.addActionListener(e -> { gioNhap.clear(); refreshTableGio(modelGioNhap, gioNhap); });

        btnXacNhan.addActionListener(e -> {
            String kq = bus.nhapKho(txtMaPN.getText(), txtNCC.getText(), gioNhap);
            if ("OK".equals(kq)) {
                JOptionPane.showMessageDialog(this, "Nhập kho thành công! Tồn kho đã được cập nhật.");
                gioNhap.clear();
                refreshTableGio(modelGioNhap, gioNhap);
                txtMaPN.setText("PN" + System.currentTimeMillis() % 10000);
                loadAllData();
            } else JOptionPane.showMessageDialog(this, kq, "Lỗi", JOptionPane.ERROR_MESSAGE);
        });

        panel.add(left); panel.add(right);
        return panel;
    }

    // ==================== TAB 3: XUẤT KHO ====================
    private JPanel createXuatKhoPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 12, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel left = new JPanel(new BorderLayout(5, 5));
        left.setBorder(BorderFactory.createTitledBorder("1. Chọn sản phẩm cần xuất"));
        modelKhoXuat = new DefaultTableModel(new String[]{"Mã SP", "Tên SP", "Tồn", "Giá bán"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tblKhoXuat = new JTable(modelKhoXuat);

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSLXuat = new JTextField("1", 5);
        txtGiaXuatPhieu = new JTextField(10);
        JButton btnThemGio = new JButton("Thêm vào phiếu >>");
        addPanel.add(new JLabel("SL:")); addPanel.add(txtSLXuat);
        addPanel.add(new JLabel("Đơn giá:")); addPanel.add(txtGiaXuatPhieu);
        addPanel.add(btnThemGio);

        tblKhoXuat.getSelectionModel().addListSelectionListener(e -> {
            int row = tblKhoXuat.getSelectedRow();
            if (row >= 0 && row < dsSanPhamHienTai.size()) {
                txtGiaXuatPhieu.setText(String.valueOf((long) dsSanPhamHienTai.get(row).getGiaBan()));
            }
        });

        left.add(new JScrollPane(tblKhoXuat), BorderLayout.CENTER);
        left.add(addPanel, BorderLayout.SOUTH);

        JPanel right = new JPanel(new BorderLayout(5, 5));
        right.setBorder(BorderFactory.createTitledBorder("2. Chi tiết Phiếu Xuất"));
        JPanel info = new JPanel(new GridLayout(2, 2, 5, 5));
        txtMaPX = new JTextField("PX" + System.currentTimeMillis() % 10000);
        txtKhachHang = new JTextField("Khách lẻ");
        info.add(new JLabel("Mã phiếu xuất:")); info.add(txtMaPX);
        info.add(new JLabel("Khách hàng / Đại lý:")); info.add(txtKhachHang);

        modelGioXuat = new DefaultTableModel(new String[]{"Mã SP", "Tên SP", "SL", "Đơn giá", "Thành tiền"}, 0);
        tblGioXuat = new JTable(modelGioXuat);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnXoaGio = new JButton("Xóa giỏ");
        JButton btnXacNhan = new JButton("Xác nhận XUẤT KHO");
        bottom.add(btnXoaGio); bottom.add(btnXacNhan);

        right.add(info, BorderLayout.NORTH);
        right.add(new JScrollPane(tblGioXuat), BorderLayout.CENTER);
        right.add(bottom, BorderLayout.SOUTH);

        btnThemGio.addActionListener(e -> {
            int row = tblKhoXuat.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Chọn sản phẩm bên trái!"); return; }
            try {
                SanPham sp = dsSanPhamHienTai.get(row);
                int sl = Integer.parseInt(txtSLXuat.getText().trim());
                double gia = Double.parseDouble(txtGiaXuatPhieu.getText().trim());
                if (sl <= 0 || gia < 0) { JOptionPane.showMessageDialog(this, "SL phải > 0!"); return; }

                int daChon = 0;
                for (ChiTietPhieu ct : gioXuat) if (ct.getMaSP().equals(sp.getMaSP())) daChon += ct.getSoLuong();
                if (sl + daChon > sp.getSoLuongTon()) {
                    JOptionPane.showMessageDialog(this, "Không đủ tồn kho! Hiện chỉ còn: " + sp.getSoLuongTon());
                    return;
                }
                themVaoGio(gioXuat, sp, sl, gia);
                refreshTableGio(modelGioXuat, gioXuat);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số lượng hoặc đơn giá không hợp lệ!");
            }
        });

        btnXoaGio.addActionListener(e -> { gioXuat.clear(); refreshTableGio(modelGioXuat, gioXuat); });

        btnXacNhan.addActionListener(e -> {
            String kq = bus.xuatKho(txtMaPX.getText(), txtKhachHang.getText(), gioXuat);
            if ("OK".equals(kq)) {
                JOptionPane.showMessageDialog(this, "Xuất kho thành công! Tồn kho đã được trừ.");
                gioXuat.clear();
                refreshTableGio(modelGioXuat, gioXuat);
                txtMaPX.setText("PX" + System.currentTimeMillis() % 10000);
                loadAllData();
            } else JOptionPane.showMessageDialog(this, kq, "Lỗi", JOptionPane.ERROR_MESSAGE);
        });

        panel.add(left); panel.add(right);
        return panel;
    }

    // ==================== TAB 4: THỐNG KÊ & LỊCH SỬ ====================
    private JPanel createThongKePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 10));
        lblTongSP = new JLabel("", SwingConstants.CENTER);
        lblTongTon = new JLabel("", SwingConstants.CENTER);
        lblTongGiaTri = new JLabel("", SwingConstants.CENTER);
        Font f = new Font("Segoe UI", Font.BOLD, 15);
        for (JLabel l : new JLabel[]{lblTongSP, lblTongTon, lblTongGiaTri}) {
            l.setFont(f);
            l.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            l.setPreferredSize(new Dimension(200, 60));
            cards.add(l);
        }

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        split.setResizeWeight(0.4);

        modelSapHet = new DefaultTableModel(new String[]{"Mã SP", "Tên điện thoại", "Hãng", "Số lượng tồn"}, 0);
        JScrollPane sp1 = new JScrollPane(new JTable(modelSapHet));
        sp1.setBorder(BorderFactory.createTitledBorder("Cảnh báo sản phẩm sắp hết hàng (Tồn < 5)"));

        modelLichSu = new DefaultTableModel(new String[]{"Mã phiếu", "Loại giao dịch", "Ngày giờ", "Đối tác (NCC / Khách)", "Tổng tiền (VNĐ)"}, 0);
        JScrollPane sp2 = new JScrollPane(new JTable(modelLichSu));
        sp2.setBorder(BorderFactory.createTitledBorder("Lịch sử Nhập / Xuất kho"));

        split.setTopComponent(sp1);
        split.setBottomComponent(sp2);

        panel.add(cards, BorderLayout.NORTH);
        panel.add(split, BorderLayout.CENTER);
        return panel;
    }

    // ==================== HÀM HỖ TRỢ DÙNG CHUNG ====================
    private void themVaoGio(List<ChiTietPhieu> gio, SanPham sp, int sl, double gia) {
        for (ChiTietPhieu ct : gio) {
            if (ct.getMaSP().equals(sp.getMaSP())) {
                ct.setSoLuong(ct.getSoLuong() + sl);
                ct.setDonGia(gia);
                return;
            }
        }
        gio.add(new ChiTietPhieu(sp.getMaSP(), sp.getTenSP(), sl, gia));
    }

    private void refreshTableGio(DefaultTableModel model, List<ChiTietPhieu> gio) {
        model.setRowCount(0);
        for (ChiTietPhieu ct : gio) {
            model.addRow(new Object[]{ct.getMaSP(), ct.getTenSP(), ct.getSoLuong(), df.format(ct.getDonGia()), df.format(ct.getThanhTien())});
        }
    }

    private void loadAllData() {
        List<SanPham> list = bus.getAllSanPham();
        fillTableSP(list);

        modelKhoNhap.setRowCount(0);
        modelKhoXuat.setRowCount(0);
        modelSapHet.setRowCount(0);

        int tongTon = 0;
        double tongGiaTri = 0;

        for (SanPham sp : list) {
            modelKhoNhap.addRow(new Object[]{sp.getMaSP(), sp.getTenSP(), sp.getSoLuongTon(), df.format(sp.getGiaNhap())});
            modelKhoXuat.addRow(new Object[]{sp.getMaSP(), sp.getTenSP(), sp.getSoLuongTon(), df.format(sp.getGiaBan())});
            tongTon += sp.getSoLuongTon();
            tongGiaTri += sp.getSoLuongTon() * sp.getGiaNhap();
            if (sp.getSoLuongTon() < 5) {
                modelSapHet.addRow(new Object[]{sp.getMaSP(), sp.getTenSP(), sp.getHangSX(), sp.getSoLuongTon()});
            }
        }

        lblTongSP.setText("Tổng mẫu máy: " + list.size());
        lblTongTon.setText("Tổng máy tồn kho: " + tongTon);
        lblTongGiaTri.setText("Giá trị tồn: " + df.format(tongGiaTri) + " đ");

        modelLichSu.setRowCount(0);
        for (Object[] row : bus.getLichSuGiaoDich()) {
            row[4] = df.format((Double) row[4]);
            modelLichSu.addRow(row);
        }
    }

    private void fillTableSP(List<SanPham> list) {
        dsSanPhamHienTai = list;
        modelSP.setRowCount(0);
        for (SanPham sp : list) {
            modelSP.addRow(new Object[]{
                sp.getMaSP(), sp.getTenSP(), sp.getHangSX(),
                df.format(sp.getGiaNhap()), df.format(sp.getGiaBan()),
                sp.getSoLuongTon(), sp.getLoaiSP(), sp.getThongTinRieng()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
