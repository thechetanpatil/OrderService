package com.java.cmlabs.ekart.service;

import com.java.cmlabs.ekart.dto.ProductStockDto;
import com.java.cmlabs.ekart.dto.request.UpdateProductStockRequest;

public interface RestClientService {

    ProductStockDto inventoryStockInquiry(Long productId);

    void inventoryStockUpdate(UpdateProductStockRequest request);
}


