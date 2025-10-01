<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lịch Công Việc</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: white;
        }
        
        .month-year-label {
            font-family: Serif;
            font-size: 28px;
            font-weight: bold;
            text-align: center;
            background-color: rgb(70, 130, 180);
            color: white;
            padding: 15px;
            width: 800px;
            height: 50px;
            line-height: 50px;
            margin: 0 auto;
        }
        
        .calendar-panel {
            width: 800px;
            margin: 20px auto;
            border: 2px solid rgb(70, 130, 180);
        }
        
        .weekday-header {
            display: grid;
            grid-template-columns: repeat(7, 1fr);
            background-color: rgb(230, 230, 250);
            padding: 10px 0;
        }
        
        .weekday-label {
            text-align: center;
            font-family: SansSerif;
            font-size: 16px;
            font-weight: bold;
        }
        
        .calendar-grid {
            display: grid;
            grid-template-columns: repeat(7, 1fr);
        }
        
        .calendar-day {
            border: 1px solid #ddd;
            padding: 10px;
            min-height: 80px;
            text-align: center;
        }
        
        .calendar-day-number {
            font-size: 16px;
            font-weight: bold;
            margin-bottom: 5px;
        }
        
        .controls-panel {
            text-align: center;
            background-color: white;
            padding: 10px;
            margin-top: 20px;
        }
        
        .nav-button {
            font-family: Arial;
            font-size: 16px;
            font-weight: bold;
            padding: 10px 20px;
            margin: 0 10px;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="month-year-label" id="monthYearLabel"></div>
    
    <div class="calendar-panel">
        <div class="weekday-header">
            <div class="weekday-label">CN</div>
            <div class="weekday-label">T2</div>
            <div class="weekday-label">T3</div>
            <div class="weekday-label">T4</div>
            <div class="weekday-label">T5</div>
            <div class="weekday-label">T6</div>
            <div class="weekday-label">T7</div>
        </div>
        <div class="calendar-grid" id="calendarGrid"></div>
    </div>
    
    <div class="controls-panel">
        <button class="nav-button" onclick="navigateMonth(-1)">← Tháng Trước</button>
        <button class="nav-button" onclick="navigateMonth(1)">Tháng Sau →</button>
    </div>

    <script>
        let currentDate = new Date();
        
        function hienThiThangNam() {
            const months = [
                'Tháng Một', 'Tháng Hai', 'Tháng Ba', 'Tháng Tư', 'Tháng Năm', 'Tháng Sáu',
                'Tháng Bảy', 'Tháng Tám', 'Tháng Chín', 'Tháng Mười', 'Tháng Mười Một', 'Tháng Mười Hai'
            ];
            const monthYear = months[currentDate.getMonth()] + ' ' + currentDate.getFullYear();
            document.getElementById('monthYearLabel').textContent = monthYear;
        }
        
        function hienThiLich() {
            const grid = document.getElementById('calendarGrid');
            grid.innerHTML = '';
            
            const year = currentDate.getFullYear();
            const month = currentDate.getMonth();
            
            // Ngày đầu tiên của tháng
            const firstDay = new Date(year, month, 1);
            // Số ngày trong tháng
            const lastDay = new Date(year, month + 1, 0);
            // Ngày bắt đầu trong tuần (0 = CN, 1 = T2,...)
            const startDayOfWeek = firstDay.getDay();
            
            // Thêm các ô trống trước ngày đầu tiên
            for (let i = 0; i < startDayOfWeek; i++) {
                const emptyDay = document.createElement('div');
                emptyDay.className = 'calendar-day';
                grid.appendChild(emptyDay);
            }
            
            // Thêm các ngày trong tháng
            for (let day = 1; day <= lastDay.getDate(); day++) {
                const dayDiv = document.createElement('div');
                dayDiv.className = 'calendar-day';
                
                const dayNumber = document.createElement('div');
                dayNumber.className = 'calendar-day-number';
                dayNumber.textContent = day;
                
                dayDiv.appendChild(dayNumber);
                grid.appendChild(dayDiv);
            }
        }
        
        function navigateMonth(months) {
            currentDate = new Date(currentDate.getFullYear(), currentDate.getMonth() + months, 1);
            hienThiThangNam();
            hienThiLich();
        }
        
        // Khởi tạo lịch
        hienThiThangNam();
        hienThiLich();
    </script>
</body>
</html> 