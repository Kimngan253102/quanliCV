package com.taskmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.imageio.ImageIO;
import java.io.IOException;
import com.example.database.Connect;
import com.example.database.UserDAO;

public class DangNhap extends JFrame {
    private static final String BACKGROUND_IMAGE_URL = "https://i.pinimg.com/736x/d6/1d/bf/d61dbf68fb1afabdb7a0737dc5dc116d.jpg";
    private JTextField txtTenDangNhap;
    private JPasswordField txtMatKhau;
    private JButton btnDangNhap;

    public DangNhap() {
        initializeFrame();
        setupBackgroundImage();
        createLoginForm();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Trang Đăng Nhập");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void setupBackgroundImage() {
        try {
            URL url = new URL(BACKGROUND_IMAGE_URL);
            Image backgroundImage = ImageIO.read(url);
            setContentPane(new BackgroundPanel(backgroundImage));
        } catch (IOException e) {
            e.printStackTrace();
            // Fallback to default background if image loading fails
            setContentPane(new JPanel());
        }
    }

    private void createLoginForm() {
        JPanel pnlMain = createMainPanel();
        JPanel pnlContainer = createContainerPanel(pnlMain);
        add(pnlContainer, BorderLayout.CENTER);
    }

    private JPanel createMainPanel() {
        JPanel pnlMain = new JPanel(new GridBagLayout());
        pnlMain.setOpaque(false);

        // Initialize components
        initializeComponents();

        // Add components to panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        addComponentsToPanel(pnlMain, gbc);

        return pnlMain;
    }

    private void initializeComponents() {
        // Text fields
        txtTenDangNhap = new JTextField(20);
        txtMatKhau = new JPasswordField(20);

        // Button
        btnDangNhap = createStyledButton();
        setupLoginAction();
    }

    private JButton createStyledButton() {
        JButton button = new JButton("Đăng nhập");
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(48, 63, 159));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 40));
        return button;
    }

    private void addComponentsToPanel(JPanel panel, GridBagConstraints gbc) {
        // Username label and field
        JLabel lblTenDangNhap = createStyledLabel("Tên đăng nhập: ");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblTenDangNhap, gbc);

        gbc.gridx = 1;
        panel.add(txtTenDangNhap, gbc);

        // Password label and field
        JLabel lblMatKhau = createStyledLabel("Mật khẩu: ");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblMatKhau, gbc);

        gbc.gridx = 1;
        panel.add(txtMatKhau, gbc);

        // Login button
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnDangNhap, gbc);
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        return label;
    }

    private JPanel createContainerPanel(JPanel mainPanel) {
        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        container.add(mainPanel, BorderLayout.CENTER);
        container.setBorder(BorderFactory.createLineBorder(new Color(169, 169, 169), 2));
        return container;
    }

    private void setupLoginAction() {
        btnDangNhap.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String tenDangNhap = txtTenDangNhap.getText();
        String matKhau = new String(txtMatKhau.getPassword());

        UserDAO userDAO = new UserDAO();
        if (userDAO.validateUser(tenDangNhap, matKhau)) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
            dispose();
            new TrangChinh();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Tên đăng nhập hoặc mật khẩu không đúng!",
                "Lỗi đăng nhập",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Background Panel inner class
    private static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(Image backgroundImage) {
            this.backgroundImage = backgroundImage;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DangNhap::new);
    }
} 