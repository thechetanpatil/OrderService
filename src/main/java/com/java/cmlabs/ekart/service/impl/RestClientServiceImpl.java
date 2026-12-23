package com.java.cmlabs.ekart.service.impl;

import com.java.cmlabs.ekart.dto.ProductStockDto;
import com.java.cmlabs.ekart.dto.request.UpdateProductStockRequest;
import com.java.cmlabs.ekart.service.RestClientService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class RestClientServiceImpl implements RestClientService {

    private final RestClient restClient;

    public RestClientServiceImpl(RestClient restClient){
        this.restClient = restClient;
    }

    @Override
    public ProductStockDto inventoryStockInquiry(Long productId) {
        ProductStockDto dto =  restClient.get()
                .uri("/getProductStockDetails/{productId}", productId)
                .retrieve()
                .body(ProductStockDto.class);

        return dto;
    }

    @Override
    public void inventoryStockUpdate(UpdateProductStockRequest request) {
        ProductStockDto dto =  restClient.patch()
                .uri("/updateInventoryStock")
                .body(request)
                .retrieve()
                .body(ProductStockDto.class);
    }
}
