package com.java.cmlabs.ekart.controller;


import com.java.cmlabs.ekart.dto.request.PlaceOrderRequest;
import com.java.cmlabs.ekart.dto.response.OrdersResponse;
import com.java.cmlabs.ekart.dto.response.PlacedOrderResponse;
import com.java.cmlabs.ekart.entity.Orders;
import com.java.cmlabs.ekart.service.OrdersService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/orderService/api")
public class OrderController {

    private final OrdersService ordersService;

    public OrderController(OrdersService ordersService){
        this.ordersService = ordersService;
    }

    @GetMapping(value = "/test")
    public String test(){
        return "ok";
    }

    @GetMapping(value = "/getCustomerOrders/{customerId}")
    public ResponseEntity<OrdersResponse<?>> getCustomerOrdersByCustomerId(@PathVariable Long customerId){
        List<Orders> orders = ordersService.getCustomerOrders(customerId);
        return ResponseEntity.ok(OrdersResponse.success(orders, null));
    }

    @PostMapping(value = "/placeOrder")
    public ResponseEntity<OrdersResponse<?>> placeOrderForCustomer(@RequestBody PlaceOrderRequest placeOrderRequest){

        PlacedOrderResponse response = ordersService.placeOrder(placeOrderRequest);
        return ResponseEntity.status(HttpStatus.OK).body(OrdersResponse.success(response, "order placed successfully"));
    }
}
