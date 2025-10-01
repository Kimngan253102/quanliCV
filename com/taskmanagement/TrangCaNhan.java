package com.taskmanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import com.example.database.UserDAO;

public class TrangCaNhan extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";
    
    private final int userId;
    private Connection connection;
    private JLabel lblUsername;
    private JLabel lblEmail;
    private JLabel lblRole;
    private JButton btnEdit;

    public TrangCaNhan(int userId) {
        this.userId = userId;
        initializeFrame();
        setupUI();
        connectDatabase();
        loadUserData();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Trang Cá Nhân");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));
        setLocationRelativeTo(null);
    }

    private void setupUI() {
        setupMenuBar();
        setupContent();
    }

    private void setupMenuBar() {
        JMenuBar menuBar = createMenuBar();
        setJMenuBar(menuBar);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu(" ☰ ");
        
        String[][] menuItems = {
            {" ☰ Trang chủ", "TrangChinh"},
            {" 📅 Lịch", "TrangLich"},
            {" ✅ Quản lý công việc", "QuanLyCongViec"},
            {" ✎ Cấu hình tài khoản", "CauHinhTaiKhoan"},
            {" ◑ Thống kê", "TrangThongKe"}
        };

        for (String[] item : menuItems) {
            JMenuItem menuItem = new JMenuItem(item[0]);
            menuItem.addActionListener(e -> handleMenuAction(item[1]));
            menu.add(menuItem);
        }

        menuBar.add(menu);
        return menuBar;
    }

    private void handleMenuAction(String destination) {
        dispose();
        switch (destination) {
            case "TrangChinh" -> new TrangChinh();
            case "TrangLich" -> new TrangLich().setVisible(true);
            case "QuanLyCongViec" -> new QuanLyCongViec();
            case "CauHinhTaiKhoan" -> new CauHinhTaiKhoan(userId);
            case "TrangThongKe" -> new TrangThongKe(userId);
        }
    }

    private void setupContent() {
        // Title
        JLabel lblTitle = new JLabel("Thông Tin Tài Khoản", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblTitle);

        // User information labels
        lblUsername = new JLabel("Username: ", SwingConstants.CENTER);
        lblEmail = new JLabel("Email: ", SwingConstants.CENTER);
        lblRole = new JLabel("Role: ", SwingConstants.CENTER);

        add(lblUsername);
        add(lblEmail);
        add(lblRole);

        // Edit button
        btnEdit = new JButton("Chỉnh sửa");
        btnEdit.addActionListener(e -> {
            new CauHinhTaiKhoan(userId);
            dispose();
        });
        add(btnEdit);
    }

    private void connectDatabase() {
        try {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (SQLException e) {
            showError("Lỗi kết nối cơ sở dữ liệu", e);
        }
    }

    private void loadUserData() {
        if (connection == null) return;

        String query = "SELECT username, email, role FROM users WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    updateUserInfo(rs);
                } else {
                    showError("Không tìm thấy người dùng", null);
                }
            }
        } catch (SQLException e) {
            showError("Lỗi tải dữ liệu người dùng", e);
        }
    }

    private void updateUserInfo(ResultSet rs) throws SQLException {
        lblUsername.setText("Username: " + rs.getString("username"));
        lblEmail.setText("Email: " + rs.getString("email"));
        lblRole.setText("Role: " + rs.getString("role"));
    }

    private void showError(String message, Exception e) {
        String fullMessage = e != null ? message + ": " + e.getMessage() : message;
        JOptionPane.showMessageDialog(this, fullMessage, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrangCaNhan(1));
    }
} 