package com.taskmanagement;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import com.example.database.UserDAO;

public class TrangChinh extends JFrame {
    private static final String BACKGROUND_URL = "https://i.pinimg.com/736x/d6/4b/4c/d64b4ca6e1c8d1d0ac2065bae5bf0ad1.jpg";
    private static final String[] BUTTON_INFO = {
        "Quản lý Công việc,quanlycongviec.png",
        "Lịch,lich.png",
        "Quản lý Thông báo,207292.png",
        "Thống kê,thongke.png",
        "Cá nhân,👨‍💻"
    };

    public TrangChinh() {
        initializeFrame();
        setupUI();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Trang Chính");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setContentPane(new BackgroundPanel());
    }

    private void setupUI() {
        JPanel buttonPanel = createButtonPanel();
        JPanel introPanel = createIntroPanel();
        
        add(buttonPanel, BorderLayout.NORTH);
        add(introPanel, BorderLayout.CENTER);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setOpaque(false);

        for (String buttonInfo : BUTTON_INFO) {
            String[] parts = buttonInfo.split(",");
            JButton button = createButton(parts[0], parts[1]);
            button.addActionListener(e -> handleButtonClick(parts[0]));
            panel.add(button);
        }

        return panel;
    }

    private void handleButtonClick(String buttonName) {
        dispose();
        switch (buttonName) {
            case "Quản lý Công việc" -> new QuanLyCongViec();
            case "Lịch" -> new TrangLich().setVisible(true);
            case "Quản lý Thông báo" -> new QuanLyThongBao();
            case "Thống kê" -> handleThongKeClick();
            case "Cá nhân" -> new TrangCaNhan(UserDAO.getLastLoggedInUserId());
        }
    }

    private void handleThongKeClick() {
        int userId = UserDAO.getLastLoggedInUserId();
        if (userId <= 0) {
            JOptionPane.showMessageDialog(this, 
                "Không thể xác định người dùng đang đăng nhập.", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        new TrangThongKe(userId);
    }

    private JPanel createIntroPanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel(
            "<html><div style='text-align:center;'>" +
            "Chào mừng bạn đến với hệ thống Quản lý Công việc.<br/>" +
            "Trang web giúp bạn quản lý công việc, lịch trình và thông báo hiệu quả, " +
            "giúp bạn dễ dàng theo dõi và xử lý công việc hàng ngày của mình." +
            "</div></html>"
        );
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(label);
        return panel;
    }

    private JButton createButton(String text, String iconPath) {
        JButton button = new JButton(text);
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/icons/" + iconPath));
            button.setIcon(icon);
        } catch (Exception e) {
            System.err.println("Error loading icon: " + iconPath);
        }
        return button;
    }

    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel() {
            loadBackgroundImage();
        }

        private void loadBackgroundImage() {
            try {
                URL imageUrl = new URL(BACKGROUND_URL);
                backgroundImage = new ImageIcon(imageUrl).getImage();
            } catch (Exception e) {
                System.err.println("Error loading background image: " + e.getMessage());
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TrangChinh::new);
    }
} 