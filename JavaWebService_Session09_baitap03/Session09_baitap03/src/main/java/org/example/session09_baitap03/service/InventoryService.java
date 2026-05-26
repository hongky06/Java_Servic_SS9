package org.example.session09_baitap03.service;

import lombok.extern.slf4j.Slf4j;

// @Slf4j sẽ tự động tạo biến: private static final Logger log = LoggerFactory.getLogger(InventoryService.class);
@Slf4j
public class InventoryService {

    public void updateStock(String productId, int qty) {
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);
    }
}