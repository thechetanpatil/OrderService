package com.java.cmlabs.ekart.exception;

import lombok.Getter;

@Getter
public class OrderNotFoundException extends RuntimeException{

    private final Long orderId;

    public OrderNotFoundException(Long orderId){
        super("Order not found with id: "+orderId);
        this.orderId = orderId;
    }
}
