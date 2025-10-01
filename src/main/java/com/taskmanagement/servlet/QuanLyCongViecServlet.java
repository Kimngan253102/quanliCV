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
import javax.servlet.http.HttpSession;

import com.taskmanagement.model.Task;

@WebServlet("/QuanLyCongViec")
public class QuanLyCongViecServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec?useUnicode=true&characterEncoding=UTF-8";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        if (session.getAttribute("userId") == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        
        if ("delete".equals(action)) {
            int taskId = Integer.parseInt(request.getParameter("taskId"));
            try {
                deleteTask(taskId);
                response.sendRedirect("QuanLyCongViec");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                return;
            }
        }

        // Hiển thị danh sách công việc
        try {
            int userId = (int) session.getAttribute("userId");
            List<Task> tasks = getAllTasks(userId);
            request.setAttribute("tasks", tasks);
            request.getRequestDispatcher("/quanlycongviec.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        
        try {
            if ("add".equals(action)) {
                addTask(request);
            } else if ("edit".equals(action)) {
                updateTask(request);
            }
            response.sendRedirect("QuanLyCongViec");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    private List<Task> getAllTasks(int userId) throws Exception {
        List<Task> tasks = new ArrayList<>();
        String query = "SELECT * FROM tasks WHERE user_id = ? ORDER BY created_at DESC";
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, userId);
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
        return tasks;
    }

    private void addTask(HttpServletRequest request) throws Exception {
        int userId = (int) request.getSession().getAttribute("userId");
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String dueDate = request.getParameter("dueDate");
        String priority = request.getParameter("priority");
        String status = request.getParameter("status");

        String query = "INSERT INTO tasks (user_id, title, description, due_date, priority, status, created_at, updated_at) " +
                      "VALUES (?, ?, ?, ?, ?, ?, NOW(), NOW())";
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, userId);
            stmt.setString(2, title);
            stmt.setString(3, description);
            stmt.setString(4, dueDate);
            stmt.setString(5, priority);
            stmt.setString(6, status);
            stmt.executeUpdate();
        }
    }

    private void updateTask(HttpServletRequest request) throws Exception {
        int taskId = Integer.parseInt(request.getParameter("taskId"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String dueDate = request.getParameter("dueDate");
        String priority = request.getParameter("priority");
        String status = request.getParameter("status");

        String query = "UPDATE tasks SET title=?, description=?, due_date=?, priority=?, status=?, updated_at=CURRENT_TIMESTAMP WHERE id=?";
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, title);
            stmt.setString(2, description);
            stmt.setString(3, dueDate);
            stmt.setString(4, priority);
            stmt.setString(5, status);
            stmt.setInt(6, taskId);
            stmt.executeUpdate();
        }
    }

    private void deleteTask(int taskId) throws Exception {
        String query = "DELETE FROM tasks WHERE id = ?";
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, taskId);
            stmt.executeUpdate();
        }
    }
}
