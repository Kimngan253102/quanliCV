<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi Tiết Công Việc</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
        }
        .header {
            background-color: #4682B4;
            color: white;
            padding: 15px 0;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            margin-bottom: 20px;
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
            padding: 8px 15px;
            border-radius: 5px;
            background-color: rgba(255, 255, 255, 0.1);
            transition: background-color 0.3s;
        }
        .back-button:hover {
            background-color: rgba(255, 255, 255, 0.2);
        }
        .back-button i {
            font-size: 16px;
        }
        .form-container {
            background-color: white;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            margin-bottom: 20px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        input[type="text"], 
        textarea, 
        select {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        .btn {
            background-color: #4682B4;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #357abd;
        }
        .task-list {
            background-color: white;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        .task-item {
            border-bottom: 1px solid #eee;
            padding: 15px 0;
        }
        .task-item:last-child {
            border-bottom: none;
        }
        .priority-high { color: #dc3545; }
        .priority-medium { color: #ffc107; }
        .priority-low { color: #28a745; }
    </style>
</head>
<body>
    <div class="header">
        <div class="header-content">
            <a href="Lich" class="back-button">
                <i class="fas fa-arrow-left"></i>
                Quay lại Lịch
            </a>
            <h1>Chi Tiết Công Việc - ${selectedDate}</h1>
            <div style="width: 24px;"></div> <!-- Để cân bằng layout -->
        </div>
    </div>

    <div class="container">
        <div class="form-container">
            <h2>Thêm Công Việc Mới</h2>
            <form action="ChiTietCongViec" method="post">
                <input type="hidden" name="dueDate" value="${selectedDate}">
                
                <div class="form-group">
                    <label for="title">Tiêu đề:</label>
                    <input type="text" id="title" name="title" required>
                </div>

                <div class="form-group">
                    <label for="description">Mô tả:</label>
                    <textarea id="description" name="description" rows="4"></textarea>
                </div>

                <div class="form-group">
                    <label for="priority">Độ ưu tiên:</label>
                    <select id="priority" name="priority">
                        <option value="Low">Thấp</option>
                        <option value="Medium" selected>Trung bình</option>
                        <option value="High">Cao</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="status">Trạng thái:</label>
                    <select id="status" name="status">
                        <option value="pending" selected>Chưa hoàn thành</option>
                        <option value="done">Hoàn thành</option>
                    </select>
                </div>

                <button type="submit" class="btn">Thêm Công Việc</button>
            </form>
        </div>

        <div class="task-list">
            <h2>Danh Sách Công Việc</h2>
            <c:forEach items="${tasks}" var="task">
                <div class="task-item">
                    <h3>${task.title}</h3>
                    <p>${task.description}</p>
                    <p>
                        <strong>Độ ưu tiên:</strong> 
                        <span class="priority-${task.priority.toLowerCase()}">${task.priority}</span>
                    </p>
                    <p><strong>Trạng thái:</strong> ${task.status}</p>
                </div>
            </c:forEach>
            <c:if test="${empty tasks}">
                <p>Không có công việc nào cho ngày này.</p>
            </c:if>
        </div>
    </div>
</body>
</html> 