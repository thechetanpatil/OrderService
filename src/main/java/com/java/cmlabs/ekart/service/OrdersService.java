package com.java.cmlabs.ekart.service;

import com.java.cmlabs.ekart.dto.request.PlaceOrderRequest;
import com.java.cmlabs.ekart.dto.response.PlacedOrderResponse;
import com.java.cmlabs.ekart.entity.Orders;

import java.util.List;

public interface OrdersService {

    List<Orders> getCustomerOrders(Long customerId);
    PlacedOrderResponse placeOrder(PlaceOrderRequest placeOrderRequest);
}
