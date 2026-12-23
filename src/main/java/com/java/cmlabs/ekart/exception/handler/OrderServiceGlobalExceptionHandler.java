package com.java.cmlabs.ekart.exception.handler;

import com.java.cmlabs.ekart.dto.response.OrdersResponse;
import com.java.cmlabs.ekart.exception.InsufficientProductStock;
import com.java.cmlabs.ekart.exception.InventoryClientException;
import com.java.cmlabs.ekart.exception.InventoryConflictException;
import com.java.cmlabs.ekart.exception.InventoryNotFound;
import com.java.cmlabs.ekart.exception.InventoryServiceUnavailableException;
import com.java.cmlabs.ekart.exception.OrderNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class OrderServiceGlobalExceptionHandler {

    @ExceptionHandler(InsufficientProductStock.class)
    public ResponseEntity<OrdersResponse<?>> insufficientProductStock(InsufficientProductStock ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(OrdersResponse.error(ex.getMessage(), null));
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<OrdersResponse<?>> noOrdersFoundException(OrderNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(OrdersResponse.error(ex.getMessage(), null));
    }

    @ExceptionHandler(InventoryNotFound.class)
    public ResponseEntity<OrdersResponse<?>> inventoryNotFound(InventoryNotFound ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(OrdersResponse.error(ex.getMessage(), null));
    }

    @ExceptionHandler(InventoryConflictException.class)
    public ResponseEntity<OrdersResponse<?>> inventoryConflictException(InventoryConflictException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(OrdersResponse.error(ex.getMessage(), null));
    }

    @ExceptionHandler(InventoryClientException.class)
    public ResponseEntity<OrdersResponse<?>> inventoryClientException(InventoryClientException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(OrdersResponse.error(ex.getMessage(), null));
    }

    @ExceptionHandler(InventoryServiceUnavailableException.class)
    public ResponseEntity<OrdersResponse<?>> inventoryServiceUnavailableException(InventoryServiceUnavailableException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(OrdersResponse.error(ex.getMessage(), null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<OrdersResponse<?>> genericException(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(OrdersResponse.error(ex.getMessage(), null));
    }
}
