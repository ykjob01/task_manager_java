# Test Configuration

## application-test.properties

File này chứa cấu hình cho testing environment:

### Database
- Sử dụng **H2 In-Memory Database** thay vì SQL Server
- Database tự động tạo và xóa sau mỗi test (create-drop)
- Không cần setup database thủ công

### JWT
- Sử dụng cùng secret và expiration như production để đảm bảo tính nhất quán

### Swagger
- Disabled trong tests để tăng tốc độ test

### Logging
- Set ở level ERROR để giảm noise trong test output

## Sử dụng

### Cách 1: Sử dụng @ActiveProfiles("test")
```java
@SpringBootTest
@ActiveProfiles("test")
class MyTest {
    // Test sẽ sử dụng application-test.properties
}
```

### Cách 2: Chạy với Maven
```bash
mvn test -Dspring.profiles.active=test
```

### Cách 3: Set trong IDE
- IntelliJ IDEA: Run Configuration → VM options: `-Dspring.profiles.active=test`
- VS Code: Settings → Add to java.test.config

## Lưu ý

- `@WebMvcTest` không cần test profile vì không load database
- Chỉ các test sử dụng `@SpringBootTest` cần test profile
- H2 database sẽ tự động reset sau mỗi test class

