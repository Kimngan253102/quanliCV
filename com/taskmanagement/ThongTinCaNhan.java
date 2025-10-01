package com.taskmanagement;

import com.example.database.User;
import com.example.database.UserDAO;
import javax.swing.*;
import java.awt.*;

public class ThongTinCaNhan extends JFrame {
    private final String username;
    private User user;
    private static final String[] LABELS = {"ID:", "Tên đăng nhập:", "Email:", "Vai trò:"};

    public ThongTinCaNhan(String username) {
        this.username = username;
        if (loadUserData()) {
            initializeUI();
            setVisible(true);
        }
    }

    private boolean loadUserData() {
        UserDAO userDAO = new UserDAO();
        user = userDAO.getUserByUsername(username);
        
        if (user == null) {
            JOptionPane.showMessageDialog(null, 
                "Không thể lấy thông tin người dùng!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            dispose();
            return false;
        }
        return true;
    }

    private void initializeUI() {
        setupFrame();
        setupMenuBar();
        setupMainPanel();
    }

    private void setupFrame() {
        setTitle("Thông Tin Cá Nhân");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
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
            {" 📝 Thông báo", "QuanLyThongBao"},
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
            case "QuanLyThongBao" -> new QuanLyThongBao();
            case "TrangThongKe" -> new TrangThongKe(UserDAO.getLastLoggedInUserId());
        }
    }

    private void setupMainPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        
        // Add user information
        String[] values = {
            String.valueOf(user.getId()),
            user.getUsername(),
            user.getEmail(),
            user.getRole()
        };

        for (int i = 0; i < LABELS.length; i++) {
            panel.add(new JLabel(LABELS[i]));
            panel.add(new JLabel(values[i]));
        }

        // Add back button
        JButton btnQuayLai = createBackButton();
        panel.add(new JLabel());
        panel.add(btnQuayLai);

        add(panel);
    }

    private JButton createBackButton() {
        JButton btnQuayLai = new JButton("Quay lại");
        btnQuayLai.addActionListener(e -> {
            new DangNhap();
            dispose();
        });
        return btnQuayLai;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ThongTinCaNhan("user_example"));
    }
} 