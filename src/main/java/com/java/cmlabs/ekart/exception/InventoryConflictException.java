package com.java.cmlabs.ekart.exception;

public class InventoryConflictException extends RuntimeException{

    String details;

    public InventoryConflictException(String details){
        super("Inventory conflict issues: "+details);
        this.details = details;
    }
}
