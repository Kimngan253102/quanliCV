# Hệ Thống Quản Lý Công Việc

Một ứng dụng web Java để quản lý công việc và lịch trình.

## Tính năng

- Đăng nhập/Đăng xuất
- Quản lý công việc (Thêm, Sửa, Xóa)
- Xem lịch công việc theo tháng
- Xem chi tiết công việc theo ngày
- Phân loại công việc theo độ ưu tiên
- Theo dõi trạng thái công việc

## Công nghệ sử dụng

- Java Servlet/JSP
- MySQL Database
- HTML/CSS/JavaScript
- Maven
- Tomcat Server

## Yêu cầu hệ thống

- JDK 17 trở lên
- Apache Maven 3.6 trở lên
- MySQL 8.0 trở lên
- Apache Tomcat 9.x

## Cài đặt

1. Clone repository:
```bash
git clone [URL của repository]
```

2. Import database:
```sql
CREATE DATABASE QuanLyCongViec;
USE QuanLyCongViec;

-- Thêm các câu lệnh tạo bảng và dữ liệu mẫu
```

3. Cấu hình database trong `src/main/java/com/taskmanagement/servlet/[các file Servlet]`:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/QuanLyCongViec";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "123456";
```

4. Build project:
```bash
mvn clean install
```

5. Deploy file WAR lên Tomcat

## Tác giả

[Tên của bạn]

## License

MIT License 