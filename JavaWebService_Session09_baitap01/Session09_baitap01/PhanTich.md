# Phân tích: Tại sao tuyệt đối không dùng System.out.println() trên Production

Việc sử dụng `System.out.println()` trong môi trường thực tế (Production) là một thói quen xấu gây ra nhiều rủi ro cho hệ thống. Dưới đây là 3 lý do chính:

* **Hiệu năng kém (Performance Overhead):** `System.out.println()` là một thao tác đồng bộ (synchronous). Khi một tiến trình ghi log, nó sẽ khóa luồng (thread) thực thi cho đến khi dữ liệu được ghi xong vào console. Trong môi trường chịu tải cao, điều này gây ra hiện tượng tắc nghẽn (bottleneck) nghiêm trọng, ảnh hưởng trực tiếp đến trải nghiệm người dùng.

* **Thiếu khả năng kiểm soát và cấu hình:** Với `System.out.println()`, bạn không thể phân loại mức độ log (DEBUG, INFO, WARN, ERROR), cũng không thể cấu hình nơi lưu trữ log (ghi vào file, gửi đến log server tập trung như ELK Stack). Mọi thông tin đều bị đẩy ra stdout, khiến việc tìm kiếm lỗi trong hàng triệu dòng log trở nên cực kỳ khó khăn.

* **Không có ngữ cảnh (Context) & Metadata:** Log chuyên nghiệp (như SLF4J) tự động đính kèm các thông tin quan trọng như: Dấu thời gian (Timestamp), Thread ID, Level log và Class name. `System.out.println()` chỉ in ra chuỗi văn bản thuần túy, thiếu thông tin để truy vết (tracing) xem lỗi xảy ra vào thời điểm nào và trong ngữ cảnh luồng (thread) nào.