package com.taskmanagement.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/TrangCaNhan")
public class TrangCaNhanServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String query = "SELECT * FROM users WHERE id = ?";
                
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, userId);
                    
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            request.setAttribute("username", rs.getString("username"));
                            request.setAttribute("email", rs.getString("email"));
                            request.setAttribute("fullName", rs.getString("full_name"));
                            request.setAttribute("role", rs.getString("role"));
                            request.setAttribute("createdAt", rs.getTimestamp("created_at"));
                            request.setAttribute("lastLogin", rs.getTimestamp("last_login"));
                            request.setAttribute("isActive", rs.getBoolean("is_active"));
                        }
                    }
                }

                // Lấy thống kê công việc của người dùng
                String taskQuery = "SELECT " +
                    "COUNT(*) as total_tasks, " +
                    "SUM(CASE WHEN status = 'done' THEN 1 ELSE 0 END) as completed_tasks, " +
                    "SUM(CASE WHEN status = 'pending' THEN 1 ELSE 0 END) as pending_tasks " +
                    "FROM tasks WHERE user_id = ?";
                
                try (PreparedStatement stmt = conn.prepareStatement(taskQuery)) {
                    stmt.setInt(1, userId);
                    
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            request.setAttribute("totalTasks", rs.getInt("total_tasks"));
                            request.setAttribute("completedTasks", rs.getInt("completed_tasks"));
                            request.setAttribute("pendingTasks", rs.getInt("pending_tasks"));
                        }
                    }
                }
            }
            
            request.getRequestDispatcher("/trangcanhan.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
} 