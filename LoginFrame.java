package view;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {
    private RoundedTextField txtUsername;
    private RoundedPasswordField txtPassword;
    private JCheckBox chkShowPass;
    private RoundedButton btnLogin;
    private RoundedButton btnExit;

    public LoginFrame() {
        setTitle("Đăng Nhập - Hệ Thống Quản Lý Kho Điện Thoại");
        setSize(780, 470);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // ==================== CỘT TRÁI: MINH HỌA SMARTPHONE ====================
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                // Nền Gradient xanh công nghệ
                GradientPaint bg = new GradientPaint(0, 0, new Color(15, 23, 42), w, h, new Color(14, 116, 214));
                g2.setPaint(bg);
                g2.fillRect(0, 0, w, h);

                // Các vòng sáng trang trí nền
                g2.setColor(new Color(56, 189, 248, 35));
                g2.fillOval(-50, -40, 220, 220);
                g2.setColor(new Color(99, 102, 241, 40));
                g2.fillOval(w - 130, h - 140, 200, 200);
                g2.setColor(new Color(255, 255, 255, 18));
                g2.fillOval(w / 2 - 85, 65, 170, 170);

                // --- Vẽ chiếc Smartphone ở giữa ---
                int px = w / 2 - 58;
                int py = 55;
                int pw = 116;
                int ph = 215;

                // Bóng đổ điện thoại
                g2.setColor(new Color(0, 0, 0, 70));
                g2.fillRoundRect(px + 8, py + 10, pw, ph, 26, 26);

                // Khung viền titan
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(px, py, pw, ph, 24, 24);
                g2.setStroke(new BasicStroke(2.2f));
                g2.setColor(new Color(148, 163, 184));
                g2.drawRoundRect(px, py, pw, ph, 24, 24);

                // Màn hình phát sáng bên trong
                GradientPaint screen = new GradientPaint(px, py, new Color(56, 189, 248), px + pw, py + ph, new Color(79, 70, 229));
                g2.setPaint(screen);
                g2.fillRoundRect(px + 6, py + 6, pw - 12, ph - 12, 18, 18);

                // Cụm Dynamic Island / Tai thỏ
                g2.setColor(new Color(15, 23, 42));
                g2.fillRoundRect(px + pw / 2 - 18, py + 12, 36, 9, 9, 9);

                // Giao diện mini quản lý kho trên màn hình điện thoại
                g2.setColor(new Color(255, 255, 255, 220));
                g2.fillRoundRect(px + 15, py + 34, pw - 30, 42, 10, 10);
                // Biểu đồ cột mini trong thẻ trắng
                g2.setColor(new Color(37, 99, 235));
                g2.fillRoundRect(px + 24, py + 56, 10, 14, 3, 3);
                g2.setColor(new Color(14, 165, 233));
                g2.fillRoundRect(px + 39, py + 47, 10, 23, 3, 3);
                g2.setColor(new Color(16, 185, 129));
                g2.fillRoundRect(px + 54, py + 41, 10, 29, 3, 3);
                g2.setColor(new Color(99, 102, 241));
                g2.fillRoundRect(px + 69, py + 50, 10, 20, 3, 3);
                g2.setColor(new Color(245, 158, 11));
                g2.fillRoundRect(px + 84, py + 44, 10, 26, 3, 3);

                // 2 thẻ danh mục mini bên dưới
                g2.setColor(new Color(255, 255, 255, 65));
                g2.fillRoundRect(px + 15, py + 86, pw - 30, 32, 8, 8);
                g2.fillRoundRect(px + 15, py + 126, pw - 30, 32, 8, 8);
                g2.setColor(Color.WHITE);
                g2.fillOval(px + 23, py + 95, 14, 14);
                g2.fillOval(px + 23, py + 135, 14, 14);
                g2.fillRoundRect(px + 44, py + 98, 46, 6, 4, 4);
                g2.fillRoundRect(px + 44, py + 138, 38, 6, 4, 4);

                // Thanh điều hướng đáy màn hình
                g2.setColor(new Color(255, 255, 255, 180));
                g2.fillRoundRect(px + pw / 2 - 20, py + ph - 16, 40, 4, 4, 4);

                // --- Chữ thương hiệu bên dưới điện thoại ---
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 21));
                drawCenteredString(g2, "PHONE WAREHOUSE", w, 310);

                g2.setColor(new Color(224, 242, 254));
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                drawCenteredString(g2, "Hệ thống Quản lý Xuất – Nhập kho", w, 336);
                drawCenteredString(g2, "Thiết bị Di động & Phụ kiện", w, 355);

                // Dòng hãng điện thoại ở đáy
                g2.setColor(new Color(186, 230, 253, 210));
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                drawCenteredString(g2, "APPLE  •  SAMSUNG  •  XIAOMI  •  OPPO", w, 405);

                g2.dispose();
            }

            private void drawCenteredString(Graphics2D g2, String text, int width, int y) {
                FontMetrics fm = g2.getFontMetrics();
                int x = (width - fm.stringWidth(text)) / 2;
                g2.drawString(text, x, y);
            }
        };
        leftPanel.setPreferredSize(new Dimension(340, 470));

        // ==================== CỘT PHẢI: FORM ĐĂNG NHẬP ====================
        JPanel rightPanel = new JPanel(null);
        rightPanel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("ĐĂNG NHẬP HỆ THỐNG");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(15, 23, 42));
        lblTitle.setBounds(50, 45, 340, 35);
        rightPanel.add(lblTitle);

        JLabel lblSub = new JLabel("Vui lòng nhập tài khoản quản trị kho điện thoại");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(100, 116, 139));
        lblSub.setBounds(50, 82, 340, 22);
        rightPanel.add(lblSub);

        // Tên đăng nhập
        JLabel lblUser = new JLabel("Tên đăng nhập");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUser.setForeground(new Color(51, 65, 85));
        lblUser.setBounds(50, 130, 200, 22);
        rightPanel.add(lblUser);

        txtUsername = new RoundedTextField();
        txtUsername.setText("admin");
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.setBounds(50, 156, 335, 42);
        rightPanel.add(txtUsername);

        // Mật khẩu
        JLabel lblPass = new JLabel("Mật khẩu");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPass.setForeground(new Color(51, 65, 85));
        lblPass.setBounds(50, 215, 200, 22);
        rightPanel.add(lblPass);

        txtPassword = new RoundedPasswordField();
        txtPassword.setText("123456");
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBounds(50, 241, 335, 42);
        rightPanel.add(txtPassword);

        // Checkbox hiện mật khẩu
        chkShowPass = new JCheckBox("Hiện mật khẩu");
        chkShowPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkShowPass.setForeground(new Color(71, 85, 105));
        chkShowPass.setBackground(Color.WHITE);
        chkShowPass.setFocusPainted(false);
        chkShowPass.setCursor(new Cursor(Cursor.HAND_CURSOR));
        chkShowPass.setBounds(47, 290, 150, 25);
        char defaultEcho = txtPassword.getEchoChar();
        chkShowPass.addActionListener(e -> {
            if (chkShowPass.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar(defaultEcho);
            }
        });
        rightPanel.add(chkShowPass);

        // Nút Đăng Nhập
        btnLogin = new RoundedButton("ĐĂNG NHẬP", new Color(14, 116, 214), new Color(2, 132, 199), Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBounds(50, 338, 200, 44);
        rightPanel.add(btnLogin);

        // Nút Thoát
        btnExit = new RoundedButton("Thoát", new Color(241, 245, 249), new Color(226, 232, 240), new Color(51, 65, 85));
        btnExit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnExit.setBounds(265, 338, 120, 44);
        rightPanel.add(btnExit);

        // Sự kiện nút bấm & phím Enter
        btnLogin.addActionListener(e -> xuLyDangNhap());
        txtPassword.addActionListener(e -> xuLyDangNhap());
        txtUsername.addActionListener(e -> txtPassword.requestFocus());
        btnExit.addActionListener(e -> System.exit(0));

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }

    private void xuLyDangNhap() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        // Kiểm tra tài khoản (nếu bài của bạn dùng mật khẩu khác hoặc kiểm tra từ SQL, hãy sửa tại đây)
        if (user.equals("admin") && pass.equals("123456")) {
            new MainFrame().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Sai tên đăng nhập hoặc mật khẩu!\n(Mặc định: admin / 123456)",
                "Đăng nhập thất bại",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==================== COMPONENT BO TRÒN TÙY CHỈNH ====================
    private static class RoundedTextField extends JTextField {
        private boolean focused = false;

        public RoundedTextField() {
            setOpaque(false);
            setBorder(new EmptyBorder(8, 14, 8, 14));
            addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) { focused = true; repaint(); }
                @Override public void focusLost(FocusEvent e) { focused = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(248, 250, 252));
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
            g2.setColor(focused ? new Color(14, 116, 214) : new Color(203, 213, 225));
            g2.setStroke(new BasicStroke(focused ? 1.8f : 1.2f));
            g2.draw(new RoundRectangle2D.Double(1, 1, getWidth() - 2, getHeight() - 2, 12, 12));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class RoundedPasswordField extends JPasswordField {
        private boolean focused = false;

        public RoundedPasswordField() {
            setOpaque(false);
            setBorder(new EmptyBorder(8, 14, 8, 14));
            addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) { focused = true; repaint(); }
                @Override public void focusLost(FocusEvent e) { focused = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(248, 250, 252));
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
            g2.setColor(focused ? new Color(14, 116, 214) : new Color(203, 213, 225));
            g2.setStroke(new BasicStroke(focused ? 1.8f : 1.2f));
            g2.draw(new RoundRectangle2D.Double(1, 1, getWidth() - 2, getHeight() - 2, 12, 12));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class RoundedButton extends JButton {
        private final Color baseColor;
        private final Color hoverColor;
        private boolean hovered = false;

        public RoundedButton(String text, Color baseColor, Color hoverColor, Color textColor) {
            super(text);
            this.baseColor = baseColor;
            this.hoverColor = hoverColor;
            setForeground(textColor);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hovered ? hoverColor : baseColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 12, 12));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
