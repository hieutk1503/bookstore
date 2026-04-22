# BHT Bookstore

Ứng dụng web bán sách xây dựng bằng Spring Boot + Thymeleaf, hỗ trợ các chức năng chính: xem sách, tìm kiếm, xem theo danh mục, đăng nhập/đăng ký, giỏ hàng và tạo đơn hàng.

## 1) Công nghệ sử dụng

- Java 17
- Spring Boot 3.2.5
- Spring MVC
- Spring Data JPA (Hibernate)
- Thymeleaf
- MySQL
- Lombok
- Maven

## 2) Chức năng chính

- Trang chủ hiển thị slider và sách mới
- Trang cửa hàng (`/shop`) + tìm kiếm theo từ khóa
- Trang chi tiết sách (`/book-details?id=...`)
- Trang sách theo danh mục (`/category-book?CategoryID=...`)
- Đăng nhập / đăng ký / đăng xuất
- Quản lý hồ sơ cá nhân, đổi mật khẩu
- Giỏ hàng: thêm, cập nhật số lượng, xóa sản phẩm
- Checkout tạo đơn hàng từ giỏ

## 3) Cấu trúc thư mục chính

```text
src/main/java/com/bht/bookstore
├── config        # Cấu hình (ví dụ PasswordEncoder)
├── controller    # Nhận request, trả view/redirect
├── service       # Business logic
├── repository    # Truy cập dữ liệu (JPA)
├── entity        # Mapping bảng DB
└── dto           # DTO (ví dụ CartItem)

src/main/resources
├── templates     # Giao diện Thymeleaf
├── static        # CSS/JS/ảnh
├── application.properties
└── data.sql      # Seed dữ liệu mẫu
```

## 4) Yêu cầu trước khi chạy

- Cài Java 17
- Cài Maven (hoặc dùng Maven Wrapper có sẵn `mvnw.cmd`)
- Cài MySQL 8+
- Tạo database: `bht_bookstore`

## 5) Cấu hình database

File: `src/main/resources/application.properties`

Dự án hiện đang dùng:

- URL: `jdbc:mysql://localhost:3306/bht_bookstore?...`
- Username: `root`
- Password: `89hieutk`
- Port ứng dụng: `8080`

> Khuyến nghị: đổi mật khẩu DB theo máy của bạn trước khi chạy.

## 6) Cách chạy dự án

### Chạy nhanh bằng Maven Wrapper (Windows)

```bash
.\mvnw.cmd spring-boot:run
```

### Hoặc build rồi chạy

```bash
.\mvnw.cmd clean package
java -jar target/bookstore-1.0.0.jar
```

Sau khi chạy thành công, truy cập:

- [http://localhost:8080](http://localhost:8080)

## 7) Seed dữ liệu mẫu

`data.sql` có dữ liệu mẫu về:

- Loại tài khoản (Admin, Nhân viên, Thành viên)
- Danh mục, tác giả, sách, slider
- Một số tài khoản mẫu

Lưu ý cấu hình hiện tại:

- `spring.sql.init.mode=never`

Nghĩa là dữ liệu trong `data.sql` **không tự động chạy** khi khởi động app. Nếu cần seed, bạn có thể import SQL thủ công vào DB.

## 8) Tài khoản mẫu (trong `data.sql`)

- `Admin` / `123` (AccountTypeID = 1, status = 1)
- `abc` / `123` (AccountTypeID = 3, status = 1)
- `QH` / `123` (AccountTypeID = 2, nhưng status = 0 nên mặc định không đăng nhập được)

> Mật khẩu seed đang để plain text trong SQL, nhưng khi đăng nhập hệ thống có cơ chế hỗ trợ nâng cấp sang hash BCrypt.

## 9) Luồng xử lý tiêu biểu

### Đăng nhập

1. Form gửi `POST /sign-in`
2. `AuthController` gọi `UserService.login(...)`
3. Lưu thông tin vào session (`Username`, `DisplayName`, `Role`, ...)
4. Redirect về trang chủ

### Thêm vào giỏ

1. Form gửi `POST /cart/add`
2. `CartController` gọi `CartService.addToCart(...)`
3. Session cart được cập nhật
4. Redirect sang `/cart`

### Tạo đơn hàng

1. Form gửi `POST /cart/checkout`
2. `OrderService.createOrder(...)` kiểm tra giỏ và tồn kho
3. Tạo `Order` + `OrderDetail`, cập nhật tồn kho
4. Xóa giỏ và trả thông báo thành công/thất bại

## 10) Ghi chú về bảo mật/phân quyền

- Dự án đã có đăng nhập + vai trò tài khoản trong DB.
- Chưa triển khai đầy đủ route authorization chuẩn Spring Security (`hasRole`, `requestMatchers`, ...).
- Phân quyền hiện tại chủ yếu theo session + điều kiện hiển thị/controller.

## 11) Lệnh hữu ích cho quá trình phát triển

```bash
# Compile nhanh, bỏ qua test
.\mvnw.cmd -DskipTests compile

# Chạy test
.\mvnw.cmd test
```

---

Nếu bạn mới học Spring, nên đọc thêm file hướng dẫn thực hành trong dự án:

- `HUONG_DAN_SPRING_THUC_TE_BHT.txt`
