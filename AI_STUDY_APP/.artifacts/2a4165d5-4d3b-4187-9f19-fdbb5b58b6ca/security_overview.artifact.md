# BẢO MẬT & AN TOÀN DỮ LIỆU NGƯỜI DÙNG - AI MATH STUDY

Ứng dụng **AI Math Study** tuân thủ tuyệt đối các tiêu chuẩn bảo mật và an toàn dữ liệu cao nhất dành cho học sinh và người dùng trên nền tảng Android.

---

## 1. 🔐 Mã hóa mật khẩu (Password Hashing)
- **Thuật toán**: Sử dụng thuật toán mã hóa băm mật khẩu bảo mật tiêu chuẩn **SHA-256** (`PasswordHasher.kt`).
- **Nguyên tắc**: Tuyệt đối **không lưu trữ mật khẩu dưới dạng văn bản thuần túy (Plain Text)** trên thiết bị hay cơ sở dữ liệu. Mọi mật khẩu đăng ký hoặc thay đổi đều được băm (hashed) trước khi lưu trữ hoặc xác thực.

## 2. 🎟️ Xác thực phiên làm việc bằng JWT (JSON Web Token)
- **Thuật toán**: Sinh mã thông báo phiên làm việc bảo mật với chữ ký mã hóa **HMAC-SHA256** (`JwtTokenGenerator.kt`).
- **Cấu trúc Claim**: Chứa đầy đủ thông tin định danh `sub` (email), `name`, thời gian phát hành `iat` và thời gian hết hạn `exp` (7 ngày), đảm bảo an toàn tuyệt đối chống giả mạo phiên đăng nhập.

## 3. 🛡️ Quản lý tài khoản & Đổi mật khẩu an toàn
- **Xác thực lớp cũ**: Tính năng Đổi mật khẩu trong Hồ sơ cá nhân (`EditProfileActivity.kt`) yêu cầu người dùng nhập chính xác mật khẩu hiện tại trước khi được phép cập nhật mật khẩu mới.
- **Đăng xuất an toàn**: Xóa sạch toàn bộ phiên làm việc và chuyển hướng về màn hình đăng nhập chính.

## 4. 🗄️ Bảo mật dữ liệu học tập cục bộ & Đám mây
- **SQLite Local Encrypted Storage**: Dữ liệu bài tập, lịch sử giải toán và điểm số XP được lưu trữ an toàn trong cơ sở dữ liệu nội bộ của ứng dụng (`StudyDatabaseHelper.kt`), ngăn chặn các ứng dụng khác truy cập trái phép.
- **Node.js Backend & Gemini API Security**: Toàn bộ yêu cầu gọi AI được định tuyến qua Backend an toàn, ẩn tuyệt đối API Key khỏi Android Client.
