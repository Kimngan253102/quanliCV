package com.taskmanagement.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.taskmanagement.model.Task;

@WebServlet("/ChiTietCongViec")
public class ChiTietCongViecServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String selectedDate = request.getParameter("date");
        List<Task> tasks = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                // Lấy danh sách công việc của ngày được chọn
                String query = "SELECT * FROM tasks WHERE DATE(due_date) = ? AND is_hidden = 0 ORDER BY created_at DESC";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setString(1, selectedDate);
                    try (ResultSet rs = stmt.executeQuery()) {
                        while (rs.next()) {
                            Task task = new Task();
                            task.setId(rs.getInt("id"));
                            task.setUserId(rs.getInt("user_id"));
                            task.setTitle(rs.getString("title"));
                            task.setDescription(rs.getString("description"));
                            task.setDueDate(rs.getDate("due_date"));
                            task.setPriority(rs.getString("priority"));
                            task.setStatus(rs.getString("status"));
                            task.setCreatedAt(rs.getTimestamp("created_at"));
                            task.setUpdatedAt(rs.getTimestamp("updated_at"));
                            tasks.add(task);
                        }
                    }
                }
            }
            request.setAttribute("selectedDate", selectedDate);
            request.setAttribute("tasks", tasks);
            request.getRequestDispatcher("/chitietcongviec.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Lấy thông tin từ form
            int userId = (int) request.getSession().getAttribute("userId");
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String dueDate = request.getParameter("dueDate");
            String priority = request.getParameter("priority");
            String status = request.getParameter("status");

            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String query = "INSERT INTO tasks (user_id, title, description, due_date, priority, status) VALUES (?, ?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, userId);
                    stmt.setString(2, title);
                    stmt.setString(3, description);
                    stmt.setString(4, dueDate);
                    stmt.setString(5, priority);
                    stmt.setString(6, status);
                    stmt.executeUpdate();
                }
            }
            
            response.sendRedirect("ChiTietCongViec?date=" + dueDate);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
} 