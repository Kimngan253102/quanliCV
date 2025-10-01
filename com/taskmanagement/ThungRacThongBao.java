package com.taskmanagement;

import javax.swing.*;
import com.example.database.UserDAO;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class ThungRacThongBao extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";
    
    private JPanel panelThongBao;
    private JScrollPane scrollPane;
    private ArrayList<JCheckBox> checkboxes;
    private JButton btnKhoiPhuc;

    public ThungRacThongBao() {
        initializeComponents();
        setupUI();
        loadDeletedNotifications();
        setVisible(true);
    }

    private void initializeComponents() {
        checkboxes = new ArrayList<>();
        setTitle("Khôi phục Thông Báo");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void setupUI() {
        setupMenuBar();
        setupMainPanel();
        setupButtonPanel();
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
            {" ◑ Thống kê", "TrangThongKe"},
            {" 📝 Thông báo", "QuanLyThongBao"},
            {" 👨‍💻 Trang cá nhân", "TrangCaNhan"}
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
            case "CauHinhTaiKhoan" -> new CauHinhTaiKhoan(UserDAO.getLastLoggedInUserId());
            case "TrangThongKe" -> new TrangThongKe(UserDAO.getLastLoggedInUserId());
            case "QuanLyThongBao" -> new QuanLyThongBao();
            case "TrangCaNhan" -> new TrangCaNhan(UserDAO.getLastLoggedInUserId());
        }
    }

    private void setupMainPanel() {
        // Header Panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel titleLabel = new JLabel("Khôi phục Thông Báo");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Notifications Panel
        panelThongBao = new JPanel();
        panelThongBao.setLayout(new BoxLayout(panelThongBao, BoxLayout.Y_AXIS));
        scrollPane = new JScrollPane(panelThongBao);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void setupButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnKhoiPhuc = new JButton("Khôi phục");
        btnKhoiPhuc.addActionListener(e -> restoreSelectedNotifications());
        buttonPanel.add(btnKhoiPhuc);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadDeletedNotifications() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, title FROM tasks WHERE is_hidden = TRUE")) {

            panelThongBao.removeAll();
            checkboxes.clear();

            while (rs.next()) {
                addNotificationToPanel(
                    String.format("Thông báo \"%s\" đã bị ẩn.", rs.getString("title")),
                    rs.getString("id")
                );
            }

            panelThongBao.revalidate();
            panelThongBao.repaint();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi truy vấn thông báo đã ẩn!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ... (Các phương thức phụ trợ khác giữ nguyên) ...

    public static void main(String[] args) {
