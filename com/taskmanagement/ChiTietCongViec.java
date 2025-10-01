package com.taskmanagement;

import javax.swing.*;
import com.example.database.UserDAO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ChiTietCongViec extends JFrame {
    private int day, month, year;
    private JTextField txtTitle, txtDeadline;
    private JTextArea txtDescription;
    private JComboBox<String> cmbStatus, cmbPriority;
    
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    public ChiTietCongViec(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
        
        initializeFrame();
        setupMenuBar();
        createMainContent();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Chi Tiết Công Việc");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
    }

    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu(" ☰ ");
        
        // Tạo các menu items
        String[][] menuItems = {
            {" ☰ Trang chủ", "TrangChinh"},
            {" 📅 Lịch", "TrangLich"},
            {" ✅ Quản lý công việc", "QuanLyCongViec"},
            {" 📝 Thông báo", "QuanLyThongBao"},
            {" ◑ Thống kê", "TrangThongKe"},
            {" 👨‍💻 Trang cá nhân", "TrangCaNhan"}
        };

        for (String[] item : menuItems) {
            JMenuItem menuItem = new JMenuItem(item[0]);
            menuItem.addActionListener(e -> handleMenuAction(item[1]));
            menu.add(menuItem);
        }

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private void handleMenuAction(String destination) {
        dispose();
        switch (destination) {
            case "TrangChinh":
                new TrangChinh();
                break;
            case "TrangLich":
                new TrangLich().setVisible(true);
                break;
            case "QuanLyCongViec":
                new QuanLyCongViec();
                break;
            case "QuanLyThongBao":
                new QuanLyThongBao();
                break;
            case "TrangThongKe":
                new TrangThongKe(UserDAO.getLastLoggedInUserId());
                break;
            case "TrangCaNhan":
                new TrangCaNhan(UserDAO.getLastLoggedInUserId());
                break;
        }
    }

    private void createMainContent() {
        // Header Panel
        createHeaderPanel();

        // Task Details Panel
        createDetailsPanel();

        // Buttons Panel
        createButtonsPanel();
    }

    private void createHeaderPanel() {
        JPanel pnlTitle = new JPanel(new BorderLayout());
        JLabel lblDate = new JLabel("Ngày: " + day + "/" + month + "/" + year, JLabel.CENTER);
        lblDate.setFont(new Font("Arial", Font.BOLD, 28));
        pnlTitle.add(lblDate, BorderLayout.CENTER);
        pnlTitle.setBackground(new Color(173, 216, 230));
        add(pnlTitle, BorderLayout.NORTH);
    }

    private void createDetailsPanel() {
        JPanel pnlDetails = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Khởi tạo các components
        txtTitle = new JTextField(30);
        txtDescription = new JTextArea(5, 30);
        cmbStatus = new JComboBox<>(new String[]{"Pending", "Done"});
        cmbPriority = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        txtDeadline = new JTextField(day + "/" + month + "/" + year, 10);

        // Cấu hình TextArea
        setupTextArea();

        // Thêm các components vào panel
        addDetailsComponents(pnlDetails, gbc);

        add(pnlDetails, BorderLayout.CENTER);
    }

    private void setupTextArea() {
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
    }

    private void addDetailsComponents(JPanel panel, GridBagConstraints gbc) {
        Object[][] components = {
            {"Tiêu đề:", txtTitle},
            {"Mô tả:", new JScrollPane(txtDescription)},
            {"Trạng thái:", cmbStatus},
            {"Mức độ ưu tiên:", cmbPriority},
            {"Thời hạn:", txtDeadline}
        };

        for (int i = 0; i < components.length; i++) {
            addDetailComponent(panel, gbc, 
                new JLabel((String)components[i][0]), 
                (JComponent)components[i][1], i);
        }
    }

    private void createButtonsPanel() {
        JPanel pnlButtons = new JPanel();
        JButton btnSave = new JButton("Lưu");
        JButton btnCancel = new JButton("Hủy");

        setupButtons(btnSave, btnCancel);
        pnlButtons.add(btnSave);
        pnlButtons.add(btnCancel);
        add(pnlButtons, BorderLayout.SOUTH);
    }

    private void setupButtons(JButton btnSave, JButton btnCancel) {
        Dimension buttonSize = new Dimension(120, 40);
        btnSave.setPreferredSize(buttonSize);
        btnCancel.setPreferredSize(buttonSize);

        btnSave.addActionListener(e -> saveTask(txtTitle.getText(), 
            txtDescription.getText(), 
            cmbStatus.getSelectedItem().toString(), 
            cmbPriority.getSelectedItem().toString()));
        btnCancel.addActionListener(e -> dispose());
    }

    // Các phương thức phụ trợ khác giữ nguyên...

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChiTietCongViec(5, 11, 2024));
    }
} 