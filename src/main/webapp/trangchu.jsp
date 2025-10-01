<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f5f5f5;
        }

        .menu-bar {
            background-color: #4682B4;
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 5px;
        }

        .menu-item {
            color: white;
            text-decoration: none;
            padding: 8px 15px;
            margin-right: 10px;
            border-radius: 3px;
            transition: background-color 0.3s;
        }

        .menu-item:hover {
            background-color: rgba(255,255,255,0.1);
        }

        .button-container {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            padding: 20px;
            max-width: 1200px;
            margin: 0 auto;
        }

        .menu-button {
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            padding: 30px;
            background-color: white;
            border-radius: 10px;
            text-decoration: none;
            color: #333;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            transition: transform 0.3s, box-shadow 0.3s;
        }

        .menu-button:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }

        .menu-button i {
            font-size: 2em;
            margin-bottom: 10px;
        }

        .notification-button {
            position: fixed;
            right: 20px;
            top: 20px;
            background-color: #4682B4;
            color: white;
            border: none;
            border-radius: 50%;
            width: 50px;
            height: 50px;
            font-size: 24px;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            box-shadow: 0 2px 5px rgba(0,0,0,0.2);
            transition: all 0.3s ease;
        }

        .notification-button:hover {
            background-color: #357abd;
            transform: scale(1.1);
        }

        .notification-badge {
            position: absolute;
            top: -5px;
            right: -5px;
            background-color: #ff4444;
            color: white;
            border-radius: 50%;
            padding: 2px 6px;
            font-size: 12px;
            min-width: 15px;
            height: 15px;
            display: flex;
            align-items: center;
            justify-content: center;
        }
    </style>
</head>
<body>
    <div class="menu-bar">
        <a href="TrangChinh" class="menu-item">☰ Trang chủ</a>
        <a href="TrangLich" class="menu-item">🗓️ Lịch</a>
        <a href="QuanLyCongViec" class="menu-item">✅ Quản lý công việc</a>
        <a href="ThongKe" class="menu-item">📊 Thống kê</a>
        <a href="TrangCaNhan" class="menu-item">👨‍💻 Trang cá nhân</a>
    </div>

    <div class="button-container">
        <a href="TrangLich" class="menu-button">
            <span style="font-size: 2em;">🗓️</span>
            <span>Lịch</span>
        </a>
        <a href="QuanLyCongViec" class="menu-button">
            <span style="font-size: 2em;">✅</span>
            <span>Quản lý công việc</span>
        </a>
        <a href="ThongKe" class="menu-button">
            <span style="font-size: 2em;">📊</span>
            <span>Thống kê</span>
        </a>
        <a href="TrangCaNhan" class="menu-button">
            <span style="font-size: 2em;">👨‍💻</span>
            <span>Trang cá nhân</span>
        </a>
    </div>

    <a href="QuanLyThongBao" class="notification-button">
        🔔
        <span class="notification-badge" id="notificationCount">0</span>
    </a>

    <script>
        // Hàm để cập nhật số lượng thông báo
        function updateNotificationCount() {
            fetch('QuanLyThongBao?action=count')
                .then(response => response.json())
                .then(data => {
                    const badge = document.getElementById('notificationCount');
                    badge.textContent = data.count;
                    
                    // Ẩn badge nếu không có thông báo
                    if (data.count === 0) {
                        badge.style.display = 'none';
                    } else {
                        badge.style.display = 'flex';
                    }
                })
                .catch(error => console.error('Error:', error));
        }

        // Cập nhật số lượng thông báo khi trang được load
        document.addEventListener('DOMContentLoaded', updateNotificationCount);

        // Cập nhật số lượng thông báo mỗi 30 giây
        setInterval(updateNotificationCount, 30000);
    </script>
</body>
</html> 