# Phân tích: Hiệu năng của Parameterized Logging so với phép cộng chuỗi

Việc sử dụng toán tử cộng chuỗi (`+`) trong lệnh log gây lãng phí tài nguyên vì các lý do sau:

* **Tạo đối tượng dư thừa:** Khi dùng `+`, Java sẽ tạo ra một đối tượng `StringBuilder` và các đối tượng `String` trung gian ngay cả khi mức độ log hiện tại (ví dụ: DEBUG) đang bị tắt. Điều này gây tốn kém bộ nhớ và tăng áp lực cho Garbage Collector (GC).
* **Tính toán không cần thiết:** Với `+`, chuỗi log được xây dựng trước khi truyền vào phương thức `info()`. Nếu mức độ log đó không được cấu hình để ghi lại, công sức xây dựng chuỗi đó hoàn toàn trở nên lãng phí.
* **Tối ưu hóa với {}:** Khi sử dụng cú pháp Parameterized (`{}`), thư viện logging sẽ kiểm tra mức độ log *trước khi* xây dựng chuỗi. Nếu log không được bật, hệ thống sẽ bỏ qua hoàn toàn việc xử lý chuỗi, giúp tiết kiệm CPU và bộ nhớ đáng kể