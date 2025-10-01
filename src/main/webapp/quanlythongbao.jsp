<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page trimDirectiveWhitespaces="true" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Quản Lý Thông Báo</title>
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
        
        .notification-list {
            background-color: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(5px);
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            padding: 20px;
        }
        
        .notification-item {
            background-color: rgba(255, 255, 255, 0.8);
            padding: 15px;
            border-bottom: 1px solid rgba(238, 238, 238, 0.5);
            display: flex;
            align-items: center;
            gap: 15px;
            transition: background-color 0.3s;
        }
        
        .notification-item:hover {
            background-color: rgba(248, 249, 250, 0.9);
        }
        
        .notification-item:last-child {
            border-bottom: none;
        }
        
        .notification-icon {
            font-size: 24px;
            color: #4682B4;
        }
        
        .notification-content {
            flex: 1;
        }
        
        .notification-warning {
            color: #ff9800;
        }
        
        .notification-info {
            color: #4682B4;
        }
        
        .empty-notification {
            text-align: center;
            padding: 30px;
            color: #666;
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
            <h1>Quản Lý Thông Báo</h1>
            <div style="width: 24px;"></div>
        </div>
    </div>

    <div class="container">
        <div class="notification-list">
            <c:if test="${empty notifications}">
                <div class="empty-notification">
                    <i class="fas fa-bell-slash"></i>
                    <p>Không có thông báo mới</p>
                </div>
            </c:if>
            
            <c:forEach items="${notifications}" var="notification">
                <div class="notification-item">
                    <c:choose>
                        <c:when test="${notification.startsWith('Cảnh báo')}">
                            <i class="fas fa-exclamation-triangle notification-icon notification-warning"></i>
                        </c:when>
                        <c:otherwise>
                            <i class="fas fa-info-circle notification-icon notification-info"></i>
                        </c:otherwise>
                    </c:choose>
                    <div class="notification-content">
                        ${notification}
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</body>
</html>
