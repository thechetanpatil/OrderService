package com.java.cmlabs.ekart.dto.response;

import java.math.BigDecimal;

public record PlacedOrderResponse(long userId, long orderId, long productId, String productNameSnapshot, BigDecimal unitPriceSnapshot, Integer quantity, BigDecimal inlineTotal) {
}
