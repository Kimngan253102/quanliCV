package com.taskmanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;
import com.example.database.UserDAO;

public class TrangLich extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";
    private static final String[] WEEKDAY_NAMES = {"CN", "T2", "T3", "T4", "T5", "T6", "T7"};
    private static final Locale VIETNAMESE_LOCALE = new Locale("vi", "VN");
    
    private LocalDate currentDate;
    private JLabel lblMonthYear;
    private JPanel pnlCalendar;

    public TrangLich() {
        currentDate = LocalDate.now();
        initializeFrame();
        setupUI();
        displayCalendar();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Lịch Công Việc");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
    }

    private void setupUI() {
        setupMenuBar();
        setupMonthYearLabel();
        setupCalendarPanel();
        setupNavigationButtons();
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
            {" ✅ Quản lý công việc", "QuanLyCongViec"},
            {" 📝 Thông báo", "QuanLyThongBao"},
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
            case "QuanLyCongViec" -> new QuanLyCongViec();
            case "QuanLyThongBao" -> new QuanLyThongBao();
            case "TrangCaNhan" -> new TrangCaNhan(UserDAO.getLastLoggedInUserId());
            case "TrangThongKe" -> new TrangThongKe(UserDAO.getLastLoggedInUserId());
        }
    }

    private void setupMonthYearLabel() {
        lblMonthYear = new JLabel("", SwingConstants.CENTER);
        lblMonthYear.setFont(new Font("Serif", Font.BOLD, 28));
        lblMonthYear.setOpaque(true);
        lblMonthYear.setBackground(new Color(70, 130, 180));
        lblMonthYear.setForeground(Color.WHITE);
        lblMonthYear.setPreferredSize(new Dimension(800, 50));
        add(lblMonthYear, BorderLayout.NORTH);
        updateMonthYearLabel();
    }

    private void setupCalendarPanel() {
        pnlCalendar = new JPanel(new GridLayout(0, 7));
        pnlCalendar.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
        add(pnlCalendar, BorderLayout.CENTER);
    }

    private void setupNavigationButtons() {
        JPanel pnlControls = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        pnlControls.setBackground(Color.WHITE);

        JButton btnPrevious = createNavigationButton("← Tháng Trước");
        JButton btnNext = createNavigationButton("Tháng Sau →");

        btnPrevious.addActionListener(e -> navigateMonth(-1));
        btnNext.addActionListener(e -> navigateMonth(1));

        pnlControls.add(btnPrevious);
        pnlControls.add(btnNext);
        add(pnlControls, BorderLayout.SOUTH);
    }

    private JButton createNavigationButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        return button;
    }

    private void navigateMonth(int months) {
        currentDate = currentDate.plusMonths(months);
        updateMonthYearLabel();
        displayCalendar();
    }

    private void updateMonthYearLabel() {
        YearMonth yearMonth = YearMonth.from(currentDate);
        String monthYear = yearMonth.getMonth().getDisplayName(TextStyle.FULL, VIETNAMESE_LOCALE) 
                         + " " + yearMonth.getYear();
        lblMonthYear.setText(monthYear);
    }

    private void displayCalendar() {
        pnlCalendar.removeAll();
        addWeekdayHeaders();
        addCalendarDays();
        displayTasksForMonth();
        pnlCalendar.revalidate();
        pnlCalendar.repaint();
    }

    // ... (các phương thức phụ trợ khác giữ nguyên) ...

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrangLich());
    }
} 