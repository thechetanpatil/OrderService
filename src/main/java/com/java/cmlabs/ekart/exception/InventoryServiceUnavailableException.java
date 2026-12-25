package com.java.cmlabs.ekart.exception;

public class InventoryServiceUnavailableException extends RuntimeException{

    String details;

    public InventoryServiceUnavailableException(String details){
        super("Inventory service is not available: "+details);
        this.details = details;
    }
}
