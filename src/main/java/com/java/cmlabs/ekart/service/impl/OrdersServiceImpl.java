package com.java.cmlabs.ekart.service.impl;

import com.java.cmlabs.ekart.dto.ProductStockDto;
import com.java.cmlabs.ekart.dto.request.PlaceOrderRequest;
import com.java.cmlabs.ekart.dto.request.UpdateProductStockRequest;
import com.java.cmlabs.ekart.dto.response.PlacedOrderResponse;
import com.java.cmlabs.ekart.entity.OrderItems;
import com.java.cmlabs.ekart.entity.Orders;
import com.java.cmlabs.ekart.exception.InsufficientProductStock;
import com.java.cmlabs.ekart.exception.OrderNotFoundException;
import com.java.cmlabs.ekart.repository.OrderItemsRepository;
import com.java.cmlabs.ekart.repository.OrdersRepository;
import com.java.cmlabs.ekart.service.OrdersService;
import com.java.cmlabs.ekart.service.RestClientService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class OrdersServiceImpl implements OrdersService {

    private final OrdersRepository ordersRepository;

    private final RestClientService restClientService;

    private final OrderItemsRepository orderItemsRepository;

    public OrdersServiceImpl(OrdersRepository ordersRepository, RestClientService restClientService, OrderItemsRepository orderItemsRepository){
        this.ordersRepository = ordersRepository;
        this.restClientService = restClientService;
        this.orderItemsRepository = orderItemsRepository;
    }

    @Override
    public List<Orders> getCustomerOrders(Long customerId){

        var orders = ordersRepository.getOrdersByCustomerId(customerId);

        if(CollectionUtils.isEmpty(orders)){
            throw new OrderNotFoundException(customerId);
        }

        return orders;
    }

    @Override
    @Transactional
    public PlacedOrderResponse placeOrder(PlaceOrderRequest placeOrderRequest) {
        ProductStockDto productStock = restClientService.inventoryStockInquiry(placeOrderRequest.productId());
        if(productStock.availableQuantity() < placeOrderRequest.quantity()){
            throw new InsufficientProductStock("Request product has insufficient stock");
        }
        //create order entity object, order_items entity object to persist in db
        Orders orders = Orders.builder()
                .orderNumber(UUID.randomUUID().toString())
                .userId(placeOrderRequest.userId())
                .totalAmount(productStock.sellingPrice().multiply(BigDecimal.valueOf(placeOrderRequest.quantity())).setScale(2, RoundingMode.HALF_UP))
                .orderStatus("CONFIRMED")
                .currencyCode("INR")
                .createdAt(Instant.now())
                .updateAt(Instant.now())
                .build();

        Orders savedOrder = ordersRepository.save(orders);

        OrderItems orderItems = OrderItems.builder()
                .orderId(savedOrder.getOrderId())
                .productId(placeOrderRequest.productId())
                .productNameSnapshot(placeOrderRequest.productNameSnapshot())
                .unitPriceSnapshot(productStock.sellingPrice())
                .quantity(placeOrderRequest.quantity())
                .lineTotal(savedOrder.getTotalAmount())
                .build();
        OrderItems savedOrderItems = orderItemsRepository.save(orderItems);

        UpdateProductStockRequest stockUpdateRequest = new UpdateProductStockRequest(
                savedOrderItems.getProductId(),
                placeOrderRequest.quantity(),
                "remove"
        );

        //updating stock in inventory
        restClientService.inventoryStockUpdate(stockUpdateRequest);

        PlacedOrderResponse response = new PlacedOrderResponse(
                placeOrderRequest.userId(),
                savedOrder.getOrderId(),
                placeOrderRequest.productId(),
                placeOrderRequest.productNameSnapshot(),
                productStock.sellingPrice(),
                placeOrderRequest.quantity(),
                savedOrder.getTotalAmount()
        );

        return response;
    }
}
