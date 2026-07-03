# SOFTWARE REQUIREMENTS SPECIFICATION (SRS)

## Smart E-Shop (Shop AI) - Công ty TechNova

- Phiên bản: 1.0
- Ngày: 02/07/2026
- Chuẩn tài liệu tham chiếu: IEEE 830-1998
- Phạm vi triển khai: Backend REST API bằng Spring Boot

---

## 1. Introduction

### 1.1 Purpose

Tài liệu này đặc tả yêu cầu phần mềm cho hệ thống Smart E-Shop của Công ty bán lẻ thiết bị điện tử TechNova. Hệ thống thay thế quy trình quản lý bán hàng bằng sổ sách và Excel, hỗ trợ bán điện thoại, laptop và các thiết bị điện tử qua API bảo mật.

Tài liệu dùng cho khách hàng, giảng viên đánh giá, sinh viên phát triển, kiểm thử viên và các bên liên quan.

### 1.2 Scope

Smart E-Shop cung cấp các nhóm chức năng:

- Đăng ký, đăng nhập và xác thực bằng JWT.
- Xem sản phẩm công khai.
- Quản lý sản phẩm cho STAFF/MANAGER.
- Đặt hàng và xem lịch sử đơn hàng cho CUSTOMER.
- Quản lý người dùng và phân quyền cho MANAGER.
- Thống kê doanh thu cho MANAGER.

Ngoài phạm vi của đồ án: giao diện frontend hoàn chỉnh, tích hợp cổng thanh toán thật, vận chuyển thật, email/SMS thật.

### 1.3 Definitions, Acronyms, Abbreviations

| Thuật ngữ | Ý nghĩa |
|---|---|
| API | Application Programming Interface |
| SRS | Software Requirements Specification |
| JWT | JSON Web Token |
| RBAC | Role-Based Access Control |
| CRUD | Create, Read, Update, Delete |
| ERD | Entity Relationship Diagram |
| JPA | Java Persistence API |
| N+1 Query | Lỗi hiệu năng khi truy vấn 1 danh sách rồi phát sinh thêm N truy vấn con |

### 1.4 References

- IEEE Std 830-1998.
- Spring Boot 3.x documentation.
- Spring Security 6 documentation.
- Hibernate ORM documentation.

### 1.5 Overview

Phần 2 mô tả tổng quan sản phẩm. Phần 3 mô tả yêu cầu cụ thể, API, bảo mật và dữ liệu. Phần 4 cung cấp sơ đồ Use Case, ERD và ghi chú xử lý N+1 Query.

---

## 2. Overall Description

### 2.1 Product Perspective

Smart E-Shop là hệ thống backend độc lập, cung cấp REST API JSON cho frontend web/mobile trong tương lai. Hệ thống sử dụng Spring Boot, MySQL, Spring Security và JWT.

### 2.2 Product Functions

- Người dùng xem danh sách và chi tiết sản phẩm.
- Khách hàng đăng ký, đăng nhập và đặt hàng.
- Nhân viên kho thêm, sửa, xóa sản phẩm.
- Quản lý xem doanh thu và cấp quyền cho nhân viên.
- Hệ thống kiểm soát truy cập bằng RBAC.
- Hệ thống trả lỗi theo JSON chuẩn thay vì trang lỗi mặc định.

### 2.3 User Characteristics

| Actor | Mô tả | Quyền chính |
|---|---|---|
| Customer | Khách mua hàng | Xem sản phẩm, đăng ký, đăng nhập, tạo đơn, xem đơn của mình |
| Staff | Nhân viên kho | Quản lý sản phẩm, xem/cập nhật đơn hàng |
| Manager | Quản lý | Quyền Staff, xem doanh thu, quản lý user và phân quyền |

### 2.4 Assumptions and Dependencies

- Database sử dụng MySQL 8.x.
- Runtime sử dụng Java 17 trở lên.
- Password được mã hóa bằng BCrypt.
- JWT có thời gian sống 24 giờ.
- API cần thiết kế để có thể mở rộng cho hàng chục ngàn lượt truy cập đồng thời.
- Dữ liệu role CUSTOMER, STAFF, MANAGER được seed khi ứng dụng khởi động.

---

## 3. Specific Requirements

### 3.1 External Interface Requirements

#### 3.1.1 User Interface

Hệ thống không triển khai UI trong phạm vi đồ án. Tất cả chức năng được cung cấp qua REST API JSON.

#### 3.1.2 Software Interface

- Spring Boot 3.x.
- Spring Security 6.
- Spring Data JPA/Hibernate.
- MySQL Connector/J.
- JJWT.

#### 3.1.3 Communication Interface

- HTTP/HTTPS.
- Request/response dạng JSON.
- Header xác thực: `Authorization: Bearer <token>`.

### 3.2 Functional Requirements

| Mã | Yêu cầu | Actor |
|---|---|---|
| FR-01 | Khách hàng có thể đăng ký tài khoản bằng username, email, password, fullName, phone, address | Customer |
| FR-02 | Người dùng có thể đăng nhập và nhận JWT | Customer, Staff, Manager |
| FR-03 | Ai cũng có thể xem danh sách sản phẩm công khai | All |
| FR-04 | Ai cũng có thể xem chi tiết sản phẩm | All |
| FR-05 | Staff/Manager có thể thêm sản phẩm | Staff, Manager |
| FR-06 | Staff/Manager có thể sửa sản phẩm | Staff, Manager |
| FR-07 | Staff/Manager có thể xóa sản phẩm | Staff, Manager |
| FR-08 | Customer có thể tạo đơn hàng sau khi đăng nhập | Customer |
| FR-09 | Customer có thể xem danh sách đơn hàng của chính mình | Customer |
| FR-10 | Customer chỉ được xem chi tiết đơn hàng của chính mình | Customer |
| FR-11 | Staff/Manager có thể xem tất cả đơn hàng | Staff, Manager |
| FR-12 | Staff/Manager có thể cập nhật trạng thái đơn hàng | Staff, Manager |
| FR-13 | Manager có thể xem danh sách user | Manager |
| FR-14 | Manager có thể cập nhật role của user | Manager |
| FR-15 | Manager có thể xem doanh thu theo ngày/tháng | Manager |

### 3.3 Non-functional Requirements

| Mã | Yêu cầu | Mô tả |
|---|---|---|
| NFR-01 | Security | Password dùng BCrypt, API admin bảo vệ bằng JWT và RBAC |
| NFR-02 | Privacy | Không trả password/hash password trong DTO response |
| NFR-03 | Performance | Quan hệ JPA mặc định LAZY, dùng EntityGraph cho truy vấn cần fetch quan hệ |
| NFR-04 | Scalability | Thiết kế layered architecture, database chuẩn hóa, có thể mở rộng hạ tầng |
| NFR-05 | Reliability | Lỗi nghiệp vụ trả JSON thống nhất |
| NFR-06 | Maintainability | Chia package controller, service, repository, dto, model, config, exception |
| NFR-07 | Validation | Request phải kiểm tra dữ liệu: tên sản phẩm không trống, giá > 0, tồn kho >= 0 |

### 3.4 API Summary

| Method | Endpoint | Quyền |
|---|---|---|
| POST | `/api/v1/auth/signup` | Public |
| POST | `/api/v1/auth/login` | Public |
| GET | `/api/v1/public/products` | Public |
| GET | `/api/v1/public/products/{id}` | Public |
| GET | `/api/v1/public/products/category/{category}` | Public |
| POST | `/api/v1/admin/products` | STAFF, MANAGER |
| PUT | `/api/v1/admin/products/{id}` | STAFF, MANAGER |
| DELETE | `/api/v1/admin/products/{id}` | STAFF, MANAGER |
| GET | `/api/v1/admin/users` | MANAGER |
| GET | `/api/v1/admin/users/{id}` | MANAGER |
| PUT | `/api/v1/admin/users/{id}/roles` | MANAGER |
| POST | `/api/v1/orders` | CUSTOMER |
| GET | `/api/v1/orders/my-orders` | CUSTOMER |
| GET | `/api/v1/orders/{id}` | Authenticated, có kiểm tra ownership |
| GET | `/api/v1/orders/admin/all` | STAFF, MANAGER |
| PUT | `/api/v1/orders/admin/{id}/status` | STAFF, MANAGER |
| GET | `/api/v1/admin/revenue/daily` | MANAGER |
| GET | `/api/v1/admin/revenue/monthly` | MANAGER |

### 3.5 Error Response

```json
{
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied: You don't have permission to access this resource",
  "timestamp": "2026-07-02T10:00:00"
}
```

---

## 4. Appendices

### 4.1 Use Case Diagram

```mermaid
graph TD
    Customer[Customer]
    Staff[Staff]
    Manager[Manager]

    UC1[Register]
    UC2[Login]
    UC3[View Products]
    UC4[Add to Cart]
    UC5[Checkout/Create Order]
    UC6[View Own Orders]
    UC7[Manage Products]
    UC8[View All Orders]
    UC9[Update Order Status]
    UC10[View Revenue Statistics]
    UC11[Manage Staff Permissions]

    Customer --> UC1
    Customer --> UC2
    Customer --> UC3
    Customer --> UC4
    Customer --> UC5
    Customer --> UC6

    Staff --> UC2
    Staff --> UC7
    Staff --> UC8
    Staff --> UC9

    Manager --> UC2
    Manager --> UC7
    Manager --> UC8
    Manager --> UC9
    Manager --> UC10
    Manager --> UC11
```

### 4.2 ERD

```mermaid
erDiagram
    USERS ||--o{ ORDERS : places
    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned
    ORDERS ||--|{ ORDER_ITEMS : contains
    PRODUCTS ||--o{ ORDER_ITEMS : appears_in

    USERS {
        bigint id PK
        varchar username UK
        varchar email UK
        varchar password
        varchar full_name
        varchar phone
        varchar address
        boolean active
        timestamp created_at
        timestamp updated_at
    }

    ROLES {
        int id PK
        varchar name UK
    }

    USER_ROLES {
        bigint user_id FK
        int role_id FK
    }

    PRODUCTS {
        bigint id PK
        varchar name
        text description
        decimal price
        int stock_quantity
        varchar category
        varchar image_url
        timestamp created_at
        timestamp updated_at
    }

    ORDERS {
        bigint id PK
        bigint user_id FK
        timestamp order_date
        decimal total_amount
        varchar status
    }

    ORDER_ITEMS {
        bigint id PK
        bigint order_id FK
        bigint product_id FK
        int quantity
        decimal unit_price
        decimal subtotal
    }
```

### 4.3 N+1 Query Handling

Các quan hệ JPA được cấu hình `FetchType.LAZY` để tránh tải dữ liệu quan hệ không cần thiết. Khi use case cần dữ liệu quan hệ, repository dùng `@EntityGraph`.

Ví dụ:

```java
@EntityGraph(attributePaths = {"items", "items.product", "user"})
Optional<Order> findById(Long id);

@EntityGraph(attributePaths = {"roles"})
Optional<User> findWithRolesByUsername(String username);
```

Cách này giúp tránh tình huống lấy danh sách Orders rồi mỗi Order lại phát sinh thêm truy vấn riêng cho Items/Product/User.

### 4.4 Architecture

```text
Controller -> DTO -> Service -> Repository -> Database
                 \-> GlobalExceptionHandler
SecurityFilterChain -> JwtAuthFilter -> SecurityContext
```
