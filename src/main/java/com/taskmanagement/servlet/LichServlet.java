package com.taskmanagement.servlet;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Lich")
public class LichServlet extends HttpServlet {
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
       
        // Lấy tháng và năm hiện tại hoặc từ parameter
        Calendar cal = Calendar.getInstance();
        int month = cal.get(Calendar.MONTH);
        int year = cal.get(Calendar.YEAR);
       
        String monthParam = request.getParameter("month");
        String yearParam = request.getParameter("year");
       
        if (monthParam != null && yearParam != null) {
            month = Integer.parseInt(monthParam);
            year = Integer.parseInt(yearParam);
        }


        // Lấy thông tin công việc và độ ưu tiên cho tháng hiện tại
        Map<String, Set<String>> dateTaskPriorities = new HashMap<>();
        int userId = (int) session.getAttribute("userId");
       
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String query = "SELECT DATE(due_date) as date, priority FROM tasks " +
                             "WHERE user_id = ? AND MONTH(due_date) = ? AND YEAR(due_date) = ? " +
                             "AND is_hidden = 0";
                             
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, userId);
                    stmt.setInt(2, month + 1); // MySQL months are 1-based
                    stmt.setInt(3, year);
                   
                    try (ResultSet rs = stmt.executeQuery()) {
                        while (rs.next()) {
                            String date = rs.getDate("date").toString();
                            String priority = rs.getString("priority");
                           
                            dateTaskPriorities.computeIfAbsent(date, k -> new HashSet<>()).add(priority);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
       
        request.setAttribute("month", month);
        request.setAttribute("year", year);
        request.setAttribute("dateTaskPriorities", dateTaskPriorities);
        request.getRequestDispatcher("/lich.jsp").forward(request, response);
    }
}
