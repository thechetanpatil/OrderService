package com.java.cmlabs.ekart.dto.request;

import java.math.BigDecimal;

public record PlaceOrderRequest(long userId, long productId, String productNameSnapshot, BigDecimal unitPriceSnapshot, Integer quantity) {
}
