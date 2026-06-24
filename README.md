# Medicine Management - Auth Refresh Token

Dự án này làm tiếp từ base Spring Boot có sẵn luồng đăng ký, đăng nhập bằng JWT. Phần được bổ sung là refresh token và logout để thu hồi phiên đăng nhập dài hạn.

## Đã làm

- Lưu refresh token vào bảng `refresh_tokens`.
- Login trả về cả `accessToken` và `refreshToken`.
- Có API xin access token mới bằng refresh token.
- Có API logout, yêu cầu gửi access token hợp lệ.
- Khi logout, toàn bộ refresh token của user hiện tại được đánh dấu `revoked = true`.
- Các lỗi auth, validation và log chính đã dùng tiếng Việt có dấu.

## API cần test

Đăng ký:

```http
POST /api/v1/auth/register
```

```json
{
  "fullName": "Nguyễn Văn A",
  "username": "nguyenvana",
  "password": "123456"
}
```

Đăng nhập:

```http
POST /api/v1/auth/login
```

```json
{
  "username": "nguyenvana",
  "password": "123456"
}
```

Kết quả đăng nhập nằm trong `data`, gồm `accessToken`, `refreshToken`, `fullName`, `role`, `roles`.

Cấp lại access token:

```http
POST /api/v1/auth/refresh-token
```

```json
{
  "refreshToken": "uuid-refresh-token"
}
```

Đăng xuất:

```http
POST /api/v1/auth/logout
Authorization: Bearer jwt-access-token
```

## Cấu hình hiện tại

Dự án đang để H2 in-memory để chạy nhanh khi kiểm tra:

- H2 console: `http://localhost:8080/h2-console`
- Access token: 15 phút
- Refresh token: 7 ngày

Nếu muốn dùng MySQL như base ban đầu thì đổi lại phần `spring.datasource` trong `src/main/resources/application.yaml`.

## Chạy dự án

```powershell
.\gradlew.bat bootRun
```

Kiểm tra build:

```powershell
.\gradlew.bat build
```
