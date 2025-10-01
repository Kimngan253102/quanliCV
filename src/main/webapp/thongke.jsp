<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thống Kê Công Việc</title>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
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
        
        .stats-container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(5px);
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .stats-header {
            text-align: center;
            margin-bottom: 30px;
        }

        .stats-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-bottom: 30px;
        }

        .stat-card {
            background-color: rgba(248, 249, 250, 0.9);
            backdrop-filter: blur(5px);
            padding: 20px;
            border-radius: 8px;
            text-align: center;
            box-shadow: 0 2px 4px rgba(0,0,0,0.05);
        }

        .stat-card h3 {
            margin: 0;
            color: #4682B4;
            font-size: 24px;
        }

        .stat-card p {
            margin: 10px 0 0;
            color: #666;
        }

        .chart-container {
            width: 100%;
            max-width: 600px;
            margin: 0 auto 30px;
            padding: 20px;
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.05);
        }

        .stats-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: white;
        }
        
        .stats-table th, .stats-table td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }
        
        .stats-table th {
            background-color: #4682B4;
            color: white;
        }
        
        .stats-table tr:nth-child(even) {
            background-color: #f8f9fa;
        }

        .progress-bar {
            width: 100%;
            height: 20px;
            background-color: #e9ecef;
            border-radius: 10px;
            margin-top: 10px;
            overflow: hidden;
        }

        .progress {
            height: 100%;
            background-color: #4682B4;
            transition: width 0.3s ease;
        }
    </style>
</head>
<body>
    <div class="menu-bar">
        <a href="TrangChinh" class="menu-item">☰ Trang chủ</a>
        <a href="QuanLyCongViec" class="menu-item">✅ Quản lý công việc</a>
        <a href="QuanLyThongBao" class="menu-item">🔔 Thông báo</a>
        <a href="TrangCaNhan" class="menu-item">👨‍💻 Trang cá nhân</a>
    </div>

    <div class="stats-container">
        <div class="stats-header">
            <h1>Thống Kê Công Việc</h1>
        </div>

        <div class="stats-grid">
            <div class="stat-card">
                <h3>${totalTasks}</h3>
                <p>Tổng Công Việc</p>
                <div class="progress-bar">
                    <div class="progress" style="width: 100%"></div>
                </div>
            </div>
            <div class="stat-card">
                <h3>${tasksDone}</h3>
                <p>Công Việc Hoàn Thành</p>
                <div class="progress-bar">
                    <div class="progress" style="width: ${tasksDone * 100 / totalTasks}%"></div>
                </div>
            </div>
            <div class="stat-card">
                <h3>${tasksPending}</h3>
                <p>Công Việc Chưa Hoàn Thành</p>
                <div class="progress-bar">
                    <div class="progress" style="width: ${tasksPending * 100 / totalTasks}%"></div>
                </div>
            </div>
        </div>

        <div class="chart-container">
            <canvas id="pieChart"></canvas>
        </div>

        <table class="stats-table">
            <thead>
                <tr>
                    <th>Chỉ Số</th>
                    <th>Giá Trị</th>
                    <th>Tỷ Lệ</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td>Tổng Công Việc</td>
                    <td>${totalTasks}</td>
                    <td>100%</td>
                </tr>
                <tr>
                    <td>Công Việc Hoàn Thành</td>
                    <td>${tasksDone}</td>
                    <td>${String.format("%.1f", tasksDone * 100.0 / totalTasks)}%</td>
                </tr>
                <tr>
                    <td>Công Việc Chưa Hoàn Thành</td>
                    <td>${tasksPending}</td>
                    <td>${String.format("%.1f", tasksPending * 100.0 / totalTasks)}%</td>
                </tr>
            </tbody>
        </table>
    </div>

    <script>
        const ctx = document.getElementById('pieChart').getContext('2d');
        new Chart(ctx, {
            type: 'pie',
            data: {
                labels: ['Công Việc Hoàn Thành', 'Công Việc Chưa Hoàn Thành'],
                datasets: [{
                    data: [${tasksDone}, ${tasksPending}],
                    backgroundColor: [
                        'rgb(54, 162, 235)',
                        'rgb(255, 99, 132)'
                    ]
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'top',
                    },
                    title: {
                        display: true,
                        text: 'Thống Kê Công Việc'
                    }
                }
            }
        });
    </script>
</body>
</html> 