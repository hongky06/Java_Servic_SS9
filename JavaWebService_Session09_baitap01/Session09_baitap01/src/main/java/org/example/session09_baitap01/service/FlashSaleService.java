package org.example.session09_baitap01.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {
            logger.info("Áp dụng mã thành công cho user: {}", userId);
        } catch (Exception e) {
            logger.error("Lỗi khi áp dụng mã {} cho user: {}. Chi tiết: {}", code, userId, e.getMessage(), e);
        }
    }
}