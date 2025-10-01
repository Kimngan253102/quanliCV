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

@WebServlet("/ThongKe")
public class ThongKeServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String query = "SELECT " +
                        "COUNT(*) AS total_tasks, " +
                        "SUM(CASE WHEN status = 'done' THEN 1 ELSE 0 END) AS tasks_done, " +
                        "SUM(CASE WHEN status = 'pending' THEN 1 ELSE 0 END) AS tasks_pending " +
                        "FROM tasks";

                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            request.setAttribute("totalTasks", rs.getInt("total_tasks"));
                            request.setAttribute("tasksDone", rs.getInt("tasks_done"));
                            request.setAttribute("tasksPending", rs.getInt("tasks_pending"));
                        } else {
                            request.setAttribute("totalTasks", 0);
                            request.setAttribute("tasksDone", 0);
                            request.setAttribute("tasksPending", 0);
                        }
                    }
                }
            }
            
            request.getRequestDispatcher("/thongke.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error");
        }
    }
} 