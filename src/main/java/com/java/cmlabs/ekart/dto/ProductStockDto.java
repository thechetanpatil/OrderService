package com.java.cmlabs.ekart.dto;

import java.math.BigDecimal;

public record ProductStockDto(
        Long stockId,
        Long productId,
        String productName,
        String productCategory,
        BigDecimal costPrice,
        BigDecimal sellingPrice,
        Integer availableQuantity,
        Integer minimumStockLevel
) {
}
