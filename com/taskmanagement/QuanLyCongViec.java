package com.taskmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import com.example.database.UserDAO;

public class QuanLyCongViec extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";
    
    private JTable tblCongViec;
    private DefaultTableModel tableModel;
    private JLabel lblNotificationCount;
    private int notificationCount = 0;
    
    private static final String[] COLUMN_NAMES = {
        "ID", "Tiêu Đề", "Mô Tả", "Trạng Thái", "Hạn Chót", 
        "Độ ưu tiên", "Ngày Tạo", "Ngày Cập Nhật"
    };
    
    private static final String[] STATUS_OPTIONS = {"Pending", "Done"};
    private static final String[] PRIORITY_OPTIONS = {"Low", "Medium", "High"};

    public QuanLyCongViec() {
        initializeFrame();
        setupMenuBar();
        createMainContent();
        loadData();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Quản Lý Công Việc");
        setSize(800, 400);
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
            case "TrangThongKe" -> new TrangThongKe(UserDAO.getLastLoggedInUserId());
            case "TrangCaNhan" -> new TrangCaNhan(UserDAO.getLastLoggedInUserId());
        }
    }

    private void createMainContent() {
        // Tạo model và table
        tableModel = new DefaultTableModel(COLUMN_NAMES, 0);
        tblCongViec = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblCongViec);

        // Tạo header panel
        JPanel headerPanel = createHeaderPanel();
        
        // Tạo main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        // Add to frame
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Title
        JLabel lblTitle = new JLabel("Công Việc", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblTitle, BorderLayout.CENTER);

        // Notification
        panel.add(createNotificationPanel(), BorderLayout.EAST);
        
        return panel;
    }

    private JPanel createNotificationPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        lblNotificationCount = new JLabel("0");
        lblNotificationCount.setFont(new Font("Arial", Font.BOLD, 12));
        lblNotificationCount.setForeground(Color.RED);

        JButton btnNotifications = new JButton("📝");
        btnNotifications.addActionListener(e -> {
            dispose();
            new QuanLyThongBao();
        });

        panel.add(btnNotifications);
        panel.add(lblNotificationCount);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        String[] buttonLabels = {"Thêm Công Việc", "Cập Nhật", "Xóa"};
        ActionListener[] actions = {
            e -> themCongViec(),
            e -> suaCongViec(),
            e -> xoaCongViec()
        };

        for (int i = 0; i < buttonLabels.length; i++) {
            JButton button = new JButton(buttonLabels[i]);
            button.addActionListener(actions[i]);
            panel.add(button);
        }

        return panel;
    }

    // ... (Các phương thức CRUD và main giữ nguyên) ...
} 