# Phân tích bài toán bảo mật động bằng Custom Annotation

## 1. Input / Output

### Input

Hệ thống có các phương thức giao dịch:

- withdraw(double amount, String otp)
- transfer(String toUser, double amount, String otp)
- getBalance()

Trong đó:

- amount: số tiền giao dịch
- toUser: người nhận tiền
- otp: mã OTP người dùng nhập

### Output

- Nếu OTP hợp lệ: cho phép phương thức gốc chạy và trả về kết quả thành công.
- Nếu OTP sai: chặn phương thức gốc và trả về lỗi.
- Nếu OTP rỗng hoặc null: chặn phương thức gốc và trả về lỗi bắt buộc nhập OTP.
- getBalance() không yêu cầu OTP nên được chạy bình thường.

## 2. Vì sao dùng Custom Annotation tối ưu hơn Pointcut theo tên hàm?

Nếu dùng Pointcut theo tên hàm, ví dụ quét các hàm có tên `withdraw*` hoặc `transfer*`, hệ thống sẽ bị phụ thuộc vào quy ước đặt tên.

Nhược điểm:

- Nếu dev đặt tên hàm mới không đúng quy ước thì bảo mật không được áp dụng.
- Nếu đổi tên hàm, Pointcut có thể bị sai.
- Khó biết phương thức nào cần OTP nếu chỉ nhìn vào code service.
- Khi nghiệp vụ mở rộng, Pointcut theo tên hàm dễ dài và khó bảo trì.

Dùng Custom Annotation `@RequiresOTP` tối ưu hơn vì:

- Phương thức nào cần OTP thì đánh dấu trực tiếp bằng annotation.
- Code rõ ràng, dễ đọc, dễ kiểm soát.
- Không phụ thuộc vào tên phương thức.
- Dễ mở rộng cho các giao dịch nhạy cảm mới.
- Tách logic bảo mật khỏi logic nghiệp vụ chính.
- Tránh copy-paste code kiểm tra OTP trong nhiều hàm service.

Kết luận:

Custom Annotation giúp đánh dấu bảo mật một cách chủ động, rõ ràng và linh hoạt hơn so với quét tên hàm bằng Pointcut thông thường.