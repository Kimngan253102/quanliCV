<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.Map" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lịch Công Việc</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background-image: url('https://i.pinimg.com/736x/1c/dd/f5/1cddf5767b7bf63145a077951909f5a3.jpg');
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            background-attachment: fixed;
            min-height: 100vh;
        }
       
        .header {
            background-color: rgba(70, 130, 180, 0.9);
            backdrop-filter: blur(5px);
            color: white;
            padding: 15px 0;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
       
        .header-content {
            display: flex;
            justify-content: space-between;
            align-items: center;
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
        }
       
        .back-button {
            color: white;
            text-decoration: none;
            display: flex;
            align-items: center;
            gap: 5px;
        }
       
        .container {
            max-width: 1200px;
            margin: 20px auto;
            padding: 0 20px;
        }
       
        .calendar-container {
            background-color: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(5px);
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            padding: 20px;
        }
       
        .calendar-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
            padding: 0 10px;
        }
       
        .month-year {
            font-size: 24px;
            font-weight: bold;
            color: #1a73e8;
        }
       
        .calendar-nav {
            display: flex;
            gap: 15px;
        }
       
        .nav-button {
            background-color: #4682B4;
            color: white;
            border: none;
            padding: 8px 15px;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            display: flex;
            align-items: center;
            gap: 5px;
            transition: background-color 0.3s;
        }
       
        .nav-button:hover {
            background-color: #357abd;
        }
       
        .calendar {
            width: 100%;
            border-collapse: separate;
            border-spacing: 5px;
        }
       
        .calendar th {
            background-color: rgba(70, 130, 180, 0.9);
            backdrop-filter: blur(5px);
            color: white;
            padding: 15px;
            text-align: center;
            border-radius: 5px;
            font-size: 14px;
        }
       
        .calendar td {
            background-color: rgba(255, 255, 255, 0.8);
            border: 1px solid rgba(224, 224, 224, 0.5);
            padding: 0;
            text-align: center;
            border-radius: 5px;
            transition: all 0.3s;
        }
       
        .calendar td a {
            display: flex;
            flex-direction: column;
            align-items: center;
            text-decoration: none;
            color: #333;
            padding: 8px;
            height: 100%;
            box-sizing: border-box;
        }
       
        .calendar td:hover {
            background-color: #f8f9fa;
            transform: scale(1.02);
        }
       
        .today {
            background-color: rgba(232, 240, 254, 0.9) !important;
            border: 2px solid #1a73e8 !important;
        }
       
        .today a {
            color: #1a73e8;
            font-weight: bold;
        }
       
        .other-month {
            background-color: rgba(248, 249, 250, 0.6) !important;
        }
       
        .other-month a {
            color: #bbb;
        }
       
        @media (max-width: 768px) {
            .calendar-header {
                flex-direction: column;
                gap: 15px;
            }
           
            .calendar th, .calendar td a {
                padding: 10px;
                font-size: 14px;
            }
        }
       
        .priority-dots {
            display: flex;
            gap: 3px;
            justify-content: center;
            margin-top: 5px;
        }
       
        .priority-dot {
            width: 6px;
            height: 6px;
            border-radius: 50%;
        }
       
        .priority-high {
            background-color: #dc3545;
        }
       
        .priority-medium {
            background-color: #ffc107;
        }
       
        .priority-low {
            background-color: #28a745;
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="header-content">
            <a href="TrangChinh" class="back-button">
                <i class="fas fa-arrow-left"></i>
                Quay lại Trang chính
            </a>
            <h1>Lịch Công Việc</h1>
            <div style="width: 24px;"></div> <!-- Để cân bằng layout -->
        </div>
    </div>


    <div class="container">
        <div class="calendar-container">
            <%
                int month = (int) request.getAttribute("month");
                int year = (int) request.getAttribute("year");
                Map<String, Set<String>> dateTaskPriorities =
                    (Map<String, Set<String>>) request.getAttribute("dateTaskPriorities");
               
                Calendar cal = Calendar.getInstance();
                cal.set(year, month, 1);
               
                int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
                int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
               
                Calendar today = Calendar.getInstance();
               
                String[] monthNames = {"Tháng 1", "Tháng 2", "Tháng 3", "Tháng 4", "Tháng 5", "Tháng 6",
                                     "Tháng 7", "Tháng 8", "Tháng 9", "Tháng 10", "Tháng 11", "Tháng 12"};
            %>
           
            <div class="calendar-header">
                <div class="month-year">
                    <%= monthNames[month] %> <%= year %>
                </div>
                <div class="calendar-nav">
                    <a href="Lich?month=<%= month-1 < 0 ? 11 : month-1 %>&year=<%= month-1 < 0 ? year-1 : year %>"
                       class="nav-button">
                        <i class="fas fa-chevron-left"></i>
                        Tháng trước
                    </a>
                    <a href="Lich" class="nav-button">
                        <i class="fas fa-calendar-day"></i>
                        Hôm nay
                    </a>
                    <a href="Lich?month=<%= month+1 > 11 ? 0 : month+1 %>&year=<%= month+1 > 11 ? year+1 : year %>"
                       class="nav-button">
                        Tháng sau
                        <i class="fas fa-chevron-right"></i>
                    </a>
                </div>
            </div>
           
            <table class="calendar">
                <tr>
                    <th>Chủ nhật</th>
                    <th>Thứ 2</th>
                    <th>Thứ 3</th>
                    <th>Thứ 4</th>
                    <th>Thứ 5</th>
                    <th>Thứ 6</th>
                    <th>Thứ 7</th>
                </tr>
                <%
                    int dayCount = 1;
                    boolean started = false;
                   
                    for (int week = 0; week < 6; week++) {
                %>
                <tr>
                    <% for (int i = 1; i <= 7; i++) {
                        if (!started && i == firstDayOfWeek) {
                            started = true;
                        }
                       
                        if (started && dayCount <= daysInMonth) {
                            boolean isToday = today.get(Calendar.YEAR) == year &&
                                            today.get(Calendar.MONTH) == month &&
                                            today.get(Calendar.DATE) == dayCount;
                            String dateString = String.format("%04d-%02d-%02d", year, month + 1, dayCount);
                    %>
                        <td class="<%= isToday ? "today" : "" %>">
                            <a href="ChiTietCongViec?date=<%= dateString %>">
                                <%= dayCount %>
                                <div class="priority-dots">
                                    <%
                                        if (dateTaskPriorities != null) {
                                            Set<String> priorities = dateTaskPriorities.get(dateString);
                                            if (priorities != null) {
                                                if (priorities.contains("High")) { %>
                                                    <div class="priority-dot priority-high" title="Ưu tiên cao"></div>
                                                <% }
                                                if (priorities.contains("Medium")) { %>
                                                    <div class="priority-dot priority-medium" title="Ưu tiên trung bình"></div>
                                                <% }
                                                if (priorities.contains("Low")) { %>
                                                    <div class="priority-dot priority-low" title="Ưu tiên thấp"></div>
                                                <% }
                                            }
                                        }
                                    %>
                                </div>
                            </a>
                        </td>
                    <%
                            dayCount++;
                        } else {
                    %>
                        <td class="other-month">&nbsp;</td>
                    <%
                        }
                    } %>
                </tr>
                <%
                    if (dayCount > daysInMonth) break;
                    }
                %>
            </table>
        </div>
    </div>
</body>
</html>


