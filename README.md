# 📋 Task Management API

Spring Boot REST API với UI đơn giản để quản lý công việc, sử dụng JWT Authentication.

## 🚀 Quick Start (Clone và chạy ngay)

### Yêu cầu
- Docker & Docker Compose
- Không cần cài Java, Maven hay SQL Server - Docker tự động setup tất cả!

### Các bước đơn giản:

```bash
# 1. Clone repository
git clone <your-repo-url>
cd task_manager_java

# 2. Chạy với Docker (tự động setup tất cả)
docker-compose up -d --build

# 3. Đợi khoảng 1-2 phút để containers khởi động

# 4. Truy cập
# - UI: http://localhost:8081
# - Swagger: http://localhost:8081/swagger
```

### ✅ Xong! Bạn có thể sử dụng ngay

**Tài khoản mặc định:**
- Username: `admin`
- Password: `admin123`
- Role: ADMIN

## 🖥️ Giao Diện UI

Truy cập **http://localhost:8081** để sử dụng giao diện web:
- ✅ Đăng ký / Đăng nhập
- ✅ Xem danh sách công việc
- ✅ Thêm công việc mới
- ✅ Cập nhật trạng thái
- ✅ Xóa công việc

## 📊 API Endpoints

### Authentication
- `POST /api/auth/register` - Đăng ký user mới
- `POST /api/auth/login` - Đăng nhập

### Tasks (Yêu cầu Authentication)
- `GET /api/tasks` - Lấy danh sách tasks (pagination, filter, sort)
- `GET /api/tasks/{id}` - Lấy task theo ID
- `POST /api/tasks` - Tạo task mới
- `PUT /api/tasks/{id}` - Cập nhật task
- `DELETE /api/tasks/{id}` - Xóa task

### Admin (Yêu cầu ADMIN role)
- `GET /api/admin/users` - Lấy tất cả users
- `DELETE /api/admin/users/{id}` - Xóa user
- `GET /api/admin/tasks` - Lấy tất cả tasks

## 🛠️ Development (Local)

### Nếu muốn chạy local không dùng Docker:

**1. Cài đặt:**
- Java 17+
- Maven 3.6+
- SQL Server

**2. Setup Database:**
```bash
# Tạo database
sqlcmd -S localhost -U sa -P '@AAAaaa123123'
CREATE DATABASE task_management;
GO
```

**3. Cấu hình** (`src/main/resources/application.properties`):
```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=task_management;...
```

**4. Chạy:**
```bash
mvn spring-boot:run
```

## 🐳 Docker Details

### Services
- **db**: SQL Server 2022 (port 1433)
- **app**: Spring Boot Application (port 8081)

### Volumes
- `sqlserver_data`: Persistent database storage

### Networks
- `task-network`: Bridge network cho containers giao tiếp

### Health Checks
- Database: Kiểm tra mỗi 10s
- App: Kiểm tra mỗi 30s

## 🧪 Testing

```bash
# Chạy tests (sử dụng H2 in-memory DB)
mvn test

# Với test profile
mvn test -Dspring.profiles.active=test
```

Test configuration: `src/test/resources/application-test.properties`

## 📁 Project Structure

```
src/main/java/com/taskmanagement/
├── config/          # Configuration (Security, Swagger, Data Initializer)
├── controller/      # REST Controllers
├── dto/            # Data Transfer Objects
├── entity/         # JPA Entities
├── exception/      # Exception Handlers
├── repository/     # Data Repositories
├── security/       # Security (JWT Filter, UserDetails)
└── service/        # Business Logic

src/main/resources/
├── static/         # UI Files (HTML/CSS/JS)
└── application.properties
```

## 🔧 Technologies

- **Backend**: Spring Boot 3.2.0, Spring Security, JWT
- **Database**: SQL Server / H2 (for testing)
- **API Docs**: Swagger/OpenAPI 3
- **Frontend**: Vanilla HTML/CSS/JavaScript
- **Build**: Maven
- **Container**: Docker & Docker Compose

## 📝 Configuration Files

| File | Mục đích |
|------|----------|
| `application.properties` | Config cho local development |
| `application-test.properties` | Config cho tests (H2 DB) |
| `docker-compose.yml` | Docker setup với environment variables |
| `.dockerignore` | Files không copy vào Docker image |

## 🔐 Security

- JWT Authentication
- Password encrypted với BCrypt
- Role-based access (USER, ADMIN)
- Admin account tự động tạo khi khởi động (nếu chưa có)

## 🐛 Troubleshooting

### Port đã được sử dụng
```bash
# Đổi port trong application.properties và docker-compose.yml
server.port=8082  # Thay đổi port
```

### Database connection error
- Kiểm tra SQL Server container đang chạy: `docker ps`
- Kiểm tra logs: `docker-compose logs db`
- Đảm bảo healthcheck đã pass: `docker-compose ps`

### Container không start
```bash
# Xem logs chi tiết
docker-compose logs -f app

# Rebuild từ đầu
docker-compose down -v
docker-compose up -d --build
```

### Database bị mất data
- Data được lưu trong Docker volume `sqlserver_data`
- Chỉ mất khi chạy `docker-compose down -v`

## 📚 Documentation

- **API Documentation**: http://localhost:8081/swagger
- **UI**: http://localhost:8081

## ✅ Features

- ✅ RESTful API với Spring Boot
- ✅ JWT Authentication & Authorization
- ✅ User & Task Management
- ✅ Pagination, Filtering, Sorting
- ✅ Admin Panel
- ✅ Web UI đơn giản
- ✅ Docker setup hoàn chỉnh
- ✅ Auto-create admin account
- ✅ Comprehensive Tests
- ✅ Swagger Documentation

## 📄 License

MIT License

---

**Lưu ý:** Khi clone về, chỉ cần chạy `docker-compose up -d --build` là có thể sử dụng ngay!
