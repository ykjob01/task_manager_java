# 🚀 Quick Start Guide

## Clone và chạy ngay (3 bước)

```bash
# 1. Clone repository
git clone <your-repo-url>
cd task_manager_java

# 2. Chạy Docker (tự động setup tất cả)
docker-compose up -d --build

# 3. Đợi 1-2 phút và truy cập
# UI: http://localhost:8081
# Swagger: http://localhost:8081/swagger
```

## ✅ Xong!

**Tài khoản Admin mặc định:**
- Username: `admin`
- Password: `admin123`

## 📝 Lưu ý

- Lần đầu chạy có thể mất 2-3 phút để download images và build
- Database sẽ tự động được tạo và setup
- Admin account sẽ tự động được tạo lần đầu

## 🛑 Dừng ứng dụng

```bash
docker-compose down
```

## 🔄 Restart

```bash
docker-compose restart
```

## 🧹 Clean & Rebuild

```bash
docker-compose down -v  # Xóa cả volumes (mất data)
docker-compose up -d --build
```

---

Xem [README.md](README.md) để biết chi tiết đầy đủ!

