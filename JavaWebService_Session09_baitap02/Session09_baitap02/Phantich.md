INFO (Thành công/Tiến trình bình thường): Dùng để ghi lại các mốc quan trọng trong luồng xử lý nghiệp vụ (ví dụ: "Áp dụng thành công"). Đây là những thông tin giúp xác nhận hệ thống đang vận hành đúng.

WARN (Cảnh báo nghiệp vụ/Dữ liệu không hợp lệ): Dùng cho các tình huống "không phải lỗi hệ thống" nhưng là hành vi không mong muốn từ phía người dùng (ví dụ: nhập sai mã, mã hết hạn). Đây không phải là sự cố về code, nên không cần ưu tiên sửa gấp, nhưng cần ghi nhận để hỗ trợ khách hàng.

ERROR (Lỗi hệ thống/Ngoại lệ nghiêm trọng): Dùng cho các sự cố kỹ thuật khiến logic không thể thực thi (ví dụ: mất kết nối Database, Timeout, Exception chưa xử lý). Đây là các trường hợp cần đội ngũ Dev vào cuộc kiểm tra ngay lập tức.