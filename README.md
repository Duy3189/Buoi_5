# Video Web Application - Buoi_5_21_11

Ứng dụng quản lý video sử dụng Java Servlet, JPA 3.0, và Sitemesh3 với Bootstrap.

## Công nghệ sử dụng

- **Java 17**
- **Jakarta Servlet 5.0**
- **JPA 3.0** (Hibernate 6.3.1)
- **MySQL 8.0**
- **Sitemesh3** - Layout decorator
- **Bootstrap 5.3** - UI Framework
- **Maven** - Build tool

## Tính năng

### 1. Sitemesh3 Decorator với Bootstrap
- Layout chung cho toàn bộ site (`web.jsp`)
- Layout riêng cho Admin Panel (`admin.jsp`)
- Responsive design với Bootstrap 5

### 2. Quản lý Profile
- Cập nhật thông tin: Fullname, Phone
- Upload và cập nhật ảnh đại diện (multipart/form-data)
- Xem thông tin profile

### 3. CRUD Category (Admin)
- Tạo, đọc, cập nhật, xóa Category
- Quan hệ: User có nhiều Category
- Quản lý trạng thái (Active/Inactive)

### 4. CRUD Video (Admin)
- Tạo, đọc, cập nhật, xóa Video
- Upload poster cho video
- Tìm kiếm video theo title và description
- Quan hệ: Category có nhiều Video

## Cấu trúc dự án

```
src/main/
├── java/vn/isotart/
│   ├── controller/     # Controllers
│   ├── dao/           # Data Access Objects
│   ├── entity/        # JPA Entities
│   ├── service/       # Business Logic
│   └── util/          # Utilities
├── resources/
│   └── META-INF/
│       └── persistence.xml  # JPA Configuration
└── webapp/
    └── WEB-INF/
        ├── decorators/      # Sitemesh3 Decorators
        ├── views/           # JSP Views
        └── web.xml          # Servlet Configuration
```

## Cấu hình Database

Cập nhật thông tin kết nối trong `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="jakarta.persistence.jdbc.url" 
          value="jdbc:mysql://localhost:3306/videoweb?useSSL=false&amp;serverTimezone=UTC"/>
<property name="jakarta.persistence.jdbc.user" value="root"/>
<property name="jakarta.persistence.jdbc.password" value="your_password"/>
```

## Cài đặt và chạy

1. **Clone repository:**
   ```bash
   git clone <repository-url>
   cd Buoi_5_21_11
   ```

2. **Cấu hình database:**
   - Tạo database `videoweb` trong MySQL
   - Cập nhật thông tin kết nối trong `persistence.xml`

3. **Build project:**
   ```bash
   mvn clean install
   ```

4. **Deploy:**
   - Deploy file WAR vào Tomcat 10+
   - Hoặc chạy với Maven: `mvn tomcat7:run`

5. **Truy cập:**
   - Website: `http://localhost:8080/Buoi_5_21_11`
   - Admin Panel: `http://localhost:8080/Buoi_5_21_11/admin/category`

## Quan hệ Database

- **User** (1) ──< (**Many**) **Category**
- **Category** (1) ──< (**Many**) **Video**

## Tác giả

Isotart - Buoi_5_21_11

## License

MIT License



