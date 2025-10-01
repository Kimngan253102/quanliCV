package com.taskmanagement;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import com.example.database.UserDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TrangThongKe extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";
    
    private final int userId;
    private int totalTasks;
    private int tasksDone;
    private int tasksPending;

    public TrangThongKe(int userId) {
        this.userId = userId;
        initializeFrame();
        setupUI();
        loadTaskStatistics();
        displayStatistics();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Thống Kê Công Việc");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void setupUI() {
        setupMenuBar();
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
            case "QuanLyThongBao" -> new QuanLyThongBao();
            case "TrangCaNhan" -> new TrangCaNhan(UserDAO.getLastLoggedInUserId());
        }
    }

    private void loadTaskStatistics() {
        String query = """
            SELECT 
                COUNT(*) AS total_tasks,
                SUM(CASE WHEN status = 'done' THEN 1 ELSE 0 END) AS tasks_done,
                SUM(CASE WHEN status = 'pending' THEN 1 ELSE 0 END) AS tasks_pending
            FROM tasks 
            WHERE user_id = ?
        """;

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    totalTasks = rs.getInt("total_tasks");
                    tasksDone = rs.getInt("tasks_done");
                    tasksPending = rs.getInt("tasks_pending");
                }
            }
        } catch (SQLException e) {
            showError("Lỗi kết nối cơ sở dữ liệu", e);
        }
    }

    private void displayStatistics() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(createChartPanel(), BorderLayout.NORTH);
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    private ChartPanel createChartPanel() {
        DefaultPieDataset dataset = new DefaultPieDataset();
        dataset.setValue("Công Việc Hoàn Thành", tasksDone);
        dataset.setValue("Công Việc Chưa Hoàn Thành", tasksPending);

        JFreeChart pieChart = ChartFactory.createPieChart(
            "Thống Kê Công Việc",
            dataset,
            true,
            true,
            false
        );

        ChartPanel chartPanel = new ChartPanel(pieChart);
        chartPanel.setPreferredSize(new Dimension(400, 300));
        return chartPanel;
    }

    private JScrollPane createTablePanel() {
        String[] columnNames = {"Chỉ Số", "Giá Trị"};
        Object[][] data = {
            {"Tổng Công Việc", totalTasks},
            {"Công Việc Hoàn Thành", tasksDone},
            {"Công Việc Chưa Hoàn Thành", tasksPending}
        };

        JTable table = new JTable(new DefaultTableModel(data, columnNames));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        return new JScrollPane(table);
    }

    private void showError(String message, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, 
            message + ": " + e.getMessage(), 
            "Lỗi", 
            JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrangThongKe(1));
    }
} 