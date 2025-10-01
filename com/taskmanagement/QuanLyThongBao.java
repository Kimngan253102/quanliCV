package com.taskmanagement;

import javax.swing.*;
import com.example.database.UserDAO;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class QuanLyThongBao extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";
    
    private JPanel panelThongBao;
    private JScrollPane scrollPane;
    private ArrayList<JPanel> thongBaoPanels;
    private ArrayList<JCheckBox> checkboxes;
    private JButton btnXoaThongBao, btnLamMoi;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public QuanLyThongBao() {
        initializeComponents();
        setupUI();
        loadNotifications();
        setVisible(true);
    }

    private void initializeComponents() {
        thongBaoPanels = new ArrayList<>();
        checkboxes = new ArrayList<>();
        
        setTitle("Quản Lý Thông Báo");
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
            {" 🗑️ Thùng rác", "ThungRac"},
            {" 👨‍💻 Trang cá nhân", "TrangCaNhan"},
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
            case "ThungRac" -> new ThungRacThongBao();
            case "TrangCaNhan" -> new TrangCaNhan(UserDAO.getLastLoggedInUserId());
            case "TrangThongKe" -> new TrangThongKe(UserDAO.getLastLoggedInUserId());
        }
    }

    private void setupMainPanel() {
        // Header Panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel titleLabel = new JLabel("Thông Báo");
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
        
        btnXoaThongBao = new JButton("Xóa Thông Báo");
        btnLamMoi = new JButton("Làm Mới");
        
        btnXoaThongBao.addActionListener(e -> xoaThongBao());
        btnLamMoi.addActionListener(e -> loadNotifications());
        
        buttonPanel.add(btnXoaThongBao);
        buttonPanel.add(btnLamMoi);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadNotifications() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            int userId = UserDAO.getLastLoggedInUserId();
            String query = "SELECT id, title, due_date, created_at, is_hidden FROM tasks " +
                          "WHERE is_hidden = FALSE AND user_id = ?";
            
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                
                panelThongBao.removeAll();
                checkboxes.clear();
                
                LocalDate today = LocalDate.now();
                
                while (rs.next()) {
                    processNotification(rs, today);
                }
                
                panelThongBao.revalidate();
                panelThongBao.repaint();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi kết nối cơ sở dữ liệu!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ... (Các phương thức phụ trợ khác giữ nguyên) ...
} 