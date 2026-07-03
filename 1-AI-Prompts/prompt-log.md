# NHẬT KÝ PROMPT ENGINEERING - ĐỒ ÁN TECHNOVA SHOP

## Thông tin chung

- Dự án: Smart E-Shop (Shop AI) cho Công ty bán lẻ thiết bị điện tử TechNova.
- Vai trò sinh viên: Full-stack Developer kiêm System Analyst.
- Công cụ AI sử dụng: ChatGPT/Codex làm BA, System Analyst và Pair Programmer.
- Mục tiêu: Chuẩn hóa yêu cầu nghiệp vụ, viết SRS và phát triển Backend API Spring Boot.

---

## Giai đoạn 1: Phân tích nghiệp vụ và viết SRS

### Prompt 1.1 - Role prompting cho Senior BA

```text
Bạn hãy đóng vai Senior Business Analyst.

Bối cảnh: TechNova đang quản lý bán hàng bằng sổ sách và Excel. Giám đốc muốn xây dựng hệ thống Smart E-Shop để khách hàng xem điện thoại, laptop, thêm vào giỏ hàng và thanh toán. Khách hàng phải đăng ký, đăng nhập trước khi mua. Hệ thống phải bảo mật thông tin khách hàng. Nhân viên kho chỉ được thêm, sửa, xóa sản phẩm. Manager được xem thống kê doanh thu và cấp quyền cho nhân viên. Khách hàng không được vào trang admin. Hệ thống dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải nhanh và cơ sở dữ liệu không được sập.

Nhiệm vụ:
1. Bóc tách Actors.
2. Bóc tách Functional Requirements.
3. Bóc tách Non-functional Requirements.
Trình bày theo bảng, có mã FR/NFR rõ ràng.
```

### Prompt 1.2 - Sinh Use Case bằng Mermaid

```text
Bạn hãy đóng vai Senior System Analyst và UML Designer.

Dựa trên các actors Customer, Staff, Manager và các chức năng Register, Login, View Products, Add to Cart, Checkout, Manage Products, View Revenue Statistics, Manage Staff Permissions, hãy sinh mã Mermaid cho sơ đồ Use Case tổng quan.

Ràng buộc:
- Customer được xem sản phẩm, đăng ký, đăng nhập, đặt hàng.
- Staff được đăng nhập và quản lý sản phẩm.
- Manager được đăng nhập, quản lý sản phẩm, xem doanh thu và phân quyền.
- Customer tuyệt đối không có quyền admin.
```

### Prompt 1.3 - Sinh ERD và phân tích N+1 Query

```text
Bạn hãy đóng vai Senior Database Architect.

Thiết kế ERD Mermaid cho TechNova Shop với các bảng: Users, Roles, User_Roles, Products, Orders, Order_Items.

Quan hệ:
- User N-N Role.
- User 1-N Order.
- Order 1-N Order_Item.
- Product 1-N Order_Item.

Yêu cầu bổ sung:
- Chỉ rõ khóa chính, khóa ngoại, unique key.
- Phân tích các điểm có nguy cơ N+1 Query.
- Đề xuất cách xử lý trong Spring Data JPA bằng FetchType.LAZY và @EntityGraph.
```

### Prompt 1.4 - Tổng hợp tài liệu SRS chuẩn IEEE

```text
Bạn hãy đóng vai Senior Technical Writer.

Dựa trên phân tích actors, FR, NFR, Use Case và ERD ở trên, hãy viết tài liệu Software Requirements Specification theo cấu trúc IEEE 830:
1. Introduction: Purpose, Scope, Definitions, References, Overview.
2. Overall Description: Product Perspective, Product Functions, User Characteristics, Assumptions and Dependencies.
3. Specific Requirements: External Interface Requirements, Functional Requirements, Non-functional Requirements, API Summary.
4. Appendices: Mermaid Use Case, Mermaid ERD, ghi chú N+1 Query.

Viết bằng tiếng Việt, rõ ràng, có mã FR/NFR và có thể dùng trực tiếp cho lập trình Spring Boot.
```

---

## Giai đoạn 2: Phát triển Backend API bằng Spring Boot

### Prompt 2.1 - Khởi tạo project Spring Boot

```text
Bạn hãy đóng vai Senior Spring Boot Developer.

Tạo project Spring Boot 3.x, Java 17, Maven cho TechNova Shop. Tạo pom.xml với dependencies: spring-boot-starter-web, data-jpa, security, validation, mysql-connector-j, lombok, jjwt-api, jjwt-impl, jjwt-jackson, spring-boot-starter-test.

Tạo application.properties gồm:
- MySQL datasource.
- ddl-auto=update.
- show-sql=true.
- spring.jpa.open-in-view=false.
- jwt.secret và jwt.expiration=86400000.
```

### Prompt 2.2 - Entity, Repository và xử lý N+1

```text
Bạn hãy đóng vai Senior JPA/Hibernate Developer.

Tạo entity Role, User, Product, Order, OrderItem và enum ERole, OrderStatus.

Yêu cầu bắt buộc:
- Mọi quan hệ dùng FetchType.LAZY.
- User.roles là ManyToMany qua bảng user_roles.
- Order.items là OneToMany, OrderItem.product là ManyToOne.
- Thêm audit fields CreatedDate/LastModifiedDate.
- Repository phải dùng @EntityGraph cho các truy vấn có nguy cơ N+1: User kèm roles, Order kèm items/product/user.
- Không trả Entity ra Controller.
```

### Prompt 2.3 - Spring Security 6 và JWT

```text
Bạn hãy đóng vai Senior Security Developer.

Cấu hình Spring Security 6 dùng SecurityFilterChain, JWT stateless, BCryptPasswordEncoder và AuthenticationManager.

Phân quyền:
- /api/v1/auth/**: public.
- GET /api/v1/public/**: public.
- /api/v1/admin/products/**: STAFF hoặc MANAGER.
- /api/v1/admin/users/**: MANAGER.
- /api/v1/admin/revenue/**: MANAGER.
- /api/v1/orders/admin/**: STAFF hoặc MANAGER.
- /api/v1/orders/**: authenticated, các method tạo/xem đơn của tôi yêu cầu CUSTOMER.

Custom 401/403 phải trả JSON gồm status, error, message, timestamp.
```

### Prompt 2.4 - DTO, Service và Validation

```text
Bạn hãy đóng vai Senior Backend Developer.

Tạo DTO request/response cho auth, product, order, user, revenue. Thêm Jakarta Validation:
- username not blank, size 3-50.
- email valid.
- password min 6.
- product name not blank, max 255.
- price not null và positive.
- stock quantity not null và min 0.
- order items not empty, productId not null, quantity >= 1.

Tạo service layer AuthService, ProductService, UserService, OrderService, RevenueService. Controller không chứa business logic.
```

### Prompt 2.5 - Controller layer

```text
Bạn hãy đóng vai Senior REST API Developer.

Tạo controller theo REST:
- AuthController: POST /api/v1/auth/signup, POST /api/v1/auth/login.
- PublicController: GET /api/v1/public/products, /{id}, /category/{category}.
- AdminProductController: POST/PUT/DELETE /api/v1/admin/products.
- AdminUserController: GET /api/v1/admin/users, GET /{id}, PUT /{id}/roles.
- OrderController: POST /api/v1/orders, GET /my-orders, GET /{id}, GET /admin/all, PUT /admin/{id}/status.
- RevenueController: GET /api/v1/admin/revenue/daily, GET /monthly.

Yêu cầu: dùng @Valid, DTO response, @PreAuthorize đúng role. Customer chỉ được xem đơn hàng của chính mình.
```

---

## Các prompt điều chỉnh khi AI làm thiếu

### Điều chỉnh 1 - Thiếu controller

```text
Code hiện có mới có entity, repository, service, security nhưng chưa có Controller. Hãy bổ sung toàn bộ Controller REST theo endpoint rubric, dùng DTO và @Valid, không trả Entity trực tiếp.
```

### Điều chỉnh 2 - Thiếu kiểm soát quyền xem đơn hàng

```text
Endpoint GET /api/v1/orders/{id} hiện cho mọi user đăng nhập xem mọi đơn. Hãy sửa để CUSTOMER chỉ xem được đơn có username trùng Authentication.getName(), còn STAFF/MANAGER được xem tất cả.
```

### Điều chỉnh 3 - Nguy cơ LazyInitializationException/N+1 ở User roles

```text
Vì spring.jpa.open-in-view=false, các service map user.roles phải dùng repository method có @EntityGraph(attributePaths = "roles"). Hãy kiểm tra UserService và sửa findById thông thường sang findWithRolesById.
```

### Điều chỉnh 4 - Role mặc định chưa có dữ liệu

```text
AuthService đăng ký user cần role CUSTOMER nhưng database mới chưa có dữ liệu roles. Hãy thêm CommandLineRunner để seed CUSTOMER, STAFF, MANAGER khi ứng dụng khởi động.
```
