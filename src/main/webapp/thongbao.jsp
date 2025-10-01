<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Thông Báo</title>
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
        
        .notification-container {
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
        }
        
        .notification-panel {
            border: 1px solid #ddd;
            margin-bottom: 10px;
            padding: 15px;
            background-color: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(5px);
        }
    </style>
</head>
<body>
    <div class="menu-bar">
        <a href="TrangChinh" class="menu-item">☰ Trang chủ</a>
        <a href="TrangLich" class="menu-item">🗓️ Lịch</a>
        <a href="QuanLyCongViec" class="menu-item">✅ Quản lý công việc</a>
        <a href="TrangThongKe" class="menu-item">◔ Thống kê</a>
        <a href="TrangCaNhan" class="menu-item">👨‍💻 Trang cá nhân</a>
    </div>

    <div class="notification-container">
        <div class="notification-panel">
            <h3>Thông báo mẫu</h3>
            <p>Đây là nội dung thông báo mẫu</p>
        </div>
    </div>
</body>
</html> 