<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Công Việc</title>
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
            background-color: rgba(70, 130, 180, 0.9);
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 8px;
            backdrop-filter: blur(5px);
        }
        .menu-item {
            color: white;
            text-decoration: none;
            padding: 8px 15px;
            margin-right: 10px;
        }
        .task-table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
            background-color: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(5px);
            border-radius: 8px;
            overflow: hidden;
        }
        .task-table th {
            background-color: rgba(70, 130, 180, 0.9);
            color: white;
            padding: 12px;
        }
        .task-table td {
            padding: 10px;
            border: 1px solid rgba(221, 221, 221, 0.5);
        }
        .button-container {
            margin-top: 20px;
            text-align: center;
        }
        .button {
            padding: 8px 15px;
            margin: 0 5px;
            cursor: pointer;
            background-color: rgba(70, 130, 180, 0.9);
            color: white;
            border: none;
            border-radius: 4px;
            transition: background-color 0.3s;
        }
        .button:hover {
            background-color: rgba(55, 103, 143, 0.9);
        }
        .notification {
            float: right;
            cursor: pointer;
        }
        .modal {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background-color: rgba(0,0,0,0.5);
        }
        .modal-content {
            background-color: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(10px);
            border-radius: 8px;
            padding: 25px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: block;
            margin-bottom: 5px;
        }
        .form-group input, .form-group select, .form-group textarea {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }
        h1 {
            color: white;
            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.5);
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="menu-bar">
        <a href="TrangChinh" class="menu-item">☰ Trang chủ</a>
        <a href="Lich" class="menu-item">🗓️ Lịch</a>
        <a href="QuanLyCongViec" class="menu-item">✅ Quản lý công việc</a>
        <a href="TrangCaNhan" class="menu-item">👨‍ Trang cá nhân</a>
    </div>

    <h1>Quản Lý Công Việc</h1>

    <table class="task-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tiêu Đề</th>
                <th>Mô Tả</th>
                <th>Hạn Chót</th>
                <th>Độ Ưu Tiên</th>
                <th>Trạng Thái</th>
                <th>Thao Tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="task" items="${tasks}">
                <tr>
                    <td>${task.id}</td>
                    <td>${task.title}</td>
                    <td>${task.description}</td>
                    <td>${task.dueDate}</td>
                    <td>${task.priority}</td>
                    <td>${task.status}</td>
                    <td>
                        <button class="button" onclick="showEditModal(${task.id}, '${task.title}', '${task.description}', '${task.dueDate}', '${task.priority}', '${task.status}')">Sửa</button>
                        <button class="button" onclick="deleteTask(${task.id})">Xóa</button>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <div class="button-container">
        <button class="button" onclick="showAddModal()">Thêm Công Việc</button>
    </div>

    <!-- Modal Thêm/Sửa Công Việc -->
    <div id="taskModal" class="modal">
        <div class="modal-content">
            <h2 id="modalTitle">Thêm Công Việc Mới</h2>
            <form id="taskForm" action="QuanLyCongViec" method="post" onsubmit="return validateForm()">
                <input type="hidden" id="taskId" name="taskId">
                <input type="hidden" id="action" name="action" value="add">
                
                <div class="form-group">
                    <label for="title">Tiêu đề:</label>
                    <input type="text" id="title" name="title" required>
                </div>

                <div class="form-group">
                    <label for="description">Mô tả:</label>
                    <textarea id="description" name="description" rows="4"></textarea>
                </div>

                <div class="form-group">
                    <label for="dueDate">Hạn:</label>
                    <input type="date" id="dueDate" name="dueDate" required>
                </div>

                <div class="form-group">
                    <label for="priority">Độ ưu tiên:</label>
                    <select id="priority" name="priority">
                        <option value="Low">Thấp</option>
                        <option value="Medium">Trung bình</option>
                        <option value="High">Cao</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="status">Trạng thái:</label>
                    <select id="status" name="status">
                        <option value="Pending">Chưa hoàn thành</option>
                        <option value="Done">Hoàn thành</option>
                    </select>
                </div>

                <div class="button-container">
                    <button type="submit" class="button">Lưu</button>
                    <button type="button" class="button" onclick="closeModal()">Hủy</button>
                </div>
            </form>
        </div>
    </div>

    <script>
        function validateForm() {
            var title = document.getElementById('title').value;
            var dueDate = document.getElementById('dueDate').value;
            
            if (title.trim() === '') {
                alert('Vui lòng nhập tiêu đề công việc');
                return false;
            }
            if (dueDate === '') {
                alert('Vui lòng chọn hạn cho công việc');
                return false;
            }
            return true;
        }

        function showAddModal() {
            document.getElementById('modalTitle').textContent = 'Thêm Công Việc Mới';
            document.getElementById('taskId').value = '';
            document.getElementById('action').value = 'add';
            document.getElementById('taskForm').reset();
            document.getElementById('taskModal').style.display = 'block';
            // Đặt ngày mặc định là ngày hiện tại
            var today = new Date().toISOString().split('T')[0];
            document.getElementById('dueDate').value = today;
        }

        function showEditModal(id, title, description, dueDate, priority, status) {
            document.getElementById('modalTitle').textContent = 'Sửa Công Việc';
            document.getElementById('taskId').value = id;
            document.getElementById('action').value = 'edit';
            document.getElementById('title').value = title;
            document.getElementById('description').value = description;
            document.getElementById('dueDate').value = dueDate;
            document.getElementById('priority').value = priority;
            document.getElementById('status').value = status;
            document.getElementById('taskModal').style.display = 'block';
        }

        function closeModal() {
            document.getElementById('taskModal').style.display = 'none';
        }

        function deleteTask(taskId) {
            if (confirm('Bạn có chắc muốn xóa công việc này?')) {
                window.location.href = 'QuanLyCongViec?action=delete&taskId=' + taskId;
            }
        }

        // Đóng modal khi click bên ngoài
        window.onclick = function(event) {
            if (event.target == document.getElementById('taskModal')) {
                closeModal();
            }
        }

        function updateNotificationCount() {
            fetch('QuanLyThongBao?action=count')
                .then(response => response.json())
                .then(data => {
                    document.getElementById('notificationCount').textContent = data.count;
                })
                .catch(error => console.error('Error:', error));
        }

        document.addEventListener('DOMContentLoaded', updateNotificationCount);
        setInterval(updateNotificationCount, 30000);
    </script>
</body>
</html>
