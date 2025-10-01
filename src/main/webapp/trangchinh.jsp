<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chính - Quản Lý Công Việc</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background-image: url('https://i.pinimg.com/736x/d6/4b/4c/d64b4ca6e1c8d1d0ac2065bae5bf0ad1.jpg');
            background-size: cover;
            background-position: center;
            min-height: 100vh;
        }
        .header {
            background-color: rgba(70, 130, 180, 0.9);
            color: white;
            padding: 15px 0;
            margin-bottom: 30px;
        }
        .header-content {
            display: flex;
            justify-content: space-between;
            align-items: center;
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
        }
        .user-info {
            display: flex;
            align-items: center;
            gap: 15px;
        }
        .logout-btn {
            background-color: #dc3545;
            color: white;
            padding: 8px 15px;
            text-decoration: none;
            border-radius: 5px;
            transition: background-color 0.3s;
        }
        .logout-btn:hover {
            background-color: #c82333;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
        }
        .button-panel {
            display: flex;
            justify-content: center;
            flex-wrap: wrap;
            gap: 30px;
            margin-bottom: 40px;
            background-color: rgba(255, 255, 255, 0.9);
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }
        .menu-button {
            display: flex;
            flex-direction: column;
            align-items: center;
            padding: 20px;
            background-color: #4682B4;
            color: white;
            border: none;
            border-radius: 10px;
            cursor: pointer;
            text-decoration: none;
            min-width: 150px;
            transition: transform 0.3s, background-color 0.3s;
        }
        .menu-button:hover {
            background-color: #357abd;
            transform: translateY(-5px);
        }
        .menu-button i {
            font-size: 32px;
            margin-bottom: 10px;
            color: white;
        }
        .menu-button span.emoji {
            font-size: 32px;
            margin-bottom: 10px;
        }
        .intro-panel {
            background-color: rgba(255, 255, 255, 0.9);
            padding: 30px;
            border-radius: 15px;
            text-align: center;
            margin-top: 30px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }
        .intro-text {
            font-size: 18px;
            line-height: 1.6;
            color: #333;
            max-width: 800px;
            margin: 0 auto;
        }
        .menu-button-text {
            font-size: 16px;
            font-weight: bold;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="header-content">
            <h1>Hệ Thống Quản Lý Công Việc</h1>
            <div class="user-info">
                <span>Xin chào, <%= session.getAttribute("fullName") != null ? session.getAttribute("fullName") : session.getAttribute("username") %></span>
                <a href="logout" class="logout-btn">Đăng xuất</a>
            </div>
        </div>
    </div>

    <div class="container">
        <div class="button-panel">
            <a href="QuanLyCongViec" class="menu-button">
                <i class="fas fa-tasks"></i>
                <span class="menu-button-text">Quản lý<br>Công việc</span>
            </a>
            <a href="Lich" class="menu-button">
                <i class="far fa-calendar-alt"></i>
                <span class="menu-button-text">Lịch</span>
            </a>
            <a href="QuanLyThongBao" class="menu-button">
                <i class="far fa-bell"></i>
                <span class="menu-button-text">Quản lý<br>Thông báo</span>
            </a>
            <a href="ThongKe" class="menu-button">
                <i class="fas fa-chart-bar"></i>
                <span class="menu-button-text">Thống kê</span>
            </a>
            <a href="TrangCaNhan" class="menu-button">
                <i class="fas fa-user"></i>
                <span class="menu-button-text">Trang<br>Cá nhân</span>
            </a>
        </div>

        <div class="intro-panel">
            <p class="intro-text">
                Chào mừng bạn đến với hệ thống Quản lý Công việc.<br>
                Hệ thống cung cấp các công cụ hiệu quả giúp bạn quản lý công việc, lịch trình và thông báo một cách chuyên nghiệp.<br>
                Theo dõi và xử lý công việc hàng ngày của bạn trở nên dễ dàng hơn bao giờ hết.
            </p>
        </div>
    </div>
</body>
</html> 