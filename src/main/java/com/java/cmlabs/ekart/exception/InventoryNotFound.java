package com.java.cmlabs.ekart.exception;

public class InventoryNotFound extends RuntimeException{

    String details;

    public InventoryNotFound(String details){
        super("Inventory not found because: "+details);
        this.details = details;
    }
}
