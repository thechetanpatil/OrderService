package com.java.cmlabs.ekart.dto.request;

public record UpdateProductStockRequest(Long productId, Integer quantityUpdate, String operation) {
}
