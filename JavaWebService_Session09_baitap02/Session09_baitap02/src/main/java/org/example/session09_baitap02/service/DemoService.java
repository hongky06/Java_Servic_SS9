package org.example.session09_baitap02.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void validateDiscount(String userId, String code) {
        if ("VIP".equals(code)) {
            logger.info("Áp dụng mã thành công cho user: {}", userId);
        }
        else if ("EXPIRED".equals(code) || "INVALID".equals(code)) {
            logger.warn("Người dùng {} nhập mã không hợp lệ hoặc đã hết hạn: {}", userId, code);
        }
        else {
            logger.error("Hệ thống gặp lỗi kết nối Database khi kiểm tra mã cho user: {}", userId);
        }
    }
}