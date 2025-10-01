package com.taskmanagement;

import javax.swing.*;
import com.example.database.UserDAO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class CauHinhTaiKhoan extends JFrame {
    private int userId;
    private JTextField txtEmail;
    private JPasswordField txtOldPassword, txtNewPassword, txtConfirmPassword;
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    public CauHinhTaiKhoan(int userId) {
        this.userId = userId;
        initializeUI();
        setupMenuBar();
        loadUserData();
        setVisible(true);
    }

    private void initializeUI() {
        setTitle("Cấu Hình Tài Khoản");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);

        // Thêm tiêu đề
        JLabel lblTitle = new JLabel("Cấu Hình Tài Khoản", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        // Tạo form
        createFormPanel();
        
        // Tạo panel nút
        createButtonPanel();
    }

    private void createFormPanel() {
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Thêm các trường thông tin
        JLabel lblUsername = new JLabel("Tên đăng nhập:");
        JLabel lblRole = new JLabel("Vai trò:");
        JLabel lblId = new JLabel("ID:");
        JLabel lblUsernameValue = new JLabel();
        JLabel lblRoleValue = new JLabel();
        JLabel lblIdValue = new JLabel();

        // Thêm các trường vào form
        addFormField(pnlForm, gbc, lblId, lblIdValue, 0);
        addFormField(pnlForm, gbc, lblUsername, lblUsernameValue, 1);
        addFormField(pnlForm, gbc, lblRole, lblRoleValue, 2);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        txtEmail = new JTextField(20);
        addFormField(pnlForm, gbc, lblEmail, txtEmail, 3);

        // Mật khẩu
        setupPasswordFields(pnlForm, gbc);

        add(pnlForm, BorderLayout.CENTER);
    }

    private void setupPasswordFields(JPanel pnlForm, GridBagConstraints gbc) {
        JLabel lblOldPassword = new JLabel("Mật khẩu hiện tại:");
        txtOldPassword = new JPasswordField(20);
        addFormField(pnlForm, gbc, lblOldPassword, txtOldPassword, 4);

        JLabel lblNewPassword = new JLabel("Mật khẩu mới:");
        txtNewPassword = new JPasswordField(20);
        addFormField(pnlForm, gbc, lblNewPassword, txtNewPassword, 5);

        JLabel lblConfirmPassword = new JLabel("Xác nhận mật khẩu mới:");
        txtConfirmPassword = new JPasswordField(20);
        addFormField(pnlForm, gbc, lblConfirmPassword, txtConfirmPassword, 6);
    }

    private void createButtonPanel() {
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnSave = new JButton("Lưu");
        JButton btnCancel = new JButton("Hủy");

        btnSave.addActionListener(e -> saveChanges());
        btnCancel.addActionListener(e -> dispose());

        pnlButtons.add(btnSave);
        pnlButtons.add(btnCancel);
        add(pnlButtons, BorderLayout.SOUTH);
    }

    // ... Các phương thức khác giữ nguyên ...

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CauHinhTaiKhoan(1));
    }
} 