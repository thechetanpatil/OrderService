package com.java.cmlabs.ekart.service;

import com.java.cmlabs.ekart.dto.ProductStockDto;

public interface RestClientService {

    ProductStockDto inventoryStockInquiry(Long productId);
}


