package com.java.cmlabs.ekart.exception;

public class InventoryClientException extends RuntimeException{

    String details;

    public InventoryClientException(String details){
        super("Inventory not found because: "+details);
        this.details = details;
    }
}
