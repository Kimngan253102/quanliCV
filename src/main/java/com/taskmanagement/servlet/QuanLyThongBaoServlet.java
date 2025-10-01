package com.taskmanagement.servlet;  // Định nghĩa package cho servlet này

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/QuanLyThongBao")  // Ánh xạ servlet này với URL "/QuanLyThongBao"
public class QuanLyThongBaoServlet extends HttpServlet {

    // Các thông tin kết nối cơ sở dữ liệu
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec?useUnicode=true&characterEncoding=utf8";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    // Phương thức xử lý yêu cầu GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Đặt kiểu nội dung cho phản hồi là HTML với mã hóa UTF-8
        response.setContentType("text/html; charset=UTF-8");
        
        // Kiểm tra xem người dùng đã đăng nhập chưa
        HttpSession session = request.getSession();
        if (session.getAttribute("userId") == null) {
            response.sendRedirect("login");  // Nếu chưa đăng nhập, chuyển hướng đến trang login
            return;
        }
        
        // Lấy userId từ session
        int userId = (int) session.getAttribute("userId");
        List<String> notifications = new ArrayList<>();  // Danh sách thông báo
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");  // Định dạng ngày giờ
        
        try {
            // Tải driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Kết nối đến cơ sở dữ liệu
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {

                // Câu lệnh SQL để lấy các công việc mới tạo trong vòng 24 giờ qua
                String query = "SELECT title, due_date, created_at FROM tasks " +
                             "WHERE user_id = ? AND created_at >= DATE_SUB(NOW(), INTERVAL 24 HOUR) " +
                             "AND is_hidden = 0 ORDER BY created_at DESC";
                             
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, userId);  // Thiết lập userId cho câu lệnh SQL
                    try (ResultSet rs = stmt.executeQuery()) {  // Thực thi câu lệnh và nhận kết quả
                        while (rs.next()) {  // Duyệt qua các kết quả trả về
                            String title = rs.getString("title");
                            Date dueDate = rs.getDate("due_date");
                            Timestamp createdAt = rs.getTimestamp("created_at");

                            // Tính số ngày còn lại để hoàn thành công việc
                            LocalDate dueDateLocal = dueDate.toLocalDate();
                            LocalDate today = LocalDate.now();
                            long daysLeft = ChronoUnit.DAYS.between(today, dueDateLocal);
                            
                            // Định dạng thời gian tạo công việc
                            String formattedCreatedAt = dateFormat.format(createdAt);
                            
                            // Nếu công việc chưa hết hạn, tạo thông báo
                            if (daysLeft >= 0) {
                                String notification = String.format(
                                    "Thong bao: Ban da tao cong viec '%s' vao luc %s, con %d ngay nua la het han",
                                    title,
                                    formattedCreatedAt,
                                    daysLeft
                                );
                                notifications.add(notification);  // Thêm thông báo vào danh sách
                            }
                        }
                    }
                }

                // Câu lệnh SQL để lấy các công việc sắp hết hạn trong vòng 3 ngày
                query = "SELECT title, due_date FROM tasks " +
                       "WHERE user_id = ? AND due_date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 3 DAY) " +
                       "AND status != 'done' AND status != 'cancelled' AND is_hidden = 0";
                       
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, userId);  // Thiết lập userId cho câu lệnh SQL
                    try (ResultSet rs = stmt.executeQuery()) {  // Thực thi câu lệnh và nhận kết quả
                        while (rs.next()) {  // Duyệt qua các kết quả trả về
                            String title = rs.getString("title");
                            Date dueDate = rs.getDate("due_date");

                            // Tính số ngày còn lại để hoàn thành công việc
                            LocalDate dueDateLocal = dueDate.toLocalDate();
                            LocalDate today = LocalDate.now();
                            long daysLeft = ChronoUnit.DAYS.between(today, dueDateLocal);
                            
                            // Nếu công việc chưa hết hạn, tạo thông báo
                            if (daysLeft >= 0) {
                                String notification = String.format(
                                    "Canh bao: Cong viec '%s' se het han trong %d ngay nua",
                                    title,
                                    daysLeft
                                );
                                notifications.add(notification);  // Thêm thông báo vào danh sách
                            }
                        }
                    }
                }
            }
            
            // Gán danh sách thông báo vào yêu cầu
            request.setAttribute("notifications", notifications);
            // Chuyển tiếp yêu cầu đến trang quanlythongbao.jsp để hiển thị thông báo
            request.getRequestDispatcher("/quanlythongbao.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();  // In lỗi nếu có sự cố
            response.getWriter().println("Error: " + e.getMessage());  // In thông báo lỗi ra trình duyệt
        }
    }
}
