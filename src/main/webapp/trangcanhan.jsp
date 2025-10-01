<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Cá Nhân</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-image: url('https://i.pinimg.com/736x/1c/dd/f5/1cddf5767b7bf63145a077951909f5a3.jpg');
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            background-attachment: fixed;
            min-height: 100vh;
        }
        .menu-bar {
            background-color: #4682B4;
            padding: 10px;
            margin-bottom: 20px;
        }
        .menu-item {
            color: white;
            text-decoration: none;
            padding: 8px 15px;
            margin-right: 10px;
        }
        .profile-container {
            max-width: 800px;
            margin: 0 auto;
            background-color: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(5px);
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        .profile-header {
            text-align: center;
            margin-bottom: 30px;
        }
        .profile-avatar {
            width: 150px;
            height: 150px;
            border-radius: 50%;
            margin-bottom: 15px;
        }
        .profile-info {
            margin-bottom: 30px;
        }
        .info-row {
            display: flex;
            margin-bottom: 10px;
            padding: 10px;
            background-color: #f8f9fa;
            border-radius: 4px;
        }
        .info-label {
            width: 150px;
            font-weight: bold;
        }
        .info-value {
            flex: 1;
        }
        .stats-container {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-top: 20px;
        }
        .stat-box {
            background-color: #4682B4;
            color: white;
            padding: 20px;
            border-radius: 8px;
            text-align: center;
        }
        .stat-number {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 5px;
        }
        .stat-label {
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="menu-bar">
        
 
        <a href="QuanLyCongViec" class="menu-item">✅ Quản lý công việc</a>
        <a href="ThongKe" class="menu-item">📊 Thống kê</a>
        <a href="TrangCaNhan" class="menu-item">👨‍💻 Trang cá nhân</a>
    </div>

    <div class="profile-container">
        <div class="profile-header">
            <img src="default-avatar.png" alt="Avatar" class="profile-avatar">
            <h1>${fullName}</h1>
        </div>

        <div class="profile-info">
            <div class="info-row">
                <div class="info-label">Tên đăng nhập:</div>
                <div class="info-value">${username}</div>
            </div>
            <div class="info-row">
                <div class="info-label">Email:</div>
                <div class="info-value">${email}</div>
            </div>
            <div class="info-row">
                <div class="info-label">Vai trò:</div>
                <div class="info-value">${role}</div>
            </div>
            <div class="info-row">
                <div class="info-label">Ngày tạo tài khoản:</div>
                <div class="info-value">
                    <fmt:formatDate value="${createdAt}" pattern="dd/MM/yyyy HH:mm:ss"/>
                </div>
            </div>
            <div class="info-row">
                <div class="info-label">Lần đăng nhập cuối:</div>
                <div class="info-value">
                    <fmt:formatDate value="${lastLogin}" pattern="dd/MM/yyyy HH:mm:ss"/>
                </div>
            </div>
        </div>

        <div class="stats-container">
            <div class="stat-box">
                <div class="stat-number">${totalTasks}</div>
                <div class="stat-label">Tổng số công việc</div>
            </div>
            <div class="stat-box">
                <div class="stat-number">${completedTasks}</div>
                <div class="stat-label">Công việc đã hoàn thành</div>
            </div>
            <div class="stat-box">
                <div class="stat-number">${pendingTasks}</div>
                <div class="stat-label">Công việc đang chờ</div>
            </div>
        </div>
    </div>
</body>
</html> 